// ============================================================
// PATRON DE CREACION: Factory Method
// El metodo crearAnimal() en cada subclase decide que objeto crear.
// El codigo principal no necesita saber exactamente que tipo es.
// ============================================================

// Interfaz comun para todos los productos
interface Animal {
    void hacerSonido();
    String getNombre();
}

// Productos concretos
class Perro implements Animal {
    @Override
    public void hacerSonido() {
        System.out.println("Guau!");
    }

    @Override
    public String getNombre() {
        return "Perro";
    }
}

class Gato implements Animal {
    @Override
    public void hacerSonido() {
        System.out.println("Miau!");
    }

    @Override
    public String getNombre() {
        return "Gato";
    }
}

class Vaca implements Animal {
    @Override
    public void hacerSonido() {
        System.out.println("Mu!");
    }

    @Override
    public String getNombre() {
        return "Vaca";
    }
}

// Fabrica abstracta: define el metodo factory pero no lo implementa
abstract class FabricaAnimal {
    // Este es el "Factory Method" - cada subclase lo implementa a su manera
    public abstract Animal crearAnimal();

    // Metodo que usa el factory method sin saber que objeto se crea
    public void presentarAnimal() {
        Animal animal = crearAnimal(); // llama al factory method
        System.out.println("Soy un " + animal.getNombre() + " y hago: ");
        animal.hacerSonido();
    }
}

// Fabricas concretas: cada una sabe como crear su producto
class FabricaPerro extends FabricaAnimal {
    @Override
    public Animal crearAnimal() {
        return new Perro();
    }
}

class FabricaGato extends FabricaAnimal {
    @Override
    public Animal crearAnimal() {
        return new Gato();
    }
}

class FabricaVaca extends FabricaAnimal {
    @Override
    public Animal crearAnimal() {
        return new Vaca();
    }
}

// Clase principal de prueba
public class PatronCreacion_FactoryMethod {
    public static void main(String[] args) {
        System.out.println("=== PATRON DE CREACION: Factory Method ===\n");

        // Usamos las fabricas - el codigo no usa "new Perro()" directamente
        FabricaAnimal fabrica;

        fabrica = new FabricaPerro();
        fabrica.presentarAnimal();

        fabrica = new FabricaGato();
        fabrica.presentarAnimal();

        fabrica = new FabricaVaca();
        fabrica.presentarAnimal();

        System.out.println("\n--- Creando animales directamente desde la fabrica ---");
        Animal miAnimal = new FabricaPerro().crearAnimal();
        System.out.println("Animal creado: " + miAnimal.getNombre());
        miAnimal.hacerSonido();
    }
}
