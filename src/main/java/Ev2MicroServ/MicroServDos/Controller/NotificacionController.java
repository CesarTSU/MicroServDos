package Ev2MicroServ.MicroServDos.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import Ev2MicroServ.MicroServDos.Model.Notificacion;
import Ev2MicroServ.MicroServDos.Service.NotificacionService;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/notificaciones")
public class NotificacionController {
    @Autowired
    private NotificacionService notificacionService;

    @PostMapping
    public Notificacion createNotificacion(@Valid @RequestBody Notificacion notificacion) {
        return notificacionService.save(notificacion);
    }

    @DeleteMapping("/{id}")
    public void deleteNotificacion(@PathVariable Integer id) {
        notificacionService.deleteById(id);
    }

}
