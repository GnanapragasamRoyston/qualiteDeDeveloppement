package r5a08.example.project;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class UserGreatingTest {
    @Test
    public void when_titi_provied_should_return_correct_gretting() {
        //Arrange


        //Act

        String expected = "Bonjour titi";
        String actual = UserGreating.formatGreating("titi");

        //Assert
        Assertions.assertEquals(actual, expected);

    }

    @Test
    public void when_toto_provied_should_return_correct_gretting() {
        //Arrange


        //Act

        String expected = "Bonjour toto";
        String actual = UserGreating.formatGreating("toto");

        //Assert
        Assertions.assertEquals(actual, expected);

    }

    @Test
    public void when_name_is_empty_return_incorrect_gretting() {

        //Arrange
        //Act
        String expected = "Bonjour toto";
        String actual = UserGreating.formatGreating("");

        //Assert
        Assertions.assertEquals(actual, expected);
    }

    @Test
    public void when_name_is_len10_return_incorrect_gretting() {

        //Arrange
        //Act
        String expected = "Bonjour 12345678911";
        String actual = UserGreating.formatGreating("12345678911");

        //Assert
        Assertions.assertEquals(actual, expected);
    }

    @Test
    public void when_name_has_special_character_return_incorrect_gretting() {

        //Arrange


        //Act
        String expected = "Bonjour Roy";
        String actual = UserGreating.formatGreating("Roy");

        //Assert
        Assertions.assertEquals(actual, expected);
    }

}