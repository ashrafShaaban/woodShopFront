package realProjects.woodshop.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import realProjects.woodshop.entities.Videos;

public interface VideoRepository extends JpaRepository<Videos,Integer> {
}
