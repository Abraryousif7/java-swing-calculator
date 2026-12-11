import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;

/**
 * The calculator window (hand-coded Swing, no drag and drop).
 * Layout follows the sketch: display on top, then a 4x4 grid of buttons.
 */
public class CalculatorUI extends JFrame implements ActionListener {

    private final JTextField display;
    private final CalculatorLogic logic = new CalculatorLogic();

    // Order matches the sketch, row by row
    private final String[] labels = {
            "1", "2", "3", "Clear",
            "4", "5", "6", "=",
            "7", "8", "9", "0",
            "+", "-", "*", "/"
    };

    public CalculatorUI() {
        setTitle("Calculator");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(5, 5));

        // Display
        display = new JTextField(logic.getDisplay());
        display.setEditable(false);
        display.setHorizontalAlignment(JTextField.RIGHT);
        display.setFont(new Font("Arial", Font.BOLD, 28));
        display.setPreferredSize(new Dimension(300, 70));
        add(display, BorderLayout.NORTH);

        // Buttons panel
        JPanel buttonPanel = new JPanel(new GridLayout(4, 4, 5, 5));
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));

        for (String label : labels) {
            JButton button = new JButton(label);
            button.setFont(new Font("Arial", Font.BOLD, 20));
            button.addActionListener(this);
            buttonPanel.add(button);
        }
        add(buttonPanel, BorderLayout.CENTER);

        setSize(320, 400);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String cmd = e.getActionCommand();

        if (cmd.length() == 1 && Character.isDigit(cmd.charAt(0))) {
            logic.pressDigit(cmd);
        } else if (cmd.equals("Clear")) {
            logic.clear();
        } else if (cmd.equals("=")) {
            logic.pressEquals();
        } else {
            logic.pressOperator(cmd);
        }

        display.setText(logic.getDisplay());
    }
}
