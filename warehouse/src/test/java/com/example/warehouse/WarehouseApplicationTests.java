package com.example.warehouse;
import com.example.warehouse.entity.*;
import com.example.warehouse.repository.HallRepository;
import com.example.warehouse.repository.ShelfRepository;
import com.example.warehouse.repository.WarehouseRepository;
import com.example.warehouse.service.WarehouseService;
import jakarta.servlet.http.HttpServletRequest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import java.util.Optional;
import java.util.UUID;
import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class WarehouseApplicationTests {
    @InjectMocks
    private WarehouseService warehouseService;
    @Mock
    private WarehouseRepository warehouseRepository;
    @Mock
    private ShelfRepository shelfRepository;
    @Mock
    private HallRepository hallRepository;
    @Mock
    private HttpServletRequest request;

    @Test
    void add_warehouse_successfully() {
        // given
        StructureDTO structureDTO = new StructureDTO();
        structureDTO.setName("NowyMagazyn");

        // when
        ResponseEntity<?> response = warehouseService.addWarehouse(request, structureDTO);

        // then
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        verify(warehouseRepository, times(1)).saveAndFlush(any(Warehouse.class));
    }

    @Test
    void add_hall_successfully_when_warehouse_exists() {
        // given
        UUID warehouseId = UUID.randomUUID();
        Warehouse existingWarehouse = new Warehouse();
        existingWarehouse.setUuid(warehouseId);
        existingWarehouse.setName("StaryMagazyn");
        when(warehouseRepository.findWarehouseByUuid(warehouseId)).thenReturn(Optional.of(existingWarehouse));
        StructureDTO structureDTO = new StructureDTO();
        structureDTO.setName("NowaHala");

        // when
        ResponseEntity<?> response = warehouseService.addHall(request, structureDTO, warehouseId);

        // then
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        verify(hallRepository, times(1)).saveAndFlush(any(Hall.class));
    }

    @Test
    void update_shelf_successfully_when_shelf_exists() {
        // given
        UUID shelfId = UUID.randomUUID();
        Shelf existingShelf = new Shelf();
        existingShelf.setUuid(shelfId);
        existingShelf.setName("StaraNazwa");
        when(shelfRepository.findShelfByUuid(shelfId)).thenReturn(Optional.of(existingShelf));
        StructureDTO structureDTO = new StructureDTO();
        structureDTO.setName("NowaNazwaRegalu");

        // when
        ResponseEntity<?> response = warehouseService.updateShelf(request, structureDTO, shelfId);

        // then
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        verify(shelfRepository, times(1)).saveAndFlush(any(Shelf.class));
    }
}