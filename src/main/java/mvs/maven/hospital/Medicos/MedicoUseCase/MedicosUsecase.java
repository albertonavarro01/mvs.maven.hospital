package mvs.maven.hospital.Medicos.MedicoUseCase;

import com.hospital.model.ResponseMedicosDTO;
import reactor.core.publisher.Mono;

public interface MedicosUsecase {
    Mono<ResponseMedicosDTO> getListmedicos();
//    Flux<ResponseMedicosDTO>getListMedicosBynombres(String nombres);
//    Mono<ResponseMedicosDTO>createNewMedicos(MedicosDTO medicosDTO);

}
