# 动力云客(CRM)管理系统（基于Vue+SpringBoot）

------

## 一、系统展示

[在线演示](http://8.138.188.16:9002/)

### 部分截图展示

![image-20250616193706660](./assets/image-20250616193706660.png)



![image-20250616193753666](./assets/image-20250616193753666.png)



![image-20250616193813647](./assets/image-20250616193813647.png)



![image-20250616193835608](./assets/image-20250616193835608.png)



![image-20250616193904231](./assets/image-20250616193904231.png)

## 🌟二、系统简介

- **开发周期**：2025.4 月15 日 - 2025.6 月15 日（2个月）

- **定位**：为企业提供客户全生命周期管理的解决方案

- **主要功能简介：**

  | 序号 | 功能结构 |               说明                |
  | ---- | -------- | :-------------------------------: |
  | 1    | 数据统计 |       使用图表统计各种数据        |
  | 2    | 市场活动 | 各种 CRUD 以及一些 Excel 导入导出 |
  | 3    | 线索管理 |                                   |
  | 4    | 客户管理 |                                   |
  | 5    | 交易管理 |                                   |
  | 6    | 产品管理 |                                   |
  | 7    | 字典管理 |                                   |
  | 8    | 系统管理 |                                   |
  | 9    | 角色管理 |                                   |
  | 10   | 用户管理 |                                   |

- **技术栈**：

  | 序号 | 前端           | 后端                   | 运维               |
  | ---- | -------------- | ---------------------- | ------------------ |
  | 1    | Vue3（组合式） | SpringBoot             | 阿里云轻量云服务器 |
  | 2    | TypeScript     | SpringSecurity         | 宝塔 Linux 面板    |
  | 3    | Vite           | MySQL                  | Docker             |
  | 4    | ElementPlus    | MyBatis-Plus           | Nginx              |
  | 5    | Pinia          | Redis                  |                    |
  | 6    | Node.js        | EasyExcel              |                    |
  | 7    | Sass           | SpringTask             |                    |
  | 8    | Echarts        | Knife4J(基于 OpenApi3) |                    |
  | 9    | Axios          | Maven                  |                    |
  | 10   | Nprogress      | JWT 令牌               |                    |

## 🚀三、快速开始

### 环境要求

```
# 后端
- JDK 17+
- MySQL 8.0
- Redis 7.4
- maven 3.8.6

# 前端
- Node.js 20.19.0
- npm >10
```

### 初始数据库

> 从后端项目的 SQL 文件夹下获取数据库执行脚本，先创建`dlyk`数据库，再执行 SQL 脚本。

### 启动命令

```
# 后端
安装完maven依赖后，直接运行

# 前端
npm install 
npm run dev
```

### **本地访问地址**

http://localhost:5173

**（需要自己在本地运行之后）**

## 📜四、开源协议

[MIT License](https://yuanbao.tencent.com/chat/naQivTmsDa/LICENSE)