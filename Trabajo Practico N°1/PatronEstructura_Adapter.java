// ============================================================
// PATRON DE ESTRUCTURA: Adapter
// Permite que dos interfaces incompatibles trabajen juntas.
// El Adapter "traduce" las llamadas de una interfaz a la otra.
// ============================================================

// Interfaz moderna que espera nuestro sistema actual
interface ReproductorMusica {
    void reproducir(String archivo);
    void detener();
    String getFormato();
}

// Sistema VIEJO (legacy) que solo sabe reproducir MP3
// No podemos modificarlo (viene de una libreria externa, por ejemplo)
class ReproductorMP3Viejo {
    public void playMP3(String rutaArchivo) {
        System.out.println("[MP3 Viejo] Reproduciendo: " + rutaArchivo);
    }

    public void stopMP3() {
        System.out.println("[MP3 Viejo] Deteniendo reproduccion...");
    }
}

// Sistema VIEJO para reproducir WAV
class ReproductorWAVViejo {
    public void iniciarWAV(String ruta) {
        System.out.println("[WAV Viejo] Iniciando archivo WAV: " + ruta);
    }

    public void pararWAV() {
        System.out.println("[WAV Viejo] Parando WAV...");
    }
}

// ADAPTER para MP3: adapta el sistema viejo a la interfaz nueva
// "Envuelve" al sistema viejo y expone la interfaz moderna
class AdapterMP3 implements ReproductorMusica {
    private ReproductorMP3Viejo reproductorViejo;

    public AdapterMP3() {
        this.reproductorViejo = new ReproductorMP3Viejo(); // usa el sistema viejo internamente
    }

    @Override
    public void reproducir(String archivo) {
        // Traduce el metodo nuevo al metodo viejo
        reproductorViejo.playMP3(archivo);
    }

    @Override
    public void detener() {
        reproductorViejo.stopMP3();
    }

    @Override
    public String getFormato() {
        return "MP3";
    }
}

// ADAPTER para WAV: adapta otro sistema viejo a la misma interfaz nueva
class AdapterWAV implements ReproductorMusica {
    private ReproductorWAVViejo reproductorViejo;

    public AdapterWAV() {
        this.reproductorViejo = new ReproductorWAVViejo();
    }

    @Override
    public void reproducir(String archivo) {
        // Traduce el metodo "reproducir" al metodo "iniciarWAV"
        reproductorViejo.iniciarWAV(archivo);
    }

    @Override
    public void detener() {
        reproductorViejo.pararWAV();
    }

    @Override
    public String getFormato() {
        return "WAV";
    }
}

// Clase que usa la interfaz moderna (no sabe nada del sistema viejo)
class PlayerModerno {
    private ReproductorMusica reproductor;

    public PlayerModerno(ReproductorMusica reproductor) {
        this.reproductor = reproductor;
    }

    public void play(String cancion) {
        System.out.println(">> Usando formato: " + reproductor.getFormato());
        reproductor.reproducir(cancion);
    }

    public void stop() {
        reproductor.detener();
    }
}

public class PatronEstructura_Adapter {
    public static void main(String[] args) {
        System.out.println("=== PATRON DE ESTRUCTURA: Adapter ===\n");

        // Usamos el adapter MP3 con el player moderno
        System.out.println("--- Reproduciendo con Adapter MP3 ---");
        PlayerModerno player1 = new PlayerModerno(new AdapterMP3());
        player1.play("cancion.mp3");
        player1.stop();

        System.out.println();

        // Usamos el adapter WAV con el mismo player moderno
        System.out.println("--- Reproduciendo con Adapter WAV ---");
        PlayerModerno player2 = new PlayerModerno(new AdapterWAV());
        player2.play("audio.wav");
        player2.stop();

        System.out.println("\n--- El PlayerModerno no sabe que usa sistemas viejos ---");
        System.out.println("Solo habla con la interfaz ReproductorMusica, el Adapter hace el resto.");
    }
}
