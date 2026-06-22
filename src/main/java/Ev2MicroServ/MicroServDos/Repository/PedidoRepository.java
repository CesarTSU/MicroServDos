package Ev2MicroServ.MicroServDos.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import Ev2MicroServ.MicroServDos.Model.Pedido;

public interface PedidoRepository extends JpaRepository<Pedido, Integer> {
}
