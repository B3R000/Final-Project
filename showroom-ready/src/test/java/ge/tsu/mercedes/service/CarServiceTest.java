package ge.tsu.mercedes.service;

import ge.tsu.mercedes.config.ShowroomProperties;
import ge.tsu.mercedes.model.Car;
import ge.tsu.mercedes.repository.CarRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.PageRequest;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class CarServiceTest {

    @Mock
    private CarRepository carRepository;

    private CarService carService;

    @BeforeEach
    void setUp() {
        ShowroomProperties properties = new ShowroomProperties();
        properties.setFeaturedLimit(2);
        properties.setUploadDir("target/test-uploads");
        carService = new CarService(carRepository, properties);
    }

    @Test
    void findAllReturnsCarsFromRepository() {
        Car car = new Car();
        car.setModel("Mercedes-Benz GLE");
        when(carRepository.findAll()).thenReturn(List.of(car));

        List<Car> cars = carService.findAll();

        assertThat(cars).hasSize(1);
        assertThat(cars.get(0).getModel()).isEqualTo("Mercedes-Benz GLE");
        verify(carRepository).findAll();
    }

    @Test
    void findFeaturedUsesConfiguredLimit() {
        when(carRepository.findAllByOrderByIdDesc(any(PageRequest.class))).thenReturn(List.of(new Car()));

        carService.findFeatured();

        verify(carRepository).findAllByOrderByIdDesc(PageRequest.of(0, 2));
    }

    @Test
    void findByIdThrowsWhenCarDoesNotExist() {
        when(carRepository.findById(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> carService.findById(99L))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Car not found");
    }
}