package Model;

import Decorator.LivroComponent;

/**
 *
 * @author João Vitor
 */
public class Livro implements LivroComponent{
    //Atributos
    private String ISBN;
    private String Nome;
    private String Autor;
    private String Genero;
    private String Editora;
    private String Edicao;
    private String Idioma;
    private String Preco;
    private String Pagina;
    private String Capa;
    
    //Construtor privado interno
    private Livro(Builder builder){
        this.ISBN= builder.ISBN;
        this.Nome = builder.Nome;
        this.Autor = builder.Autor;
        this.Genero = builder.Genero;
        this.Editora = builder.Editora;
        this.Edicao = builder.Edicao;
        this.Idioma = builder.Idioma;
        this.Preco = builder.Preco;
        this.Pagina = builder.Pagina;
        this.Capa = builder.Capa;
    }
    
    //Builder
    public static class Builder {
        //Atributos
        private String ISBN;
        private String Nome;
        private String Autor;
        private String Genero;
        private String Editora;
        private String Edicao;
        private String Idioma;
        private String Preco;
        private String Pagina;
        private String Capa;
        
        public Builder isbn(String ISBN){
            this.ISBN = ISBN;
            return this;
        }
        
        public Builder nome(String Nome){
            this.Nome = Nome; 
            return this; 
        }
        
        public Builder autor(String Autor){ 
            this.Autor = Autor; 
            return this; 
        }
        
        public Builder genero(String Genero){ 
            this.Genero = Genero; 
            return this; 
        }
        
        public Builder editora(String Editora){ 
            this.Editora = Editora; 
            return this; 
        }
        
        public Builder edicao(String Edicao){ 
            this.Edicao = Edicao; 
            return this; 
        }
        
        public Builder idioma(String Idioma){ 
            this.Idioma = Idioma; 
            return this; 
        }
        
        public Builder preco(String Preco){ 
            this.Preco = Preco; 
            return this; 
        }
        
        public Builder pagina(String Pagina){ 
            this.Pagina = Pagina; 
            return this; 
        }
        
        public Builder capa(String Capa){ 
            this.Capa = Capa; 
            return this; 
        }
        
        public Livro build(){
            if (ISBN == null || ISBN.isEmpty()){
                throw new IllegalStateException("ISBN obrigatório");
            }
            
            return new Livro(this);
        }
    }
    
    
    //Getters
    public String getISBN() {
        return ISBN;
    }

    public String getNome() {
        return Nome;
    }
    
    public String getAutor() {
        return Autor;
    }

    public String getGenero() {
        return Genero;
    }

    public String getEditora() {
        return Editora;
    }

    public String getEdicao() {
        return Edicao;
    }

    public String getIdioma() {
        return Idioma;
    }

    public String getPreco() {
        return Preco;
    }

    public String getPagina() {
        return Pagina;
    }

    public String getCapa() {
        return Capa;
    } 
    
    //Gets implementados do LivroComponent
    @Override
    public String getDescricao() {
        return getNome();
    }

    @Override
    public double getPrecoSimulado() {
        return Double.parseDouble(getPreco().replace(",", "."));
    }
}
