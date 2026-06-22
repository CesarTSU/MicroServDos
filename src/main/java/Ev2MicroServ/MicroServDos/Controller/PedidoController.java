package Ev2MicroServ.MicroServDos.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import Ev2MicroServ.MicroServDos.Model.Pedido;
import Ev2MicroServ.MicroServDos.Service.PedidoService;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/Pedidos")
public class PedidoController {
    @Autowired
    private PedidoService service;

    @GetMapping
    public ResponseEntity<?> listar() {
        return ResponseEntity.ok(service.listar());
    }
     
    @PostMapping
    public ResponseEntity<?> guardar(@Valid @RequestBody Pedido pe) {
        service.guardar(pe);
        return ResponseEntity.ok("El Pedido a sido Guardado en el Sistema");
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminar(@PathVariable Integer IdPedido) {
        try {
            service.eliminar(IdPedido);
            return ResponseEntity.ok("El Pedido fue Borrado");
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("No se encuentra el pedido");
        }
    }

}
