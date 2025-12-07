package merak.fsm.spring.annotation;

import java.lang.annotation.*;

/**
 * @author error.d@gmail.com
 *     <p>Actions to execute while in a state (on each evaluation)
 */
@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
@Documented
public @interface During {

  /** Actions to execute */
  Action[] value();
}
