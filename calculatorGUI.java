

import javax.swing.*;
import java.awt.event.*;

public class calculatorGUI {

    static void addNumberAction(JButton button, JTextField display, String number) {
        button.addActionListener(e ->
            display.setText(display.getText() + number)
        );
    }

    public static void main(String[] args) {

        JFrame frame = new JFrame("Calculator");
        frame.setSize(300, 420);
        frame.setLayout(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JTextField display = new JTextField();
        display.setBounds(20, 20, 240, 40);
        frame.add(display);

        final double[] firstNumber = new double[1];
        final char[] operator = new char[1];

        // Number Buttons
        JButton btn1 = new JButton("1");
        JButton btn2 = new JButton("2");
        JButton btn3 = new JButton("3");
        JButton btn4 = new JButton("4");
        JButton btn5 = new JButton("5");
        JButton btn6 = new JButton("6");
        JButton btn7 = new JButton("7");
        JButton btn8 = new JButton("8");
        JButton btn9 = new JButton("9");
        JButton btn0 = new JButton("0");

        btn7.setBounds(20, 80, 50, 40);
        btn8.setBounds(80, 80, 50, 40);
        btn9.setBounds(140, 80, 50, 40);

        btn4.setBounds(20, 130, 50, 40);
        btn5.setBounds(80, 130, 50, 40);
        btn6.setBounds(140, 130, 50, 40);

        btn1.setBounds(20, 180, 50, 40);
        btn2.setBounds(80, 180, 50, 40);
        btn3.setBounds(140, 180, 50, 40);

        btn0.setBounds(20, 230, 170, 40);

        frame.add(btn0); frame.add(btn1); frame.add(btn2); frame.add(btn3);
        frame.add(btn4); frame.add(btn5); frame.add(btn6);
        frame.add(btn7); frame.add(btn8); frame.add(btn9);

        addNumberAction(btn0, display, "0");
        addNumberAction(btn1, display, "1");
        addNumberAction(btn2, display, "2");
        addNumberAction(btn3, display, "3");
        addNumberAction(btn4, display, "4");
        addNumberAction(btn5, display, "5");
        addNumberAction(btn6, display, "6");
        addNumberAction(btn7, display, "7");
        addNumberAction(btn8, display, "8");
        addNumberAction(btn9, display, "9");

        // Operator Buttons
        JButton btnPlus = new JButton("+");
        JButton btnMinus = new JButton("-");
        JButton btnMultiply = new JButton("×");
        JButton btnDivide = new JButton("÷");
        JButton btnEquals = new JButton("=");

        btnPlus.setBounds(200, 80, 50, 40);
        btnMinus.setBounds(200, 130, 50, 40);
        btnMultiply.setBounds(200, 180, 50, 40);
        btnDivide.setBounds(200, 230, 50, 40);
        btnEquals.setBounds(200, 280, 50, 40);

        frame.add(btnPlus);
        frame.add(btnMinus);
        frame.add(btnMultiply);
        frame.add(btnDivide);
        frame.add(btnEquals);

        ActionListener operatorListener = e -> {
            if (display.getText().isEmpty()) return;
            firstNumber[0] = Double.parseDouble(display.getText());
            operator[0] = ((JButton)e.getSource()).getText().charAt(0);
            display.setText("");
        };

        btnPlus.addActionListener(operatorListener);
        btnMinus.addActionListener(operatorListener);
        btnMultiply.addActionListener(operatorListener);
        btnDivide.addActionListener(operatorListener);

        btnEquals.addActionListener(e -> {
            if (display.getText().isEmpty()) return;

            double secondNumber = Double.parseDouble(display.getText());
            double result = 0;

            switch (operator[0]) {
                case '+': result = firstNumber[0] + secondNumber; break;
                case '-': result = firstNumber[0] - secondNumber; break;
                case '×': result = firstNumber[0] * secondNumber; break;
                case '÷': result = secondNumber != 0 ? firstNumber[0] / secondNumber : 0; break;
            }

            display.setText(String.valueOf(result));
        });

        frame.setVisible(true); // ✅ LAST LINE
    }
}
