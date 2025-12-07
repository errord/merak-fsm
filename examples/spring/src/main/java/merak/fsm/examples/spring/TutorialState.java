package merak.fsm.examples.spring;

/**
 * 中立的多步骤处理状态。
 *
 * @author error.d@gmail.com
 */
public enum TutorialState {
  READY,
  WAITING,
  PROCESSING,
  DONE,
  EXPIRED,
  CANCELLED
}
