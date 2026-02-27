package com.renjie.yunpicturebackend.manager.auth.model;

import lombok.Data;

import java.io.Serializable;

@Data
/**
 * 空间用户权限
 */
public class SpaceUserPermission implements Serializable {

    /**
     * 权限键
     */
    private String key;

    /**
     * 权限名称
     */
    private String name;

    /**
     * 权限描述
     */
    private String description;

    private static final long serialVersionUID = 1L;

}
