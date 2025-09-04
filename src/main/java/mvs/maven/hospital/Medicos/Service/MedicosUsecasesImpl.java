package mvs.maven.hospital.Medicos.Service;


import com.hospital.model.ResponseMedicosDTO;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import mvs.maven.hospital.Medicos.MedicoUseCase.MedicosUsecase;
import mvs.maven.hospital.Medicos.Repository.MedicosRepositoryReactive;
import mvs.maven.hospital.Medicos.Util.MedicosMapper;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

@Slf4j
@Service
@RequiredArgsConstructor
public class MedicosUsecasesImpl implements MedicosUsecase {

    private  final MedicosRepositoryReactive medicosRepositoryReactive;
    private  final MedicosMapper medicosMapper;


    @Override
    public Mono<ResponseMedicosDTO> getListmedicos() {
        log.info("Start execute method getAllmedicos");
        return medicosRepositoryReactive.findAll()
                .map(medicosMapper::medicoToDto)
                .collectList()
                .map(patientList -> {
                    ResponseMedicosDTO response = new ResponseMedicosDTO();
                    response.setId(1);
                    return response;
                })
                .doOnTerminate(() -> log.info("Finished execute method getListmedicos"));
    }

//    @Override
//    public Flux<ResponseMedicosDTO> getListMedicosBynombres(String nombres) {
//        return medicosRepositoryReactive.findByNombres(nombres)
//                .map(medicosMapper::entityToDto)
//                .collectList()
//                .flatMapMany(dtoList -> {
//                    ResponseMedicosDTO response = new ResponseMedicosDTO();
//                    response.setSuccess(true);
//                    response.setCode(200);
//                    response.setMessage("Operación realizada con éxito");
//                    response.setData(dtoList);
//                    response.setTimestamp(OffsetDateTime.now());
//                    return Flux.just(response);
//                })
//                .doOnTerminate(() -> log.info("Finished execute method getListMedicosBynombres"));
//    }

//    @Override
//    public Mono<ResponseMedicosDTO> createNewMedicos(MedicosDTO medicosDTO) {
//        return medicosRepositoryReactive.save(medicosMapper.dtoToEntity(medicosDTO))
//                .map(medicosMapper::entityToDto)
//                .map(savedMedico -> {
//                    ResponseMedicosDTO response = new ResponseMedicosDTO();
//                    response.setSuccess(true);
//                    response.setCode(201);
//                    response.setMessage("Médico creado con éxito");
//                    response.setData(Collections.singletonList(savedMedico));
//                    response.setTimestamp(OffsetDateTime.now());
//                    return response;
//                })
//                .doOnTerminate(() -> log.info("Finished execute method createNewMedicos"));
//    }
}
