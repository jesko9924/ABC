package com.example.demojson.Controller;

import com.example.demojson.Entity.Calculator;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class CauculatorController {
    @GetMapping("/cal")
    public String cal() {
        return "calculator";
    }

    @PostMapping("/calculate")
    public String calculate(Calculator calculator, Model model) {
        double result = 0;
        String errorMsg = null;

        try {
            switch (calculator.getOperator()) {
                case "+":
                    result = calculator.getNum1() + calculator.getNum2();
                    break;
                case "-":
                    result = calculator.getNum1() - calculator.getNum2();
                    break;
                case "*":
                    result = calculator.getNum1() * calculator.getNum2();
                    break;
                case "/":
                    // 处理除数为 0 的情况
                    if (calculator.getNum2() == 0) {
                        errorMsg = "错误：除数不能为 0！";
                        break;
                    }
                    result = calculator.getNum1() / calculator.getNum2();
                    break;
                default:
                    errorMsg = "错误：不支持的运算符号！";
            }
        } catch (Exception e) {
            errorMsg = "错误：输入数据格式不正确！";
        }
        model.addAttribute("num1", calculator.getNum1());
        model.addAttribute("num2", calculator.getNum2());
        model.addAttribute("operator", calculator.getOperator());
        model.addAttribute("result", result);
        model.addAttribute("errorMsg", errorMsg);
        return "calculator";
    }
}