package com.adguard.flm.driver;

import com.adguard.flm.support.RustResponseType;
import java.nio.ByteBuffer;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: compiled from: RustResponse.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0000\u0018\u00002\u00020\u0001B3\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0018\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u0002H\u0086 ¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0013R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0013\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, m34209d2 = {"Lcom/adguard/flm/driver/RustResponse;", "Ljava/lang/AutoCloseable;", "", "rustResponseHandle", "Ljava/nio/ByteBuffer;", "resultDataBuffer", "", "ffiError", "flmHandle", "Lcom/adguard/flm/support/RustResponseType;", "responseType", "<init>", "(JLjava/nio/ByteBuffer;ZJLcom/adguard/flm/support/RustResponseType;)V", "Le7/E;", "close", "()V", "handle", "nativeFreeResponse", "(J)V", "J", "Ljava/nio/ByteBuffer;", "getResultDataBuffer", "()Ljava/nio/ByteBuffer;", "Z", "getFfiError", "()Z", "getFlmHandle", "()J", "Lcom/adguard/flm/support/RustResponseType;", "getResponseType", "()Lcom/adguard/flm/support/RustResponseType;", "flm_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class RustResponse implements AutoCloseable {
    private final boolean ffiError;
    private final long flmHandle;
    private final RustResponseType responseType;
    private final ByteBuffer resultDataBuffer;
    private final long rustResponseHandle;

    public RustResponse(long j10, ByteBuffer byteBuffer, boolean z9, long j11, RustResponseType responseType) {
        Intrinsics3.m34267g(responseType, "responseType");
        this.rustResponseHandle = j10;
        this.resultDataBuffer = byteBuffer;
        this.ffiError = z9;
        this.flmHandle = j11;
        this.responseType = responseType;
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        nativeFreeResponse(this.rustResponseHandle);
    }

    public final boolean getFfiError() {
        return this.ffiError;
    }

    public final long getFlmHandle() {
        return this.flmHandle;
    }

    public final RustResponseType getResponseType() {
        return this.responseType;
    }

    public final ByteBuffer getResultDataBuffer() {
        return this.resultDataBuffer;
    }

    public final native void nativeFreeResponse(long handle);
}
