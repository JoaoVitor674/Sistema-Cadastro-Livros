package Decorator;

/**
 *
 * @author vazjo
 */
public class MarcadorDecorator extends LivroDecorator {

    public MarcadorDecorator(LivroComponent livro) {
        super(livro);
    }

    @Override
    public String getDescricao() {
        return livro.getDescricao() + " + Marcador";
    }

    @Override
    public double getPrecoSimulado() {
        return livro.getPrecoSimulado() + 5;
    }
}
