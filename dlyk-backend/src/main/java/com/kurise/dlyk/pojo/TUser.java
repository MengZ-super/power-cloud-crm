package com.kurise.dlyk.pojo;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.List;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.core.toolkit.ArrayUtils;
import com.baomidou.mybatisplus.core.toolkit.ObjectUtils;
import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.apache.ibatis.reflection.ArrayUtil;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import javax.swing.*;

/**
 * 用户表
 * t_user
 */
@NoArgsConstructor
@Data
public class TUser implements UserDetails, Serializable {
    /**
     * 主键，自动增长，用户ID
     */
    private Integer id;

    /**
     * 登录账号
     */
    private String loginAct;

    /**
     * 登录密码
     */
    private String loginPwd;

    /**
     * 用户姓名
     */
    private String name;

    /**
     * 用户手机
     */
    private String phone;

    /**
     * 用户邮箱
     */
    private String email;

    /**
     * 账户是否没有过期，0已过期 1正常
     */
    private Integer accountNoExpired;

    /**
     * 密码是否没有过期，0已过期 1正常
     */
    private Integer credentialsNoExpired;

    /**
     * 账号是否没有锁定，0已锁定 1正常
     */
    private Integer accountNoLocked;

    /**
     * 账号是否启用，0禁用 1启用
     */
    private Integer accountEnabled;

    /**
     * 创建时间
     */
    @TableField(fill = FieldFill.INSERT)
    private Date createTime;

    /**
     * 创建人
     */
    @TableField(fill = FieldFill.INSERT)
    private Integer createBy;

    /**
     * 编辑时间
     */
    @TableField(fill = FieldFill.INSERT_UPDATE)
    private Date editTime;

    /**
     * 编辑人
     */
    @TableField(fill = FieldFill.INSERT_UPDATE)
    private Integer editBy;

    /**
     * 最近登录时间
     */
    private Date lastLoginTime;

    /**
     * 角色列表
     */
    @TableField(exist = false)
    private List<String> roleList;

    /**
     * 权限名称列表
     */
    @TableField(exist = false)
    private List<String> permissionList;

    /**
     * 菜单权限列表(详细权限信息)
     */
    @TableField(exist = false)
    private List<TPermission> menuPermissionList;

    @TableField(exist = false)
    private String createUser;

    @TableField(exist = false)
    private String editUser;

    private static final long serialVersionUID = 1L;

    //-------------------------实现UserDetails接口的7个方法------------------------------
    /*
     1. 使用 @JsonIgnore来避免敏感信息泄露
        Spring Security的核心接口（如UserDetails）中的方法（如isAccountNonExpired()）通常用于安全验证，而非业务逻辑。
        如果这些方法被序列化到JSON响应中（例如通过REST API返回用户信息），攻击者可能通过分析这些字段推断出账户状态（如是否过期、是否锁定等），增加安全风险。
        使用 @JsonIgnore可以确保这些方法不会被包含在JSON中。
    */

    /**
     * 获取登录密码
     *
     * @return
     */
    @Override
    @JsonIgnore
    public String getPassword() {
        return this.getLoginPwd();
    }

    /**
     * 账号是否过期
     *
     * @return
     */
    @Override
    @JsonIgnore
    public boolean isAccountNonExpired() {
        return this.getAccountNoExpired() == 1;
    }

    /**
     * 账号是否锁定
     *
     * @return
     */
    @Override
    @JsonIgnore
    public boolean isAccountNonLocked() {
        return this.getAccountNoLocked() == 1;
    }

    /**
     * 证书是否过期
     *
     * @return
     */
    @Override
    @JsonIgnore
    public boolean isCredentialsNonExpired() {
        return this.getCredentialsNoExpired() == 1;
    }

    /**
     * 账号是否启用
     *
     * @return
     */
    @Override
    @JsonIgnore
    public boolean isEnabled() {
        return this.getAccountEnabled() == 1;
    }

    /**
     * 获取登录账号
     *
     * @return
     */
    @Override
    @JsonIgnore
    public String getUsername() {
        return this.getLoginAct();
    }

    /**
     * 将用户的角色和权限转换为 GrantedAuthority 集合。
     *
     * @return
     */
    @Override
    @JsonIgnore
    public Collection<? extends GrantedAuthority> getAuthorities() {
        ArrayList<GrantedAuthority> list = new ArrayList<>();
        // 角色
        if (!ObjectUtils.isEmpty(this.getRoleList())) {
            this.getRoleList().forEach(role -> list.add(new SimpleGrantedAuthority(role)));
        }
        // 权限
        if (!ObjectUtils.isEmpty(this.getPermissionList())) {
            this.getPermissionList().forEach(permission -> list.add(new SimpleGrantedAuthority(permission)));
        }
        return list;
    }
}