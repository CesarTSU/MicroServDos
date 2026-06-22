package Ev2MicroServ.MicroServDos.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import Ev2MicroServ.MicroServDos.Model.DetallePedido;
import Ev2MicroServ.MicroServDos.Service.DetallePedidoService;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/detalles")
public class DetallePedidoController {
    @Autowired
    private DetallePedidoService detallePedidoService;

    @GetMapping
    public List<DetallePedido> getAll() {
        return detallePedidoService.findAll();
    }

    @GetMapping("/{id}")
    public DetallePedido getById(@PathVariable int id) {
        return detallePedidoService.findById(id);
    }

    @PostMapping
    public DetallePedido create(@Valid @RequestBody DetallePedido detallePedido) {
        return detallePedidoService.save(detallePedido);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable int id) {
        detallePedidoService.deleteById(id);
    }

}
