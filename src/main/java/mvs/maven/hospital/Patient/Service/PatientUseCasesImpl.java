package mvs.maven.hospital.Patient.Service;

import com.hospital.model.ResponsePatientDTO;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import mvs.maven.hospital.Patient.Util.PatientMapper;
import mvs.maven.hospital.Patient.PatienUsecase.PatientUseCase;
import mvs.maven.hospital.Patient.Repository.PatientRepositoryReactive;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

@Slf4j
@Service
@RequiredArgsConstructor
public class PatientUseCasesImpl implements PatientUseCase {

    private final PatientRepositoryReactive repositoryReactive;
    private final PatientMapper patientMapper;

    @Override
    public Mono<ResponsePatientDTO> getListPatient() {
        log.info("Start execute method getAllpaciente");
        return repositoryReactive.findAll()
                .map(patientMapper::patientToDto)
                .collectList()
                .map(patientList -> {
                    ResponsePatientDTO response = new ResponsePatientDTO();
                    response.setId(1);
                    return response;
                })
                .doOnTerminate(() -> log.info("Finished execute method getListPatient"));
    }
//    @Override
//    public Flux<ResponsePatientDTO> getListPatientBynombres(String nombres) {
//        log.info("Start execute method getListPatientBynombres with nombres: {}", nombres);
//        return repositoryReactive.findByNombres(nombres)
//                .map(patientMapper::entityToDto)
//                .collectList()
//                .flatMapMany(dtoList -> {
//                    ResponsePatientDTO response = new ResponsePatientDTO();
//                    response.setSuccess(true);
//                    response.setCode(200);
//                    response.setMessage("Operación realizada con éxito");
//                    response.setData(dtoList);
//                    response.setTimestamp(OffsetDateTime.now());
//                    return Flux.just(response);
//                })
//                .doOnTerminate(() -> log.info("Finished execute method getListPatientBynombres"));
//    }

    @Override
    public Mono<ResponsePatientDTO> getListPatientById(String id) {
        return  null;
    }

//    @Override
//    public Mono<ResponsePatientDTO> createNewPatient(PatientDTO patientDTO) {
//        log.info("Start execute method createNewPatient with patientDTO: {}", patientDTO);
//        return repositoryReactive.save(patientMapper.dtoToEntity(patientDTO))
//                .map(savedEntity -> {
//                    ResponsePatientDTO response = new ResponsePatientDTO();
//                    response.setSuccess(true);
//                    response.setCode(201);
//                    response.setMessage("Paciente creado exitosamente");
//                    response.setData(List.of(patientMapper.entityToDto(savedEntity)));
//                    response.setTimestamp(OffsetDateTime.now());
//                    return response;
//                })
//                .onErrorResume(error -> {
//                    log.error("Error al crear paciente: {}", error.getMessage(), error);
//                    ResponsePatientDTO errorResponse = new ResponsePatientDTO();
//                    errorResponse.setSuccess(false);
//                    errorResponse.setCode(500);
//                    errorResponse.setMessage("Error al crear paciente: " + error.getMessage());
//                    errorResponse.setData(Collections.emptyList());
//                    errorResponse.setTimestamp(OffsetDateTime.now());
//                    return Mono.just(errorResponse);
//                })
//                .doOnTerminate(() -> log.info("Finished execute method createNewPatient"));
//}

//    @Override
//    public Mono<PatientDTO> deletePatientById(String id) {
//        log.info("Start execute method deleteStudentById with id: {}", id);
//        return repositoryReactive.findById(String.valueOf(id))
//                .flatMap(existingPatient -> repositoryReactive.delete(existingPatient)
//                        .then(Mono.just(patientMapper.entityToDto(existingPatient)))
//                )
//                .doOnTerminate(() -> log.info("Finished execute method deleteStudentById"));
//       }
    }