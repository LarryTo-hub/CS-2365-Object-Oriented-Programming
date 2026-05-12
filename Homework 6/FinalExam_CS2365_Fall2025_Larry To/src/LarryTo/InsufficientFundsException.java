/* Create a custom exception class named InsufficientFundsException, this exception will be used when a withdrawal is not possible due to insufficient balance
 */

package LarryTo;

public class InsufficientFundsException extends RuntimeException {
    public InsufficientFundsException(String message) {
        super(message);
    }
}
