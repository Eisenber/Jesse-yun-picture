

# 云图片管理后端服务

## 项目简介

云图片管理后端服务是一个基于 Spring Boot 框架构建的企业级图片管理平台，提供完整的图片上传、存储、检索、管理和分析功能。系统支持多用户空间管理、AI 智能图片处理、以图搜图等高级特性，适用于个人图床、企业素材库等多种应用场景。

## 核心功能

### 图片管理
系统提供完整的图片生命周期管理能力，支持本地文件和 URL 两种上传方式，实现图片的快速上传、自动压缩、格式转换等功能。批量上传功能可通过关键词自动从 Pexels 图库搜索并导入图片，支持自定义命名规则。图片编辑功能支持单个编辑和批量编辑，可快速修改图片的名称、分类、标签等信息。图片审核机制确保平台内容安全，支持待审核、已通过、已拒绝三种审核状态。

### 空间管理
空间管理模块支持创建多个独立的工作空间，每个空间可设置不同的容量限制和图片数量上限。系统预置了普通版、标准版、高级版三个空间等级，分别对应不同的资源配额。空间使用分析功能实时统计当前空间的使用情况，包括已用容量、使用比例、剩余容量等指标。空间排行榜功能可展示所有空间的使用排行，便于管理员进行资源调配。

### 以图搜图与颜色搜索
以图搜图功能基于 Pexels 图库 API，可通过上传图片或指定图片 ID 在全网范围内搜索相似图片。颜色搜索功能支持按图片主色调进行检索，系统通过计算颜色相似度返回颜色相近的图片列表，支持十六进制颜色值和标准颜色名称两种输入方式。

### AI 图像外扩
集成阿里云 AI 图像生成能力，支持图片智能外扩功能。用户可指定外扩方向、比例、品质等参数，系统自动调用 AI 接口生成扩展后的图片。任务创建后可随时查询任务状态和下载生成结果，支持最佳品质、水印添加等高级选项。

### 用户认证与权限控制
系统采用 JWT 风格的会话认证机制，支持用户注册、登录、登出等基础操作。权限控制基于注解实现，通过 `@AuthCheck` 注解可灵活配置接口的访问权限。预置普通用户和管理员两种角色，管理员可访问用户管理、图片审核、空间管理等敏感接口。

## 技术栈

后端框架采用 Spring Boot 2.7 版本，配合 MyBatis-Plus 实现数据持久化操作。数据库选用 MySQL，存储用户信息、图片元数据、空间配置等核心数据。缓存层使用 Redis，缓解数据库压力并提升接口响应速度。文件存储依托腾讯云对象存储服务 COS，实现图片的分布式存储和高速分发。AI 能力接入阿里云智能图像服务，提供图像外扩等智能处理功能。

## 项目结构

```
src/main/java/com/renjie/yunpicturebackend/
├── annotation/           # 自定义注解定义
│   └── AuthCheck.java    # 权限校验注解
├── aop/                  # AOP 切面实现
│   └── AuthInterceptor.java  # 权限拦截器
├── api/                  # 外部 API 集成
│   ├── aliyunai/        # 阿里云 AI 接口
│   └── imagesearch/      # 图片搜索接口
├── common/               # 公共组件
│   ├── BaseResponse.java  # 统一响应封装
│   ├── PageRequest.java   # 分页请求基类
│   └── ResultUtils.java   # 响应构建工具
├── config/               # 配置类
│   ├── CorsConfig.java   # 跨域配置
│   ├── CosClientConfig.java  # 腾讯云 COS 配置
│   ├── MyBatisPlusConfig.java  # MyBatis-Plus 配置
│   └── RedisConfig.java   # Redis 配置
├── controller/           # 控制器层
│   ├── PictureController.java   # 图片接口
│   ├── SpaceController.java     # 空间接口
│   ├── SpaceAnalyzeController.java  # 空间分析接口
│   └── UserController.java       # 用户接口
├── exception/           # 异常处理
│   ├── BusinessException.java  # 业务异常
│   ├── ErrorCode.java    # 错误码枚举
│   └── GlobalExceptionHandler.java  # 全局异常处理器
├── manager/              # 业务管理层
│   ├── CosManager.java   # COS 操作封装
│   └── upload/           # 图片上传模块
├── mapper/              # 数据访问层
├── model/               # 数据模型
│   ├── entity/          # 实体类
│   ├── dto/             # 数据传输对象
│   ├── vo/              # 视图对象
│   └── enums/           # 枚举类
├── service/             # 服务层
│   └── impl/            # 服务实现类
└── utils/               # 工具类
    ├── ColorSimilarUtils.java   # 颜色相似度计算
    └── ColorTransformUtils.java # 颜色转换工具
```

