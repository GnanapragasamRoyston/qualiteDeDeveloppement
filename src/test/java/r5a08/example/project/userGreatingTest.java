package r5a08.example.project;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class userGreatingTest {
    @Test
    public void when_titi_provided_should_return_correct_greeting() {

        String expected = "Bonjour, titi";
        String actual = userGreating.formatGreating("titi");
        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void when_name_provide_should_return_correct_greeting() {
        String expected = "Bonjour, t";
        String actual = userGreating.formatGreating("t");
        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void when_name_is_void_return_exception() {
            String expected = "Erreur :Le nom ne doit pas être vide";
            String actual = userGreating.formatGreating("");
            Assertions.assertEquals(expected, actual);


    }
}
