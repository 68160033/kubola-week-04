import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class lab4_08 {

    public static void main(String[] args) {

        JFrame win = new JFrame("BMI Calculator");
        win.setSize(400, 300);
        win.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(5, 2, 10, 10));

        JLabel lbWeight = new JLabel("Weight (kg):");
        JTextField tfWeight = new JTextField();

        JLabel lbHeight = new JLabel("Height (cm):");
        JTextField tfHeight = new JTextField();

        JButton btnCal = new JButton("Calculate BMI");

        JLabel lbBMI = new JLabel("BMI = ");
        JLabel lbResult = new JLabel("Result = ");

        panel.add(lbWeight);
        panel.add(tfWeight);
        panel.add(lbHeight);
        panel.add(tfHeight);
        panel.add(btnCal);
        panel.add(new JLabel()); // ช่องว่าง
        panel.add(lbBMI);
        panel.add(lbResult);

        win.add(panel);
        win.setVisible(true);

        btnCal.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    double weight = Double.parseDouble(tfWeight.getText());
                    double heightCm = Double.parseDouble(tfHeight.getText());
                    double heightM = heightCm / 100;

                    double bmi = weight / (heightM * heightM);

                    lbBMI.setText(String.format("BMI = %.2f", bmi));

                    if (bmi < 18.5) {
                        lbResult.setText("Result = Underweight");
                    } else if (bmi < 23) {
                        lbResult.setText("Result = Normal");
                    } else if (bmi < 25) {
                        lbResult.setText("Result = Overweight");
                    } else if (bmi < 30) {
                        lbResult.setText("Result = Obese");
                    } else {
                        lbResult.setText("Result = Extremely Obese");
                    }

                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(win, "Please enter valid numbers");
                }
            }
        });
    }
}

