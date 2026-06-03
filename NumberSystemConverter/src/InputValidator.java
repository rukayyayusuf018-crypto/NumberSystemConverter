/*Validates input numbers based on selected number system.
ensures input matches the rules of decimal,binary etc*/
public class InputValidator {
 
    /*Checks if input matches the selected number base.
    @param number input value
    @param base number system
    @return true if valid, false otherwise */
    public static boolean isValid(String number, String base) {

        if (number == null || number.isEmpty()) {
            return false;
        }

        switch (base) {

            case "Decimal":
                return number.matches("\\d+");

            case "Binary":
                return number.matches("[01]+");

            case "Octal":
                return number.matches("[0-7]+");

            case "Hexadecimal":
                return number.matches("[0-9A-Fa-f]+");

            default:
                return false;
        }
    }
}