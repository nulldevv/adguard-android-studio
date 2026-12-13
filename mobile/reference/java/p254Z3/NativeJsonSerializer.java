package p254Z3;

import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import com.adguard.mobile.multikit.common.serialization.json.driver.DeserializedJsonViewDriver;
import com.adguard.mobile.multikit.common.serialization.json.driver.JsonerDriver;
import com.adguard.mobile.multikit.common.serialization.json.driver.SerializedJsonViewDriver;
import p139N8.Strings2;
import p139N8.StringsJVM;
import p234X3.JsonDeserializable;
import p234X3.JsonSerializable2;
import p234X3.JsonSerializer2;
import p291c4.DeserializedJsonView;
import p291c4.SerializedJsonView;
import p323e7.Unit;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: Z3.a, reason: use source file name */
/* JADX INFO: compiled from: NativeJsonSerializer.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ%\u0010\r\u001a\u0004\u0018\u00010\u00062\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\tH\u0016¢\u0006\u0004\b\r\u0010\u000eJ-\u0010\u0013\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u000f2\u0006\u0010\u0010\u001a\u00020\u00062\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J3\u0010\u0016\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u000f2\u0006\u0010\u0010\u001a\u00020\u00062\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00028\u00000\tH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u001a\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001e\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u001d¨\u0006\u001f"}, m34209d2 = {"LZ3/a;", "LX3/c;", "<init>", "()V", "LX3/b;", "serializable", "", "c", "(LX3/b;)Ljava/lang/String;", "Lkotlin/Function1;", "Lc4/b;", "Le7/E;", "block", DateTokenConverter.CONVERTER_KEY, "(Lkotlin/jvm/functions/Function1;)Ljava/lang/String;", "T", "json", "LX3/a;", "deserializable", "b", "(Ljava/lang/String;LX3/a;)Ljava/lang/Object;", "Lc4/a;", "a", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "Lcom/adguard/mobile/multikit/common/serialization/json/driver/DeserializedJsonViewDriver;", "driver", "e", "(Ljava/lang/String;Lcom/adguard/mobile/multikit/common/serialization/json/driver/DeserializedJsonViewDriver;)Lc4/a;", "Lcom/adguard/mobile/multikit/common/serialization/json/driver/JsonerDriver;", "Lcom/adguard/mobile/multikit/common/serialization/json/driver/JsonerDriver;", "jsonerDriver", "jsoner_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class NativeJsonSerializer implements JsonSerializer2 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final JsonerDriver jsonerDriver = new JsonerDriver();

    @Override // p234X3.JsonSerializer2
    /* JADX INFO: renamed from: a */
    public <T> T mo13516a(String json, Function1<? super DeserializedJsonView, ? extends T> block) {
        DeserializedJsonViewDriver deserializedJsonViewDriverM23746b;
        Intrinsics3.m34267g(json, "json");
        Intrinsics3.m34267g(block, "block");
        if (StringsJVM.m8997y(json) || (deserializedJsonViewDriverM23746b = this.jsonerDriver.m23746b(json)) == null) {
            return null;
        }
        try {
            T tInvoke = block.invoke(m13958e(json, deserializedJsonViewDriverM23746b));
            deserializedJsonViewDriverM23746b.m23741a();
            return tInvoke;
        } catch (Throwable unused) {
            deserializedJsonViewDriverM23746b.m23741a();
            return null;
        }
    }

    @Override // p234X3.JsonSerializer2
    /* JADX INFO: renamed from: b */
    public <T> T mo13517b(String json, JsonDeserializable<T> deserializable) {
        DeserializedJsonViewDriver deserializedJsonViewDriverM23746b;
        Intrinsics3.m34267g(json, "json");
        Intrinsics3.m34267g(deserializable, "deserializable");
        if (StringsJVM.m8997y(json) || (deserializedJsonViewDriverM23746b = this.jsonerDriver.m23746b(json)) == null) {
            return null;
        }
        try {
            T tMo0a = deserializable.mo0a(m13958e(json, deserializedJsonViewDriverM23746b));
            deserializedJsonViewDriverM23746b.m23741a();
            return tMo0a;
        } catch (Throwable unused) {
            deserializedJsonViewDriverM23746b.m23741a();
            return null;
        }
    }

    @Override // p234X3.JsonSerializer2
    /* JADX INFO: renamed from: c */
    public String mo13518c(JsonSerializable2 serializable) {
        Intrinsics3.m34267g(serializable, "serializable");
        SerializedJsonViewDriver serializedJsonViewDriverM23747c = this.jsonerDriver.m23747c();
        try {
            serializable.serialize(new SerializedJsonViewImpl(serializedJsonViewDriverM23747c));
            return this.jsonerDriver.m23748d(serializedJsonViewDriverM23747c);
        } finally {
            this.jsonerDriver.m23745a(serializedJsonViewDriverM23747c);
        }
    }

    @Override // p234X3.JsonSerializer2
    /* JADX INFO: renamed from: d */
    public String mo13519d(Function1<? super SerializedJsonView, Unit> block) {
        Intrinsics3.m34267g(block, "block");
        SerializedJsonViewDriver serializedJsonViewDriverM23747c = this.jsonerDriver.m23747c();
        try {
            block.invoke(new SerializedJsonViewImpl(serializedJsonViewDriverM23747c));
            return this.jsonerDriver.m23748d(serializedJsonViewDriverM23747c);
        } finally {
            this.jsonerDriver.m23745a(serializedJsonViewDriverM23747c);
        }
    }

    /* JADX INFO: renamed from: e */
    public final DeserializedJsonView m13958e(String json, DeserializedJsonViewDriver driver) {
        DeserializedJsonView preparsedPrimitiveView;
        String string = Strings2.m9051f1(json).toString();
        if (Strings2.m9008J0(string, CoreConstants.CURLY_LEFT, false, 2, null)) {
            String strM23744d = driver.m23744d();
            return new PreparsedObjectView2(strM23744d != null ? strM23744d : "", this.jsonerDriver);
        }
        if (Strings2.m9008J0(string, '[', false, 2, null)) {
            String strM23743c = driver.m23743c();
            preparsedPrimitiveView = strM23743c != null ? PreparsedArrayView.INSTANCE.m13984b(strM23743c, this.jsonerDriver) : PreparsedArrayView.INSTANCE.m13984b("", this.jsonerDriver);
        } else {
            if (!Intrinsics3.m34262b(string, "null")) {
                String strM23742b = driver.m23742b();
                if (strM23742b != null) {
                    string = strM23742b;
                }
                return new PreparsedPrimitiveView('S', string);
            }
            preparsedPrimitiveView = new PreparsedPrimitiveView('N', "");
        }
        return preparsedPrimitiveView;
    }
}
