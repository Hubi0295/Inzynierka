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
import org.springframework.transaction.annotation.Transactional;


import static org.assertj.core.api.Assertions.assertThat;



import java.util.List;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT, classes = WarehouseApplication.class)
@AutoConfigureMockMvc
@EnableAutoConfiguration(exclude = SecurityAutoConfiguration.class)
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
@Transactional
public class WarehouseApplicationTestsIntegration {
    @Autowired
    private MockMvc mvc;
    @Autowired
    private ObjectMapper mapper;
    @Autowired
    private WarehouseRepository warehouseRepository;
    @Autowired
    private HallRepository hallRepository;
    @Autowired
    private ShelfRepository shelfRepository;
    @Autowired
    private SpotRepository spotRepository;

    @Test
    public void add_warehouse_successfully_with_name() throws Exception {
        // given
        StructureDTO structureDTO = createStructureDTO("NowyMagazyn");

        // when
        mvc.perform(post("/api/warehouseManagement/warehouses")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(mapper.writeValueAsString(structureDTO)))
                .andExpect(status().is(200));

        // then
        List<Warehouse> found = warehouseRepository.findAll();
        assertThat(found).extracting(Warehouse::getName)
                .contains("NowyMagazyn");
    }

    @Test
    public void add_hall_successfully_when_warehouse_exists() throws Exception {
        // given
        Warehouse warehouse = createWarehouse("MagazynDlaHali");
        StructureDTO structureDTO = createStructureDTO("NowaHala");

        // when
        mvc.perform(post("/api/warehouseManagement/warehouses/" + warehouse.getUuid() + "/halls")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(mapper.writeValueAsString(structureDTO)))
                .andExpect(status().is(200));

        // then
        List<Hall> found = hallRepository.findAll();
        assertThat(found).extracting(Hall::getName)
                .contains("NowaHala");
    }

    @Test
    public void add_shelf_successfully_when_hall_and_warehouse_exist() throws Exception {
        // given
        Warehouse warehouseForDatabase = createWarehouse("MagazynDlaHali");
        Hall hall = createHall(warehouseForDatabase,"HalaDlaRegalu");
        StructureDTO structureDTO = createStructureDTO("NowyRegal");

        // when
        mvc.perform(post("/api/warehouseManagement/halls/" + hall.getUuid() + "/shelves")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(mapper.writeValueAsString(structureDTO)))
                        .andExpect(status().is(200));

        // then
        List<Shelf> found = shelfRepository.findAll();
        assertThat(found).extracting(Shelf::getName)
                .contains("NowyRegal");
    }

    @Test
    public void add_spot_successfully_when_shelf_and_hall_and_warehouse_exist() throws Exception {
        // given
        Warehouse warehouseForDatabase = createWarehouse("MagazynDlaHali");
        Hall hall = createHall(warehouseForDatabase,"HalaDlaRegalu");
        Shelf shelf = createShelf(hall,"RegalDlaMiejsca");
        StructureDTO structureDTO = createStructureDTO("NoweMiejsce");

        // when
        mvc.perform(post("/api/warehouseManagement/shelves/" + shelf.getUuid() + "/spots")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(mapper.writeValueAsString(structureDTO)))
                        .andExpect(status().is(200));

        // then
        List<Spot> found = spotRepository.findAll();
        assertThat(found).extracting(Spot::getName)
                .contains("NoweMiejsce");
    }
    private Warehouse createWarehouse(String name) {
        Warehouse warehouse = new Warehouse();
        warehouse.setName(name);
        return warehouseRepository.save(warehouse);
    }

    private Hall createHall(Warehouse warehouse, String name) {
        Hall hall = new Hall();
        hall.setName(name);
        hall.setWarehouse(warehouse);
        return hallRepository.save(hall);
    }

    private Shelf createShelf(Hall hall, String name) {
        Shelf shelf = new Shelf();
        shelf.setName(name);
        shelf.setHall(hall);
        return shelfRepository.save(shelf);
    }
    private StructureDTO createStructureDTO(String name) {
        StructureDTO dto = new StructureDTO();
        dto.setName(name);
        return dto;
    }
}