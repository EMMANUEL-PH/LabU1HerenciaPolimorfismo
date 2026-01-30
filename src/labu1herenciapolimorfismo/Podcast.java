package labu1herenciapolimorfismo;

/**
 *
 * Emmanuel Ponce Humildad
 * subclase añadida por mi, parte 5 del laboratorio
 */
public class Podcast extends Media
{
    private int episodio;
    
    public Podcast(String titulo, String autor, int episodio) 
    {
        super(titulo, autor);
        setEpisodio(episodio);
    }

    /**
     * @return the episodio
     */
    public int getEpisodio() {
        return episodio;
    }

    /**
     * @param episodio the episodio to set
     */
    public void setEpisodio(int episodio) 
    {
        this.episodio = episodio;
    }
    
    @Override
    public void play()
    {
        System.out.println("Listening to " + getTitulo() + " by " + getAutor() + ", Episode " + episodio);
    }
    
}
