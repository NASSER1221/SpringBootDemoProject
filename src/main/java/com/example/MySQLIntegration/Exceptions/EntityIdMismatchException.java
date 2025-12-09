package com.example.MySQLIntegration.Exceptions;

public class EntityIdMismatchException extends RuntimeException {
    public EntityIdMismatchException(Class<?> e, Object id) {

        super(e.getName()+" id does not match"+id);
    }
}
