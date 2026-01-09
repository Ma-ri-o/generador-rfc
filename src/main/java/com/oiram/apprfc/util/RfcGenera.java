package com.oiram.apprfc.util;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public final class RfcGenera {

    private RfcGenera(){}

    public static  String generar (String nombreCompleto, LocalDate fecha){

        String [] partes = nombreCompleto.trim().toUpperCase().split("\\s+");

        String nombre = partes[0];
        String apellidoP = partes.length >1 ? partes [1] : "X";
        String apellidoM = partes.length >2 ? partes [2] : "X";

        char l1 = apellidoP.charAt(0);
        char v1 = primeraVocal(apellidoP);
        char l2 = apellidoM.charAt(0);
        char l3 = nombre.charAt(0);

        String fechaStr = fecha.format(DateTimeFormatter.ofPattern("yyMMdd"));


    return "" + l1 + v1 + l2+ l3 + fechaStr;


    }

    private static char primeraVocal(String texto){
        for (char c : texto.toCharArray()){
            if ("AEIOU".indexOf(c) >= 0){
                return c;
            }
        }
        return 'X';
    }


}
