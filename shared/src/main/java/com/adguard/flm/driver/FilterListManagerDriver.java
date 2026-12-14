package com.adguard.flm.driver;

import com.adguard.flm.protobuf.Configuration;
import com.adguard.flm.support.FFIMethod;
import com.adguard.flm.support.FilterListManagerConstants;
import com.adguard.flm.support.RustResponseType;
import java.util.Objects;
import kotlin.jvm.internal.h;

public final class FilterListManagerDriver implements AutoCloseable {
    public static final Companion Companion = new Companion(null);
    private final long handle;

    static {
        System.loadLibrary("filter_list_manager_jni");
    }

    public static final class Companion {
        private Companion() {}

        public Companion(h marker) {
            this();
        }

        public final native RustResponse generateRandomKey();
        public final native FilterListManagerConstants getConstants();
        public final native RustResponse getDefaultConfiguration();
    }

    public FilterListManagerDriver(Configuration configuration) {
        Objects.requireNonNull(configuration, "configuration");
        try (RustResponse response = nativeInitProtobuf(configuration.encode())) {
            if (response.getFfiError()) {
                throw new RuntimeException("Failed to initialize FilterListManager: FFI error");
            }
            if (response.getResponseType() != RustResponseType.FLMHandlePointer) {
                throw new RuntimeException("Expected FLMHandlePointer response type, got: "
                        + response.getResponseType());
            }
            this.handle = response.getFlmHandle();
        }
    }

    public final RustResponse call(FFIMethod method, byte[] data) {
        Objects.requireNonNull(method, "method");
        Objects.requireNonNull(data, "data");
        return nativeCall(handle, method, data);
    }

    @Override
    public void close() {
        nativeFreeHandle(handle);
    }

    public final native RustResponse nativeCall(long handle, FFIMethod method, byte[] data);
    public final native void nativeFreeHandle(long handle);
    public final native RustResponse nativeInitProtobuf(byte[] configuration);
}
