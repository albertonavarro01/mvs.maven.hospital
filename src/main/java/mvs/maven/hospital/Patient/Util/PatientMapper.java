package mvs.maven.hospital.Patient.Util;

import com.hospital.model.ResponsePatientDTO;
import mvs.maven.hospital.Patient.Model.PatientEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;

@Mapper(componentModel = "spring")
public interface PatientMapper {

    @Mappings({
            @Mapping(source = "id", target = "id"),
            @Mapping(source = "nombres", target = "nombres"),
            @Mapping(source = "apellidos", target = "apellidos"),
            @Mapping(source = "documentType", target = "documentType"),
            @Mapping(source = "document", target = "document"),
            @Mapping(source = "genero", target = "genero"),
            @Mapping(source = "fechaNacimiento", target = "fechaNacimiento"),
            @Mapping(source = "tipoSangre", target = "tipoSangre"),
            @Mapping(source = "estado", target = "estado"),
    })
    ResponsePatientDTO patientToDto(PatientEntity patient);

}
