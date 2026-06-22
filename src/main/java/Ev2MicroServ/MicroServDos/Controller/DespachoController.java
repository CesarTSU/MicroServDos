package Ev2MicroServ.MicroServDos.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import Ev2MicroServ.MicroServDos.Model.Despacho;
import Ev2MicroServ.MicroServDos.Service.DespachoService;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/despachos")
public class DespachoController {
    @Autowired
    private DespachoService despachoService;

    @GetMapping
    public List<Despacho> getAllDespachos() {
        return despachoService.findAll();
    }

    @GetMapping("/{id}")
    public Despacho getDespachoById(@PathVariable Integer id) {
        return despachoService.findById(id);
    }

    @PostMapping
    public Despacho createDespacho(@Valid @RequestBody Despacho despacho) {
        return despachoService.save(despacho);
    }

    @PutMapping("/{id}")
    public Despacho updateDespacho(@PathVariable Integer id, @Valid @RequestBody Despacho despacho) {
        despacho.setIdDespacho(id); 
        return despachoService.save(despacho);
    }

    @DeleteMapping("/{id}")
    public void deleteDespacho(@PathVariable Integer id) {
        despachoService.deleteById(id);
    }

}
