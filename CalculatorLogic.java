/**
 * Holds the calculator's state and does all the calculations.
 * It knows nothing about the GUI.
 */
public class CalculatorLogic {

    private double firstNumber = 0;
    private String operator = "";
    private boolean startNew = true;
    private String display = "0";

    public String getDisplay() {
        return display;
    }

    public void pressDigit(String digit) {
        if (startNew || display.equals("0")) {
            display = digit;
            startNew = false;
        } else {
            display = display + digit;
        }
    }

    public void pressOperator(String op) {
        if (!operator.isEmpty() && !startNew) {
            // chained operation, e.g. 5 + 3 + ...
            calculate(readDisplay());
        }
        firstNumber = readDisplay();
        operator = op;
        startNew = true;
    }

    public void pressEquals() {
        if (!operator.isEmpty()) {
            calculate(readDisplay());
            operator = "";
            startNew = true;
        }
    }

    public void clear() {
        display = "0";
        firstNumber = 0;
        operator = "";
        startNew = true;
    }

    private double readDisplay() {
        try {
            return Double.parseDouble(display);
        } catch (NumberFormatException ex) {
            return 0;
        }
    }

    private void calculate(double second) {
        double result;
        switch (operator) {
            case "+":
                result = firstNumber + second;
                break;
            case "-":
                result = firstNumber - second;
                break;
            case "*":
                result = firstNumber * second;
                break;
            case "/":
                if (second == 0) {
                    display = "Error";
                    operator = "";
                    firstNumber = 0;
                    startNew = true;
                    return;
                }
                result = firstNumber / second;
                break;
            default:
                return;
        }
        display = format(result);
        firstNumber = result;
    }

    // Show 8 instead of 8.0
    private String format(double value) {
        if (value == (long) value && Math.abs(value) < 1e15) {
            return String.valueOf((long) value);
        }
        return String.valueOf(value);
    }
}
