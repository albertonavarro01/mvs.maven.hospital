package mvs.maven.hospital.Seguro.Service;

import com.hospital.model.ResponseSeguroDTO;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import mvs.maven.hospital.Seguro.Repository.SeguroRepositoryReactive;
import mvs.maven.hospital.Seguro.SeguroUsecase.SeguroUsecase;
import mvs.maven.hospital.Seguro.Util.SeguroMapper;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

import java.time.OffsetDateTime;

@Slf4j
@Service
@RequiredArgsConstructor
public class SeguroUsecaseImpl implements SeguroUsecase {

    private final SeguroRepositoryReactive seguroRepositoryReactive;
    private  final SeguroMapper seguroMapper;

    @Override
    public Mono<ResponseSeguroDTO> getListSeguros() {
        log.info("Start execute method getAllSeguros");
        return seguroRepositoryReactive.findAll()
                .map(seguroMapper::patientDto)
                .collectList()
                .map(patientList -> {
                    ResponseSeguroDTO response = new ResponseSeguroDTO();
                    response.setId("seg-001");
                    return response;
                })
                .doOnTerminate(() -> log.info("Finished execute method getListSeguros"));
    }

//    @Override
//   public Mono<ResponseSeguroDTO> createSeguro(SeguroDTO SeguroDTO) {
//      return seguroRepositoryReactive.save(seguroMapper.dtoToEntity(SeguroDTO))
//               .map(seguroMapper::entityToDto)
//               .map(savedDto -> {
//                  ResponseSeguroDTO response = new ResponseSeguroDTO();
//                 response.setSuccess(true);
//                   response.setCode(201);
//                  response.setMessage("Seguro creado con éxito");
//                  response.setData(savedDto);
//                  response.setTimestamp(OffsetDateTime.now());
//                    return response;
//               });
//   }
}
