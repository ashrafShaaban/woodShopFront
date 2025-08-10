package realProjects.woodshop.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import realProjects.woodshop.entities.Contact;

public interface ContactRepository extends JpaRepository<Contact,Integer> {
}
