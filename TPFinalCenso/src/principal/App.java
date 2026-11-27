package principal;
import java.util.ArrayList;

import javax.swing.JFrame;
import modelo.SistemaCenso;
import visual.JPPrincipal;
import dao.daoComuna;
import modelo.Comuna;
import modelo.SituacionLaboral;
public class App {

	public static void main(String[] args) {
		ArrayList<Comuna> comunas = new ArrayList();
		SistemaCenso s = new SistemaCenso(comunas);
		JFrame marco = new JFrame();
		marco.setVisible(true);
		marco.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		marco.setBounds(100, 100, 792, 565);
		marco.setContentPane(new JPPrincipal(marco, s));
		marco.validate();
	}

}
	