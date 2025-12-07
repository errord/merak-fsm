package merak.fsm.spring.annotation;

import java.lang.annotation.*;

/**
 * @author error.d@gmail.com
 *     <p>Actions to execute during a transition
 */
@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
@Documented
public @interface OnTransition {

  /** Actions to execute */
  Action[] value();
}
