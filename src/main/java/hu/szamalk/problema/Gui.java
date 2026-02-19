package hu.szamalk.problema;

import javax.swing.*;
import java.awt.*;

public class Gui extends JFrame {

    public Gui() {
        setTitle("Óra adatfelvétel");
        setSize(500, 600);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new FlowLayout());

        // 1. JLabel
        JLabel labelNev = new JLabel("Óra neve:");
        add(labelNev);

        // 2. JTextField
        JTextField txtNev = new JTextField(20);
        add(txtNev);

        // 3. JLabel
        JLabel labelHely = new JLabel("Helyszín:");
        add(labelHely);

        // 4. JComboBox
        JComboBox<String> comboHely = new JComboBox<>(new String[]{
                "B202", "C103", "Földszint 12", "Labor 1"
        });
        add(comboHely);

        // 5. JLabel
        JLabel labelOra = new JLabel("Kezdési óra:");
        add(labelOra);

        // 6. JSlider
        JSlider sliderOra = new JSlider(0, 20, 8);
        sliderOra.setMajorTickSpacing(5);
        sliderOra.setMinorTickSpacing(1);
        sliderOra.setPaintTicks(true);
        sliderOra.setPaintLabels(true);
        add(sliderOra);

        // 7. JLabel
        JLabel labelIdo = new JLabel("Időtartam (perc):");
        add(labelIdo);

        // 8. JTextField
        JTextField txtIdotartam = new JTextField(5);
        add(txtIdotartam);

        // 9. JCheckBox
        JCheckBox chkOnline = new JCheckBox("Online óra?");
        add(chkOnline);

        // 10. JRadioButton + ButtonGroup
        JRadioButton r1 = new JRadioButton("Elmélet");
        JRadioButton r2 = new JRadioButton("Gyakorlat");
        ButtonGroup bg = new ButtonGroup();
        bg.add(r1);
        bg.add(r2);
        add(r1);
        add(r2);

        // 11. JList
        JList<String> listaTanar = new JList<>(new String[]{
                "Kiss Béla", "Nagy Anna", "Szabó Emese", "Tóth László"
        });
        add(new JScrollPane(listaTanar)); // 12. JScrollPane

        // 13. JTextArea + ScrollPane
        JTextArea txtEredmeny = new JTextArea(5, 30);
        add(new JScrollPane(txtEredmeny));

        // 14. JButton
        JButton btnMentes = new JButton("Óra létrehozása");
        add(btnMentes);

        // --- Gomb esemény ---
        btnMentes.addActionListener(evt -> {
            try {
                String nev = txtNev.getText();
                String hely = comboHely.getSelectedItem().toString();
                int kezdes = sliderOra.getValue();
                int ido = Integer.parseInt(txtIdotartam.getText());

                Ora ora = new Ora(nev, hely, kezdes, ido);
                txtEredmeny.setText(ora.toString());

            } catch (Exception ex) {
                txtEredmeny.setText("Hiba: " + ex.getMessage());
            }
        });

        setVisible(true);
    }

    public static void main(String[] args) {
        new Gui();
    }
}