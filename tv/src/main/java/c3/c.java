package c3;

import V7.w;
import com.adguard.mobile.multikit.common.serialization.json.driver.DeserializedJsonViewDriver;
import com.adguard.mobile.multikit.common.serialization.json.driver.JsonerDriver;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.h;
import kotlin.jvm.internal.p;
import n6.s;

/** PreparsedArrayView.kt */
public final class c implements f3.a {
    public static final a e = new a(null);
    public final String a;
    public final List<b> b;
    public final JsonerDriver c;
    public int d;

    public static final class a {
        public a() {
        }

        public final c a(char c, String packedValue, JsonerDriver jsonerDriver) {
            p.f(packedValue, "packedValue");
            p.f(jsonerDriver, "jsonerDriver");
            return new c(packedValue, c(packedValue, c), jsonerDriver, null);
        }

        public final c b(String packed, JsonerDriver jsonerDriver) {
            p.f(packed, "packed");
            p.f(jsonerDriver, "jsonerDriver");
            return new c(packed, d(packed), jsonerDriver, null);
        }

        public final List<b> c(String packed, char type) {
            int colon = packed.indexOf(':');
            if (colon < 0) return s.m();
            int count = c3.b.length(packed, 0, colon);
            List<b> entries = new ArrayList<>(count);
            int offset = colon + 1;
            while (count-- > 0 && offset < packed.length()) {
                colon = packed.indexOf(':', offset);
                if (colon < 0) break;
                int start = colon + 1;
                int end = start + c3.b.length(packed, offset, colon);
                if (end > packed.length()) break;
                entries.add(new b(type, (char) 0, start, end));
                offset = end;
            }
            return entries;
        }

        public final List<b> d(String packed) {
            List<b> entries = new ArrayList<>();
            int offset = 0;
            while (offset < packed.length()) {
                b entry = c3.b.read(packed, offset);
                if (entry == null) break;
                entries.add(entry);
                offset = entry.c();
            }
            return entries;
        }

        public a(h marker) {
            this();
        }
    }

    public c(String str, List<b> list, JsonerDriver jsonerDriver, h marker) {
        this(str, list, jsonerDriver);
    }

    @Override
    public Long a(String key) {
        p.f(key, "key");
        return null;
    }

    @Override
    public Integer b(String key) {
        p.f(key, "key");
        return null;
    }

    @Override
    public String c() {
        return null;
    }

    @Override
    public Integer d() {
        if (this.d >= this.b.size()) {
            return null;
        }
        b entry = this.b.get(this.d++);
        if (entry.a() == 'N') {
            return null;
        }
        return w.m(r(entry));
    }

    @Override
    public String e() {
        if (this.d >= this.b.size()) {
            return null;
        }
        b entry = this.b.get(this.d++);
        if (entry.a() == 'N') {
            return null;
        }
        return r(entry);
    }

    @Override
    public <T> List<T> f(String key, a3.a<T> deserializable) {
        p.f(key, "key");
        p.f(deserializable, "deserializable");
        return null;
    }

    @Override
    public Boolean g(String key) {
        p.f(key, "key");
        return null;
    }

    @Override
    public <T> List<T> h(Function1 iterator) {
        p.f(iterator, "iterator");
        List<T> values = new ArrayList<>();
        while (n()) {
            values.add((T) iterator.invoke(this));
        }
        return values;
    }

    @Override
    public List<String> i() {
        return null;
    }

    @Override
    public <T> T j(Function1 block) {
        f3.a arrayView;
        p.f(block, "block");
        if (this.d >= this.b.size()) {
            return null;
        }
        b entry = this.b.get(this.d++);
        if (entry.a() == 'N' || (arrayView = q(entry)) == null) {
            return null;
        }
        return (T) block.invoke(arrayView);
    }

    @Override
    public <T> T k(String key, Function1 block) {
        p.f(key, "key");
        p.f(block, "block");
        return null;
    }

    @Override
    public <T> T l(a3.a<T> deserializable) {
        f3.a arrayView;
        p.f(deserializable, "deserializable");
        if (this.d >= this.b.size()) {
            return null;
        }
        b entry = this.b.get(this.d++);
        if (entry.a() == 'N' || (arrayView = q(entry)) == null) {
            return null;
        }
        return deserializable.a(arrayView);
    }

    @Override
    public <T> List<T> m(String key, Function1 iterator) {
        p.f(key, "key");
        p.f(iterator, "iterator");
        return null;
    }

    @Override
    public boolean n() {
        return this.d < this.b.size();
    }

    @Override
    public String o(String key) {
        p.f(key, "key");
        return null;
    }

    @Override
    public <T> T p(String key, a3.a<T> deserializable) {
        p.f(key, "key");
        p.f(deserializable, "deserializable");
        return null;
    }

    public final f3.a q(b entry) {
        String payload = r(entry);
        char type = entry.a();
        if (type == 'P') {
            char subtype = entry.b();
            if (subtype == 'O') {
                return new d(payload, this.c);
            }
            if (subtype == 'A') {
                return e.b(payload, this.c);
            }
            return null;
        }
        if (type != 'O') {
            if (type == 'N') {
                return null;
            }
            return new e(entry.a(), payload);
        }
        DeserializedJsonViewDriver input = this.c.b(payload);
        if (input == null) {
            return null;
        }
        try {
            String objectData = input.d();
            if (objectData == null) {
                objectData = "";
            }
            return new d(objectData, this.c);
        } finally {
            input.a();
        }
    }

    public final String r(b entry) {
        String value = this.a.substring(entry.d(), entry.c());
        p.e(value, "substring(...)");
        return value;
    }

    public c(String str, List<b> list, JsonerDriver jsonerDriver) {
        this.a = str;
        this.b = list;
        this.c = jsonerDriver;
    }
}
