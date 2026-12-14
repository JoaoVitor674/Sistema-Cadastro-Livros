package Decorator;

/**
 *
 * @author vazjo
 */
public class FreteDecorator extends LivroDecorator {

    public FreteDecorator(LivroComponent livro) {
        super(livro);
    }

    @Override
    public String getDescricao() {
        return livro.getDescricao() + " + Frete";
    }

    @Override
    public double getPrecoSimulado() {
        return livro.getPrecoSimulado() + 15;
    }
}
