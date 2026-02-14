package shop.exception;

/**
 * Исключение: попытка оформить заказ с пустой корзиной.
 */
public class EmptyCartException extends RuntimeException {

    public EmptyCartException(String message) {
        super(message);
    }
}
