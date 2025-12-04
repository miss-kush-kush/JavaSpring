package AI.Lab10.repository;

import AI.Lab10.model.WeatherData;
import AI.Lab10.model.Location;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

import java.time.LocalDateTime;

@RepositoryRestResource(path = "weather")
public interface WeatherDataRepository extends JpaRepository<WeatherData, Long> {

    Page<WeatherData> findByTimestampGreaterThanEqual(LocalDateTime timestamp, Pageable pageable);

    Page<WeatherData> findByTimestampGreaterThanEqualAndLocation(
            LocalDateTime timestamp,
            Location location,
            Pageable pageable
    );
}