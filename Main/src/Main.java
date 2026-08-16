import java.util.Scanner;

public class Main 
{ 
    private static Scanner scan = new Scanner(System.in);


    public static void main(String[] args)  
    { 
        Juego juego = new Juego(); 
 
        Digimon[] digimonesJuego = juego.inicializarDigimones(); 

        iniciarEntrenadores(juego);
 
        eleccionDigimones(juego, digimonesJuego); 
 
        int contador = 0; 
 
        while(contador < 4) 
        { 
            iniciarJuego(juego, contador + 1); 
            contador++; 
        } 
 
        mostrarResultados(juego);
    }


    public static void iniciarEntrenadores(Juego juego)
    {
        System.out.println("¡Bienvenido al juego de Digimon!");

        System.out.print("Entrenador 1, ingresa tu nombre: ");
        String nombreUno = scan.next();

        System.out.print("Entrenador 2, ingresa tu nombre: ");
        String nombreDos = scan.next();

        juego.iniciarEntrenadores(nombreUno, nombreDos);
    }


    public static void mostrarDigimones(Digimon[] digimonsDisponibles)
    {   
        System.out.println("Digimons disponibles para elegir: \n");

        for(int i = 0; i < digimonsDisponibles.length; i++)
        {
            if(!digimonsDisponibles[i].getElegido())
            {
                System.out.println((i+1) + " - " + digimonsDisponibles[i].getNombre());
            }
        }

        System.out.println("\n");
    }


    public static void mostrarDigimonesEntrenadores(Juego juego)
    {
        Entrenador entrenador1 = juego.getEntrenador1();
        Entrenador entrenador2 = juego.getEntrenador2();

        System.out.println("\nDigimons elegidos por " + entrenador1.getNombre() + ":\n");

        for(int i = 0; i < 4; i++)
        {
            if(!entrenador1.getDigimon(i).getUtilizado()) 
                System.out.println((i+1) + " - " + entrenador1.getDigimon(i).infoDigimon());
        }

        System.out.println("\nDigimons elegidos por " + entrenador2.getNombre() + ":\n");

        for(int i = 0; i < 4; i++)
        {
            if(!entrenador2.getDigimon(i).getUtilizado()) 
                System.out.println((i+1) + " - " + entrenador2.getDigimon(i).infoDigimon());
        }
    }


    public static void eleccionDigimones(Juego juego, Digimon[] digimons)
    {
        Entrenador entrenador1 = juego.getEntrenador1();
        Entrenador entrenador2 = juego.getEntrenador2();

        int turno = 1;
        int contador = 0;
        int digimonesEntrenador1 = 0;
        int digimonesEntrenador2 = 0;

        while(contador < 8)
        {
            mostrarDigimones(digimons);

            if(turno == 1) 
                System.out.print("Entrenador " + entrenador1.getNombre() +", ingresa el número del Digimon que deseas escoger: ");

            else 
                System.out.print("Entrenador " + entrenador2.getNombre() +", ingresa el número del Digimon que deseas escoger: ");

            int eleccion = scan.nextInt();

            int indice = eleccion - 1;

            if(digimons[indice].getElegido())
            {
                System.out.println("Ese Digimon ya fue seleccionado.\n");
                continue;
            }
            
            if(turno == 1)
            {
                entrenador1.setDigimons(digimons[indice], digimonesEntrenador1);
                digimonesEntrenador1 += 1;
                turno = 2;
            }

            else if(turno == 2)
            {
                entrenador2.setDigimons(digimons[indice], digimonesEntrenador2);
                digimonesEntrenador2 += 1;
                turno = 1;
            }

            digimons[indice].setElegido(true);

            contador++;
        }
    }


