package merak.fsm.spring.annotation;

import java.lang.annotation.*;

/**
 * @author error.d@gmail.com
 *
 * Actions to execute when entering a state
 */
@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
@Documented
public @interface OnEntry {

    /**
     * Actions to execute
     */
    Action[] value();
}
