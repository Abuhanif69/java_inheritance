public class Inheritance {
    public static void main(String[] args) {
        String greeting = ("Salaam Shabaab");
        System.out.println(greeting.charAt(7));
        System.out.println(greeting.length());
        System.out.println(greeting.substring(7));
        System.out.println(greeting.substring(0, 6));
        System.out.println(greeting.substring(8, 12));

        String firstName = "Amr";
        String lastName = "Al-Tbrahim";
        String fullName = lastName + " " + firstName;
        System.out.println(fullName);

        String Course = "COSC";
        int Code = 211;
        String Coursecode = Course + Code;
        System.out.println(Coursecode);
        System.out.println("sum =" + 5 + 6);
        System.out.println("sum =" + (5 + 6));

        String s1 = "Salaam";
        String s2 = "Shabaab";
        String s3 = "SALAAM";

        System.out.println(s1.equals(s2));
        System.out.println(s1.equals("Salaam"));
        System.out.println(s1.equalsIgnoreCase(s3));
        System.out.println(s1.equals(s3));

        System.out.println(s1.compareTo(s2));
        System.out.println(s2.compareTo(s1));
        System.out.println(s1.compareToIgnoreCase(s3));

        String greetings = "Salaam Shabaab";
        System.out.println(greetings.indexOf('a'));
        System.out.println(greetings.lastIndexOf('a'));
        System.out.println(greetings.indexOf(98));
        System.out.println(greetings.indexOf("haba"));

        System.out.println(greetings.toLowerCase());
        System.out.println(greetings.toUpperCase());

        System.out.println("Salaam".trim());
        System.out.println(greetings.trim());

    }
}
