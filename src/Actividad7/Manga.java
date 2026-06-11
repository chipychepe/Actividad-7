package Actividad7;

// public class Manga extends Libro, MaterialDigital 
// no se puede hacer porque
// Java utiliza HERENCIA SIMPLE.
// Una clase solamente puede heredar de una clase madre.

public class Manga extends Libro {

    private int numeroTomo;
    private String ilustrador;

    // Constructor
    public Manga(String titulo, String autor,
                 int ejemplares, int prestados,
                 int numeroTomo, String ilustrador) {

        // llama al constructor de Libro
        super(titulo, autor, ejemplares, prestados);

        this.numeroTomo = numeroTomo;
        this.ilustrador = ilustrador;
    }

    // Constructor copia
    public Manga(Manga otro) {

        super(
            otro.getTitulo(),
            otro.getAutor(),
            otro.getEjemplares(),
            otro.getPrestados()
        );

        this.numeroTomo = otro.numeroTomo;
        this.ilustrador = otro.ilustrador;
    }

    public int getNumeroTomo() {
        return numeroTomo;
    }

    public void setNumeroTomo(int numeroTomo) {
        this.numeroTomo = numeroTomo;
    }

    public String getIlustrador() {
        return ilustrador;
    }

    public void setIlustrador(String ilustrador) {
        this.ilustrador = ilustrador;
    }

    @Override
    public String toString() {

    	  return super.toString() +
                  "\nnumero de tomo: " + numeroTomo +
                  "\nilustrador: " + ilustrador;
       }
}