package com.adguard.flm.extensions;

import com.adguard.flm.logging.FlmLogger;
import com.adguard.flm.protobuf.AGOuterError;
import com.squareup.wire.m;
import kotlin.jvm.functions.Function1;
import java.util.Objects;

public final class MessageCompanionExtensionsKt {
    private MessageCompanionExtensionsKt() {}

    public static <T extends m> T getOrProcessError(T message, Function1 errorGetter) {
        Objects.requireNonNull(message, "message");
        Objects.requireNonNull(errorGetter, "errorGetter");
        AGOuterError error = (AGOuterError) errorGetter.invoke(message);
        if (error == null) return message;
        FlmLogger.INSTANCE.error$flm_release("The error occurred while processing "
                + message + ", error message: " + error.getMessage(), null);
        return null;
    }
}
