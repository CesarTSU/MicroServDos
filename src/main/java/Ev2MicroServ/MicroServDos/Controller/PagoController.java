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

import Ev2MicroServ.MicroServDos.Model.Pago;
import Ev2MicroServ.MicroServDos.Service.PagoService;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/pagos")
public class PagoController {
    @Autowired
    private PagoService pagoService;

    @GetMapping
    public List<Pago> getAllPagos() {
        return pagoService.findAll();
    }

    @GetMapping("/{id}")
    public Pago getPagoById(@PathVariable Integer id) {
        return pagoService.findById(id);
    }

    @PostMapping
    public Pago createPago(@Valid @RequestBody Pago pago) {
        return pagoService.save(pago);
    }

    @PutMapping("/{id}")
    public Pago updatePago(@PathVariable Integer id, @Valid @RequestBody Pago pago) {
        pago.setIdPago(id); 
        return pagoService.save(pago);
    }

    @DeleteMapping("/{id}")
    public void deletePago(@PathVariable Integer id) {
        pagoService.deleteById(id);
    }

}
