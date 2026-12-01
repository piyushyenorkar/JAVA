package CoreConcept.UserInputKeywords;

public class InstanceInitializeblock {
    public static void main(String[] args) {
        System.out.println("Main starts");
        new InstanceInitializeblock();
    }
    static {
        System.out.println("1. static block");
    }
    {
        System.out.println("2. instance block");
    }
}
