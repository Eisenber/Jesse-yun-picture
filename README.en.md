# Cloud Image Management Backend Service

## Project Overview

The Cloud Image Management Backend Service is an enterprise-level image management platform built on the Spring Boot framework, offering comprehensive functionalities for image upload, storage, retrieval, management, and analysis. The system supports multi-user space management, AI-powered image processing, image-by-image search, and other advanced features, making it suitable for various scenarios such as personal image hosting and enterprise asset libraries.

## Core Features

### Image Management
The system provides full lifecycle management of images, supporting both local file and URL-based uploads, enabling fast upload, automatic compression, and format conversion. The batch upload feature allows automatic search and import of images from the Pexels library using keywords, with customizable naming rules. Image editing supports both individual and batch operations, enabling quick modifications to image names, categories, and tags. An image review mechanism ensures platform content safety, supporting three review states: pending review, approved, and rejected.

### Space Management
The space management module supports creating multiple independent workspaces, each with configurable capacity limits and maximum image counts. The system provides three predefined space tiers—Basic, Standard, and Advanced—each with distinct resource quotas. Space usage analytics continuously monitor current space utilization, including metrics such as used capacity, usage ratio, and remaining capacity. The space ranking feature displays usage rankings across all spaces, assisting administrators in resource allocation.

### Image-by-Image Search and Color Search
The image-by-image search feature leverages the Pexels API to search for visually similar images across the web by uploading an image or specifying its ID. The color search feature enables retrieval based on dominant image colors; the system calculates color similarity and returns a list of visually相近 images, supporting input via hexadecimal color codes or standard color names.

### AI Image Expansion
Integrated with Alibaba Cloud’s AI image generation capabilities, the system supports intelligent image expansion. Users can specify expansion direction, ratio, and quality parameters; the system automatically invokes AI APIs to generate expanded images. After task creation, users can query task status and download results at any time, with advanced options such as best quality and watermark addition.

### User Authentication and Access Control
The system employs JWT-based session authentication, supporting core user operations including registration, login, and logout. Access control is implemented via annotations, using the `@AuthCheck` annotation to flexibly configure endpoint permissions. Two predefined roles are available: regular user and administrator. Administrators can access sensitive endpoints including user management, image review, and space management.

## Technology Stack

The backend is built on Spring Boot 2.7, integrated with MyBatis-Plus for data persistence operations. MySQL is used as the database to store core data including user information, image metadata, and space configurations. Redis serves as the caching layer to alleviate database load and improve API response speed. Image storage is handled by Tencent Cloud Object Storage (COS), enabling distributed storage and high-speed content delivery. AI capabilities are powered by Alibaba Cloud’s Intelligent Image Service, providing intelligent functions such as image expansion.

## Project Structure

```
src/main/java/com/renjie/yunpicturebackend/
├── annotation/           # Custom annotations
│   └── AuthCheck.java    # Permission validation annotation
├── aop/                  # AOP aspect implementations
│   └── AuthInterceptor.java  # Permission interceptor
├── api/                  # External API integrations
│   ├── aliyunai/        # Alibaba Cloud AI APIs
│   └── imagesearch/      # Image search APIs
├── common/               # Common components
│   ├── BaseResponse.java  # Unified response wrapper
│   ├── PageRequest.java   # Pagination request base class
│   └── ResultUtils.java   # Response builder utilities
├── config/               # Configuration classes
│   ├── CorsConfig.java   # CORS configuration
│   ├── CosClientConfig.java  # Tencent Cloud COS configuration
│   ├── MyBatisPlusConfig.java  # MyBatis-Plus configuration
│   └── RedisConfig.java   # Redis configuration
├── controller/           # Controller layer
│   ├── PictureController.java   # Image endpoints
│   ├── SpaceController.java     # Space endpoints
│   ├── SpaceAnalyzeController.java  # Space analytics endpoints
│   └── UserController.java       # User endpoints
├── exception/           # Exception handling
│   ├── BusinessException.java  # Business exceptions
│   ├── ErrorCode.java    # Error code enums
│   └── GlobalExceptionHandler.java  # Global exception handler
├── manager/              # Business management layer
│   ├── CosManager.java   # COS operation wrapper
│   └── upload/           # Image upload module
├── mapper/              # Data access layer
├── model/               # Data models
│   ├── entity/          # Entity classes
│   ├── dto/             # Data transfer objects
│   ├── vo/              # View objects
│   └── enums/           # Enum classes
├── service/             # Service layer
│   └── impl/            # Service implementations
└── utils/               # Utility classes
    ├── ColorSimilarUtils.java   # Color similarity calculation
    └── ColorTransformUtils.java # Color conversion utilities
```

