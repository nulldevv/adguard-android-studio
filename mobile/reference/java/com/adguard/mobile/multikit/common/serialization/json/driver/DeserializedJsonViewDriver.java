package com.adguard.mobile.multikit.common.serialization.json.driver;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p568kotlin.Metadata;

/* JADX INFO: compiled from: DeserializedJsonViewDriver.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0010\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0082 ¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u0002H\u0082 ¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\r\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0082 ¢\u0006\u0004\b\r\u0010\tJ\u001a\u0010\u000e\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0082 ¢\u0006\u0004\b\u000e\u0010\tJ\u000f\u0010\u000f\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0011\u0010\u0010J\u000f\u0010\u0012\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0012\u0010\u0010J\r\u0010\u0013\u001a\u00020\n¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0018\u001a\u0004\b\u0019\u0010\u0010¨\u0006\u001a"}, m34209d2 = {"Lcom/adguard/mobile/multikit/common/serialization/json/driver/DeserializedJsonViewDriver;", "", "", "deserializerPtr", "", "json", "<init>", "(JLjava/lang/String;)V", "nativeGetString", "(J)Ljava/lang/String;", "Le7/E;", "nativeCloseDeserializer", "(J)V", "nativePackObject", "nativePackArray", DateTokenConverter.CONVERTER_KEY, "()Ljava/lang/String;", "c", "b", "a", "()V", "J", "getDeserializerPtr", "()J", "Ljava/lang/String;", "getJson", "jsoner_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class DeserializedJsonViewDriver {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final long deserializerPtr;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final String json;

    public DeserializedJsonViewDriver(long j10, String str) {
        this.deserializerPtr = j10;
        this.json = str;
    }

    private final native void nativeCloseDeserializer(long deserializerPtr);

    private final native String nativeGetString(long deserializerPtr);

    private final native String nativePackArray(long deserializerPtr);

    private final native String nativePackObject(long deserializerPtr);

    /* JADX INFO: renamed from: a */
    public final void m23741a() {
        nativeCloseDeserializer(this.deserializerPtr);
    }

    /* JADX INFO: renamed from: b */
    public final String m23742b() {
        return nativeGetString(this.deserializerPtr);
    }

    /* JADX INFO: renamed from: c */
    public final String m23743c() {
        return nativePackArray(this.deserializerPtr);
    }

    /* JADX INFO: renamed from: d */
    public final String m23744d() {
        return nativePackObject(this.deserializerPtr);
    }
}
