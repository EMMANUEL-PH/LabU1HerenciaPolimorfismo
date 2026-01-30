package labu1herenciapolimorfismo;

import java.util.ArrayList;

/**
 *
 * Emmanuel Ponce Humildad 
 */
public class MediaLibrary 
{
    private ArrayList<Media> medios;
    
  
    public MediaLibrary() 
    {
        medios = new ArrayList<>();
    }
    
    public void addLibrary(Media mediaItem)
    {
        medios.add(mediaItem);
    }

    public void playAllItems() 
    {
        if (medios.isEmpty()) 
        {
            System.out.println("No hay medios en la lista");
        } 
        else 
        {
            for (Media media : medios) 
            {
                media.play();
            }
        }
    }
    
}
