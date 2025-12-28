package org.example.kankulatorjavafx;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.skin.CellSkinBase;

public class HelloController {
    private static final int Max_num = 7;
    private static final int Max_row = 15;
    @FXML
    private Label inputLabel;
    @FXML
    private Label resultLabel;
    private String firstNum = "";
    private String secondNum = "";
    private String operator = "";
    private boolean hasOperator = false;
    @FXML
    private void initialize() {
        inputLabel.setText("");
        resultLabel.setText("0");
    }

    @FXML
    public void Remove(ActionEvent actionEvent) {
        String currentText = inputLabel.getText();
        if (currentText.isEmpty()) {
            return;
        }
        if (currentText.contains(" ")) {
            String[] parts = currentText.split(" ");
            if (parts.length == 3) {
                secondNum = secondNum.substring(0, secondNum.length() - 1);
                if (secondNum.isEmpty()) {
                    inputLabel.setText(parts[0] + " " + parts[1]);
                }else {
                    inputLabel.setText(parts[0] + " " + parts[1] + " " + secondNum);
                }
            } else if (parts.length == 2) {
                operator = "";
                hasOperator = false;
                inputLabel.setText(firstNum);
            }
        }else {
            firstNum = firstNum.substring(0, firstNum.length() - 1);
            inputLabel.setText(firstNum);
        }
    }

    @FXML
    public void Delete(ActionEvent actionEvent) {
        clearAll();
        resultLabel.setText("0");
    }
    private void clearAll() {
        firstNum = "";
        secondNum = "";
        operator = "";
        hasOperator = false;
        inputLabel.setText("");
    }
    private void clearForNext() {
        firstNum = "";
        secondNum = "";
        operator = "";
        hasOperator = false;
        inputLabel.setText("");
    }


    @FXML
    public void Precentages(ActionEvent actionEvent) {
        if (firstNum.isEmpty()) {
            return;
        }
    try {
        double num = Double.parseDouble(firstNum);
        double percent = num / 100;
        String str = String.valueOf(percent);
        int dotIndex = str.indexOf('.');
        String integerPart;
        String resultStr;
        if (dotIndex != -1) {
            integerPart = str.substring(0, dotIndex);
        } else {
            integerPart = str;
        }
        if (integerPart.startsWith("-")) {
            integerPart = integerPart.substring(1);
        }
        if (integerPart.length() >= 8) {
            resultStr = String.format("%.2E", percent).replace("E", "E+");
        } else {
            resultStr = String.valueOf(percent);
            if (percent == (int) percent) {
                resultStr = String.valueOf((int) percent);
            }
        }
        resultLabel.setText(resultStr);
        firstNum = String.valueOf(percent);
        inputLabel.setText(firstNum);

    } catch (Exception e) {
        resultLabel.setText("Ошибка");
    }
    }

    @FXML
    public void Share(ActionEvent actionEvent) {
        if (!firstNum.isEmpty() && !hasOperator) {
            operator = "/";
            hasOperator = true;
            inputLabel.setText(firstNum + " " + operator);
        }
    }

    @FXML
    private void handleNumber(ActionEvent event) {
        String num = ((Button) event.getSource()).getText();
        if (!resultLabel.getText().equals("0") && !hasOperator) {
            clearAll();
            resultLabel.setText("0");
        }
        if (!hasOperator) {
            if (firstNum.length() < 7) {
                firstNum += num;
                inputLabel.setText(firstNum);
            }
        } else {
            if (secondNum.length() < 7) {
                secondNum += num;
                inputLabel.setText(firstNum + " " + operator + " " + secondNum);
            }
        }
    }

    @FXML
    public void Multiply(ActionEvent actionEvent) {
        if (!firstNum.isEmpty() && !hasOperator) {
            operator = "*";
            hasOperator = true;
            inputLabel.setText(firstNum + " " + operator);
        }
    }
    @FXML
    public void Minus(ActionEvent actionEvent) {
        if (!firstNum.isEmpty() && !hasOperator) {
            operator = "-";
            hasOperator = true;
            inputLabel.setText(firstNum + " " + operator);
        }
    }
    @FXML
    public void Plus(ActionEvent actionEvent) {
        if (!firstNum.isEmpty() && !hasOperator) {
            operator = "+";
            hasOperator = true;
            inputLabel.setText(firstNum + " " + operator);
        }
    }
    @FXML
    public void PlusMinus(ActionEvent actionEvent) {
        if (!resultLabel.getText().equals("0") && !resultLabel.getText().isEmpty()) {
            String result = resultLabel.getText();
            if (result.startsWith("-")) {
                result = result.substring(1);
            } else {
                result = "-" + result;
            }
            resultLabel.setText(result);
            firstNum = result;
            return;
        }
        if (!hasOperator && !firstNum.isEmpty()) {
            if (firstNum.startsWith("-")) {
                firstNum = firstNum.substring(1);
            } else if (!firstNum.equals("0")) {
                firstNum = "-" + firstNum;
            }
            inputLabel.setText(firstNum);
        } else if (!hasOperator && !secondNum.isEmpty()) {
            if (secondNum.startsWith("-")) {
                secondNum = secondNum.substring(1);
            } else {
                firstNum = "-" + firstNum;
            }
            inputLabel.setText(firstNum + " " + operator + " " + operator + " " + secondNum);
        }
    }

    @FXML
    public void Point(ActionEvent actionEvent) {
        if (!hasOperator && !firstNum.contains(".")) {
            firstNum += firstNum.isEmpty() ? "0." : ".";
            inputLabel.setText(firstNum);
        }
        if (hasOperator && !secondNum.contains(".")) {
            secondNum += secondNum.isEmpty() ? "0." : ".";
            inputLabel.setText(firstNum + " " + operator + " " + secondNum);
        }
    }

    @FXML
    public void Equally(ActionEvent actionEvent) {
        if (firstNum.isEmpty() || operator.isEmpty() || secondNum.isEmpty()) {
            return;
        }
        try {
            double num1 = Double.parseDouble(firstNum);
            double num2 = Double.parseDouble(secondNum);
            double result = 0;
            if (operator.equals("+")){
                result = num1 + num2;
            } else if (operator.equals("-")) {
                result = num1 - num2;
            }else if (operator.equals("*")) {
                result = num1 * num2;
            }else if (operator.equals("/")) {
                result = num1 - num2;
                if (num2 == 0) {
                    resultLabel.setText("ошибка делить на 0 нельзя");
                    clearAll();
                    return;
                }
                result = num1 / num2;
            }
            String resultStr;
            String str = String.valueOf(result);
            int dotIndex = str.indexOf('.');
            String integerPart;
            if (dotIndex != -1) {
                integerPart = str.substring(0, dotIndex);
            } else {
                integerPart = str;
            }
            if (integerPart.startsWith("-")) {
                integerPart = integerPart.substring(1);
            }
            if (integerPart.length() >= 8) {
                resultStr = String.format("%.2E", result).replace("E", "E+");
            } else {
                resultStr = String.valueOf(result);
                if (result == (int) result) {
                    resultStr = String.valueOf((int) result);
                }
            }
            resultLabel.setText(resultStr);
            clearForNext();
        } catch (Exception e) {
            resultLabel.setText("Ошибка");
            clearAll();
        }
    }


    @FXML
    public void Exit(ActionEvent actionEvent) {
System.exit(0);
    }
}