    public static void iniciarJuego(Juego juego, int ronda)
    {
        Entrenador entrenador1 = juego.getEntrenador1();
        Entrenador entrenador2 = juego.getEntrenador2();

        System.out.println("Inicio de la ronda no." + ronda + "\n");

        mostrarDigimonesEntrenadores(juego);

        int eleccion1 = 0;
        int eleccion2 = 0;

        int flag1 = 0;
        int flag2 = 0;
        
        while(flag1 != 1)
        {
            System.out.print("Entrenador " + entrenador1.getNombre() +" elige el Digimon que usarás esta ronda: ");

            eleccion1 = scan.nextInt();

            if(eleccion1 < 1 || eleccion1 > 4)
            {
                System.out.println("Debes elegir un número entre 1 y 4.");
                continue;
            }

            if(entrenador1.getDigimon(eleccion1 - 1).getUtilizado())
            {
                System.out.println("Ese Digimon ya fue utilizado.");
                continue;
            }

            flag1 = 1;
        }

        while(flag2 != 1)
        {
            System.out.print("Entrenador " + entrenador2.getNombre() +" elige el Digimon que usarás esta ronda: ");

            eleccion2 = scan.nextInt();

            if(eleccion2 < 1 || eleccion2 > 4)
            {
                System.out.println("Debes elegir un número entre 1 y 4.");
                continue;
            }

            if(entrenador2.getDigimon(eleccion2 - 1).getUtilizado())
            {
                System.out.println("Ese Digimon ya fue utilizado.");
                continue;
            }

            flag2 = 1;
        }
        

        Digimon digimon1 = entrenador1.getDigimon(eleccion1 - 1);
        Digimon digimon2 = entrenador2.getDigimon(eleccion2 - 1);

        digimon1.setUtilizado(true);
        digimon2.setUtilizado(true);

        int flag3 = 0;
        int flag4 = 0;

        int eleccionAtaque1 = 0;
        int eleccionAtaque2 = 0;

        System.out.println("\n");

        while(flag3 != 1)
        {
            System.out.print("Entrenador " + entrenador1.getNombre() + " elige si quieres 1.Atacar 2.Usar habilidad especial: ");

            eleccionAtaque1 = scan.nextInt();

            if(eleccionAtaque1 < 1 || eleccionAtaque1 > 2)
            {
                System.out.println("Debes elegir un número entre 1 y 2.");
                continue;
            }

            else flag3 = 1;
        }

        while(flag4 != 1)
        {
            System.out.print("Entrenador " + entrenador2.getNombre() + " elige si quieres 1.Atacar 2.Usar habilidad especial: ");

            eleccionAtaque2 = scan.nextInt();

            if(eleccionAtaque2 < 1 || eleccionAtaque2 > 2)
            {
                System.out.println("Debes elegir un número entre 1 y 2.");
                continue;
            }

            else flag4 = 1;
        }
        
        System.out.println("\n"); 


        String resultado = juego.calculoAtaque(
            digimon1, 
            digimon2, 
            eleccionAtaque1, 
            eleccionAtaque2, 
            ronda
        );

        System.out.println(resultado);
    }


    public static void mostrarResultados(Juego juego)
    {
        Entrenador entrenador1 = juego.getEntrenador1(); 
        Entrenador entrenador2 = juego.getEntrenador2(); 
 
        System.out.println("Resultados finales del juego: \n"); 
 
        System.out.println("Entrenador " + entrenador1.getNombre() + ": "); 
        System.out.println("Ataque total: " + entrenador1.getTotalAtaque()); 
        System.out.println("Rondas ganadas: " + entrenador1.getRondasGanadas()); 
 
        System.out.println("\nEntrenador " + entrenador2.getNombre() + ": "); 
        System.out.println("Ataque total: " + entrenador2.getTotalAtaque()); 
        System.out.println("Rondas ganadas: " + entrenador2.getRondasGanadas()); 
 
        if(entrenador1.getTotalAtaque() > entrenador2.getTotalAtaque()) 
            System.out.println("El ganador es el entrenador " + entrenador1.getNombre() + " por tener el mayor Ataque!!"); 

        else if(entrenador1.getTotalAtaque() < entrenador2.getTotalAtaque()) 
            System.out.println("El ganador es el entrenador " + entrenador2.getNombre() + " por tener el mayor Ataque!!"); 

        else 
        { 
            if(entrenador1.getRondasGanadas() > entrenador2.getRondasGanadas()) 
                System.out.println("El ganador es el entrenador " + entrenador1.getNombre() + " por desempate de más rondas ganadas"); 

            else if(entrenador1.getRondasGanadas() < entrenador2.getRondasGanadas()) 
                System.out.println("El ganador es el entrenador " + entrenador2.getNombre() + " por desempate de más rondas ganadas"); 

            else 
                System.out.println("Es un empate en todos los aspectos! Excelente partida!"); 
        } 
    }
}