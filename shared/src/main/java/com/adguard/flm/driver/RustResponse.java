package com.adguard.flm.driver;

import com.adguard.flm.support.RustResponseType;
import java.nio.ByteBuffer;
import java.util.Objects;

/** The native response owns its result buffer until close(). */
public final class RustResponse implements AutoCloseable {
    private final long rustResponseHandle;
    private final ByteBuffer resultDataBuffer;
    private final boolean ffiError;
    private final long flmHandle;
    private final RustResponseType responseType;

    public RustResponse(long rustResponseHandle, ByteBuffer resultDataBuffer, boolean ffiError,
                        long flmHandle, RustResponseType responseType) {
        this.rustResponseHandle = rustResponseHandle;
        this.resultDataBuffer = resultDataBuffer;
        this.ffiError = ffiError;
        this.flmHandle = flmHandle;
        this.responseType = Objects.requireNonNull(responseType, "responseType");
    }

    public final boolean getFfiError() {
        return ffiError;
    }

    public final long getFlmHandle() {
        return flmHandle;
    }

    public final ByteBuffer getResultDataBuffer() {
        return resultDataBuffer;
    }

    public final RustResponseType getResponseType() {
        return responseType;
    }

    public final native void nativeFreeResponse(long handle);

    @Override
    public void close() {
        nativeFreeResponse(rustResponseHandle);
    }
}
