package labu1herenciapolimorfismo;

/**
 *
 * Emmanuel Ponce Humildad 
 */
public class Music extends Media 
{
    private String genre;
    
    
    public Music(String genre, String titulo, String autor) 
    {
        super(titulo, autor);
        setGenre(genre);
    }
    
    public String getGenre() {
        return genre;
    }

    /**
     * @param genre the genre to set
     */
    public void setGenre(String genre) {
        this.genre = genre;
    }

    @Override
    public void play()
    {
        System.out.println("Listening to " + getTitulo() + " by " + getAutor() + " in the " + genre +" genre.");
    }
    
}

