import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class lab4_07 {

    static int n1, n2, ans;
    static int count = 1;
    static int score = 0;

    public static void main(String[] args) {

        JFrame win = new JFrame("Easy Math Quiz");
        win.setBounds(100, 100, 500, 300);
        win.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel subwin = new JPanel();
        subwin.setBackground(Color.cyan);

        JLabel label1 = new JLabel();
        JLabel labelOp = new JLabel();
        JLabel label2 = new JLabel();
        JLabel labelEq = new JLabel(" = ");
        JTextField ansBox = new JTextField(3);
        JButton b1 = new JButton("Check");
        JLabel labelResult = new JLabel();
        JLabel labelCount = new JLabel();

        Font f40 = new Font("Serif", Font.PLAIN, 40);
        label1.setFont(f40);
        labelOp.setFont(f40);
        label2.setFont(f40);
        labelEq.setFont(f40);
        ansBox.setFont(f40);
        labelResult.setFont(new Font("Serif", Font.PLAIN, 25));
        labelCount.setFont(new Font("Serif", Font.PLAIN, 20));

        subwin.add(labelCount);
        subwin.add(label1);
        subwin.add(labelOp);
        subwin.add(label2);
        subwin.add(labelEq);
        subwin.add(ansBox);
        subwin.add(b1);
        subwin.add(labelResult);

        win.add(subwin);
        win.setVisible(true);

        // สร้างโจทย์ข้อแรก
        generateQuestion(label1, labelOp, label2, labelCount);

        b1.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                try {
                    int userAns = Integer.parseInt(ansBox.getText());

                    if (userAns == ans) {
                        score++;
                        labelResult.setText("Correct!");
                    } else {
                        labelResult.setText("Wrong!");
                    }

                    count++;
                    ansBox.setText("");

                    if (count > 10) {
                        JOptionPane.showMessageDialog(
                                win,
                                "Your score = " + score + " / 10"
                        );
                        b1.setEnabled(false);
                    } else {
                        generateQuestion(label1, labelOp, label2, labelCount);
                    }

                } catch (NumberFormatException ex) {
                    labelResult.setText("Enter number!");
                }
            }
        });
    }

    // เมธอดสุ่มโจทย์
    static void generateQuestion(JLabel l1, JLabel lop, JLabel l2, JLabel lcount) {
        n1 = (int)(Math.random() * 10);
        n2 = (int)(Math.random() * 10);
        int op = (int)(Math.random() * 3);

        if (op == 0) {
            lop.setText(" + ");
            ans = n1 + n2;
        } else if (op == 1) {
            lop.setText(" - ");
            ans = n1 - n2;
        } else {
            lop.setText(" * ");
            ans = n1 * n2;
        }

        l1.setText("" + n1);
        l2.setText("" + n2);
        lcount.setText("Question " + count + "/10");
    }
}
