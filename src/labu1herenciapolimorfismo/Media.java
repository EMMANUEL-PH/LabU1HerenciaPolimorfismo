package labu1herenciapolimorfismo;

/**
 *
 * Emmanuel Ponce Humildad
 */
public class Media 
{
    private String titulo;
    private String autor;
    
    public Media(String titulo, String autor) 
    {
        this.titulo = titulo;
        this.autor = autor;
    }

    
    /**
     * @return the titulo
     */
    public String getTitulo() 
    {
        return titulo;
    }

    /**
     * @param titulo the titulo to set
     */
    public void setTitulo(String titulo) 
    {
        this.titulo = titulo;
    }

    /**
     * @return the autor
     */
    public String getAutor() 
    {
        return autor;
    }

    /**
     * @param autor the autor to set
     */
    public void setAutor(String autor) 
    {
        this.autor = autor;
    } 
    
    public void play()
    {
        System.out.println("Playing: " + titulo + " by " + autor); 
    }
    
}
