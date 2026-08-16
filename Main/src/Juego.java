public class Juego 
{
    private Entrenador entrenador1;
    private Entrenador entrenador2;


    public void iniciarEntrenadores(String nombreUno, String nombreDos) 
    {
        entrenador1 = new Entrenador(nombreUno);
        entrenador2 = new Entrenador(nombreDos);
    }


    public Entrenador getEntrenador1()
    {
        return this.entrenador1;
    }


    public Entrenador getEntrenador2()
    {
        return this.entrenador2;
    }


    public Digimon[] inicializarDigimones()
    {
        Digievolucion adult = new Digievolucion("Adult", "Aumenta ataque en 15", 40);
        Digievolucion mega = new Digievolucion("Mega", "Aumenta defensa en 20", 40);
        Digievolucion ultimate = new Digievolucion("Ultimate", "Reduce ataque rival en 10", 20);

        Digimon[] digimonsDisponibles = {
            new Digimon("Agumon", "Fuego", 65, 45, adult),
            new Digimon("Gabumon", "Agua", 55, 55, adult),
            new Digimon("Palmon", "Planta", 50, 60, mega),
            new Digimon("Tentomon", "Electrico", 60, 50, ultimate),
            new Digimon("Biyomon", "Fuego", 60, 45, adult),

            new Digimon("Gomamon", "Agua", 50, 65, mega),
            new Digimon("Patamon", "Electrico", 55, 50, mega),
            new Digimon("Gatomon", "Electrico", 65, 50, adult),
            new Digimon("Veemon", "Agua", 65, 50, adult),
            new Digimon("Wormmon", "Planta", 45, 65, adult),

            new Digimon("Guilmon", "Fuego", 70, 40, adult),
            new Digimon("Terriermon", "Planta", 55, 60, ultimate),
            new Digimon("Renamon", "Planta", 65, 45, ultimate),
            new Digimon("Impmon", "Fuego", 70, 35, adult),
            new Digimon("Agumon (Savers)", "Fuego", 70, 45, adult),

            new Digimon("Gaomon", "Agua", 65, 50, adult),
            new Digimon("Lalamon", "Planta", 50, 65, mega),
            new Digimon("Betamon", "Agua", 50, 60, mega),
            new Digimon("Elecmon", "Electrico", 60, 55, adult),
            new Digimon("Floramon", "Planta", 45, 70, mega)
        };

        return digimonsDisponibles;
    }


    /*Aclaración: Al realizar el analisis y hacer el programa, el enunciado del lab no especifica bien la forma en que se debe calcular el ataqueTotal
    asi que decidi ir con la opcion de calcularlo por medio de Ataque de 1 digimon - Defensa del otro, espero que ese razonamiento este correcto,
    ya que el enunciado no especifica que hace la Defensa ni como calcular el ataqueTotal en cada ronda.*/
    public String calculoAtaque(Digimon digimon1, Digimon digimon2, int eleccionAtaque1, int eleccionAtaque2, int ronda)
    {
        String mensaje = "";

        int ataqueDigimon1 = digimon1.getAtaque();
        int ataqueDigimon2 = digimon2.getAtaque();

        int defensaDigimon1 = digimon1.getDefensa();
        int defensaDigimon2 = digimon2.getDefensa();

        int penalizacionEntrenador1 = 0;
        int penalizacionEntrenador2 = 0;

        int ataqueTotal1, ataqueTotal2;


        if(entrenador1.getEfectoRondaSiguiente() == 1) ataqueDigimon1 += 15; 
        else if(entrenador1.getEfectoRondaSiguiente() == 2) defensaDigimon1 += 20;
        else if(entrenador1.getEfectoRondaSiguiente() == 3) penalizacionEntrenador1 += 10;


        if(entrenador2.getEfectoRondaSiguiente() == 1) ataqueDigimon2 += 15; 
        else if(entrenador2.getEfectoRondaSiguiente() == 2) defensaDigimon2 += 20;
        else if(entrenador2.getEfectoRondaSiguiente() == 3) penalizacionEntrenador2 += 10;


        entrenador1.setEfectoRondaSiguiente(0);
        entrenador2.setEfectoRondaSiguiente(0);


        if(eleccionAtaque1 == 1)
        {
            //Decidio atacar
            ataqueDigimon1 += digimon1.efectoTipo(digimon2);
        }

        else if(eleccionAtaque1 == 2)
        {
            // Decidio usar la Digievolucion si le sale
            if(digimon1.getDigievolucion().activarEvolucion())
            {
                if(digimon1.esAdult())
                {
                    ataqueDigimon1 += 15;

                    // Guardamos el efecto que da el adult para la siguiente ronda
                    entrenador1.setEfectoRondaSiguiente(1);

                    mensaje += "El efecto de +15 de daño se aplico al Entrenador 1\n";
                }

                else if(digimon1.esMega())
                {
                    defensaDigimon1 += 20;

                    // Guardamos el efecto que da el mega para la siguiente ronda
                    entrenador1.setEfectoRondaSiguiente(2);

                    mensaje += "El efecto de +20 de defensa se aplico al Entrenador 1\n";
                }

                else if(digimon1.esUltimate())
                {
                    // el golpe de la ultimate afecta al rival ahorita
                    penalizacionEntrenador2 += 10;

                    // Y también le pega en la siguiente ronda
                    entrenador2.setEfectoRondaSiguiente(3);

                    mensaje += "El efecto de -10 al ataqueTotal se aplico al Entrenador 2\n";
                }
            }

            else mensaje += "La habilidad especial no se activo!!\n";
        }


        if(eleccionAtaque2 == 1)
        {
            ataqueDigimon2 += digimon2.efectoTipo(digimon1);
        }

        else if(eleccionAtaque2 == 2)
        {
            if(digimon2.getDigievolucion().activarEvolucion())
            {
                if(digimon2.esAdult())
                {
                    ataqueDigimon2 += 15;

                    entrenador2.setEfectoRondaSiguiente(1);

                    mensaje += "El efecto de +15 de daño se aplico al Entrenador 2\n";
                }

                else if(digimon2.esMega())
                {
                    defensaDigimon2 += 20;

                    entrenador2.setEfectoRondaSiguiente(2);

                    mensaje += "El efecto de +20 de defensa se aplico al Entrenador 2\n";
                }

                else if(digimon2.esUltimate())
                {
                    penalizacionEntrenador1 += 10;

                    entrenador1.setEfectoRondaSiguiente(3);

                    mensaje += "El efecto de -10 de ataqueTotal se aplico al Entrenador 1\n";
                }
            }

            else mensaje += "La habilidad especial no se activo!!\n";
        }


        ataqueTotal1 = (ataqueDigimon1 - defensaDigimon2) - penalizacionEntrenador1;
        ataqueTotal2 = (ataqueDigimon2 - defensaDigimon1) - penalizacionEntrenador2;


        entrenador1.setTotalAtaque(entrenador1.getTotalAtaque() + ataqueTotal1);
        entrenador2.setTotalAtaque(entrenador2.getTotalAtaque() + ataqueTotal2);


        mensaje += "\nAtaque total del Entrenador 1: " + ataqueTotal1 + "\n";
        mensaje += "\nAtaque total del Entrenador 2: " + ataqueTotal2 + "\n";


        if(ataqueTotal1 > ataqueTotal2)
        {
            mensaje += entrenador1.getNombre() + " ha ganado la ronda " + ronda + "!\n";

            entrenador1.setRondasGanadas(entrenador1.getRondasGanadas() + 1);
        }

        else if(ataqueTotal1 < ataqueTotal2) 
        {
            mensaje += entrenador2.getNombre() + " ha ganado la ronda " + ronda + "!\n";

            entrenador2.setRondasGanadas(entrenador2.getRondasGanadas() + 1);
        }

        else mensaje += "La ronda ha terminado en un empate!\n";


        mensaje += "\n";

        return mensaje;
    }
}