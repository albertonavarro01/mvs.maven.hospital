package mvs.maven.hospital.Medicos.Repository;

import mvs.maven.hospital.Medicos.Model.MedicosEntity;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;

@Repository
public interface MedicosRepositoryReactive extends ReactiveCrudRepository<MedicosEntity,Integer> {
Flux<MedicosEntity> findByNombres(String nombres);

}
