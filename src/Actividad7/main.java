package Actividad7;

public class main {

    public static void main(String[] args) {
 
        Manga manga1 = new Manga(
                "Naruto",
                "Masashi Kishimoto",
                10,
                2,
                1,
                "Masashi Kishimoto"
        );

        Manga manga2 = new Manga(
        		  "Dragon Ball",
        	        "Akira Toriyama",
        	        12,
        	        3,
        	        5,
        	        "Akira Toriyama"
        );

        AudioLibro audio1 = new AudioLibro(
        	    "Harry Potter y la piedra filosofal",
                "J.K. Rowling",
                6,
                2,
                480,
                "Sebastian munoz"
        );

        AudioLibro audio2 = new AudioLibro(
                "El Principito",
                "Antoine de Saint-Exupery",
                4,
                0,
                120,
                "Benjamin Berrios"
        );

   
   
        manga1.prestamo();
        manga1.devolucion();

        audio1.prestamo();
        audio2.prestamo();


        audio2.setNarrador("Thiago Lafuente");


        System.out.println(" MANGA 1 ");
        System.out.println(manga1);

        System.out.println("\n MANGA 2 ");
        System.out.println(manga2);

        System.out.println("\n AUDIOLIBRO 1 ");
        System.out.println(audio1);

        System.out.println("\n AUDIOLIBRO 2 ");
        System.out.println(audio2);
    }
}