package com.adguard.dnslibs.proxy;

import java.io.Closeable;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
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

        public InitException(InitError initError, String str) {
            super(str);
            this.errorCode = initError;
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

        public NativeReplyHandler(long j10, long j11) {
            this.nativePtr = j10;
            this.completionId = j11;
        }

        private static native void nativeSendReply(long j10, long j11, byte[] bArr);

        @Override // com.adguard.dnslibs.proxy.DnsTunListener.ReplyHandler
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

    public DnsTunListener(int i10, int i11, RequestCallback requestCallback) throws InitException {
        this.state = State.NEW;
        Objects.requireNonNull(requestCallback);
        this.requestCallback = requestCallback;
        long jCreate = create();
        this.nativePtr = jCreate;
        InitResult initResultInit = init(jCreate, i10, i11, requestCallback);
        if (initResultInit.error == null) {
            this.state = State.INITIALIZED;
        } else {
            delete(jCreate);
            throw parseInitError(initResultInit.error);
        }
    }

    private native long create();

    private native void deinit(long j10);

    private native void delete(long j10);

    private native InitResult init(long j10, int i10, int i11, RequestCallback requestCallback);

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

    @Override // java.io.Closeable, java.lang.AutoCloseable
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
