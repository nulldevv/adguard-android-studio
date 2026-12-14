package c3;

import V7.w;
import V7.y;
import com.adguard.mobile.multikit.common.serialization.json.driver.DeserializedJsonViewDriver;
import com.adguard.mobile.multikit.common.serialization.json.driver.JsonerDriver;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.h;
import kotlin.jvm.internal.p;
import kotlin.jvm.internal.r;
import n6.A;

/** PreparsedObjectView.kt */
public final class d implements f3.a {
    public static final a d = new a(null);
    public final String a;
    public final JsonerDriver b;
    public final HashMap<String, c3.b> c;

    public static final class a {
        public a() {
        }

        public final HashMap<String, c3.b> a(String packed) {
            p.f(packed, "packed");
            int capacity = ((packed.length() / 17 + 1) * 4) / 3 + 1;
            HashMap<String, c3.b> entries = new HashMap<>(capacity);
            int offset = 0;
            while (offset < packed.length()) {
                int colon = packed.indexOf(':', offset);
                if (colon < 0) break;
                int start = colon + 1;
                int end = start + c3.b.length(packed, offset, colon);
                String key = packed.substring(start, end);
                c3.b entry = c3.b.read(packed, end);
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
        public final a3.a<T> e;

        public b(a3.a<T> reader) {
            super(1);
            this.e = reader;
        }

        @Override
        public Object invoke(Object view) {
            return a((f3.a) view);
        }

        public final T a(f3.a it) {
            p.f(it, "it");
            return (T) it.l(this.e);
        }
    }

    public d(String packed, JsonerDriver jsonerDriver) {
        p.f(packed, "packed");
        p.f(jsonerDriver, "jsonerDriver");
        this.a = packed;
        this.b = jsonerDriver;
        this.c = d.a(packed);
    }

    private final f3.a r(c3.b entry) {
        DeserializedJsonViewDriver input;
        char type = entry.a();
        if (type == 'P') {
            char subtype = entry.b();
            if (subtype == 'O') {
                return new d(s(entry), this.b);
            }
            if (subtype == 'A') {
                return c3.c.e.b(s(entry), this.b);
            }
            return null;
        }
        String str = "";
        if (type == 'O') {
            DeserializedJsonViewDriver objectInput = this.b.b(s(entry));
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
        if (entry.b() != 0 || (input = this.b.b(s(entry))) == null) {
            return null;
        }
        try {
            String arrayData = input.c();
            if (arrayData != null) {
                str = arrayData;
            }
            return c3.c.e.b(str, this.b);
        } finally {
            input.a();
        }
    }

    private final String s(c3.b entry) {
        String value = this.a.substring(entry.d(), entry.c());
        p.e(value, "substring(...)");
        return value;
    }

    @Override
    public Long a(String key) {
        p.f(key, "key");
        c3.b entry = this.c.get(key);
        if (entry == null || entry.a() == 'N') {
            return null;
        }
        return w.o(s(entry));
    }

    @Override
    public Integer b(String key) {
        p.f(key, "key");
        c3.b entry = this.c.get(key);
        if (entry == null || entry.a() == 'N') {
            return null;
        }
        return w.m(s(entry));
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
    public <T> List<T> f(String key, a3.a<T> deserializable) {
        p.f(key, "key");
        p.f(deserializable, "deserializable");
        List<T> items = t(key, deserializable);
        if (items != null) {
            return A.j0(items);
        }
        return null;
    }

    @Override
    public Boolean g(String key) {
        p.f(key, "key");
        c3.b entry = this.c.get(key);
        if (entry == null || entry.a() == 'N') {
            return null;
        }
        return y.b1(s(entry));
    }

    @Override
    public <T> List<T> h(Function1 iterator) {
        p.f(iterator, "iterator");
        return null;
    }

    @Override
    public List<String> i() {
        Set<String> keys = this.c.keySet();
        p.e(keys, "<get-keys>(...)");
        return A.Z0(keys);
    }

    @Override
    public <T> T j(Function1 block) {
        p.f(block, "block");
        return null;
    }

    @Override
    public <T> T k(String key, Function1 block) {
        f3.a nestedView;
        p.f(key, "key");
        p.f(block, "block");
        c3.b entry = this.c.get(key);
        if (entry == null || entry.a() == 'N' || (nestedView = r(entry)) == null) {
            return null;
        }
        return (T) block.invoke(nestedView);
    }

    @Override
    public <T> T l(a3.a<T> deserializable) {
        p.f(deserializable, "deserializable");
        return null;
    }

    @Override
    public <T> List<T> m(String key, Function1 iterator) {
        f3.a arrayView;
        p.f(key, "key");
        p.f(iterator, "iterator");
        c3.b entry = this.c.get(key);
        if (entry == null || entry.a() == 'N' || (arrayView = q(entry)) == null) {
            return null;
        }
        List<T> values = new ArrayList<>();
        while (arrayView.n()) {
            values.add((T) iterator.invoke(arrayView));
        }
        return values;
    }

    @Override
    public boolean n() {
        return false;
    }

    @Override
    public String o(String key) {
        p.f(key, "key");
        c3.b entry = this.c.get(key);
        if (entry == null || entry.a() == 'N') {
            return null;
        }
        return s(entry);
    }

    @Override
    public <T> T p(String key, a3.a<T> deserializable) {
        f3.a nestedView;
        p.f(key, "key");
        p.f(deserializable, "deserializable");
        c3.b entry = this.c.get(key);
        if (entry == null || entry.a() == 'N' || (nestedView = r(entry)) == null) {
            return null;
        }
        return deserializable.a(nestedView);
    }

    public final f3.a q(c3.b entry) {
        char type = entry.a();
        if (type == 'P') {
            if (entry.b() == 'A') {
                return c3.c.e.b(s(entry), this.b);
            }
            return null;
        }
        if (type != 'A') {
            return null;
        }
        if (entry.b() != 0) {
            return c3.c.e.a(entry.b(), s(entry), this.b);
        }
        DeserializedJsonViewDriver input = this.b.b(s(entry));
        if (input == null) {
            return null;
        }
        try {
            String arrayData = input.c();
            if (arrayData == null) {
                arrayData = "";
            }
            return c3.c.e.b(arrayData, this.b);
        } finally {
            input.a();
        }
    }

    public <T> List<T> t(String key, a3.a<T> deserializable) {
        p.f(key, "key");
        p.f(deserializable, "deserializable");
        return m(key, new b<>(deserializable));
    }
}
