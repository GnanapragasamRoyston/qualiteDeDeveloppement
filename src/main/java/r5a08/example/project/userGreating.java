package r5a08.example.project;

public class userGreating {
    public static String formatGreating(String name){
        if (name == null || name.trim().isEmpty()) {
            throw new UserGreetingFailureException("Erreur :Le nom ne doit pas être vide");
        }

        return "Bonjour, " + name;

    }
}
