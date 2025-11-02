public class Main {
    public static void main(String[] args) {
        ConfigService s1 = ConfigService.getInstance();
        ConfigService s2 = ConfigService.getInstance();
        System.out.println(s1 == s2);             
        System.out.println(s1.getEnv());         
    }
}