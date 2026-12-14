package Z3;

import N8.w;
import com.adguard.mobile.multikit.common.serialization.json.driver.DeserializedJsonViewDriver;
import com.adguard.mobile.multikit.common.serialization.json.driver.JsonerDriver;
import f7.s;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.h;
import kotlin.jvm.internal.p;

/** PreparsedArrayView.kt */
public final class c implements c4.a {
    public static final a e = new a(null);
    public final String a;
    public final List<b> b;
    public final JsonerDriver c;
    public int d;

    public static final class a {
        public a() {
        }

        public final c a(char c, String packedValue, JsonerDriver jsonerDriver) {
            p.g(packedValue, "packedValue");
            p.g(jsonerDriver, "jsonerDriver");
            return new c(packedValue, c(packedValue, c), jsonerDriver, null);
        }

        public final c b(String packed, JsonerDriver jsonerDriver) {
            p.g(packed, "packed");
            p.g(jsonerDriver, "jsonerDriver");
            return new c(packed, d(packed), jsonerDriver, null);
        }

        public final List<b> c(String packed, char type) {
            int colon = packed.indexOf(':');
            if (colon < 0) return s.m();
            int count = Z3.b.length(packed, 0, colon);
            List<b> entries = new ArrayList<>(count);
            int offset = colon + 1;
            while (count-- > 0 && offset < packed.length()) {
                colon = packed.indexOf(':', offset);
                if (colon < 0) break;
                int start = colon + 1;
                int end = start + Z3.b.length(packed, offset, colon);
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
                b entry = Z3.b.read(packed, offset);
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
        p.g(key, "key");
        return null;
    }

    @Override
    public Integer b(String key) {
        p.g(key, "key");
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
        return w.m(t(entry));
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
        return t(entry);
    }

    @Override
    public <T> List<T> f(String key, X3.a<T> deserializable) {
        p.g(key, "key");
        p.g(deserializable, "deserializable");
        return null;
    }

    @Override
    public Boolean g(String key) {
        p.g(key, "key");
        return null;
    }

    @Override
    public <T> List<T> h(Function1 iterator) {
        p.g(iterator, "iterator");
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
        c4.a valueView;
        p.g(block, "block");
        if (this.d >= this.b.size()) {
            return null;
        }
        b entry = this.b.get(this.d++);
        if (entry.a() == 'N' || (valueView = s(entry)) == null) {
            return null;
        }
        return (T) block.invoke(valueView);
    }

    @Override
    public <T> T k(String key, Function1 block) {
        p.g(key, "key");
        p.g(block, "block");
        return null;
    }

    @Override
    public <T> List<T> l(Function1 iterator) {
        c4.a nestedView;
        p.g(iterator, "iterator");
        if (this.d >= this.b.size()) {
            return null;
        }
        b entry = this.b.get(this.d++);
        if (entry.a() == 'N' || (nestedView = r(entry)) == null) {
            return null;
        }
        List<T> values = new ArrayList<>();
        while (nestedView.n()) {
            values.add((T) iterator.invoke(nestedView));
        }
        return values;
    }

    @Override
    public <T> List<T> m(String key, Function1 iterator) {
        p.g(key, "key");
        p.g(iterator, "iterator");
        return null;
    }

    @Override
    public boolean n() {
        return this.d < this.b.size();
    }

    @Override
    public <T> T o(X3.a<T> deserializable) {
        c4.a valueView;
        p.g(deserializable, "deserializable");
        if (this.d >= this.b.size()) {
            return null;
        }
        b entry = this.b.get(this.d++);
        if (entry.a() == 'N' || (valueView = s(entry)) == null) {
            return null;
        }
        return deserializable.a(valueView);
    }

    @Override
    public String p(String key) {
        p.g(key, "key");
        return null;
    }

    @Override
    public <T> T q(String key, X3.a<T> deserializable) {
        p.g(key, "key");
        p.g(deserializable, "deserializable");
        return null;
    }

    public final c4.a r(b entry) {
        String payload = t(entry);
        char type = entry.a();
        if (type == 'P') {
            if (entry.b() == 'A') {
                return e.b(payload, this.c);
            }
            return null;
        }
        if (type != 'A') {
            return null;
        }
        if (entry.b() != 0) {
            return e.a(entry.b(), payload, this.c);
        }
        DeserializedJsonViewDriver input = this.c.b(payload);
        if (input == null) {
            return null;
        }
        try {
            String arrayData = input.c();
            if (arrayData == null) {
                arrayData = "";
            }
            return e.b(arrayData, this.c);
        } finally {
            input.a();
        }
    }

    public final c4.a s(b entry) {
        String payload = t(entry);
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

    public final String t(b entry) {
        String value = this.a.substring(entry.d(), entry.c());
        p.f(value, "substring(...)");
        return value;
    }

    public c(String str, List<b> list, JsonerDriver jsonerDriver) {
        this.a = str;
        this.b = list;
        this.c = jsonerDriver;
    }
}
