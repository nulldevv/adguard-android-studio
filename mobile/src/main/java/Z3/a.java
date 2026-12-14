package Z3;

import N8.x;
import N8.y;
import com.adguard.mobile.multikit.common.serialization.json.driver.DeserializedJsonViewDriver;
import com.adguard.mobile.multikit.common.serialization.json.driver.JsonerDriver;
import com.adguard.mobile.multikit.common.serialization.json.driver.SerializedJsonViewDriver;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.p;

/** NativeJsonSerializer.kt */
public final class a implements X3.c {
    public final JsonerDriver a = new JsonerDriver();

    @Override
    public <T> T a(String json, Function1 block) {
        DeserializedJsonViewDriver input;
        p.g(json, "json");
        p.g(block, "block");
        if (x.y(json) || (input = this.a.b(json)) == null) {
            return null;
        }
        try {
            T value = (T) block.invoke(e(json, input));
            return value;
        } catch (Throwable unused) {
            return null;
        } finally {
            input.a();
        }
    }

    @Override
    public <T> T b(String json, X3.a<T> deserializable) {
        DeserializedJsonViewDriver input;
        p.g(json, "json");
        p.g(deserializable, "deserializable");
        if (x.y(json) || (input = this.a.b(json)) == null) {
            return null;
        }
        try {
            T value = deserializable.a(e(json, input));
            return value;
        } catch (Throwable unused) {
            return null;
        } finally {
            input.a();
        }
    }

    @Override
    public String c(X3.b serializable) {
        p.g(serializable, "serializable");
        SerializedJsonViewDriver document = this.a.c();
        try {
            serializable.serialize(new f(document));
            return this.a.d(document);
        } finally {
            this.a.a(document);
        }
    }

    @Override
    public String d(Function1 block) {
        p.g(block, "block");
        SerializedJsonViewDriver document = this.a.c();
        try {
            block.invoke(new f(document));
            return this.a.d(document);
        } finally {
            this.a.a(document);
        }
    }

    public final c4.a e(String str, DeserializedJsonViewDriver input) {
        c4.a view;
        String string = y.f1(str).toString();
        if (string.startsWith("{")) {
            String object = input.d();
            return new d(object != null ? object : "", this.a);
        }
        if (string.startsWith("[")) {
            String array = input.c();
            view = c.e.b(array == null ? "" : array, this.a);
        } else {
            if (!p.b(string, "null")) {
                String value = input.b();
                if (value != null) {
                    string = value;
                }
                return new e('S', string);
            }
            view = new e('N', "");
        }
        return view;
    }
}
