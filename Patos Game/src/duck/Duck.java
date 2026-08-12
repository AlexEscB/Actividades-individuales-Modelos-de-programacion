package duck;
// Clase abstracta base para todos los patos.
// Aplica el patrón Strategy: en lugar de heredar fly()/quack(), Duck delega
// esas acciones en objetos de comportamiento (composición en vez de herencia).

import fly.FlyBehavior;
import sound.QuackBehavior;

public abstract class Duck {

    // Variables de instancia declaradas como el TIPO INTERFAZ del comportamiento.
    // Guardan una referencia al comportamiento concreto en tiempo de ejecución.
    protected FlyBehavior flyBehavior;
    protected QuackBehavior quackBehavior;

    public Duck() { }

    // Cada subclase decide cómo se ve (esto no varía con el patrón Strategy).
    public abstract void display();

    // Delega el vuelo al objeto de comportamiento asignado.
    public void performFly() {
        flyBehavior.fly();
    }

    // Delega el sonido al objeto de comportamiento asignado.
    public void performQuack() {
        quackBehavior.quack();
    }

    // Comportamiento común a todos los patos (no varía entre subclases).
    public void swim() {
        System.out.println("Todos los patos flotan, ¡incluso los señuelos!");
    }

    // Permite cambiar el comportamiento de vuelo en tiempo de ejecución.
    public void setFlyBehavior(FlyBehavior fb) {
        this.flyBehavior = fb;
    }

    // Permite cambiar el comportamiento de sonido en tiempo de ejecución.
    public void setQuackBehavior(QuackBehavior qb) {
        this.quackBehavior = qb;
    }
}
