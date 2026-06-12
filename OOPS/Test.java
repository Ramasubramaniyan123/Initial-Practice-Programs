enum QUALITY {
    LOW, MEDIUM, HIGH;
}

public class Test {
    public static void main(String[] args) {
        switch (QUALITY.HIGH) {
            case LOW:
                System. out.println("Quality is Low");
                break;
            case MEDIUM:
                System. out.println("Quality is Medium");
                break;
            case HIGH:
                System. out.println("Quality is High");
                break;
            default:
                System. out.println("Unknown Quality");
                break;
        }
    
    }
}