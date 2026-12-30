package be.iccbxl.pid.reservations_springboot.repository;

import java.util.List;
import org.springframework.data.repository.CrudRepository;
import be.iccbxl.pid.reservations_springboot.model.Location;
import be.iccbxl.pid.reservations_springboot.model.Show;

public interface ShowRepository extends CrudRepository<Show, Long> {
    Show findBySlug(String slug);
    Show findByTitle(String title);
    List<Show> findByLocation(Location location);
}