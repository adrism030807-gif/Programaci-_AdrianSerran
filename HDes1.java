import java.util.Scanner;

public class HDes1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        boolean aceptaRiesgo = false;
        boolean puertaCorrecta = false;
        boolean escuchaCancion = false;
        boolean usaInstrumentos = false;
        boolean ordenCorrecto = false;
        boolean tieneSilbato = false;

        System.out.println("Un grupo de amigos recibe un mensaje de Wingus invitándolos a un escape room misterioso.");
        System.out.println("¿Estás dispuesto a arriesgar tu vida por una recompensa?");
        System.out.println("Decisión 0: ¿Entras al juego y te arriesgas o no?");
        System.out.println("1. Sí, quien no arriesga no gana");
        System.out.println("2. No, queremos seguir viviendo");
        int decision = scanner.nextInt();

        if (decision == 1) {
            aceptaRiesgo = true;
            System.out.println("Comienza el juego. La puerta se cierra de golpe y Wingus desaparece...");
        } else {
            System.out.println("Wingus te hará la vida imposible por el resto de tu vida.");
            return;
        }

        System.out.println("\nPrimera prueba: Te encuentras con 3 puertas.");
        System.out.println("Decisión 1: ¿Qué puerta escoges abrir?");
        System.out.println("1. Puerta 1");
        System.out.println("2. Puerta 2");
        System.out.println("3. Puerta 3");
        decision = scanner.nextInt();

        switch (decision) {
            case 1:
                puertaCorrecta = true;
                System.out.println("Cambias de sala a una muy oscura y tenebrosa.");
                break;
            case 2:
                System.out.println("Caes en un pozo infinito, sin envejecer durante el resto de la eternidad.");
                return;
            case 3:
                puertaCorrecta = true;
                tieneSilbato = true;
                System.out.println("Encuentras un silbato en un armario y una puerta secreta se abre.");
                break;
            default:
                System.out.println("Decisión inválida.");
                return;
        }

        if (puertaCorrecta) {
            System.out.println("\nEn la sala oscura se escucha una música extraña con un mensaje oculto.");
            System.out.println("Decisión 2: ¿Le prestarías atención a la canción?");
            System.out.println("1. Sí");
            System.out.println("2. No");
            decision = scanner.nextInt();

            escuchaCancion = (decision == 1);

            if (escuchaCancion) {
                System.out.println("Buena elección, empezáis bien para poder pasar a la siguiente prueba vivos.");
            } else {
                System.out.println("Lástima, se quedarán atrapados sin ver nada el resto de sus vidas.");
                return;
            }

            System.out.println("\nEncuentras un baúl con instrumentos.");
            System.out.println("Decisión 3: ¿Utilizas los instrumentos?");
            System.out.println("1. Sí");
            System.out.println("2. No");
            decision = scanner.nextInt();

            usaInstrumentos = (decision == 1);

            if (usaInstrumentos) {
                System.out.println("Perfecto, pero ten cuidado de cómo los utilizas.");
            } else {
                System.out.println("Lástima, se quedarán atrapados sin ver nada el resto de sus vidas.");
                return;
            }

            System.out.println("\n¿En qué orden tocas los instrumentos?");
            System.out.println("Decisión 4:");
            System.out.println("1. Orden inverso");
            System.out.println("2. Orden original");
            decision = scanner.nextInt();

            ordenCorrecto = (decision == 2);

            if (ordenCorrecto) {
                System.out.println("¡Increíble! A veces lo simple sale mejor, os salváis.");
            } else {
                System.out.println("¡Mal! Os quedaréis atrapados escuchando la canción sin parar.");
                return;
            }

            System.out.println("\nParece que estáis llegando al final, se ve un destello de luz del sol...");
            if (tieneSilbato) {
                System.out.println("¡Tenéis el silbato! Solo tenéis que hacerlo sonar para salir vivos.");
                System.out.println("¡Felicidades, habéis escapado con vida y ganáis la recompensa!");
            } else {
                System.out.println("No tenéis el silbato. ¿Queréis volver a por él?");
                System.out.println("Decisión 5:");
                System.out.println("1. Sí");
                System.out.println("2. No");
                decision = scanner.nextInt();

                if (decision == 1) {
                    System.out.println("Gran decisión. Volvéis sin problema, cogéis el silbato y salís vivos.");
                } else {
                    System.out.println("La puerta se cierra y os quedáis atrapados viendo la luz del sol sin poder salir.");
                }
            }
        }

        scanner.close();
    }
}
