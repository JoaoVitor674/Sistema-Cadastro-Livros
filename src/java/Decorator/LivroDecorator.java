package Decorator;

/**
 *
 * @author vazjo
 */

public abstract class LivroDecorator implements LivroComponent {
    
    protected LivroComponent livro;
    
    //Construtor
    public LivroDecorator(LivroComponent livro) {
        this.livro = livro;
    }
}
