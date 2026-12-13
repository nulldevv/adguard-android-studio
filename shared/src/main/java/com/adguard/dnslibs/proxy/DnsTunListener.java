package com.adguard.dnslibs.proxy;

import java.io.Closeable;
import java.util.Objects;

public class DnsTunListener implements Closeable {
    private final long nativePtr;
    private RequestCallback requestCallback;
    private State state;

    public enum InitError {
        INVALID_FD,
        INVALID_MTU,
        INVALID_CALLBACK,
        TCPIP_INIT_FAILED
    }

    public static class InitException extends Exception {
        private final InitError errorCode;

        public InitException(InitError errorCode, String str) {
            super(str);
            this.errorCode = errorCode;
        }

        public InitError getErrorCode() {
            return this.errorCode;
        }
    }

    public static class InitResult {
        public String error = null;
    }

    public static class NativeReplyHandler implements ReplyHandler {
        private final long completionId;
        private final long nativePtr;
        private volatile boolean replied = false;

        public NativeReplyHandler(long nativePtr, long completionId) {
            this.nativePtr = nativePtr;
            this.completionId = completionId;
        }

        private static native void nativeSendReply(long j, long j2, byte[] bArr);

        @Override
        public void onReply(byte[] bArr) {
            if (this.replied) {
                return;
            }
            synchronized (this) {
                try {
                    if (!this.replied) {
                        this.replied = true;
                        nativeSendReply(this.nativePtr, this.completionId, bArr);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @FunctionalInterface
    public interface ReplyHandler {
        void onReply(byte[] bArr);
    }

    @FunctionalInterface
    public interface RequestCallback {
        void onRequest(byte[] bArr, ReplyHandler replyHandler);
    }

    public enum State {
        NEW,
        INITIALIZED,
        CLOSED
    }

    static {
        System.loadLibrary("adguard-dns");
    }

    public DnsTunListener(int i, int i2, RequestCallback requestCallback) throws InitException {
        this.state = State.NEW;
        Objects.requireNonNull(requestCallback);
        this.requestCallback = requestCallback;
        long jCreate = create();
        this.nativePtr = jCreate;
        InitResult initResultInit = init(jCreate, i, i2, requestCallback);
        if (initResultInit.error == null) {
            this.state = State.INITIALIZED;
        } else {
            delete(jCreate);
            throw parseInitError(initResultInit.error);
        }
    }

    private native long create();

    private native void deinit(long j);

    private native void delete(long j);

    private native InitResult init(long j, int i, int i2, RequestCallback requestCallback);

    private static InitException parseInitError(String str) {
        if (str.contains("Invalid file descriptor")) {
            return new InitException(InitError.INVALID_FD, str);
        }
        if (str.contains("Invalid MTU")) {
            return new InitException(InitError.INVALID_MTU, str);
        }
        if (str.contains("Callback is null")) {
            return new InitException(InitError.INVALID_CALLBACK, str);
        }
        return str.contains("Failed to initialize tcpip stack") ? new InitException(InitError.TCPIP_INIT_FAILED, str) : new InitException(InitError.TCPIP_INIT_FAILED, str);
    }

    @Override
    public void close() {
        if (this.state == State.INITIALIZED) {
            deinit(this.nativePtr);
            this.state = State.NEW;
        }
        if (this.state == State.NEW) {
            delete(this.nativePtr);
            this.state = State.CLOSED;
        }
        this.requestCallback = null;
    }
}
