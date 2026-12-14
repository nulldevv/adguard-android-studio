package com.adguard.mobile.multikit.common.serialization.json.driver;

/** DeserializedJsonViewDriver.android.kt */
public final class DeserializedJsonViewDriver {
    public final long a;
    public final String b;

    public DeserializedJsonViewDriver(long handle, String json) {
        this.a = handle;
        this.b = json;
    }

    private final native void nativeCloseDeserializer(long handle);

    private final native String nativeGetString(long handle);

    private final native String nativePackArray(long handle);

    private final native String nativePackObject(long handle);

    public final void a() {
        nativeCloseDeserializer(this.a);
    }

    public final String b() {
        return nativeGetString(this.a);
    }

    public final String c() {
        return nativePackArray(this.a);
    }

    public final String d() {
        return nativePackObject(this.a);
    }
}
