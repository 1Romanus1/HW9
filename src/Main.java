//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
 public class Main {
    public static void main(String[] args) {

        String firstName = "ivan";
        String middleName = "ivanovich";
        String lastName = "ivanov";

        String fullName = buildFullName(lastName, firstName, middleName);
        System.out.println("Тест 1: " + fullName);

        firstName = "vasiliy";
        middleName = "vasilyvich";
        lastName = "Vasil`ev";

        fullName = buildFullName(firstName, middleName, lastName);
        System.out.println("Тест 2: " + fullName);

        String firstName1 = "Семен";
        String middleName1 = "Семенович";
        String lastName1 = "Иванов";
        String fullName1 = fixYo(lastName1) + " " + fixYo(firstName1) + " " + fixYo(middleName1);
        System.out.println("Тест 3: " + fullName1);

        String empty = "";
        System.out.println("Тест 4: " + capitalizeFirst(empty));

        String nullStr = null;
        System.out.println("Тест 5: " + fixYo(nullStr));

        String mixed = "семён";
        System.out.println("Тест 6: " + capitalizeFirst(fixYo(mixed)));
    }

    public static String capitalizeFirst(String fN) {
        if (fN == null || fN.isEmpty()) {
            return fN;
        }
        return fN.substring(0, 1).toUpperCase() + fN.substring(1);
    }



    public static String fixYo(String str) {
        if (str == null) return null;
        return str.replace("ё", "е");

    }

    public static String buildFullName(String first, String middle, String last) {
        return capitalizeFirst(first) + " " +
                capitalizeFirst(middle) + " " +
                capitalizeFirst(last);
    }
}






