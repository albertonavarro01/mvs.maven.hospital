package mvs.maven.hospital.Citas.Util;

import com.hospital.model.ResponseCitasDTO;
import mvs.maven.hospital.Citas.Model.CitasEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;
import org.mapstruct.Named;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Mapper(componentModel = "spring")
public interface CitasMapper {

    @Mappings({
            @Mapping(source = "id", target = "id"),
            @Mapping(source = "fechaHora", target = "fechaHora", qualifiedByName = "localDateTimeToString"),
            @Mapping(source = "medicoId", target = "medicoId"),
            @Mapping(source = "patientId", target = "patientId"),
            @Mapping(source = "estado", target = "estado"),
            @Mapping(source = "turno", target = "turno"),
            @Mapping(source = "medico", target = "medico"),
            @Mapping(source = "patient", target = "patient"),
    })
    ResponseCitasDTO citaToDto(CitasEntity cita);

    /**
     * Maps a LocalDateTime to a String in the format "yyyy-MM-dd HH:mm:ss".
     * @param localDateTime the LocalDateTime to map
     * @return the formatted String
     */
    @Named("localDateTimeToString")
    default String localDateTimeToString(LocalDateTime localDateTime) {
        if (localDateTime == null) {
            return null;
        }
        // Mantener el formato de la BD: "2025-08-02 07:48:56"
        final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        return localDateTime.format(formatter);
    }
}

