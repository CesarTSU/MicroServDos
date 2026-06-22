package Ev2MicroServ.MicroServDos.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import Ev2MicroServ.MicroServDos.Model.Inventario;
import Ev2MicroServ.MicroServDos.Service.InventarioService;


@RestController
@RequestMapping("/api/inventario")
public class InventarioController{
 @Autowired
    private InventarioService inventarioService;

    @GetMapping("/lista")
    public List<Inventario> obtenerInventario() {
        return inventarioService.listarTodo();
    }
}

