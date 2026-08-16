public class Entrenador
{
    private String nombre;
    private Integer totalAtaque;
    private Digimon[] digimons = new Digimon[4];
    private Integer efectoRondaSiguiente;
    private Integer rondasGanadas;

    public Entrenador(String nombre) 
    {
        this.nombre = nombre;
        this.totalAtaque = 0;
        efectoRondaSiguiente = 0;
        rondasGanadas = 0;
    }

    public String getNombre() 
    {
        return nombre;
    }
    public void setNombre(String nombre) 
    {
        this.nombre = nombre;
    }

    public Integer getTotalAtaque() 
    {
        return totalAtaque;
    }
    public void setTotalAtaque(Integer totalAtaque) 
    {
        this.totalAtaque = totalAtaque;
    }

    public void setDigimons(Digimon digimon, int posicion)
    {
        this.digimons[posicion] = digimon;
    }
    public Digimon getDigimon(int posicion)
    {
        return this.digimons[posicion];
    }

    public Integer getEfectoRondaSiguiente()
    {
        return this.efectoRondaSiguiente;
    }
    public void setEfectoRondaSiguiente(int penal)
    {
        this.efectoRondaSiguiente = penal;
    }

    public Integer getRondasGanadas()
    {
        return this.rondasGanadas;
    }
    public void setRondasGanadas(int rondas)
    {
        this.rondasGanadas = rondas;
    }
}