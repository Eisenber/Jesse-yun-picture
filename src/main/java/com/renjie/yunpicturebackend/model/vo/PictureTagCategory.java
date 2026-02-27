package com.renjie.yunpicturebackend.model.vo;

import lombok.Data;

import java.util.List;

/**
 * 图片分类标签列表视图
 */
@Data
public class PictureTagCategory {
    /**
     * 标签列表
     */
    private List<String> tagList;
    /**
    * 分类列表
    */
    private List<String> categoryList;
}
