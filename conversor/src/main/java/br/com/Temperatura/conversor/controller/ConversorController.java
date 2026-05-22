package br.com.Temperatura.conversor.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.Temperatura.conversor.NumberConverter;
import br.com.Temperatura.conversor.TemperatureOperator;
import br.com.Temperatura.conversor.exceptions.UnsupportedTemperatureTargetException;

@RestController
@RequestMapping("/conversor")
public class ConversorController {

    private TemperatureOperator math = new TemperatureOperator();

    private void validarNumero(String valor) {
        if (!NumberConverter.isNumeric(valor)) {
            throw new UnsupportedTemperatureTargetException("A operação falhou: por favor, informe um valor numérico válido.");
        }
    }

    @GetMapping("/celsiusParaKelvin/{valor}")
    public Double celsiusParaKelvin(@PathVariable String valor) throws Exception {
        validarNumero(valor);
        return math.celsiusParaKelvin(NumberConverter.convertToDouble(valor));
    }

    @GetMapping("/celsiusParaFahrenheit/{valor}")
    public Double celsiusParaFahrenheit(@PathVariable String valor) throws Exception {
        validarNumero(valor);
        return math.celsiusParaFahrenheit(NumberConverter.convertToDouble(valor));
    }

    @GetMapping("/kelvinParaCelsius/{valor}")
    public Double kelvinParaCelsius(@PathVariable String valor) throws Exception {
        validarNumero(valor);
        return math.kelvinParaCelsius(NumberConverter.convertToDouble(valor));
    }

    @GetMapping("/kelvinParaFahrenheit/{valor}")
    public Double kelvinParaFahrenheit(@PathVariable String valor) throws Exception {
        validarNumero(valor);
        return math.kelvinParaFahrenheit(NumberConverter.convertToDouble(valor));
    }

    @GetMapping("/fahrenheitParaCelsius/{valor}")
    public Double fahrenheitParaCelsius(@PathVariable String valor) throws Exception {
        validarNumero(valor);
        return math.fahrenheitParaCelsius(NumberConverter.convertToDouble(valor));
    }

    @GetMapping("/fahrenheitParaKelvin/{valor}")
    public Double fahrenheitParaKelvin(@PathVariable String valor) throws Exception {
        validarNumero(valor);
        return math.fahrenheitParaKelvin(NumberConverter.convertToDouble(valor));
    }
}