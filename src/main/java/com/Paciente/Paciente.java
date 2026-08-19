package com.Paciente;

import com.IMC.IMC;
import com.GET.GET;

public class Paciente {
    private String nombre;
    private double peso;
    private double estatura;
    private int edad;
    private String sexo;
    private IMC imc;
    private GET get;

    public Paciente(String nombre, double peso, double estatura, int edad, String sexo) {
        this.nombre = nombre;
        this.peso = peso;
        this.estatura = estatura;
        this.edad = edad;
        this.sexo = sexo;
    }

    // Métodos getters
    public String getNombre() {
        return nombre;
    }

    public double getPeso() {
        return peso;
    }

    public double getEstatura() {
        return estatura;
    }

    public int getEdad() {
        return edad;
    }

    public String getSexo() {
        return sexo;
    }

    public IMC getImc() {
        return imc;
    }

    public GET getGet() {
        return get;
    }

    // Métodos setters para IMC y GET
    public void setImc(IMC imc) {
        this.imc = imc;
    }

    public void setGet(GET get) {
        this.get = get;
    }

    @Override
    public String toString() {
        return "Nombre: " + nombre + ", Peso: " + peso + " kg, Estatura: " + estatura + " m, Edad: " + edad + " años, Sexo: " + sexo;
    }
}
