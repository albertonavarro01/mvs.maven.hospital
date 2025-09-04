package mvs.maven.hospital.Citas.CitasUseCase;

import com.hospital.model.ResponseCitasDTO;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;


public interface CitasUsecase {
    Flux<ResponseCitasDTO> getListCitas();
    Mono<ResponseCitasDTO>getAllCitasById(Integer id);
//    Flux<ResponseCitasDTO>getCitasbyEspeciality(String especialidad);
}
