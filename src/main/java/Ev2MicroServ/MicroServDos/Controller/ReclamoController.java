package Ev2MicroServ.MicroServDos.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import Ev2MicroServ.MicroServDos.Model.Reclamo;
import Ev2MicroServ.MicroServDos.Service.ReclamoService;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/reclamos")
public class ReclamoController {
    @Autowired
    private ReclamoService reclamoService;

    // Único endpoint para recibir y guardar los reclamos
    @PostMapping
    public Reclamo createReclamo(@Valid @RequestBody Reclamo reclamo) {
        return reclamoService.save(reclamo);
    }

}
