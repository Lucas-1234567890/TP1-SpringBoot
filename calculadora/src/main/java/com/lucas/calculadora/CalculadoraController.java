package com.lucas.calculadora;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class CalculadoraController {

    // ➕ ADIÇÃO
    @RequestMapping(value = "/adicao", method = {RequestMethod.GET, RequestMethod.POST})
    public double adicao(@RequestParam double a, @RequestParam double b) {
        return a + b;
    }

    // ➖ SUBTRAÇÃO
    @RequestMapping(value = "/subtracao", method = {RequestMethod.GET, RequestMethod.POST})
    public double subtracao(@RequestParam double a, @RequestParam double b) {
        return a - b;
    }

    // ✖️ MULTIPLICAÇÃO
    @RequestMapping(value = "/multiplicacao", method = {RequestMethod.GET, RequestMethod.POST})
    public double multiplicacao(@RequestParam double a, @RequestParam double b) {
        return a * b;
    }

    // ➗ DIVISÃO
    @RequestMapping(value = "/divisao", method = {RequestMethod.GET, RequestMethod.POST})
    public double divisao(@RequestParam double a, @RequestParam double b) {
        if (b == 0) throw new ArithmeticException("Divisão por zero não permitida");
        return a / b;
    }

    // 🔢 EXPONENCIAÇÃO
    @RequestMapping(value = "/exponenciacao", method = {RequestMethod.GET, RequestMethod.POST})
    public double exponenciacao(@RequestParam double base, @RequestParam double expoente) {
        return Math.pow(base, expoente);
    }
}