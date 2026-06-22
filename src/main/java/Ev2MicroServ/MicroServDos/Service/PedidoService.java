package Ev2MicroServ.MicroServDos.Service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import Ev2MicroServ.MicroServDos.Model.Pedido;
import Ev2MicroServ.MicroServDos.Repository.PedidoRepository;

@Service
public class PedidoService {
     @Autowired 
    private PedidoRepository repo;

    
    public List<Pedido> listar() {
        return repo.findAll(); 
    }

    
    public void guardar(Pedido pe) {
        repo.save(pe); 
    }

    
    public void eliminar(Integer Idpedido) {
        repo.deleteById(Idpedido); 
   }

}
