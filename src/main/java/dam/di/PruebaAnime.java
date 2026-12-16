/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package dam.di;

/**
 *
 * @author anton
 */
public class PruebaAnime {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Anime anime = new Anime("Naruto Shippueden", "Studio Pierrot", 2007, 500, 8.5, "Shonen", "Terminado", true);
        System.out.println(anime);

        anime.setMiNota(9.0);
        anime.setRecomendado(false);
        System.out.println("Nueva nota: " + anime.getMiNota()
                + " · ¿Recomendado? " + anime.isRecomendado());
    }

}
