//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
 public class Main {
    public static void main(String[] args) {

        String firstName = "ivan";
        String middleName = "ivanov";
        String lastName = "ivanovich";
        String fullName = capitalizeFirst(middleName) + " " + capitalizeFirst(firstName) + " " + capitalizeFirst(lastName);
        System.out.println(fullName);

        String firstName1 = "Семен";
        String middleName1 = "Семенович";
        String lastName1 = "Иванов";
        String fullName1 = fixYo(lastName1) + " " + fixYo(firstName1) + " " + fixYo(middleName1);
        System.out.println(fullName1);
    }

    public static String capitalizeFirst(String fN) {
        if (fN == null || fN.isEmpty()) {
            return fN;
        }
        return fN.substring(0, 1).toUpperCase() + fN.substring(1);
    }

    public static String fixYo(String str) {
        if (str == null) return null;       // защита от null
        return str.replace("ё", "е");       // возвращаем строку с заменой

    }
}






