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

import Ev2MicroServ.MicroServDos.Model.Producto;
import Ev2MicroServ.MicroServDos.Service.ProductoService;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/Productos")
  public class ProductoController{
    @Autowired
    private ProductoService service;

    @GetMapping
    public ResponseEntity<?> listar() {
        return ResponseEntity.ok(service.listar());
    }

    @PostMapping
    public ResponseEntity<?> guardar(@Valid @RequestBody Producto p) {
        service.guardar(p);
        return ResponseEntity.ok("El producto se guardo correctamente");
    }

    @DeleteMapping("/{IdProducto}")
    public ResponseEntity<?> eliminar(@PathVariable Integer IdProducto) {
        try {
            service.eliminar(IdProducto);
            return ResponseEntity.ok("El Producto fue eliminado");
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("No se pudo eliminar el producto, No se encuentra");
        }
    }



}
