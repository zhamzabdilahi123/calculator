import javax.swing.*;
import java.awt.*;
import java.awt.geom.RoundRectangle2D;

public class Calculator1 extends JFrame {

    private JTextField display;
    private double firstNumber = 0;
    private String operator = "";
    private boolean newNumber = true;

    Color pink = new Color(255, 20, 147);
    Color lightPink = new Color(255, 160, 220);
    Color black = new Color(15, 5, 25);

    public Calculator1() {

        setTitle("Liquid Glass Calculator");
        setSize(390, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        GlassPanel main = new GlassPanel();
        main.setLayout(new BorderLayout(12, 15));
        main.setBorder(
            BorderFactory.createEmptyBorder(20, 18, 20, 18)
        );

        JLabel title = new JLabel("✦  Calculator");
        title.setFont(new Font("Arial", Font.BOLD, 23));
        title.setForeground(lightPink);
        title.setHorizontalAlignment(JLabel.CENTER);

        main.add(title, BorderLayout.NORTH);

        display = new JTextField("0");
        display.setEditable(false);
        display.setHorizontalAlignment(JTextField.RIGHT);
        display.setFont(new Font("Arial", Font.BOLD, 42));
        display.setForeground(lightPink);
        display.setOpaque(false);
        display.setBorder(
            BorderFactory.createEmptyBorder(20, 12, 20, 12)
        );

        JPanel displayPanel = new GlassPanel();
        displayPanel.setLayout(new BorderLayout());
        displayPanel.setBorder(
            BorderFactory.createEmptyBorder(15, 10, 15, 10)
        );
        displayPanel.add(display, BorderLayout.CENTER);

        JPanel center = new JPanel(new BorderLayout(0, 15));
        center.setOpaque(false);
        center.add(displayPanel, BorderLayout.NORTH);

        JPanel buttons = new JPanel(new GridLayout(5, 4, 10, 10));
        buttons.setOpaque(false);

        String[] keys = {
            "AC", "+/-", "%", "÷",
            "7", "8", "9", "×",
            "4", "5", "6", "-",
            "1", "2", "3", "+",
            "0", ".", "⌫", "="
        };

        for (String key : keys) {

            boolean pinkButton =
                key.equals("÷") || key.equals("×") ||
                key.equals("-") || key.equals("+") ||
                key.equals("=");

            GlassButton button = new GlassButton(key, pinkButton);

            button.addActionListener(e -> calculate(key));

            buttons.add(button);
        }

        center.add(buttons, BorderLayout.CENTER);
        main.add(center, BorderLayout.CENTER);

        add(main);
    }

    class GlassPanel extends JPanel {

        GlassPanel() {
            setOpaque(false);
        }

        @Override
        protected void paintComponent(Graphics g) {

            super.paintComponent(g);

            Graphics2D g2 = (Graphics2D) g.create();

            g2.setRenderingHint(
                RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON
            );

            GradientPaint background = new GradientPaint(
                0, 0, new Color(75, 15, 65),
                getWidth(), getHeight(), black
            );

            g2.setPaint(background);

            g2.fillRoundRect(
                0, 0, getWidth(), getHeight(), 35, 35
            );

            g2.setColor(new Color(255, 100, 200, 35));
            g2.fillRoundRect(
                3, 3, getWidth()-6, getHeight()-6, 35, 35
            );

            g2.setColor(new Color(255, 150, 220, 130));
            g2.setStroke(new BasicStroke(1.5f));

            g2.drawRoundRect(
                1, 1, getWidth()-3, getHeight()-3, 35, 35
            );

            g2.dispose();
        }
    }

    class GlassButton extends JButton {

        private boolean pinkButton;

        GlassButton(String text, boolean pinkButton) {

            super(text);

            this.pinkButton = pinkButton;

            setFont(new Font("Arial", Font.BOLD, 23));
            setForeground(lightPink);
            setFocusPainted(false);
            setBorderPainted(false);
            setContentAreaFilled(false);
            setOpaque(false);
            setCursor(new Cursor(Cursor.HAND_CURSOR));
        }

        @Override
        protected void paintComponent(Graphics g) {

            Graphics2D g2 = (Graphics2D) g.create();

            g2.setRenderingHint(
                RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON
            );

            int w = getWidth();
            int h = getHeight();

            GradientPaint gradient;

            if (pinkButton) {

                gradient = new GradientPaint(
                    0, 0, new Color(255, 100, 190, 240),
                    0, h, new Color(210, 0, 110, 220)
                );

            } else {

                gradient = new GradientPaint(
                    0, 0, new Color(150, 90, 160, 100),
                    0, h, new Color(30, 15, 45, 210)
                );
            }

            g2.setPaint(gradient);

            g2.fillRoundRect(
                1, 1, w-3, h-3, 35, 35
            );

            // Glass reflection

            g2.setColor(new Color(255, 255, 255, 35));

            g2.fillRoundRect(
                4, 4, w-10, h/3, 30, 30
            );

            // Glass border

            g2.setColor(new Color(255, 170, 230, 170));
            g2.setStroke(new BasicStroke(1.5f));

            g2.drawRoundRect(
                1, 1, w-3, h-3, 35, 35
            );

            g2.dispose();

            super.paintComponent(g);
        }
    }

    private void calculate(String key) {

        String current = display.getText();

        try {

            if (key.matches("[0-9]")) {

                if (newNumber || current.equals("0")
                        || current.equals("Error")) {

                    display.setText(key);
                    newNumber = false;

                } else {

                    display.setText(current + key);
                }

            } else if (key.equals(".")) {

                if (newNumber) {

                    display.setText("0.");
                    newNumber = false;

                } else if (!current.contains(".")) {

                    display.setText(current + ".");
                }

            } else if (key.equals("AC")) {

                display.setText("0");
                firstNumber = 0;
                operator = "";
                newNumber = true;

            } else if (key.equals("+/-")) {

                double n = Double.parseDouble(current);
                display.setText(format(-n));

            } else if (key.equals("%")) {

                double n = Double.parseDouble(current);
                display.setText(format(n / 100));

            } else if (key.equals("⌫")) {

                if (current.length() > 1) {

                    display.setText(
                        current.substring(0, current.length()-1)
                    );

                } else {

                    display.setText("0");
                    newNumber = true;
                }

            } else if (key.equals("+") || key.equals("-")
                    || key.equals("×") || key.equals("÷")) {

                if (!operator.isEmpty() && !newNumber) {
                    performCalculation();
                }

                firstNumber = Double.parseDouble(display.getText());
                operator = key;
                newNumber = true;

            } else if (key.equals("=")) {

                if (!operator.isEmpty()) {

                    performCalculation();
                    operator = "";
                    newNumber = true;
                }
            }

        } catch (ArithmeticException ex) {

            display.setText("Error");
            operator = "";
            newNumber = true;

        } catch (NumberFormatException ex) {

            display.setText("Error");
            operator = "";
            newNumber = true;
        }
    }

    private void performCalculation() {

        double secondNumber =
            Double.parseDouble(display.getText());

        double result = 0;

        switch (operator) {

            case "+":
                result = firstNumber + secondNumber;
                break;

            case "-":
                result = firstNumber - secondNumber;
                break;

            case "×":
                result = firstNumber * secondNumber;
                break;

            case "÷":

                if (secondNumber == 0) {
                    throw new ArithmeticException();
                }

                result = firstNumber / secondNumber;
                break;
        }

        display.setText(format(result));
    }

    private String format(double number) {

        if (number == (long) number) {
            return String.valueOf((long) number);
        }

        return String.valueOf(number);
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            new Calculator1().setVisible(true);
        });
    }
}