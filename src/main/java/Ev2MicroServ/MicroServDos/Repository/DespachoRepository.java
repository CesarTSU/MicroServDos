package Ev2MicroServ.MicroServDos.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import Ev2MicroServ.MicroServDos.Model.Despacho;

@Repository
public interface DespachoRepository extends JpaRepository<Despacho, Integer> {
}
