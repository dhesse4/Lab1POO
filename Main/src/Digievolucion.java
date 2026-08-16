public class Digievolucion 
{
    private String nombre;
    private String efecto;
    private Integer probabilidadActivacion;

    public Digievolucion(String nombre, String efecto, Integer probabilidadActivacion) 
    {
        this.nombre = nombre;
        this.efecto = efecto;
        this.probabilidadActivacion = probabilidadActivacion;
    }

    public String getNombre() 
    {
        return nombre;
    }
    public void setNombre(String nombre) 
    {
        this.nombre = nombre;
    }
    public String getEfecto() 
    {
        return efecto;
    }
    public void setEfecto(String efecto) 
    {
        this.efecto = efecto;
    }
    public Integer getProbabilidadActivacion() 
    {
        return probabilidadActivacion;
    }
    public void setProbabilidadActivacion(Integer probabilidadActivacion) 
    {
        this.probabilidadActivacion = probabilidadActivacion;
    }

    public boolean activarEvolucion() 
    {
        double random = Math.random() * 100;
        return random < probabilidadActivacion;
    }
}