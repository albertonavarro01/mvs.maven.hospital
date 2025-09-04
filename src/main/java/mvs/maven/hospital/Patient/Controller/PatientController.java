package mvs.maven.hospital.Patient.Controller;

import com.hospital.api.PatientApi;
import com.hospital.model.ResponsePatientDTO;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import mvs.maven.hospital.Patient.PatienUsecase.PatientUseCase;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

@Slf4j
@RestController
@RequestMapping("/api/v1")
@RequiredArgsConstructor
public class PatientController implements PatientApi {

    private final PatientUseCase patientUseCase;

    @Override
    public Mono<ResponseEntity<ResponsePatientDTO>> getListPatient(ServerWebExchange exchange) {
        return this.patientUseCase.getListPatient()
                .map(ResponseEntity::ok)
                .defaultIfEmpty(ResponseEntity.notFound().build());
    }

//    @Override
//    public Mono<ResponseEntity<Flux<ResponsePatientDTO>>> getListPatientBynombres(String nombres, ServerWebExchange exchange) {
//        return Mono.just(ResponseEntity.ok(this.patientUseCase.getListPatientBynombres(nombres)))
//                .defaultIfEmpty(ResponseEntity.notFound().build());
//    }

    @Override
    public Mono<ResponseEntity<ResponsePatientDTO>> getListPatientById(String id, ServerWebExchange exchange) {
        return this.patientUseCase.getListPatientById(id)
                .map(ResponseEntity::ok)
                .defaultIfEmpty(ResponseEntity.notFound().build());
    }

//    @Override
//    public Mono<ResponseEntity<ResponsePatientDTO>> createNewPatient(
//            Mono<PatientDTO> patientDTO, ServerWebExchange exchange) {
//        return patientDTO.flatMap(dto ->
//                this.patientUseCase.createNewPatient(dto)
//                        .map(responseDto -> ResponseEntity
//                                .created(exchange.getRequest().getURI())
//                                .body(responseDto))
//                        .defaultIfEmpty(ResponseEntity.notFound().build())
//        );
//       }

//    @Override
//    public Mono<ResponseEntity<PatientDTO>> deletePatientById(String id, ServerWebExchange exchange) {
//        return this.patientUseCase.deletePatientById(id)
//                .map(ResponseEntity::ok)
//                .defaultIfEmpty(ResponseEntity.notFound().build());
//    }
}
