/* Handles number system conversions between Decimal, 
Binary, Octal and Hexadecimal*/

public class NumberConverter {
    /**
 * Converts a number from one base to another.
 *
 * @param number the input number
 * @param from source number system
 * @param to target number system
 * @return converted value
 */
     public static String convert(String number, String from, String to) {

        int decimal = toDecimal(number, from);
        return fromDecimal(decimal, to);
     }

     /*converts a number from a given base to decimal
     @param number the input number
     @param from the source number system
     @return decimal representation of the number */

     private static int toDecimal(String number, String from) {

        switch (from) {
            case "Decimal":
                return Integer.parseInt(number);

            case "Binary":
                return Integer.parseInt(number, 2);

            case "Octal":
                return Integer.parseInt(number, 8);

            case "Hexadecimal":
                return Integer.parseInt(number, 16);

            default:
                throw new IllegalArgumentException("Invalid source base");
        }
     }

     /*converts a decimal number to the target number system.
     @param decimal the decimal value
     @param to the target number system
     @return converted number as a string */ 

     private static String fromDecimal(int decimal, String to) {

        switch (to) {
            case "Decimal":
                return String.valueOf(decimal);

            case "Binary":
                return Integer.toBinaryString(decimal);

            case "Octal":
                return Integer.toOctalString(decimal);

            case "Hexadecimal":
                return Integer.toHexString(decimal).toUpperCase();

            default:
                throw new IllegalArgumentException("Invalid target base");

            
        }
     }
}  