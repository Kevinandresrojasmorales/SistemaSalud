package com.GET;

import com.Paciente.Paciente;

public class GET {
    private double resultado;

    public GET(Paciente paciente) {
        this.resultado = calcularGET(paciente);
    }

    private double calcularGET(Paciente paciente) {
        double tasaBasal;
        if (paciente.getSexo().equalsIgnoreCase("M")) {
            tasaBasal = 10 * paciente.getPeso() + 6.25 * (paciente.getEstatura() * 100) - 5 * paciente.getEdad() + 5;
        } else {
            tasaBasal = 10 * paciente.getPeso() + 6.25 * (paciente.getEstatura() * 100) - 5 * paciente.getEdad() - 161;
        }
        return tasaBasal * 1.55; // Nivel de actividad moderada.
    }

    public double getResultado() {
        return resultado;
    }

    @Override
    public String toString() {
        return "GET: " + resultado + " kcal/día";
    }
}
