package realProjects.woodshop.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import realProjects.woodshop.entities.Gallery;

import java.util.List;

public interface GalleryRepository extends JpaRepository<Gallery,Integer> {
    List<Gallery> findAllByType_Id(int id);
}
