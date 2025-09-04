package mvs.maven.hospital.Citas.Model;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import mvs.maven.hospital.Medicos.Model.MedicosEntity;
import mvs.maven.hospital.Patient.Model.PatientEntity;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

import java.time.LocalDateTime;


@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name="citas")
public class CitasEntity {

    @Id
    private Integer id;
    private LocalDateTime fechaHora;
    private Integer medicoId;
    private Integer patientId;
    private String estado;
    private String turno;
    private MedicosEntity medico;
    private PatientEntity patient;

}
