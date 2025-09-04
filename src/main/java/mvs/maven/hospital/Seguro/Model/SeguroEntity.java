package mvs.maven.hospital.Seguro.Model;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
//@Data
@Table(name="seguro")
public class SeguroEntity {

    @Id
    private String id;
    private String nombre;
    private String tipo;
    private String estado;

}
