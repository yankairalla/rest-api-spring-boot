package med.voll.api.controller;

import med.voll.api.paciente.PacienteDTO;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("pacientes")
public class PacienteController {

    public void cadastrar(@RequestBody PacienteDTO paciente) {
        System.out.println(paciente);
    }
}
