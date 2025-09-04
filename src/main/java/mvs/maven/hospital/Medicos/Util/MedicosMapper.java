package mvs.maven.hospital.Medicos.Util;

import com.hospital.model.ResponseMedicosDTO;
import mvs.maven.hospital.Medicos.Model.MedicosEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;

@Mapper(componentModel = "spring")
public interface MedicosMapper {

    @Mappings({
            @Mapping(source = "id", target = "id"),
            @Mapping(source = "nombres", target = "nombres"),
            @Mapping(source = "apellidos", target = "apellidos"),
            @Mapping(source = "fechaNacimiento", target = "fechaNacimiento"),
            @Mapping(source = "especialidad", target = "especialidad"),
            @Mapping(source = "cmp", target = "cmp"),
            @Mapping(source = "estado", target = "estado")
    })
    ResponseMedicosDTO medicoToDto(MedicosEntity patient);


}