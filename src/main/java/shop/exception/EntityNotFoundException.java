package shop.exception;

/**
 * Исключение: сущность не найдена.
 */
public class EntityNotFoundException extends RuntimeException {

    public EntityNotFoundException(String message) {
        super(message);
    }
}
