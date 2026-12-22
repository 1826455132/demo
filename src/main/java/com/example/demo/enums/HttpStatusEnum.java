package com.example.demo.enums;

public enum HttpStatusEnum {
	ERR_BAD_REQUEST(400,"参数解析失败"),
	ERR_METHOD_NOT_ALLOWED(405,"不支持当前请求方法"),
	ERR_INTERNAL_SERVER_ERROR(500,"服务运行异常"),
	SUCCESS(0,"成功"),
	ERR_NOT_FOUND(1000,"没有满足条件的数据"),
	ERR_NOT_LOGIN(403,"用户未登录或未授权"),
	ERR_NOT_USER(401,"用户名或密码错误");
	private Integer value;
	
	private String description;

	public Integer getValue() {
		return value;
	}

	public String getDescription() {
		return description;
	}
	
	private HttpStatusEnum(Integer value,String description){
		this.value = value;
		this.description = description;
	}
}
