package labu1herenciapolimorfismo;

/**
 *
 * Emmanuel Ponce Humildad 
 */
public class Movie extends Media
{

    private int durationInMinuts;


    public Movie(String titulo, String autor,int durationInMinuts) 
    {
        super(titulo, autor);
        setDurationInMinuts(durationInMinuts);
    }
    
    
    /**
     * @return the durationInMinuts
     */
    public int getDurationInMinuts() {
        return durationInMinuts;
    }

    /**
     * @param durationInMinuts the durationInMinuts to set
     */
    public void setDurationInMinuts(int durationInMinuts) {
        this.durationInMinuts = durationInMinuts;
    }
    
    @Override
    public void play()
    {
        System.out.println("Watching " + getTitulo() + " directed by " + getAutor() + ", Duration: " + durationInMinuts + " minutes");
    }
}

