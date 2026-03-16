package Strategy;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//Strategy
		Comportamento normal = new ComportamentoNormal();
		Comportamento defensivo = new ComportamentoDefensivo();
		Comportamento agressivo = new ComportamentoAgressivo();
		Robo robo = new Robo();
		robo.setStrategy(agressivo);
		robo.mover();
		robo.mover();
		robo.setStrategy(normal);
		robo.mover();
		robo.mover();
		robo.setStrategy(defensivo);
		robo.mover();
		robo.mover();






	}

}
