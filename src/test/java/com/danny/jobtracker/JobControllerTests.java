package com.danny.jobtracker;

import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest
@AutoConfigureMockMvc
class JobControllerTests {

    @Autowired
    private MockMvc mvc;

    @Autowired
    private JobRepository jobs;

    @Test
    void addingAJobSavesItWithAnId() throws Exception {
        String json = """
                {"company": "Acme", "title": "Java Developer", "status": "applied"}
                """;

        mvc.perform(post("/jobs").contentType(MediaType.APPLICATION_JSON).content(json))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").isNumber())
                .andExpect(jsonPath("$.company").value("Acme"));
    }

    @Test
    void listShowsSavedJobs() throws Exception {
        Job job = new Job();
        job.setCompany("Globex");
        jobs.save(job);

        mvc.perform(get("/jobs"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[*].company", hasItem("Globex")));
    }
}