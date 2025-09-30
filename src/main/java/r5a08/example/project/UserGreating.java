package r5a08.example.project;

public class UserGreating {
    private void checkNameIsEmpty(String name) {
        if(name.isEmpty()) {
            throw new UserGreatingFailureException("name ne doit pas etre vide");
        }
    }
    private void checkNameIsTooLong(String name) {
        if(name.length()>10) {
            throw new UserGreatingFailureException("le nom ne doit pas depasser len 10");
        }
    }
    private void checkNameContainsSpecialChars(String name) {
        if(!name.matches(".*[^a-zA-Z0-9].*")) {
            throw new UserGreatingFailureException("pas de caractere speciaux");
        }
    }
    public static String formatGreating(String name) {
        checkNameIsEmpty();
        checkNameIsTooLong();
        checkNameContainsSpecialChars();
        return "Bonjour " + name;
    }

}
