package labu1herenciapolimorfismo;

/**
 *
 * Emmanuel Ponce Humildad 
 */
public class Book extends Media 
{
    private int pageCount;
    
    public Book(String titulo, String autor, int pageCount) 
    {
        super(titulo, autor);
        setPageCount(pageCount);
    }
    
    /**
     * @return the pageCount
     */
    public int getPageCount() {
        return pageCount;
    }

    /**
     * @param pageCount the pageCount to set
     */
    public void setPageCount(int pageCount) 
    {
        this.pageCount = pageCount;
    }
    
    @Override
    public void play()
    {
        System.out.println("Reading " + getTitulo() + " by " + getAutor() + " with " + pageCount + " pages");
    }

    
}

