package Actividad7;

public final class AudioLibro extends Libro {

    private int duracionMin;
    private String narrador;

    // Constructor
    public AudioLibro(String titulo, String autor,
                       int ejemplares, int prestados,
                       int duracionMin, String narrador) {

        super(titulo, autor, ejemplares, prestados);

        this.duracionMin = duracionMin;
        this.narrador = narrador;
    }

    // Constructor copia
    public AudioLibro(AudioLibro otro) {

        super(
            otro.getTitulo(),
            otro.getAutor(),
            otro.getEjemplares(),
            otro.getPrestados()
        );

        this.duracionMin = otro.duracionMin;
        this.narrador = otro.narrador;
    }

    public int getDuracionMin() {
        return duracionMin;
    }

    public void setDuracionMin(int duracionMin) {
        this.duracionMin = duracionMin;
    }

    public String getNarrador() {
        return narrador;
    }

    public void setNarrador(String narrador) {
        this.narrador = narrador;
    }

    @Override
    public String toString() {

    	return super.toString() +
    			"\nduracion: " + duracionMin + "\nnarrador: " + narrador; 
    	}
}

// class AudioLibroPremium extends AudioLibro
// No se puede heredar de AudioLibro
// porque fue declarada como final.