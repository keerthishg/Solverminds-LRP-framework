package commonMethods;

public class RunBatFromJava {
    public static void main(String[] args) {
        try {
            Process p = Runtime.getRuntime().exec("cmd /c start run.bat");
            p.waitFor();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
