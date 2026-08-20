package com.example.My_projectDEMO.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.web.client.RestTemplateBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.Map;

/**
 * SupabaseClient - Kết nối đến Supabase REST API
 * 
 * Sử dụng Supabase API keys để gọi REST API thay vì JDBC trực tiếp.
 * Hữu ích khi PostgreSQL port không accessible từ local.
 * 
 * Cách dùng:
 * 
 * @Autowired
 *            private SupabaseClient supabase;
 * 
 *            // GET dữ liệu
 *            String products = supabase.get("/rest/v1/products?select=*");
 * 
 *            // POST dữ liệu
 *            supabase.post("/rest/v1/products", newProductJson);
 */
@Service
public class SupabaseClient {

    private final RestTemplate restTemplate;
    private final String supabaseUrl;
    private final String serviceRoleKey;

    public SupabaseClient(
            RestTemplateBuilder restTemplateBuilder,
            @Value("${supabase.url}") String supabaseUrl,
            @Value("${supabase.service-role-key}") String serviceRoleKey) {
        this.restTemplate = restTemplateBuilder.build();
        this.supabaseUrl = supabaseUrl;
        this.serviceRoleKey = serviceRoleKey;
    }

    /**
     * Tạo headers với service role key cho Supabase REST API
     */
    private HttpHeaders createHeaders() {
        HttpHeaders headers = new HttpHeaders();
        headers.set("apikey", serviceRoleKey);
        headers.set("Authorization", "Bearer " + serviceRoleKey);
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.set("Accept", "application/json");
        // Bỏ qua row level security (dùng service role key)
        headers.set("Prefer", "return=representation");
        return headers;
    }

    /**
     * GET request đến Supabase REST API
     * 
     * @param path Path API (vd: /rest/v1/products?select=*)
     * @return JSON response string
     */
    public String get(String path) {
        String url = supabaseUrl + path;
        HttpEntity<String> entity = new HttpEntity<>(createHeaders());
        ResponseEntity<String> response = restTemplate.exchange(url, HttpMethod.GET, entity, String.class);
        return response.getBody();
    }

    /**
     * POST request đến Supabase REST API
     * 
     * @param path Path API
     * @param body JSON body
     * @return JSON response
     */
    public String post(String path, String body) {
        String url = supabaseUrl + path;
        HttpEntity<String> entity = new HttpEntity<>(body, createHeaders());
        ResponseEntity<String> response = restTemplate.exchange(url, HttpMethod.POST, entity, String.class);
        return response.getBody();
    }

    /**
     * PATCH request đến Supabase REST API
     */
    public String patch(String path, String body) {
        String url = supabaseUrl + path;
        HttpEntity<String> entity = new HttpEntity<>(body, createHeaders());
        ResponseEntity<String> response = restTemplate.exchange(url, HttpMethod.PATCH, entity, String.class);
        return response.getBody();
    }

    /**
     * DELETE request đến Supabase REST API
     */
    public String delete(String path) {
        String url = supabaseUrl + path;
        HttpEntity<String> entity = new HttpEntity<>(createHeaders());
        ResponseEntity<String> response = restTemplate.exchange(url, HttpMethod.DELETE, entity, String.class);
        return response.getBody();
    }

    /**
     * Kiểm tra kết nối Supabase
     * 
     * @return true nếu API hoạt động
     */
    public boolean healthCheck() {
        try {
            String url = supabaseUrl + "/rest/v1/?limit=1";
            HttpEntity<String> entity = new HttpEntity<>(createHeaders());
            ResponseEntity<String> response = restTemplate.exchange(url, HttpMethod.GET, entity, String.class);
            return response.getStatusCode().is2xxSuccessful();
        } catch (Exception e) {
            System.err.println("Supabase health check failed: " + e.getMessage());
            return false;
        }
    }
}