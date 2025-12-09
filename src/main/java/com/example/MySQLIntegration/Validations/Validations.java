package com.example.MySQLIntegration.Validations;

import java.util.List;

public class Validations {


    public static <T> Boolean isNotNull(T parameter){

        return parameter!=null;

    }

    public static Boolean isNotBlank(String string){

        return !string.isBlank();

    }

    public static<L> Boolean isNotEmpty(List<L> givenList){

        return !givenList.isEmpty();
    }

    public static Boolean isPositive(Integer number){
        return number>0;
    }

}
