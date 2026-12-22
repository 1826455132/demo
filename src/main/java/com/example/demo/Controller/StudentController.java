package com.example.demo.Controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.Student;
import com.example.demo.service.StudentService;
import com.example.demo.vo.ResultVO;

@RestController
@RequestMapping("/api/student")
public class StudentController {
	@Autowired
	private StudentService studentService;
	
	/**
	 * 分页查询
	 * 
	 * @param query
	 * @return
	 * @throws Exception
	 */
	@GetMapping("/list")
	public ResultVO list() throws Exception {
		// 调用业务模型
		Page<Student> data = studentService.pageList();
		// 相应结果
		String a = data.size();
		ResultVO resultVO = new ResultVO<>(data);
		return resultVO;
	}
	
}
