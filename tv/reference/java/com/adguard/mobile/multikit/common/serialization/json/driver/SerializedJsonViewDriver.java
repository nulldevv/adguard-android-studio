package com.adguard.mobile.multikit.common.serialization.json.driver;

import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SerializedJsonViewDriver.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000b\n\u0002\b)\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J \u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007H\u0082 ¢\u0006\u0004\b\n\u0010\u000bJ\u0018\u0010\f\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0002H\u0082 ¢\u0006\u0004\b\f\u0010\u0005J\u0018\u0010\r\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0002H\u0082 ¢\u0006\u0004\b\r\u0010\u0005J(\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0082 ¢\u0006\u0004\b\u000f\u0010\u0010J(\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0011H\u0082 ¢\u0006\u0004\b\u000f\u0010\u0012J(\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0002H\u0082 ¢\u0006\u0004\b\u000f\u0010\u0013J(\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0014H\u0082 ¢\u0006\u0004\b\u000f\u0010\u0015J(\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0016H\u0082 ¢\u0006\u0004\b\u000f\u0010\u0017J \u0010\u0018\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u0007H\u0082 ¢\u0006\u0004\b\u0018\u0010\u000bJ \u0010\u0019\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u0007H\u0082 ¢\u0006\u0004\b\u0019\u0010\u001aJ \u0010\u001b\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u0007H\u0082 ¢\u0006\u0004\b\u001b\u0010\u001aJ \u0010\u001c\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007H\u0082 ¢\u0006\u0004\b\u001c\u0010\u000bJ \u0010\u001c\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0011H\u0082 ¢\u0006\u0004\b\u001c\u0010\u001dJ\u0018\u0010\u001e\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0002H\u0082 ¢\u0006\u0004\b\u001e\u0010\u0005J\u0018\u0010\u001f\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002H\u0082 ¢\u0006\u0004\b\u001f\u0010 J\u0018\u0010!\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0002H\u0082 ¢\u0006\u0004\b!\u0010\u0005J\u0015\u0010\"\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\"\u0010#J\r\u0010$\u001a\u00020\t¢\u0006\u0004\b$\u0010%J\r\u0010&\u001a\u00020\t¢\u0006\u0004\b&\u0010%J\u001d\u0010'\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b'\u0010(J\u001d\u0010)\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0011¢\u0006\u0004\b)\u0010*J\u001d\u0010+\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b+\u0010,J\u001d\u0010-\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0014¢\u0006\u0004\b-\u0010.J\u001d\u0010/\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0016¢\u0006\u0004\b/\u00100J\u0015\u00101\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u0007¢\u0006\u0004\b1\u0010#J\u0015\u00102\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u0007¢\u0006\u0004\b2\u00103J\u0015\u00104\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u0007¢\u0006\u0004\b4\u00103J\u0015\u00105\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b5\u0010#J\u0015\u00106\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0011¢\u0006\u0004\b6\u00107J\r\u00108\u001a\u00020\t¢\u0006\u0004\b8\u0010%J\r\u00109\u001a\u00020\u0000¢\u0006\u0004\b9\u0010:J\r\u0010;\u001a\u00020\t¢\u0006\u0004\b;\u0010%R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>¨\u0006?"}, m19802d2 = {"Lcom/adguard/mobile/multikit/common/serialization/json/driver/SerializedJsonViewDriver;", "", "", "navDocPtr", "<init>", "(J)V", "handle", "", "value", "Lm6/E;", "nativeSet", "(JLjava/lang/String;)V", "nativeSetNull", "nativeSetArray", Action.KEY_ATTRIBUTE, "nativePut", "(JLjava/lang/String;Ljava/lang/String;)V", "", "(JLjava/lang/String;I)V", "(JLjava/lang/String;J)V", "", "(JLjava/lang/String;D)V", "", "(JLjava/lang/String;Z)V", "nativePutNull", "nativePutObjectField", "(JLjava/lang/String;)J", "nativePutArrayField", "nativePush", "(JI)V", "nativePushNull", "nativePushObjectElement", "(J)J", "nativeCloseChild", "o", "(Ljava/lang/String;)V", "q", "()V", "p", "j", "(Ljava/lang/String;Ljava/lang/String;)V", "h", "(Ljava/lang/String;I)V", IntegerTokenConverter.CONVERTER_KEY, "(Ljava/lang/String;J)V", "g", "(Ljava/lang/String;D)V", "k", "(Ljava/lang/String;Z)V", "m", "n", "(Ljava/lang/String;)Lcom/adguard/mobile/multikit/common/serialization/json/driver/SerializedJsonViewDriver;", "l", DateTokenConverter.CONVERTER_KEY, "c", "(I)V", "e", "f", "()Lcom/adguard/mobile/multikit/common/serialization/json/driver/SerializedJsonViewDriver;", "a", "J", "b", "()J", "jsoner_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class SerializedJsonViewDriver {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final long navDocPtr;

    public SerializedJsonViewDriver(long j9) {
        this.navDocPtr = j9;
    }

    private final native void nativeCloseChild(long handle);

    private final native void nativePush(long handle, int value);

    private final native void nativePush(long handle, String value);

    private final native void nativePushNull(long handle);

    private final native long nativePushObjectElement(long handle);

    private final native void nativePut(long handle, String key, double value);

    private final native void nativePut(long handle, String key, int value);

    private final native void nativePut(long handle, String key, long value);

    private final native void nativePut(long handle, String key, String value);

    private final native void nativePut(long handle, String key, boolean value);

    private final native long nativePutArrayField(long handle, String key);

    private final native void nativePutNull(long handle, String key);

    private final native long nativePutObjectField(long handle, String key);

    private final native void nativeSet(long handle, String value);

    private final native void nativeSetArray(long handle);

    private final native void nativeSetNull(long handle);

    /* JADX INFO: renamed from: a */
    public final void m11826a() {
        nativeCloseChild(this.navDocPtr);
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final long getNavDocPtr() {
        return this.navDocPtr;
    }

    /* JADX INFO: renamed from: c */
    public final void m11828c(int value) {
        nativePush(this.navDocPtr, value);
    }

    /* JADX INFO: renamed from: d */
    public final void m11829d(String value) {
        Intrinsics.m19859f(value, "value");
        nativePush(this.navDocPtr, value);
    }

    /* JADX INFO: renamed from: e */
    public final void m11830e() {
        nativePushNull(this.navDocPtr);
    }

    /* JADX INFO: renamed from: f */
    public final SerializedJsonViewDriver m11831f() {
        return new SerializedJsonViewDriver(nativePushObjectElement(this.navDocPtr));
    }

    /* JADX INFO: renamed from: g */
    public final void m11832g(String key, double value) {
        Intrinsics.m19859f(key, "key");
        nativePut(this.navDocPtr, key, value);
    }

    /* JADX INFO: renamed from: h */
    public final void m11833h(String key, int value) {
        Intrinsics.m19859f(key, "key");
        nativePut(this.navDocPtr, key, value);
    }

    /* JADX INFO: renamed from: i */
    public final void m11834i(String key, long value) {
        Intrinsics.m19859f(key, "key");
        nativePut(this.navDocPtr, key, value);
    }

    /* JADX INFO: renamed from: j */
    public final void m11835j(String key, String value) {
        Intrinsics.m19859f(key, "key");
        Intrinsics.m19859f(value, "value");
        nativePut(this.navDocPtr, key, value);
    }

    /* JADX INFO: renamed from: k */
    public final void m11836k(String key, boolean value) {
        Intrinsics.m19859f(key, "key");
        nativePut(this.navDocPtr, key, value);
    }

    /* JADX INFO: renamed from: l */
    public final SerializedJsonViewDriver m11837l(String key) {
        Intrinsics.m19859f(key, "key");
        return new SerializedJsonViewDriver(nativePutArrayField(this.navDocPtr, key));
    }

    /* JADX INFO: renamed from: m */
    public final void m11838m(String key) {
        Intrinsics.m19859f(key, "key");
        nativePutNull(this.navDocPtr, key);
    }

    /* JADX INFO: renamed from: n */
    public final SerializedJsonViewDriver m11839n(String key) {
        Intrinsics.m19859f(key, "key");
        return new SerializedJsonViewDriver(nativePutObjectField(this.navDocPtr, key));
    }

    /* JADX INFO: renamed from: o */
    public final void m11840o(String value) {
        Intrinsics.m19859f(value, "value");
        nativeSet(this.navDocPtr, value);
    }

    /* JADX INFO: renamed from: p */
    public final void m11841p() {
        nativeSetArray(this.navDocPtr);
    }

    /* JADX INFO: renamed from: q */
    public final void m11842q() {
        nativeSetNull(this.navDocPtr);
    }
}
