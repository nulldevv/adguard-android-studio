package com.adguard.flm.driver;

import androidx.core.app.NotificationCompat;
import com.adguard.flm.protobuf.Configuration;
import com.adguard.flm.support.FFIMethod;
import com.adguard.flm.support.FilterListManagerConstants;
import com.adguard.flm.support.RustResponseType;
import p466r7.AutoCloseableJVM;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: compiled from: FilterListManagerDriver.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\t\b\u0000\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0018\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\bH\u0086 ¢\u0006\u0004\b\u0011\u0010\u0012J\u0018\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u0013H\u0086 ¢\u0006\u0004\b\u0015\u0010\u0016J(\u0010\u0018\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\bH\u0086 ¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u001a¨\u0006\u001c"}, m34209d2 = {"Lcom/adguard/flm/driver/FilterListManagerDriver;", "Ljava/lang/AutoCloseable;", "Lcom/adguard/flm/protobuf/Configuration;", "configuration", "<init>", "(Lcom/adguard/flm/protobuf/Configuration;)V", "Lcom/adguard/flm/support/FFIMethod;", "method", "", "data", "Lcom/adguard/flm/driver/RustResponse;", NotificationCompat.CATEGORY_CALL, "(Lcom/adguard/flm/support/FFIMethod;[B)Lcom/adguard/flm/driver/RustResponse;", "Le7/E;", "close", "()V", "bytes", "nativeInitProtobuf", "([B)Lcom/adguard/flm/driver/RustResponse;", "", "handle", "nativeFreeHandle", "(J)V", "inputBuffer", "nativeCall", "(JLcom/adguard/flm/support/FFIMethod;[B)Lcom/adguard/flm/driver/RustResponse;", "J", "Companion", "flm_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class FilterListManagerDriver implements AutoCloseable {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final long handle;

    /* JADX INFO: compiled from: FilterListManagerDriver.android.kt */
    @Metadata(m34208d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000b\u0010\u0003\u001a\u0004\u0018\u00010\u0004H\u0086 J\t\u0010\u0005\u001a\u00020\u0006H\u0086 J\u000b\u0010\u0007\u001a\u0004\u0018\u00010\u0004H\u0086 ¨\u0006\b"}, m34209d2 = {"Lcom/adguard/flm/driver/FilterListManagerDriver$Companion;", "", "()V", "generateRandomKey", "Lcom/adguard/flm/driver/RustResponse;", "getConstants", "Lcom/adguard/flm/support/FilterListManagerConstants;", "getDefaultConfiguration", "flm_release"}, m34210k = 1, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public final native RustResponse generateRandomKey();

        public final native FilterListManagerConstants getConstants();

        public final native RustResponse getDefaultConfiguration();

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        System.loadLibrary("filter_list_manager_jni");
    }

    public FilterListManagerDriver(Configuration configuration) throws Exception {
        Intrinsics3.m34267g(configuration, "configuration");
        RustResponse rustResponseNativeInitProtobuf = nativeInitProtobuf(configuration.encode());
        try {
            if (rustResponseNativeInitProtobuf.getFfiError()) {
                throw new RuntimeException("Failed to initialize FilterListManager: FFI error");
            }
            if (rustResponseNativeInitProtobuf.getResponseType() == RustResponseType.FLMHandlePointer) {
                long flmHandle = rustResponseNativeInitProtobuf.getFlmHandle();
                AutoCloseableJVM.m37778a(rustResponseNativeInitProtobuf, null);
                this.handle = flmHandle;
            } else {
                throw new RuntimeException("Expected FLMHandlePointer response type, got: " + rustResponseNativeInitProtobuf.getResponseType());
            }
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                AutoCloseableJVM.m37778a(rustResponseNativeInitProtobuf, th);
                throw th2;
            }
        }
    }

    public final RustResponse call(FFIMethod method, byte[] data) {
        Intrinsics3.m34267g(method, "method");
        Intrinsics3.m34267g(data, "data");
        return nativeCall(this.handle, method, data);
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        nativeFreeHandle(this.handle);
    }

    public final native RustResponse nativeCall(long handle, FFIMethod method, byte[] inputBuffer);

    public final native void nativeFreeHandle(long handle);

    public final native RustResponse nativeInitProtobuf(byte[] bytes);
}
