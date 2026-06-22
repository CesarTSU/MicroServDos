package Ev2MicroServ.MicroServDos.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import Ev2MicroServ.MicroServDos.Model.DetallePedido;
import Ev2MicroServ.MicroServDos.Repository.DetallePedidoRepository;

@Service
public class DetallePedidoService {
    @Autowired
    private DetallePedidoRepository detallePedidoRepository;

    public List<DetallePedido> findAll() {
        return detallePedidoRepository.findAll();
    }

    public DetallePedido findById(int id) {
        return detallePedidoRepository.findById(id).orElse(null);
    }

    public DetallePedido save(DetallePedido detallePedido) {
        return detallePedidoRepository.save(detallePedido);
    }

    public void deleteById(int id) {
        detallePedidoRepository.deleteById(id);
    }

}
