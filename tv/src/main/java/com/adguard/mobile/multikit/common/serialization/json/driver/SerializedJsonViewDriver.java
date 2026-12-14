package com.adguard.mobile.multikit.common.serialization.json.driver;

import kotlin.jvm.internal.p;

/** SerializedJsonViewDriver.android.kt */
public final class SerializedJsonViewDriver {
    public final long a;

    public SerializedJsonViewDriver(long handle) {
        this.a = handle;
    }

    private final native void nativeCloseChild(long handle);

    private final native void nativePush(long handle, int value);

    private final native void nativePush(long handle, String text);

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

    private final native void nativeSet(long handle, String text);

    private final native void nativeSetArray(long handle);

    private final native void nativeSetNull(long handle);

    public final void a() {
        nativeCloseChild(this.a);
    }

    public final long b() {
        return this.a;
    }

    public final void c(int value) {
        nativePush(this.a, value);
    }

    public final void d(String value) {
        p.f(value, "value");
        nativePush(this.a, value);
    }

    public final void e() {
        nativePushNull(this.a);
    }

    public final SerializedJsonViewDriver f() {
        return new SerializedJsonViewDriver(nativePushObjectElement(this.a));
    }

    public final void g(String key, double value) {
        p.f(key, "key");
        nativePut(this.a, key, value);
    }

    public final void h(String key, int value) {
        p.f(key, "key");
        nativePut(this.a, key, value);
    }

    public final void i(String key, long value) {
        p.f(key, "key");
        nativePut(this.a, key, value);
    }

    public final void j(String key, String value) {
        p.f(key, "key");
        p.f(value, "value");
        nativePut(this.a, key, value);
    }

    public final void k(String key, boolean value) {
        p.f(key, "key");
        nativePut(this.a, key, value);
    }

    public final SerializedJsonViewDriver l(String key) {
        p.f(key, "key");
        return new SerializedJsonViewDriver(nativePutArrayField(this.a, key));
    }

    public final void m(String key) {
        p.f(key, "key");
        nativePutNull(this.a, key);
    }

    public final SerializedJsonViewDriver n(String key) {
        p.f(key, "key");
        return new SerializedJsonViewDriver(nativePutObjectField(this.a, key));
    }

    public final void o(String value) {
        p.f(value, "value");
        nativeSet(this.a, value);
    }

    public final void p() {
        nativeSetArray(this.a);
    }

    public final void q() {
        nativeSetNull(this.a);
    }
}
