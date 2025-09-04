package mvs.maven.hospital.Citas.Repository;

import mvs.maven.hospital.Citas.Model.CitasEntity;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;

@Repository
public interface CitasRepositoryReactive extends ReactiveCrudRepository<CitasEntity,Integer> {
//    Flux<CitasEntity> findByEspecialidad(String especialidad);
}
