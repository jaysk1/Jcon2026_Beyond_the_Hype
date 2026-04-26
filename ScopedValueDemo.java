public class ScopedValueDemo {

    // 1. Define the container
    public static final ScopedValue<String> USER_ID = ScopedValue.newInstance();
    
    static void processOrder() {
        System.out.println("User from inside is : " + USER_ID.get());
    }

    public static void main(String[] args) {

        // 2. Bind the value for a specific block of execution
        ScopedValue.where(USER_ID, "Alice").run(() -> {
            // Inside this lambda, USER_ID is available
            processOrder(); 
        });

        // 3. Outside the scope → this will throw exception
        System.out.println("User from outside is : " + USER_ID.get());
    }
}