package com.SistemaSalud;

import javax.swing.*;
import com.GET.GET;
import com.IMC.IMC;
import com.Paciente.Paciente;

import java.util.ArrayList;

public class SistemaSalud {
    private ArrayList<Paciente> pacientes = new ArrayList<>();

    public void iniciar() {
        String[] opciones = {"Calcular IMC", "Calcular GET", "Ver historial de cálculos", "Salir"};
        int opcion;

        do {
            opcion = JOptionPane.showOptionDialog(null, "Seleccione una opción", "Menú Principal",
                    JOptionPane.DEFAULT_OPTION, JOptionPane.INFORMATION_MESSAGE, null, opciones, opciones[0]);

            switch (opcion) {
                case 0 -> calcularIMC();
                case 1 -> calcularGET();
                case 2 -> mostrarHistorial();
            }
        } while (opcion != 3);
    }

    private void calcularIMC() {
        Paciente paciente = capturarDatosPaciente();
        IMC imc = new IMC(paciente);
        paciente.setImc(imc);  // Asociamos el IMC al paciente

        pacientes.add(paciente);

        JOptionPane.showMessageDialog(null, "Resultado IMC:\n" + imc, "Cálculo IMC", JOptionPane.INFORMATION_MESSAGE);
    }

    private void calcularGET() {
        Paciente paciente = capturarDatosPaciente();
        GET get = new GET(paciente);
        paciente.setGet(get);  // Asociamos el GET al paciente

        pacientes.add(paciente);

        JOptionPane.showMessageDialog(null, "Resultado GET:\n" + get, "Cálculo GET", JOptionPane.INFORMATION_MESSAGE);
    }

    private void mostrarHistorial() {
        StringBuilder historial = new StringBuilder("Historial de cálculos:\n");

        for (Paciente paciente : pacientes) {
            historial.append(paciente).append("\n");
            if (paciente.getImc() != null) {
                historial.append(paciente.getImc()).append("\n");
            }
            if (paciente.getGet() != null) {
                historial.append(paciente.getGet()).append("\n");
            }
            historial.append("\n");
        }

        JOptionPane.showMessageDialog(null, historial.toString(), "Historial de Pacientes", JOptionPane.INFORMATION_MESSAGE);
    }

    private Paciente capturarDatosPaciente() {
        String nombre = JOptionPane.showInputDialog("Nombre del paciente:");
        double peso = Double.parseDouble(JOptionPane.showInputDialog("Peso (kg):"));
        double estatura = Double.parseDouble(JOptionPane.showInputDialog("Estatura (m):"));
        int edad = Integer.parseInt(JOptionPane.showInputDialog("Edad:"));
        String sexo = JOptionPane.showInputDialog("Sexo (M/F):");

        return new Paciente(nombre, peso, estatura, edad, sexo);
    }

    public static void main(String[] args) {
        new SistemaSalud().iniciar();
    }
}
