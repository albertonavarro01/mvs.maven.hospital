package mvs.maven.hospital.Medicos.Controller;

import com.hospital.api.MedicosApi;
import com.hospital.model.ResponseMedicosDTO;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import mvs.maven.hospital.Medicos.MedicoUseCase.MedicosUsecase;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

@Slf4j
@RestController
@RequestMapping("/api/v1/")
@RequiredArgsConstructor
public class MedicosController implements MedicosApi {

    private  final MedicosUsecase medicosUsecase;

    @Override
    public Mono<ResponseEntity<ResponseMedicosDTO>> getListMedico(ServerWebExchange exchange) {
        return this.medicosUsecase.getListmedicos()
                .map(ResponseEntity::ok)
                .defaultIfEmpty(ResponseEntity.notFound().build());
    }
}

//    @Override
//    public Mono<ResponseEntity<Flux<ResponseMedicosDTO>>> getListMedicosBynombres(String nombres, ServerWebExchange exchange) {
//        return Mono.just(ResponseEntity.ok(this.medicosUsecase.getListMedicosBynombres(nombres)))
//                .defaultIfEmpty(ResponseEntity.notFound().build());
//    }

//
