package excepciones;

public class ReservaNoExisteException extends RuntimeException {
  public ReservaNoExisteException(String message) {
    super(message);
  }
}
