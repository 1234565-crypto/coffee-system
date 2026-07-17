package com.coffee.common.constant;

/**
 * 公共常量
 */
public class CommonConstant {

    /**
     * Token前缀
     */
    public static final String TOKEN_PREFIX = "Bearer ";

    /**
     * Token请求头
     */
    public static final String TOKEN_HEADER = "Authorization";

    /**
     * 用户ID属性名
     */
    public static final String USER_ID = "userId";

    /**
     * 用户名属性名
     */
    public static final String USERNAME = "username";

    /**
     * 默认角色：普通用户
     */
    public static final String DEFAULT_ROLE = "user";

    /**
     * 管理员角色
     */
    public static final String ADMIN_ROLE = "admin";

    /**
     * 正常状态
     */
    public static final Integer STATUS_NORMAL = 0;

    /**
     * 禁用状态
     */
    public static final Integer STATUS_DISABLED = 1;

    /**
     * 显示状态
     */
    public static final Integer SHOW_YES = 1;

    /**
     * 不显示状态
     */
    public static final Integer SHOW_NO = 0;

    /**
     * 性别：未知
     */
    public static final Integer GENDER_UNKNOWN = 0;

    /**
     * 性别：男
     */
    public static final Integer GENDER_MALE = 1;

    /**
     * 性别：女
     */
    public static final Integer GENDER_FEMALE = 2;
}