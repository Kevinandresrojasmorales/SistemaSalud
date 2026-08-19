package com.IMC;

import com.Paciente.Paciente;

public class IMC {
    private double resultado;
    private String categoria;

    public IMC(Paciente paciente) {
        this.resultado = calcularIMC(paciente.getPeso(), paciente.getEstatura());
        this.categoria = clasificarIMC(resultado);
    }

    private double calcularIMC(double peso, double estatura) {
        return peso / (estatura * estatura);
    }

    private String clasificarIMC(double imc) {
        if (imc < 18.5) return "Bajo peso";
        if (imc < 24.9) return "Peso normal";
        if (imc < 29.9) return "Sobrepeso";
        return "Obesidad";
    }

    public String getCategoria() {
        return categoria;
    }

    public double getResultado() {
        return resultado;
    }

    @Override
    public String toString() {
        // Limitar el número de decimales a 4 utilizando String.format
        return "IMC: " + String.format("%.4f", resultado) + " (" + categoria + ")";
    }
}
