package mvs.maven.hospital.Patient.Repository;

import mvs.maven.hospital.Patient.Model.PatientEntity;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Repository
public interface PatientRepositoryReactive extends ReactiveCrudRepository<PatientEntity,Integer> {

    Mono<PatientEntity> findByDocument(String documentNumber);
    Flux<PatientEntity> findByNombres(String nombres);
    Mono<PatientEntity> findById(String id);
}
