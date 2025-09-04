package mvs.maven.hospital.Seguro.Repository;

import mvs.maven.hospital.Seguro.Model.SeguroEntity;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SeguroRepositoryReactive extends ReactiveCrudRepository<SeguroEntity,String> {

}
