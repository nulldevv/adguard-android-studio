package com.adguard.flm.extensions;

import com.adguard.flm.driver.RustResponse;
import com.adguard.flm.logging.FlmLogger;
import com.squareup.wire.m;
import com.squareup.wire.q;
import java.nio.ByteBuffer;
import java.util.Objects;

public final class MessageCompanionExtensions_androidKt {
    private MessageCompanionExtensions_androidKt() {}

    public static <T extends m> T decodeFromResponse(q adapter, RustResponse response) {
        Objects.requireNonNull(adapter, "adapter");
        Objects.requireNonNull(response, "response");
        ByteBuffer buffer = response.getResultDataBuffer();
        if (buffer == null) return null;
        byte[] bytes = new byte[buffer.remaining()];
        buffer.get(bytes);
        try {
            return (T) adapter.decode(bytes);
        } catch (Throwable failure) {
            FlmLogger.INSTANCE.error$flm_release(
                    "The error occurred while decoding from response " + response.getResponseType(), null);
            return null;
        }
    }
}
