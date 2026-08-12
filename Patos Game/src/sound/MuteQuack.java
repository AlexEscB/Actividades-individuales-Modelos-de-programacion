package sound;
// Implementación de QuackBehavior: el pato no hace ningún sonido.
public class MuteQuack implements QuackBehavior {
    @Override
    public void quack() {
        System.out.println("<< silencio >>");
    }
}
