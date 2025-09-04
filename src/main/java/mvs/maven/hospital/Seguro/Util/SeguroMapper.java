package mvs.maven.hospital.Seguro.Util;

import com.hospital.model.ResponseSeguroDTO;
import mvs.maven.hospital.Seguro.Model.SeguroEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;

@Mapper(componentModel = "spring")
public interface SeguroMapper {

    @Mappings({
            @Mapping(source = "id", target = "id"),
            @Mapping(source = "nombre", target = "nombre"),
            @Mapping(source = "tipo", target = "tipo")
    })
    ResponseSeguroDTO patientDto(SeguroEntity patient);

}