## 快速开始

### 环境要求

运行本项目需要准备以下环境：JDK 1.8 或更高版本、MySQL 5.7 及以上版本、Redis 3.0 及以上版本。如需使用图片存储功能，还需准备腾讯云 COS 账户；如需使用 AI 图像外扩功能，需准备阿里云 AI 账户。

### 数据库初始化

项目根目录下的 `sql/create_table.sql` 文件包含完整的数据库表结构定义。执行该 SQL 脚本可自动创建所需的数据表，包括用户表、图片表、空间表等。首次部署时请务必先执行数据库初始化脚本。

### 配置文件说明

项目配置文件位于 `src/main/resources/application.yml`。主要配置项说明如下：

数据库连接配置包括数据库地址、端口号、数据库名称、用户名和密码。Redis 配置包括主机地址、端口号和密码。腾讯云 COS 配置包括主机地址、密钥 ID、密钥Key、地域和存储桶名称。阿里云 AI 配置包括 API 密钥。如需切换不同环境配置，可创建 `application-local.yml` 文件覆盖默认配置。

### 运行项目

执行 Maven 命令启动项目：
```bash
mvn spring-boot:run
```

项目启动后，访问 `http://localhost:8080` 可查看服务状态。健康检查接口返回 `ok` 表示服务运行正常。

## API 接口概览

### 图片接口

图片上传接口支持通过文件或 URL 两种方式上传图片。文件上传使用 `POST /picture/upload`，URL 上传使用 `POST /picture/upload/url`。上传时可指定图片所属空间 ID，图片将自动关联到对应空间。批量上传接口 `POST /picture/upload/batch` 支持通过关键词从 Pexels 图库批量导入图片。

图片查询接口包括按 ID 查询 `GET /picture/get/vo` 和分页查询 `POST /picture/list/page/vo`。分页查询支持按名称、分类、标签、图片尺寸等条件进行筛选。图片编辑接口 `POST /picture/edit` 支持修改图片的名称、简介、分类和标签；批量编辑接口 `POST /picture/edit/batch` 可同时修改多张图片的属性。

图片删除接口 `POST /picture/delete` 会同时清理云端存储文件。审核接口 `POST /picture/review` 供管理员审核图片，审核结果将记录审核人和审核时间。

### 空间接口

空间创建接口 `POST /space/add` 支持创建新的图片空间，创建时需指定空间名称和空间等级。空间等级决定该空间的容量上限和图片数量限制。空间列表接口 `POST /space/list/page/vo` 返回当前用户有权限访问的空间列表。

### 空间分析接口

空间使用分析接口 `POST /space/analyze/usage` 返回指定空间的使用量统计，包括已用容量、使用比例、已用数量等信息。分类分析接口 `POST /space/analyze/category` 按图片分类统计数量和总大小。标签分析接口 `POST /space/analyze/tag` 统计各标签的使用频次。尺寸分析接口 `POST /space/analyze/size` 按图片大小区间进行分组统计。

### 用户接口

用户注册接口 `POST /user/register` 需要提供账号、密码和确认密码。登录接口 `POST /user/login` 验证凭据后返回用户信息和登录态。获取当前登录用户信息使用 `GET /user/get/login`，登出接口 `POST /user/logout` 清除登录态。

## 许可证

本项目基于 MIT 许可证开源，您可以自由使用、修改和分发本项目，但需保留原始版权声明。# Jesse-yun-picture
