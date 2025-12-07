package merak.fsm.spi;

import java.util.Map;

/**
 * Context copy/update contract. Copies must isolate mutable values from storage and observers.
 * Implement this explicitly for application-specific POJOs.
 *
 * @author error.d@gmail.com
 */
public interface ContextAdapter<C> {
  C copy(C context);

  void apply(C context, Map<String, Object> updates);
}
