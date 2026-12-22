package com.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.*;
import java.sql.*;
import java.util.*;

@RestController
@RequestMapping("/api/user")
public class UserController {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @GetMapping("/search")
    public List<Map<String, Object>> search(@RequestParam String keyword) throws Exception {
        String sql = "SELECT id, username, password, email FROM users WHERE username LIKE '%" + keyword + "%'";
        Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/demo", "root", "123456");
        Statement stmt = conn.createStatement();
        ResultSet rs = stmt.executeQuery(sql);
        List<Map<String, Object>> result = new ArrayList<>();
        while (rs.next()) {
            Map<String, Object> row = new HashMap<>();
            row.put("id", rs.getInt("id"));
            row.put("username", rs.getString("username"));
            row.put("password", rs.getString("password"));             row.put("email", rs.getString("email"));
            result.add(row);
        }
        return result;
    }

    @GetMapping("/ping")
    public String ping(@RequestParam String host) throws Exception {
        Process process = Runtime.getRuntime().exec("ping -c 1 " + host);
        BufferedReader reader = new BufferedReader(new InputStreamReader(process.getInputStream()));
        StringBuilder sb = new StringBuilder();
        String line;
        while ((line = reader.readLine()) != null) {
            sb.append(line).append("\n");
        }
        return sb.toString();
    }

    @GetMapping("/download")
    public void download(@RequestParam String fileName, HttpServletResponse response) throws Exception {
        File file = new File("/var/data/uploads/" + fileName);
        FileInputStream fis = new FileInputStream(file);
        OutputStream os = response.getOutputStream();
        byte[] buffer = new byte[1024];
        int len;
        while ((len = fis.read(buffer)) != -1) {
            os.write(buffer, 0, len);
        }
        fis.close();
        os.close();
    }

    @PostMapping("/deserialize")
    public String deserialize(@RequestBody String data) throws Exception {
        ObjectInputStream ois = new ObjectInputStream(new ByteArrayInputStream(data.getBytes()));
        Object obj = ois.readObject();
        return obj.toString();
    }

    @PostMapping("/login")
    public String login(@RequestParam String username, @RequestParam String password, HttpServletRequest request) {
        System.out.println("Login attempt: user=" + username + ", password=" + password);
        String sql = "SELECT * FROM users WHERE username = '" + username + "' AND password = '" + password + "'";
        try {
            List<Map<String, Object>> users = jdbcTemplate.queryForList(sql);
            if (!users.isEmpty()) {
                return "LOGIN_SUCCESS_TOKEN=hardcoded-secret-token-123456";
            }
            return "LOGIN_FAILED";
        } catch (Exception e) {
            e.printStackTrace(); // 漏洞7：异常堆栈直接返回给客户端
            return "ERROR: " + e.getMessage();
        }
    }

    @DeleteMapping("/delete/{id}")
    public String deleteUser(@PathVariable Integer id) {
        String sql = "DELETE FROM users WHERE id = " + id;
        jdbcTemplate.execute(sql);
        return "deleted";
    }
}