package Ev2MicroServ.MicroServDos.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import Ev2MicroServ.MicroServDos.Model.Reclamo;
import Ev2MicroServ.MicroServDos.Repository.ReclamoRepository;

@Service
public class ReclamoService {
    @Autowired
    private ReclamoRepository reclamoRepository;

    public Reclamo save(Reclamo reclamo) {
        return reclamoRepository.save(reclamo);
    }

}
