package mvs.maven.hospital.infrastructure.types;

public class PatientAlreadyExistsException extends RuntimeException {

    public PatientAlreadyExistsException(String message, Object... args){
        super(String.format(message, args));

        }
        }
