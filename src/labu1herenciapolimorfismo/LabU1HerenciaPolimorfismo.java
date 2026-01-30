package labu1herenciapolimorfismo;

/**
 *
 * Emmanuel Ponce Humildad 
 * 30/01/2026
 */
public class LabU1HerenciaPolimorfismo 
{

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) 
    {
        //Creando el objetos con polomorfismo
        Media movie = new Movie("Titanic","James Cameron",180);
        Media book = new Book("Java How To Program", "Deitel", 500);
        Media music = new Music("Imagine", "John Lennon", "Rock");
        Media podcast = new Podcast("TechTalk","OpenAI",120);
        
        MediaLibrary mediaLibrary = new MediaLibrary();

        //llamando al metodo addLibrary en todos los objetos
        mediaLibrary.addLibrary(movie);
        mediaLibrary.addLibrary(book);
        mediaLibrary.addLibrary(music);
        mediaLibrary.addLibrary(podcast);

        mediaLibrary.playAllItems();
    }
    
}
