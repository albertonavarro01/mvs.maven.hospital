package mvs.maven.hospital.Patient.PatienUsecase;

import com.hospital.model.ResponsePatientDTO;
import reactor.core.publisher.Mono;

public interface PatientUseCase {

    Mono<ResponsePatientDTO>getListPatient();
//    Flux<ResponsePatientDTO>getListPatientBynombres(String nombres);
    Mono<ResponsePatientDTO>getListPatientById(String id);
//    Mono<ResponsePatientDTO> createNewPatient(PatientDTO patientDTO);
//    Mono<PatientDTO>deletePatientById(String id);

}
