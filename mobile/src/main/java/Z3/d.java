package Z3;

import N8.w;
import N8.y;
import com.adguard.mobile.multikit.common.serialization.json.driver.DeserializedJsonViewDriver;
import com.adguard.mobile.multikit.common.serialization.json.driver.JsonerDriver;
import f7.A;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.h;
import kotlin.jvm.internal.p;
import kotlin.jvm.internal.r;

/** PreparsedObjectView.kt */
public final class d implements c4.a {
    public static final a d = new a(null);
    public final String a;
    public final JsonerDriver b;
    public final HashMap<String, Z3.b> c;

    public static final class a {
        public a() {
        }

        public final HashMap<String, Z3.b> a(String packed) {
            p.g(packed, "packed");
            int capacity = ((packed.length() / 17 + 1) * 4) / 3 + 1;
            HashMap<String, Z3.b> entries = new HashMap<>(capacity);
            int offset = 0;
            while (offset < packed.length()) {
                int colon = packed.indexOf(':', offset);
                if (colon < 0) break;
                int start = colon + 1;
                int end = start + Z3.b.length(packed, offset, colon);
                String key = packed.substring(start, end);
                Z3.b entry = Z3.b.read(packed, end);
                if (entry == null) break;
                entries.put(key, entry);
                offset = entry.c();
            }
            return entries;
        }

        public a(h marker) {
            this();
        }
    }

    public static final class b<T> extends r implements Function1 {
        public final X3.a<T> e;

        public b(X3.a<T> reader) {
            super(1);
            this.e = reader;
        }

        @Override
        public Object invoke(Object view) {
            return a((c4.a) view);
        }

        public final T a(c4.a it) {
            p.g(it, "it");
            return (T) it.o(this.e);
        }
    }

    public d(String packed, JsonerDriver jsonerDriver) {
        p.g(packed, "packed");
        p.g(jsonerDriver, "jsonerDriver");
        this.a = packed;
        this.b = jsonerDriver;
        this.c = d.a(packed);
    }

    private final c4.a r(Z3.b entry) {
        char type = entry.a();
        if (type == 'P') {
            if (entry.b() == 'A') {
                return Z3.c.e.b(t(entry), this.b);
            }
            return null;
        }
        if (type != 'A') {
            return null;
        }
        if (entry.b() != 0) {
            return Z3.c.e.a(entry.b(), t(entry), this.b);
        }
        DeserializedJsonViewDriver input = this.b.b(t(entry));
        if (input == null) {
            return null;
        }
        try {
            String arrayData = input.c();
            if (arrayData == null) {
                arrayData = "";
            }
            return Z3.c.e.b(arrayData, this.b);
        } finally {
            input.a();
        }
    }

    private final c4.a s(Z3.b entry) {
        DeserializedJsonViewDriver input;
        char type = entry.a();
        if (type == 'P') {
            char subtype = entry.b();
            if (subtype == 'O') {
                return new d(t(entry), this.b);
            }
            if (subtype == 'A') {
                return Z3.c.e.b(t(entry), this.b);
            }
            return null;
        }
        String str = "";
        if (type == 'O') {
            DeserializedJsonViewDriver objectInput = this.b.b(t(entry));
            if (objectInput == null) {
                return null;
            }
            try {
                String objectData = objectInput.d();
                if (objectData != null) {
                    str = objectData;
                }
                return new d(str, this.b);
            } finally {
                objectInput.a();
            }
        }
        if (type != 'A') {
            if (type == 'N') {
                return null;
            }
            return new e(entry, this.a);
        }
        if (entry.b() != 0 || (input = this.b.b(t(entry))) == null) {
            return null;
        }
        try {
            String arrayData = input.c();
            if (arrayData != null) {
                str = arrayData;
            }
            return Z3.c.e.b(str, this.b);
        } finally {
            input.a();
        }
    }

    private final String t(Z3.b entry) {
        String value = this.a.substring(entry.d(), entry.c());
        p.f(value, "substring(...)");
        return value;
    }

    @Override
    public Long a(String key) {
        p.g(key, "key");
        Z3.b entry = this.c.get(key);
        if (entry == null || entry.a() == 'N') {
            return null;
        }
        return w.o(t(entry));
    }

    @Override
    public Integer b(String key) {
        p.g(key, "key");
        Z3.b entry = this.c.get(key);
        if (entry == null || entry.a() == 'N') {
            return null;
        }
        return w.m(t(entry));
    }

    @Override
    public String c() {
        return null;
    }

    @Override
    public Integer d() {
        return null;
    }

    @Override
    public String e() {
        return null;
    }

    @Override
    public <T> List<T> f(String key, X3.a<T> deserializable) {
        p.g(key, "key");
        p.g(deserializable, "deserializable");
        List<T> items = u(key, deserializable);
        if (items != null) {
            return A.i0(items);
        }
        return null;
    }

    @Override
    public Boolean g(String key) {
        p.g(key, "key");
        Z3.b entry = this.c.get(key);
        if (entry == null || entry.a() == 'N') {
            return null;
        }
        return y.b1(t(entry));
    }

    @Override
    public <T> List<T> h(Function1 iterator) {
        p.g(iterator, "iterator");
        return null;
    }

    @Override
    public List<String> i() {
        Set<String> keys = this.c.keySet();
        p.f(keys, "<get-keys>(...)");
        return A.Z0(keys);
    }

    @Override
    public <T> T j(Function1 block) {
        p.g(block, "block");
        return null;
    }

    @Override
    public <T> T k(String key, Function1 block) {
        c4.a valueView;
        p.g(key, "key");
        p.g(block, "block");
        Z3.b entry = this.c.get(key);
        if (entry == null || entry.a() == 'N' || (valueView = s(entry)) == null) {
            return null;
        }
        return (T) block.invoke(valueView);
    }

    @Override
    public <T> List<T> l(Function1 iterator) {
        p.g(iterator, "iterator");
        return null;
    }

    @Override
    public <T> List<T> m(String key, Function1 iterator) {
        c4.a nestedView;
        p.g(key, "key");
        p.g(iterator, "iterator");
        Z3.b entry = this.c.get(key);
        if (entry == null || entry.a() == 'N' || (nestedView = r(entry)) == null) {
            return null;
        }
        List<T> values = new ArrayList<>();
        while (nestedView.n()) {
            values.add((T) iterator.invoke(nestedView));
        }
        return values;
    }

    @Override
    public boolean n() {
        return false;
    }

    @Override
    public <T> T o(X3.a<T> deserializable) {
        p.g(deserializable, "deserializable");
        return null;
    }

    @Override
    public String p(String key) {
        p.g(key, "key");
        Z3.b entry = this.c.get(key);
        if (entry == null || entry.a() == 'N') {
            return null;
        }
        return t(entry);
    }

    @Override
    public <T> T q(String key, X3.a<T> deserializable) {
        c4.a valueView;
        p.g(key, "key");
        p.g(deserializable, "deserializable");
        Z3.b entry = this.c.get(key);
        if (entry == null || entry.a() == 'N' || (valueView = s(entry)) == null) {
            return null;
        }
        return deserializable.a(valueView);
    }

    public <T> List<T> u(String key, X3.a<T> deserializable) {
        p.g(key, "key");
        p.g(deserializable, "deserializable");
        return m(key, new b<>(deserializable));
    }
}
