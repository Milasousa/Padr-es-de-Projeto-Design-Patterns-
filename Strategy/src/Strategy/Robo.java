package Strategy;

public class Robo {
	private Comportamento comportamento;

	public Comportamento getStrategy() {
		return comportamento;
	}

	public void setStrategy(Comportamento comportamento) {
		this.comportamento = comportamento;
	}

	public void mover() {
		comportamento.mover();

	}

}
