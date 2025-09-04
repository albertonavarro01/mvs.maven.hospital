package mvs.maven.hospital.Patient.Model;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name= "patient")
public class PatientEntity {

    @Id
    private Integer id;
    private String documentType;
    private String document;
    private String nombres;
    private String apellidos;
    private String genero;
    private LocalDate fechaNacimiento;
    private String tipoSangre;
    private boolean estado;
}
