package mvs.maven.hospital.Seguro.SeguroUsecase;

import com.hospital.model.ResponseSeguroDTO;
import reactor.core.publisher.Mono;

public interface SeguroUsecase {
   Mono<ResponseSeguroDTO>getListSeguros();
//   Mono<ResponseSeguroDTO>createSeguro(SeguroDTO SeguroDTO);


}
