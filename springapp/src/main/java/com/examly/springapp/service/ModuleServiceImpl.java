package com.examly.springapp.service;

import com.examly.springapp.model.Module;
import com.examly.springapp.repository.ModuleRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ModuleServiceImpl implements ModuleService {
    @Autowired
    private ModuleRepo moduleRepo;

    public Module saveModule(Module module) {
        return moduleRepo.save(module);
    }

    public List<Module> getAllModules() {
        return moduleRepo.findAll();
    }

    public Module getModuleById(Long id) {
        return moduleRepo.findById(id).orElse(null);
    }

    public Module updateModule(Long id, Module module) {
        if (!moduleRepo.existsById(id)) {
            return null;
        }
        module.setModuleId(id);
        return moduleRepo.save(module);
    }

    public boolean deleteModule(Long id) {
        if (!moduleRepo.existsById(id)) {
            return false;
        }
        moduleRepo.deleteById(id);
        return true;
    }
}