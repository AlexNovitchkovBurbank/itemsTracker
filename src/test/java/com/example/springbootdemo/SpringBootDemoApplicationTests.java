package com.example.springbootdemo;

import org.json.JSONObject;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(SpringBootDemoApplication.class) // Loads only the web layer for HelloController
class SpringBootDemoApplicationTests {

    @Autowired
    private MockMvc mockMvcGet;

    @Autowired
    private MockMvc mockMvcPost;

    @Test
    void getItemByIdFound() throws Exception {
        JSONObject itemInJsonFormat = new JSONObject();

        itemInJsonFormat.put("name", "SC100");

        mockMvcGet.perform(get("/items/get/id?id=2")).andExpect(status().isOk()).andExpect(content().json(itemInJsonFormat.toString()));
    }

    @Test
    void getItemByIdNotFound() throws Exception {
        JSONObject itemInJsonFormat = new JSONObject();

        itemInJsonFormat.put("name", "SC100");

        mockMvcGet.perform(get("/items/get/id?id=-1")).andExpect(status().isNotFound());
    }

    @Test
    void addItem() throws Exception {
        JSONObject itemInJsonFormat = new JSONObject();

        itemInJsonFormat.put("name", "SC100");

        mockMvcPost.perform(post("/items/add").contentType(MediaType.APPLICATION_JSON).content(itemInJsonFormat.toString())).andExpect(status().isOk()).andExpect(content().string("success"));
    }
}
