package mvs.maven.hospital.Seguro.Cotroller;

import com.hospital.api.SeguroApi;
import com.hospital.model.ResponseSeguroDTO;
import lombok.RequiredArgsConstructor;
import mvs.maven.hospital.Seguro.SeguroUsecase.SeguroUsecase;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/v1/")
@RequiredArgsConstructor
public class SeguroController  implements SeguroApi {

    private  final SeguroUsecase seguroUsecase;

    @Override
    public Mono<ResponseEntity<ResponseSeguroDTO>> getListSeguros(ServerWebExchange exchange) {
        return this.seguroUsecase.getListSeguros()
                .map(ResponseEntity::ok)
                .defaultIfEmpty(ResponseEntity.notFound().build());
    }


//    @Override
//    public Mono<ResponseEntity<ResponseSeguroDTO>> createSeguro(
//            Mono<ResponseSeguroDTO> responseSeguroDTO, ServerWebExchange exchange) {
//        return responseSeguroDTO.flatMap(dto ->
//                this.seguroUsecase.createSeguro(dto.getData())
//                        .map(savedDto -> ResponseEntity
//                                .created(null)
//                                .body(savedDto)) // Usar directamente savedDto
//                        .defaultIfEmpty(ResponseEntity.notFound().build())
//        );
//    }
}
