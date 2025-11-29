package com.example.warehouse;

import com.example.warehouse.entity.*;
import com.example.warehouse.repository.HallRepository;
import com.example.warehouse.repository.ShelfRepository;
import com.example.warehouse.repository.SpotRepository;
import com.example.warehouse.repository.WarehouseRepository;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.EnableAutoConfiguration;
import org.springframework.boot.autoconfigure.security.servlet.SecurityAutoConfiguration;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.ResultActions;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT,classes = WarehouseApplication.class)
@AutoConfigureMockMvc
@EnableAutoConfiguration(exclude= SecurityAutoConfiguration.class)
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
public class WarehouseApplicationTestsIntegration {
    @Autowired
    private MockMvc mvc;
    @Autowired
    private WarehouseRepository warehouseRepository;
    @Autowired
    private HallRepository hallRepository;
    @Autowired
    private ShelfRepository shelfRepository;
    @Autowired
    private SpotRepository spotRepository;
    @Test
    public void addNewWarehouse() throws Exception {
        ObjectMapper mapper = new ObjectMapper();
        StructureDTO structureDTO = new StructureDTO();
        structureDTO.setName("NowyMagazyn");
        mvc.perform(post("/api/warehouseManagement/warehouses")
                .contentType(MediaType.APPLICATION_JSON)
                .content(mapper.writeValueAsString(structureDTO)));
        List<Warehouse> found = warehouseRepository.findAll();
        assertThat(found).extracting(Warehouse::getName)
                .contains("NowyMagazyn");

    }
    @Test
    public void addNewHall() throws Exception {
        ObjectMapper mapper = new ObjectMapper();
        StructureDTO structureDTO = new StructureDTO();
        structureDTO.setName("NowaHala");
        mvc.perform(post("/api/warehouseManagement/warehouses/cfb67e8f-6ccd-4016-b355-6cf02ce511ac/halls")
                .contentType(MediaType.APPLICATION_JSON)
                .content(mapper.writeValueAsString(structureDTO)));
        List<Hall> found = hallRepository.findAll();
        assertThat(found).extracting(Hall::getName)
                .contains("NowaHala");

    }
    @Test
    public void addNewShelf() throws Exception {
        ObjectMapper mapper = new ObjectMapper();
        StructureDTO structureDTO = new StructureDTO();
        structureDTO.setName("NowyRegal");
        mvc.perform(post("/api/warehouseManagement/halls/996c3a5e-f11a-4d24-935c-03768d02a4ea/shelves")
                .contentType(MediaType.APPLICATION_JSON)
                .content(mapper.writeValueAsString(structureDTO)));
        List<Shelf> found = shelfRepository.findAll();
        assertThat(found).extracting(Shelf::getName)
                .contains("NowyRegal");

    }
    @Test
    public void addNewSpot() throws Exception {
        ObjectMapper mapper = new ObjectMapper();
        StructureDTO structureDTO = new StructureDTO();
        structureDTO.setName("NoweMiejsce");
        mvc.perform(post("/api/warehouseManagement/shelves/65fca854-e6cc-4e46-847d-c303d5b261dd/spots")
                .contentType(MediaType.APPLICATION_JSON)
                .content(mapper.writeValueAsString(structureDTO)));
        List<Spot> found = spotRepository.findAll();
        assertThat(found).extracting(Spot::getName)
                .contains("NoweMiejsce");

    }
}
