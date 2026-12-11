package com.electromove.charging.platform.u20211c201.shared.application.result;

import org.jspecify.annotations.NullMarked;

/**
 * Unchecked exception that carries an {@link ApplicationError}.
 *
 * <p>It is used when a failure is detected in a place that cannot return a {@link Result}, such as a
 * synchronous domain event handler. The use case that started the transaction catches it, rolls the
 * transaction back and translates it back into a {@link Result#failure(Object)}.</p>
 *
 * @author Palacin Lazo Gerardo Valentin
 */
@NullMarked
public class ApplicationErrorException extends RuntimeException {
    private final transient ApplicationError error;

    /**
     * Constructor.
     *
     * @param error the application error that describes the failure
     */
    public ApplicationErrorException(ApplicationError error) {
        super(error.message());
        this.error = error;
    }

    /**
     * Gets the application error carried by this exception.
     *
     * @return the {@link ApplicationError}
     */
    public ApplicationError getError() {
        return error;
    }
}
