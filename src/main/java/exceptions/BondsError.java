package exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(value = HttpStatus.BAD_REQUEST)
public class BondsErrors extends RuntimeException{

    public BondsErrors(String message){
        super(message);
    }

}
