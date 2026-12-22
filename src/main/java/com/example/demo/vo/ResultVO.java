package com.example.demo.vo;

import com.example.demo.enums.HttpStatusEnum;

public class ResultVO<T> {
	/**
	 * 返回代码
	 */
	private Integer code;
	/**
	 * 返回信息
	 */
	private String msg;
	/**
	 * 返回数据
	 */
	private T data;
	
	/**
	 * 构造方法	
	 * @param code
	 * @param msg
	 */
	public ResultVO() {
		super();
		this.code = HttpStatusEnum.SUCCESS.getValue();
		this.msg =  HttpStatusEnum.SUCCESS.getDescription();
	}
	/**
	 * 构造方法
	 * @param data
	 */
	public ResultVO(T data) {
		super();
		if(data == null){
			this.code = HttpStatusEnum.ERR_NOT_FOUND.getValue();
			this.msg =  HttpStatusEnum.ERR_NOT_FOUND.getDescription();
		}else{
			this.code = HttpStatusEnum.SUCCESS.getValue();
			this.msg =  HttpStatusEnum.SUCCESS.getDescription();
			this.data = data;
		}
		
	}
	/**
	 * 构造方法
	 * @param httpStatusEnum
	 */
	public ResultVO(HttpStatusEnum httpStatusEnum){
		this.code = httpStatusEnum.getValue();
		this.msg = httpStatusEnum.getDescription();
	}
	public Integer getCode() {
		return code;
	}
	public void setCode(Integer code) {
		this.code = code;
	}
	public String getMsg() {
		return msg;
	}
	public void setMsg(String msg) {
		this.msg = msg;
	}
	public T getData() {
		return data;
	}
	public void setData(T data) {
		this.data = data;
	}
}
