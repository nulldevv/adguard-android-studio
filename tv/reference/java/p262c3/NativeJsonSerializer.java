package p262c3;

import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import com.adguard.mobile.multikit.common.serialization.json.driver.DeserializedJsonViewDriver;
import com.adguard.mobile.multikit.common.serialization.json.driver.JsonerDriver;
import com.adguard.mobile.multikit.common.serialization.json.driver.SerializedJsonViewDriver;
import p197V7.Strings2;
import p197V7.StringsJVM;
import p238a3.JsonDeserializable;
import p238a3.JsonSerializable2;
import p238a3.JsonSerializer2;
import p303f3.DeserializedJsonView;
import p303f3.SerializedJsonView;
import p376m6.Unit;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: c3.a, reason: use source file name */
/* JADX INFO: compiled from: NativeJsonSerializer.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ%\u0010\r\u001a\u0004\u0018\u00010\u00062\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\tH\u0016¢\u0006\u0004\b\r\u0010\u000eJ-\u0010\u0013\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u000f2\u0006\u0010\u0010\u001a\u00020\u00062\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J3\u0010\u0016\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u000f2\u0006\u0010\u0010\u001a\u00020\u00062\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00028\u00000\tH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u001a\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001e\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u001d¨\u0006\u001f"}, m19802d2 = {"Lc3/a;", "La3/c;", "<init>", "()V", "La3/b;", "serializable", "", "c", "(La3/b;)Ljava/lang/String;", "Lkotlin/Function1;", "Lf3/b;", "Lm6/E;", "block", DateTokenConverter.CONVERTER_KEY, "(Lkotlin/jvm/functions/Function1;)Ljava/lang/String;", "T", "json", "La3/a;", "deserializable", "a", "(Ljava/lang/String;La3/a;)Ljava/lang/Object;", "Lf3/a;", "b", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "Lcom/adguard/mobile/multikit/common/serialization/json/driver/DeserializedJsonViewDriver;", "driver", "e", "(Ljava/lang/String;Lcom/adguard/mobile/multikit/common/serialization/json/driver/DeserializedJsonViewDriver;)Lf3/a;", "Lcom/adguard/mobile/multikit/common/serialization/json/driver/JsonerDriver;", "Lcom/adguard/mobile/multikit/common/serialization/json/driver/JsonerDriver;", "jsonerDriver", "jsoner_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class NativeJsonSerializer implements JsonSerializer2 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final JsonerDriver jsonerDriver = new JsonerDriver();

    @Override // p238a3.JsonSerializer2
    /* JADX INFO: renamed from: a */
    public <T> T mo8706a(String json, JsonDeserializable<T> deserializable) {
        DeserializedJsonViewDriver deserializedJsonViewDriverM11823b;
        Intrinsics.m19859f(json, "json");
        Intrinsics.m19859f(deserializable, "deserializable");
        if (StringsJVM.m7143y(json) || (deserializedJsonViewDriverM11823b = this.jsonerDriver.m11823b(json)) == null) {
            return null;
        }
        try {
            T tMo7a = deserializable.mo7a(m10202e(json, deserializedJsonViewDriverM11823b));
            deserializedJsonViewDriverM11823b.m11818a();
            return tMo7a;
        } catch (Throwable unused) {
            deserializedJsonViewDriverM11823b.m11818a();
            return null;
        }
    }

    @Override // p238a3.JsonSerializer2
    /* JADX INFO: renamed from: b */
    public <T> T mo8707b(String json, Function1<? super DeserializedJsonView, ? extends T> block) {
        DeserializedJsonViewDriver deserializedJsonViewDriverM11823b;
        Intrinsics.m19859f(json, "json");
        Intrinsics.m19859f(block, "block");
        if (StringsJVM.m7143y(json) || (deserializedJsonViewDriverM11823b = this.jsonerDriver.m11823b(json)) == null) {
            return null;
        }
        try {
            T tInvoke = block.invoke(m10202e(json, deserializedJsonViewDriverM11823b));
            deserializedJsonViewDriverM11823b.m11818a();
            return tInvoke;
        } catch (Throwable unused) {
            deserializedJsonViewDriverM11823b.m11818a();
            return null;
        }
    }

    @Override // p238a3.JsonSerializer2
    /* JADX INFO: renamed from: c */
    public String mo8708c(JsonSerializable2 serializable) {
        Intrinsics.m19859f(serializable, "serializable");
        SerializedJsonViewDriver serializedJsonViewDriverM11824c = this.jsonerDriver.m11824c();
        try {
            serializable.serialize(new SerializedJsonViewImpl(serializedJsonViewDriverM11824c));
            return this.jsonerDriver.m11825d(serializedJsonViewDriverM11824c);
        } finally {
            this.jsonerDriver.m11822a(serializedJsonViewDriverM11824c);
        }
    }

    @Override // p238a3.JsonSerializer2
    /* JADX INFO: renamed from: d */
    public String mo8709d(Function1<? super SerializedJsonView, Unit> block) {
        Intrinsics.m19859f(block, "block");
        SerializedJsonViewDriver serializedJsonViewDriverM11824c = this.jsonerDriver.m11824c();
        try {
            block.invoke(new SerializedJsonViewImpl(serializedJsonViewDriverM11824c));
            return this.jsonerDriver.m11825d(serializedJsonViewDriverM11824c);
        } finally {
            this.jsonerDriver.m11822a(serializedJsonViewDriverM11824c);
        }
    }

    /* JADX INFO: renamed from: e */
    public final DeserializedJsonView m10202e(String json, DeserializedJsonViewDriver driver) {
        DeserializedJsonView preparsedPrimitiveView;
        String string = Strings2.m7197f1(json).toString();
        if (Strings2.m7154J0(string, CoreConstants.CURLY_LEFT, false, 2, null)) {
            String strM11821d = driver.m11821d();
            return new PreparsedObjectView2(strM11821d != null ? strM11821d : "", this.jsonerDriver);
        }
        if (Strings2.m7154J0(string, '[', false, 2, null)) {
            String strM11820c = driver.m11820c();
            preparsedPrimitiveView = strM11820c != null ? PreparsedArrayView.INSTANCE.m10226b(strM11820c, this.jsonerDriver) : PreparsedArrayView.INSTANCE.m10226b("", this.jsonerDriver);
        } else {
            if (!Intrinsics.m19854a(string, "null")) {
                String strM11819b = driver.m11819b();
                if (strM11819b != null) {
                    string = strM11819b;
                }
                return new PreparsedPrimitiveView('S', string);
            }
            preparsedPrimitiveView = new PreparsedPrimitiveView('N', "");
        }
        return preparsedPrimitiveView;
    }
}
