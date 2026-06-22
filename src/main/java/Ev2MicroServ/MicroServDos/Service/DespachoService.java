package Ev2MicroServ.MicroServDos.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import Ev2MicroServ.MicroServDos.Model.Despacho;
import Ev2MicroServ.MicroServDos.Repository.DespachoRepository;

@Service
public class DespachoService {
    @Autowired
    private DespachoRepository despachoRepository;

    public List<Despacho> findAll() {
        return despachoRepository.findAll();
    }

    public Despacho findById(Integer id) {
        return despachoRepository.findById(id).orElse(null);
    }

    public Despacho save(Despacho despacho) {
        return despachoRepository.save(despacho);
    }

    public void deleteById(Integer id) {
        despachoRepository.deleteById(id);
    }

}
