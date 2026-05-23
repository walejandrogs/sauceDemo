package com.saucedemo.utils;
import java.util.Arrays;

public enum FiltrosEnum {
    // Definición de constantes: NOMBRE_EXCEL, VALOR_TECNICO_INGLES
    ATOZ("Name (A to Z)", "az"),
    ZTOA("Name (Z to A)", "za"),
    LOWTOHIGH("Price (low to high)", "lohi"),
    HIGHTOLOW("Price (high to low)", "hilo");



    private final String nombreEspanol;
    private final String valorIngles;


    FiltrosEnum(String nombreEspanol, String valorIngles) {
        this.nombreEspanol = nombreEspanol;
        this.valorIngles = valorIngles;
    }

    public String getNombreEspanol() {
        return nombreEspanol;
    }

    public String getValorIngles() {
        return valorIngles;
    }

    /**
     * Método estático para traducir el texto proveniente del Excel.
     * @param textoExcel El valor leído de la celda de Excel.
     * @return El valor en inglés para el localizador, o el original si no hay coincidencia.
     */
    public static String mapFromExcel(String textoExcel) {
        if (textoExcel == null || textoExcel.trim().isEmpty()) {
            return "";
        }

        String textoLimpio = textoExcel.trim().toLowerCase();

        return Arrays.stream(FiltrosEnum.values())
                .filter(filtro -> filtro.nombreEspanol.equalsIgnoreCase(textoLimpio))
                .map(FiltrosEnum::getValorIngles)
                .findFirst()
                .orElse(textoLimpio);
    }
}
