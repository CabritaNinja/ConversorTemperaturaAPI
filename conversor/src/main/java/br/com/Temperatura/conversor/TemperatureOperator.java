package br.com.Temperatura.conversor;

public class TemperatureOperator {
    
    public Double celsiusParaKelvin(Double c) {
        return c + 273.15;
    }
    
    public Double celsiusParaFahrenheit(Double c) {
        return (c * 9/5) + 32;
    }
    
    public Double kelvinParaCelsius(Double k) {
        return k - 273.15;
    }
    
    public Double kelvinParaFahrenheit(Double k) {
        return (k - 273.15) * 9/5 + 32;
    }
    
    public Double fahrenheitParaCelsius(Double f) {
        return (f - 32) * 5/9;
    }
    
    public Double fahrenheitParaKelvin(Double f) {
        return (f - 32) * 5/9 + 273.15;
    }
}