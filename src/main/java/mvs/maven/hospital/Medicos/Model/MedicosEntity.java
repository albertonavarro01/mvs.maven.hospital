package mvs.maven.hospital.Medicos.Model;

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
@Table(name="medico")
public class MedicosEntity {

    @Id
    private Integer id;
    private String nombres;
    private String apellidos;
    private LocalDate fechaNacimiento;
    private String especialidad;
    private String cmp;
    private boolean estado;

}
