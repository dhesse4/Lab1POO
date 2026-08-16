public class Digimon 
{
    private String nombre;
    private String tipo;
    private Integer ataque;    
    private Integer defensa;
    private Digievolucion digievolucion;
    private Boolean elegido;
    private Boolean utilizado;

    public Digimon(String nombre, String tipo, Integer ataque, Integer defensa, Digievolucion digievolucion) 
    {
        this.nombre = nombre;
        this.tipo = tipo;
        this.ataque = ataque;
        this.defensa = defensa;
        this.digievolucion = digievolucion;
        this.elegido = false;
        this.utilizado = false;
    }

    public String getNombre() 
    {
        return nombre;
    }
    public void setNombre(String nombre) 
    {
        this.nombre = nombre;
    }
    public String getTipo() 
    {
        return tipo;
    }
    public void setTipo(String tipo) 
    {
        this.tipo = tipo;
    }
    public Integer getAtaque() 
    {
        return ataque;
    }
    public void setAtaque(Integer ataque) 
    {
        this.ataque = ataque;
    }
    public Integer getDefensa() 
    {
        return defensa;
    }
    public void setDefensa(Integer defensa) 
    {
        this.defensa = defensa;
    }
    public Digievolucion getDigievolucion() 
    {
        return digievolucion;
    }
    public void setDigievolucion(Digievolucion digievolucion) 
    {
        this.digievolucion = digievolucion;
    }
    public Boolean getElegido() 
    {
        return elegido;
    }
    public void setElegido(Boolean elegido) 
    {
        this.elegido = elegido;
    }
    public Boolean getUtilizado() 
    {
        return utilizado;
    }
    public void setUtilizado(Boolean utilizado) 
    {
        this.utilizado = utilizado;
    }

    public String infoDigimon()
    {
        return "Nombre: " + this.nombre + " - Tipo: " + this.tipo + " - Ataque: " + this.ataque + " - Defensa: " + this.defensa;
    }

    public int efectoTipo(Digimon digimonEnemigo)
    {
        if
        (this.tipo.equals("Fuego") && digimonEnemigo.tipo.equals("Planta") || 
         this.tipo.equals("Planta") && digimonEnemigo.tipo.equals("Agua")  ||
         this.tipo.equals("Agua") && digimonEnemigo.tipo.equals("Fuego") ||
         this.tipo.equals("Electrico") && digimonEnemigo.tipo.equals("Agua")
        )
        {
            return 20;
        }

        else if
        ((this.tipo.equals("Planta") && digimonEnemigo.tipo.equals("Fuego")) || 
         (this.tipo.equals("Agua") && digimonEnemigo.tipo.equals("Planta"))  ||
         (this.tipo.equals("Fuego") && digimonEnemigo.tipo.equals("Agua")) ||
         (this.tipo.equals("Agua") && digimonEnemigo.tipo.equals("Electrico"))
        )
        {
            return -10;
        }

        else return 0;
    }

    public Boolean esAdult()
    {
        if(this.digievolucion.getNombre().equals("Adult"))
        {
            return true;
        }
        else return false;
    }

    public Boolean esMega()
    {
        if(this.digievolucion.getNombre().equals("Mega"))
        {
            return true;
        }
        else return false;
    }

    public Boolean esUltimate()
    {
        if(this.digievolucion.getNombre().equals("Ultimate"))
        {
            return true;
        }
        else return false;
    }
}
