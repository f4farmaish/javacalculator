import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import javax.script.ScriptEngineManager;
import javax.script.ScriptEngine;
import javax.script.ScriptException;

public class Main extends JFrame implements ActionListener {

    JTextField display;
    JButton[] numButtons = new JButton[10];
    JButton addBtn, subBtn, mulBtn, divBtn, eqBtn, clrBtn, dotBtn;

    public  Main() {
        setTitle("Multi-Argument Calculator");
        setSize(400, 500);
        setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Display
        display = new JTextField();
        display.setBounds(30, 20, 320, 50);
        display.setEditable(false);
        add(display);

        // Number buttons
        for (int i = 0; i <= 9; i++) {
            numButtons[i] = new JButton(String.valueOf(i));
            numButtons[i].addActionListener(this);
        }

        int x = 30, y = 90;
        int num = 1;
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 3; col++) {
                numButtons[num].setBounds(x + col * 80, y + row * 60, 60, 50);
                add(numButtons[num]);
                num++;
            }
        }

        // Zero button
        numButtons[0].setBounds(110, 270, 60, 50);
        add(numButtons[0]);

        // Dot button
        dotBtn = new JButton(".");
        dotBtn.setBounds(30, 270, 60, 50);
        dotBtn.addActionListener(this);
        add(dotBtn);

        // Operator buttons
        addBtn = new JButton("+");
        subBtn = new JButton("-");
        mulBtn = new JButton("*");
        divBtn = new JButton("/");
        eqBtn  = new JButton("=");
        clrBtn = new JButton("C");

        JButton[] ops = {addBtn, subBtn, mulBtn, divBtn, eqBtn, clrBtn};
        for (JButton b : ops) {
            b.addActionListener(this);
        }

        addBtn.setBounds(260, 90, 60, 50);
        subBtn.setBounds(260, 150, 60, 50);
        mulBtn.setBounds(260, 210, 60, 50);
        divBtn.setBounds(260, 270, 60, 50);
        eqBtn.setBounds(190, 270, 60, 50);
        clrBtn.setBounds(190, 210, 60, 50);

        add(addBtn); add(subBtn); add(mulBtn); add(divBtn); add(eqBtn); add(clrBtn);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        // Number buttons and dot
        for (int i = 0; i <= 9; i++) {
            if (e.getSource() == numButtons[i]) {
                display.setText(display.getText() + i);
                return;
            }
        }
        if (e.getSource() == dotBtn) {
            display.setText(display.getText() + ".");
        }

        // Operators
        if (e.getSource() == addBtn) display.setText(display.getText() + "+");
        if (e.getSource() == subBtn) display.setText(display.getText() + "-");
        if (e.getSource() == mulBtn) display.setText(display.getText() + "*");
        if (e.getSource() == divBtn) display.setText(display.getText() + "/");

        // Clear
        if (e.getSource() == clrBtn) display.setText("");

        // Equal (=) → evaluate expression
        if (e.getSource() == eqBtn) {
            String expr = display.getText();
            ScriptEngine engine = new ScriptEngineManager().getEngineByName("JavaScript");
            try {
                Object result = engine.eval(expr);
                display.setText(result.toString());
            } catch (ScriptException ex) {
                display.setText("Error");
            }
        }
    }

    public static void main(String[] args) {
        new Main();
    }
}
