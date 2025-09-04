package mvs.maven.hospital.Citas.Controller;

import com.hospital.api.CitasApi;
import com.hospital.model.ResponseCitasDTO;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import mvs.maven.hospital.Citas.CitasUseCase.CitasUsecase;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;


@Slf4j
@RestController
@RequestMapping("/api/v1/")
@RequiredArgsConstructor
public class CitasController implements CitasApi {

    private final CitasUsecase citasUsecase;

    @Override
    public Mono<ResponseEntity<Flux<ResponseCitasDTO>>> getListCitas(ServerWebExchange exchange) {
        return Mono.just(
                ResponseEntity.ok()
                        .body(citasUsecase.getListCitas())
        ).defaultIfEmpty(ResponseEntity.notFound().build());
    }

    @Override
    public Mono<ResponseEntity<ResponseCitasDTO>> getAllCitasById(Integer id, ServerWebExchange exchange) {
        return citasUsecase.getAllCitasById(id)
                .map(cita -> ResponseEntity.ok().body(cita))
                .defaultIfEmpty(ResponseEntity.notFound().build());
    }

//    @Override
//    public Mono<ResponseEntity<Flux<ResponseCitasDTO>>> getCitasbyEspeciality(String nombres, ServerWebExchange exchange) {
//        return  Mono.just(
//                ResponseEntity.ok()
//                        .body(citasUsecase.getCitasbyEspeciality(nombres))
//        ).defaultIfEmpty(ResponseEntity.notFound().build());
//    }
}

