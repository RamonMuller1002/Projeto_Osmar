import javax.swing.JOptionPane;

public class Principal {

    public static void main(String[] args) {
        double base, altura, area;
        base = Double.parseDouble(JOptionPane.showInputDialog("Digite a base: "));
        altura = Double.parseDouble(JOptionPane.showInputDialog("Digite a altura: "));
        area= (base*altura)/2;
        JOptionPane.showMessageDialog(null, "Area é: " + area);
    }
}
