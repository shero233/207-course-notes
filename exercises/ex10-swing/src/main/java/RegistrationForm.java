import java.awt.FlowLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;
import javax.swing.BoxLayout;

/**
 * Exercise (Chapter 4: GUIs with Swing) — matching a layout.
 *
 * Press ▶ on {@code main} to open the window. Right now every component is
 * crammed into a single row. Rearrange the components in {@link #buildForm()} —
 * using nested panels and layout managers (see 4.2) — so the window matches the
 * target screenshot in the notes: the two labelled text fields stacked
 * vertically, with the "Submit" and "Cancel" buttons centred in a row beneath
 * them.
 *
 * There is no automated test for this exercise: you check it by running it and
 * comparing with the picture. See "4.5 Testing UI code" for why UI layout is
 * usually verified by eye rather than by a test.
 *
 * Relevant reading: 4.1 Creating and showing a window, 4.2 Java Swing visual
 * components.
 */
public static JPanel buildForm() {

  JPanel panel = new JPanel();
  panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

  // First name row
  JPanel firstNamePanel = new JPanel(new FlowLayout());
  firstNamePanel.add(new JLabel("First name:"));
  firstNamePanel.add(new JTextField(12));

  // Last name row
  JPanel lastNamePanel = new JPanel(new FlowLayout());
  lastNamePanel.add(new JLabel("Last name:"));
  lastNamePanel.add(new JTextField(12));

  // Button row
  JPanel buttonPanel = new JPanel(new FlowLayout());
  buttonPanel.add(new JButton("Submit"));
  buttonPanel.add(new JButton("Cancel"));

  // Add all rows to the main panel
  panel.add(firstNamePanel);
  panel.add(lastNamePanel);
  panel.add(buttonPanel);

  return panel;
}