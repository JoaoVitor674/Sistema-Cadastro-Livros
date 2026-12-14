package Decorator;

/**
 *
 * @author vazjo
 */
public class DescontoDecorator extends LivroDecorator {

    public DescontoDecorator(LivroComponent livro) {
        super(livro);
    }

    @Override
    public String getDescricao() {
        return livro.getDescricao() + " + Desconto";
    }

    @Override
    public double getPrecoSimulado() {
        return livro.getPrecoSimulado() * 0.9;
    }
}
