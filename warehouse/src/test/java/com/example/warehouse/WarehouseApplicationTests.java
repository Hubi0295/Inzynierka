package com.example.warehouse;

import com.example.warehouse.entity.*;
import com.example.warehouse.repository.HallRepository;
import com.example.warehouse.repository.ShelfRepository;
import com.example.warehouse.repository.SpotRepository;
import com.example.warehouse.repository.WarehouseRepository;
import com.example.warehouse.service.WarehouseService;
import jakarta.servlet.http.HttpServletRequest;
import org.example.entity.Response;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@ExtendWith(MockitoExtension.class)
class WarehouseApplicationTests {
    //Testy jednostkowe
    @InjectMocks
    private WarehouseService warehouseService;

    @Mock
    private WarehouseRepository warehouseRepository;
    @Mock
    private ShelfRepository shelfRepository;
    @Mock
    private HallRepository hallRepository;
    @Test
    void addWarehouse() {
        Mockito.when(warehouseRepository.saveAndFlush(Mockito.any())).thenReturn(null);
        HttpServletRequest httpServletRequest = Mockito.mock(HttpServletRequest.class);

        StructureDTO structureDTO = new StructureDTO();
        structureDTO.setName("NowyMagazyn");

        ResponseEntity<?> response = warehouseService.addWarehouse(httpServletRequest,structureDTO);
        WarehouseResponse warehouseResponse = (WarehouseResponse)response.getBody();
        String responseMessage = warehouseResponse.getMessage();
        Assertions.assertEquals("Utworzono magazyn NowyMagazyn",responseMessage);
    }

    @Test
    void addHall_shouldCreateHallSuccessfully() {
        UUID warehouseId = UUID.fromString("cfb67e8f-6ccd-4016-b355-6cf02ce511ac");
        Warehouse warehouse = new Warehouse();
        warehouse.setUuid(warehouseId);
        Mockito.when(warehouseRepository.findWarehouseByUuid(warehouseId)).thenReturn(Optional.of(warehouse));
        HttpServletRequest httpServletRequest = Mockito.mock(HttpServletRequest.class);
        StructureDTO structureDTO = new StructureDTO();
        structureDTO.setName("NowaHala");
        ResponseEntity<?> response = warehouseService.addHall(httpServletRequest, structureDTO, warehouseId);
        Assertions.assertNotNull(response.getBody());
        WarehouseResponse hallResponse = (WarehouseResponse)response.getBody();
        Assertions.assertEquals("Utworzono hale NowaHala", hallResponse.getMessage());
    }


    @Test
    void updateShelf() {
        Mockito.when(shelfRepository.findShelfByUuid(UUID.fromString("65fca854-e6cc-4e46-847d-c303d5b261dd")))
                .thenReturn(Optional.of(new Shelf()));
        Mockito.when(shelfRepository.saveAndFlush(Mockito.any())).thenReturn(null);
        HttpServletRequest httpServletRequest = Mockito.mock(HttpServletRequest.class);
        StructureDTO structureDTO = new StructureDTO();
        structureDTO.setName("Nowa nazwa regalu");
        Response response = (Response) warehouseService.updateShelf(httpServletRequest,structureDTO,UUID.fromString("65fca854-e6cc-4e46-847d-c303d5b261dd")).getBody();
        Assertions.assertEquals("Zaktualizowano regał", response.getMessage());
    }

    

}
