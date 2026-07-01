package ge.tsu.mercedes.service;

import ge.tsu.mercedes.model.Car;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class WorkshopInspectionServiceTest {

    @Test
    void reportWorkshopInventoryReadsCurrentCars() {
        CarService carService = mock(CarService.class);
        when(carService.findAll()).thenReturn(List.of(new Car(), new Car()));
        WorkshopInspectionService inspectionService = new WorkshopInspectionService(carService);

        inspectionService.reportWorkshopInventory();

        verify(carService).findAll();
    }
}