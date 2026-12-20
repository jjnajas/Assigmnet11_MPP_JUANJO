package prob12;

import java.util.Optional;


public class MySingletonLazy {

    private static MySingletonLazy instance = null;

    private MySingletonLazy() {
    }

    public static MySingletonLazy getInstance() {

        instance = Optional.ofNullable(instance)
                .orElseGet(() -> new MySingletonLazy());

        return instance;
    }

    public static void main(String[] args) {

        MySingletonLazy obj1 = MySingletonLazy.getInstance();
        MySingletonLazy obj2 = MySingletonLazy.getInstance();


        if (obj1 == obj2) {
            System.out.println("Singleton works! Both objects are the same instance.");
        } else {
            System.out.println("Singleton does not work!");
        }
    }
}
