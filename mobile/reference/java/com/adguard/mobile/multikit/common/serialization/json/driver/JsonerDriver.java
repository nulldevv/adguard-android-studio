package com.adguard.mobile.multikit.common.serialization.json.driver;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p244Y3.JsonerNativeLoader;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: compiled from: JsonerDriver.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004H\u0082 ¢\u0006\u0004\b\u0005\u0010\u0006J\u001a\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0007\u001a\u00020\u0004H\u0082 ¢\u0006\u0004\b\t\u0010\nJ\u0018\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u0004H\u0082 ¢\u0006\u0004\b\f\u0010\rJ\u0018\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\bH\u0082 ¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0014\u001a\u00020\u0011¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u0011¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u000e\u001a\u00020\b¢\u0006\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, m34209d2 = {"Lcom/adguard/mobile/multikit/common/serialization/json/driver/JsonerDriver;", "", "<init>", "()V", "", "nativeCreateDocument", "()J", "navDocPtr", "", "nativeSerialize", "(J)Ljava/lang/String;", "Le7/E;", "nativeCloseDocument", "(J)V", "json", "nativeCreateDeserializer", "(Ljava/lang/String;)J", "Lcom/adguard/mobile/multikit/common/serialization/json/driver/SerializedJsonViewDriver;", "c", "()Lcom/adguard/mobile/multikit/common/serialization/json/driver/SerializedJsonViewDriver;", "driver", DateTokenConverter.CONVERTER_KEY, "(Lcom/adguard/mobile/multikit/common/serialization/json/driver/SerializedJsonViewDriver;)Ljava/lang/String;", "a", "(Lcom/adguard/mobile/multikit/common/serialization/json/driver/SerializedJsonViewDriver;)V", "Lcom/adguard/mobile/multikit/common/serialization/json/driver/DeserializedJsonViewDriver;", "b", "(Ljava/lang/String;)Lcom/adguard/mobile/multikit/common/serialization/json/driver/DeserializedJsonViewDriver;", "jsoner_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class JsonerDriver {
    private final native void nativeCloseDocument(long navDocPtr);

    private final native long nativeCreateDeserializer(String json);

    private final native long nativeCreateDocument();

    private final native String nativeSerialize(long navDocPtr);

    /* JADX INFO: renamed from: a */
    public final void m23745a(SerializedJsonViewDriver driver) {
        Intrinsics3.m34267g(driver, "driver");
        nativeCloseDocument(driver.getNavDocPtr());
    }

    /* JADX INFO: renamed from: b */
    public final DeserializedJsonViewDriver m23746b(String json) {
        Intrinsics3.m34267g(json, "json");
        JsonerNativeLoader.f12376a.m13800a();
        long jNativeCreateDeserializer = nativeCreateDeserializer(json);
        if (jNativeCreateDeserializer == 0) {
            return null;
        }
        return new DeserializedJsonViewDriver(jNativeCreateDeserializer, json);
    }

    /* JADX INFO: renamed from: c */
    public final SerializedJsonViewDriver m23747c() {
        JsonerNativeLoader.f12376a.m13800a();
        return new SerializedJsonViewDriver(nativeCreateDocument());
    }

    /* JADX INFO: renamed from: d */
    public final String m23748d(SerializedJsonViewDriver driver) {
        Intrinsics3.m34267g(driver, "driver");
        return nativeSerialize(driver.getNavDocPtr());
    }
}
