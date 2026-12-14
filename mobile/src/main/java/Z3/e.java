package Z3;

import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.p;

/** PreparsedPrimitiveView.kt */
public final class e implements c4.a {
    public final char a;
    public final String b;

    public e(char c, String value) {
        p.g(value, "value");
        this.a = c;
        this.b = value;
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
        if (this.a == 'N') {
            return null;
        }
        return this.b;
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
        return null;
    }

    @Override
    public List<String> i() {
        return null;
    }

    @Override
    public <T> T j(Function1 block) {
        p.g(block, "block");
        return null;
    }

    @Override
    public <T> T k(String key, Function1 block) {
        p.g(key, "key");
        p.g(block, "block");
        return null;
    }

    @Override
    public <T> List<T> l(Function1 iterator) {
        p.g(iterator, "iterator");
        return null;
    }

    @Override
    public <T> List<T> m(String key, Function1 iterator) {
        p.g(key, "key");
        p.g(iterator, "iterator");
        return null;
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
        return null;
    }

    @Override
    public <T> T q(String key, X3.a<T> deserializable) {
        p.g(key, "key");
        p.g(deserializable, "deserializable");
        return null;
    }

    public e(b entry, String packed) {
        p.g(entry, "entry");
        p.g(packed, "packed");
        char type = entry.a();
        String value = packed.substring(entry.d(), entry.c());
        p.f(value, "substring(...)");
        this.a = type;
        this.b = value;
    }
}
