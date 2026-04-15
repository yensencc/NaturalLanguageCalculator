package ai.calculator;

public class Main {
    public static void main(String[] args) {
        System.out.println("Welcome to the LangGraph4j AI Calculator!");
        // Stub: Integrate LangGraph4j and implement calculator logic
        Calculator calculator = new Calculator();
        String input = "Two plus two";
        String result = calculator.calculate(input);
        System.out.println("Input: " + input);
        System.out.println("Result: " + result);
    }
}

class Calculator {
    private final BasicModel model;

    public Calculator() {
        this.model = new BasicModel();
    }

    public String calculate(String expression) {
        // Delegate to BasicModel (LangGraph4j integration point)
        return model.evaluate(expression);
    }
}
