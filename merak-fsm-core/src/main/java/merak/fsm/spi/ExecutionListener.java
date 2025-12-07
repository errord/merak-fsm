package merak.fsm.spi;

/**
 * Adapter point for metrics/tracing. Listener failures cannot undo a committed execution.
 *
 * @author error.d@gmail.com
 */
@FunctionalInterface
public interface ExecutionListener<S> {
  void onExecution(ExecutionEvent<S> event);
}
