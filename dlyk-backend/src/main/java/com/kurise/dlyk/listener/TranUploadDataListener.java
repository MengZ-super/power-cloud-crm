package com.kurise.dlyk.listener;

import com.alibaba.excel.context.AnalysisContext;
import com.alibaba.excel.read.listener.ReadListener;
import com.alibaba.excel.util.ListUtils;
import com.kurise.dlyk.mapper.TClueMapper;
import com.kurise.dlyk.mapper.TTranMapper;
import com.kurise.dlyk.pojo.TClue;
import com.kurise.dlyk.pojo.TTran;
import com.kurise.dlyk.utils.JSONUtils;
import lombok.extern.slf4j.Slf4j;

import java.util.List;

/**
 * 模板的读取类
 */
// 有个很重要的点 DemoDataListener 不能被spring管理，要每次读取excel都要new,然后里面用到spring可以构造方法传进去
@Slf4j
public class TranUploadDataListener implements ReadListener<TTran> {
    /**
     * 每隔5条存储数据库，实际使用中可以100条，然后清理list ，方便内存回收
     */
    private static final int BATCH_COUNT = 5;
    private List<TTran> cachedDataList = ListUtils.newArrayListWithExpectedSize(BATCH_COUNT);
    /**
     * 假设这个是一个DAO，当然有业务逻辑这个也可以是一个service。当然如果不用存储这个对象没用。
     */
    private TTranMapper tranMapper;

    /**
     * 如果使用了spring,请使用这个构造方法。每次创建Listener的时候需要把spring管理的类传进来
     *
     * @param clueMapper
     */
    public TranUploadDataListener(TTranMapper tranMapper) {
        this.tranMapper = tranMapper;
    }


    /**
     * 这个每一条数据解析都会来调用
     *
     * @param data    one row value. It is same as {@link AnalysisContext#readRowHolder()}
     * @param context
     */
    @Override
    public void invoke(TTran data, AnalysisContext context) {
        if (isValidData(data)) {
            log.info("解析到一条数据:{}", JSONUtils.toJSON(data));
            cachedDataList.add(data);
        }

        // 达到BATCH_COUNT了，需要去存储一次数据库，防止数据几万条数据在内存，容易OOM
        if (cachedDataList.size() >= BATCH_COUNT) {
            saveData();
            // 存储完成清理 list
            cachedDataList = ListUtils.newArrayListWithExpectedSize(BATCH_COUNT);
        }
    }

    /**
     * 所有数据解析完成了 都会来调用
     *
     * @param context
     */
    @Override
    public void doAfterAllAnalysed(AnalysisContext context) {
        // 这里也要保存数据，确保最后遗留的数据也存储到数据库
        saveData();
        log.info("所有数据解析完成！");
    }

    /**
     * 加上存储数据库
     */
    private void saveData() {
        log.info("{}条数据，开始存储数据库！", cachedDataList.size());
        /*
         可以暂时不insert debug调试
         未知的原因导致逻辑删除字段失效，插入的时候delete为null，所以手动赋值
        */
        for (TTran tTran : cachedDataList) {
            tTran.setDeleted(0);
        }
        tranMapper.insert(cachedDataList);

        log.info("存储数据库成功！");
    }

    // 校验数据有效性,避免存储空行
    private boolean isValidData(TTran data) {
        if (data == null) {
            return false;
        }
        return data.getTranNo() != null && !data.getTranNo().trim().isEmpty();
        // 可根据业务增加其他校验规则（如手机号必填等）
    }
}
