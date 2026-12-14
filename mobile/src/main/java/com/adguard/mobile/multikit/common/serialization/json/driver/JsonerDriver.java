package com.adguard.mobile.multikit.common.serialization.json.driver;

import Y3.a;
import kotlin.jvm.internal.p;

/** JsonerDriver.android.kt */
public final class JsonerDriver {
    private final native void nativeCloseDocument(long handle);

    private final native long nativeCreateDeserializer(String json);

    private final native long nativeCreateDocument();

    private final native String nativeSerialize(long handle);

    public final void a(SerializedJsonViewDriver driver) {
        p.g(driver, "driver");
        nativeCloseDocument(driver.b());
    }

    public final DeserializedJsonViewDriver b(String json) {
        p.g(json, "json");
        a.a.a();
        long handle = nativeCreateDeserializer(json);
        if (handle == 0) {
            return null;
        }
        return new DeserializedJsonViewDriver(handle, json);
    }

    public final SerializedJsonViewDriver c() {
        a.a.a();
        return new SerializedJsonViewDriver(nativeCreateDocument());
    }

    public final String d(SerializedJsonViewDriver driver) {
        p.g(driver, "driver");
        return nativeSerialize(driver.b());
    }
}
