package Ev2MicroServ.MicroServDos.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import Ev2MicroServ.MicroServDos.Model.Notificacion;
import Ev2MicroServ.MicroServDos.Repository.NotificacionRepository;

@Service
public class NotificacionService {
    @Autowired
    private NotificacionRepository notificacionRepository;

    public Notificacion save(Notificacion notificacion) {
        return notificacionRepository.save(notificacion);
    }

    public void deleteById(Integer id) {
        notificacionRepository.deleteById(id);
    }

}
