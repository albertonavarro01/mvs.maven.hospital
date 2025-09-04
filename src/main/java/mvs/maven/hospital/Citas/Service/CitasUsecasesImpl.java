package mvs.maven.hospital.Citas.Service;

import com.hospital.model.ResponseCitasDTO;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import mvs.maven.hospital.Citas.CitasUseCase.CitasUsecase;
import mvs.maven.hospital.Citas.Repository.CitasRepositoryReactive;
import mvs.maven.hospital.Citas.Util.CitasMapper;
import mvs.maven.hospital.Medicos.Repository.MedicosRepositoryReactive;
import mvs.maven.hospital.Medicos.Util.MedicosMapper;
import mvs.maven.hospital.Patient.Repository.PatientRepositoryReactive;
import mvs.maven.hospital.Patient.Util.PatientMapper;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Slf4j
@Service
@RequiredArgsConstructor
public class CitasUsecasesImpl implements CitasUsecase {

    private final CitasRepositoryReactive citasRepositoryReactive;
    private final MedicosRepositoryReactive medicosRepositoryReactive;
    private final PatientRepositoryReactive pacienteRepositoryReactive;
    private final CitasMapper citasMapper;
    private final MedicosMapper medicoMapper;
    private final PatientMapper pacienteMapper;

//    private  final SeguroRepositoryReactive seguroRepositoryReactive;

    @Override
    public Flux<ResponseCitasDTO> getListCitas() {
        log.info("Start execute method getAllCitas");
        return citasRepositoryReactive.findAll()
                .flatMap(cita -> {
                            if (cita.getMedicoId() == null) {
                                return Mono.just(cita);
                            }
                            if (cita.getPatientId() == null) {
                                return Mono.just(cita);
                            }
                            return medicosRepositoryReactive.findById(cita.getMedicoId())
                                    .zipWith(pacienteRepositoryReactive.findById(cita.getPatientId()))
                                    .map(tuple -> {
                                        final ResponseCitasDTO dto = citasMapper.citaToDto(cita);
                                        dto.setMedico(medicoMapper.medicoToDto(tuple.getT1()));
                                        dto.setPatient(pacienteMapper.patientToDto(tuple.getT2()));
                                        return dto;
                                    })
                                    .defaultIfEmpty(citasMapper.citaToDto(cita));
                        })
                .cast(ResponseCitasDTO.class)
                .doOnTerminate(() -> log.info("Finished execute method getListPatient"));
    }

    @Override
    public Mono<ResponseCitasDTO> getAllCitasById(Integer id) {
        log.info("Start execute method getAllCitasById", id);
        return citasRepositoryReactive.findById(id)
                .flatMap(cita -> {
                    if (cita.getMedicoId() == null) {
                        return Mono.just(cita);
                    }
                    if (cita.getPatientId() == null) {
                        return Mono.just(cita);
                    }
                    return medicosRepositoryReactive.findById(cita.getMedicoId())
                            .zipWith(pacienteRepositoryReactive.findById(cita.getPatientId()))
                            .map(tuple -> {
                                final ResponseCitasDTO dto = citasMapper.citaToDto(cita);
                                dto.setMedico(medicoMapper.medicoToDto(tuple.getT1()));
                                dto.setPatient(pacienteMapper.patientToDto(tuple.getT2()));
                                return dto;
                            })
                            .defaultIfEmpty(citasMapper.citaToDto(cita));
                })
                .cast(ResponseCitasDTO.class)
                .doOnTerminate(() -> log.info("Finished execute method getListPatient"));
    }

//    @Override
//    public Flux<ResponseCitasDTO> getCitasbyEspeciality(String especialidad) {
//        return citasRepositoryReactive.findByEspecialidad(especialidad)
//                .flatMap(cita -> {
//                    if (cita.getMedicoId() == null || cita.getPatientId() == null) {
//                        return Mono.empty();
//                    }
//                    return medicosRepositoryReactive.findById(cita.getMedicoId())
//                            .map(medico -> {
//                                final ResponseCitasDTO dto = citasMapper.citaToDto(cita);
//                                dto.setMedico(medicoMapper.medicoToDto(medico));
//                                return dto;
//                            });
//                });
//        }
    }