## Quick Start

### Environment Requirements

To run this project, you need: JDK 1.8 or higher, MySQL 5.7 or higher, and Redis 3.0 or higher. To enable image storage, you must have a Tencent Cloud COS account. To use AI image expansion, you must have an Alibaba Cloud AI account.

### Database Initialization

The `sql/create_table.sql` file in the project root directory contains complete database schema definitions. Execute this SQL script to automatically create required tables, including user, image, and space tables. Always run the database initialization script during first-time deployment.

### Configuration File Overview

Project configuration is located at `src/main/resources/application.yml`. Key configuration items include:

- **Database connection**: Address, port, database name, username, and password.
- **Redis configuration**: Host, port, and password.
- **Tencent Cloud COS configuration**: Endpoint, access key ID, access key secret, region, and bucket name.
- **Alibaba Cloud AI configuration**: API key.

To switch environments, create an `application-local.yml` file to override default settings.

### Running the Project

Start the project using Maven:
```bash
mvn spring-boot:run
```

After startup, access `http://localhost:8080` to check service status. A response of `ok` from the health check endpoint indicates the service is running normally.

## API Overview

### Image Endpoints

The image upload endpoint supports uploading via file (`POST /picture/upload`) or URL (`POST /picture/upload/url`). During upload, specify the target space ID to auto-associate the image with the corresponding space. The batch upload endpoint (`POST /picture/upload/batch`) enables bulk import of images from the Pexels library using keywords.

Image query endpoints include: `GET /picture/get/vo` (by ID) and `POST /picture/list/page/vo` (paginated). Paginated queries support filtering by name, category, tag, image size, and more. The edit endpoint (`POST /picture/edit`) allows modification of image name, description, category, and tags; the batch edit endpoint (`POST /picture/edit/batch`) updates multiple images simultaneously.

The delete endpoint (`POST /picture/delete`) removes both the database record and the associated cloud file. The review endpoint (`POST /picture/review`) allows administrators to approve or reject images, recording reviewer and timestamp.

### Space Endpoints

The space creation endpoint (`POST /space/add`) creates new image spaces, requiring space name and tier. Space tier determines capacity and image count limits. The space list endpoint (`POST /space/list/page/vo`) returns a list of spaces accessible to the current user.

### Space Analytics Endpoints

The usage analytics endpoint (`POST /space/analyze/usage`) returns statistics for a specified space, including used capacity, usage ratio, and item count. The category analytics endpoint (`POST /space/analyze/category`) aggregates image count and total size by category. The tag analytics endpoint (`POST /space/analyze/tag`) counts tag usage frequency. The size analytics endpoint (`POST /space/analyze/size`) groups images by size ranges.

### User Endpoints

The registration endpoint (`POST /user/register`) requires username, password, and password confirmation. The login endpoint (`POST /user/login`) validates credentials and returns user info and session token. Retrieve current user info via `GET /user/get/login`. Logout (`POST /user/logout`) clears the session token.

## License

This project is open-sourced under the MIT License. You are free to use, modify, and distribute this project, provided that the original copyright notice is retained.