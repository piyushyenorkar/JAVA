package Question;

public class StaticBlockConfiguration {
    public static void main(String[] args) {
        System.out.println(AppConfig.configMessage);

        new AppConfig();
        new AppConfig();
        
        System.out.println(AppConfig.configMessage);
    }
    
}
class AppConfig{
    static String configMessage;
    static String appName;
    static String version;

    static{
        System.out.println("Static block running...");
        appName = "Pluto Campus";
        version = "1.0";
        configMessage = "Configuration loaded for " + appName + " v" + version;
    }
    AppConfig(){
        System.out.println("Constructer running...");
    }
}