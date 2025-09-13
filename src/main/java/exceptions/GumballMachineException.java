package exceptions;

import models.Gumball;

public class GumballMachineException extends RuntimeException{
    public GumballMachineException(String message){
        super(message);
    }
}
