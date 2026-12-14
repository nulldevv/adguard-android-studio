package c3;

import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.p;

/** PreparsedPrimitiveView.kt */
public final class e implements f3.a {
    public final char a;
    public final String b;

    public e(char c, String value) {
        p.f(value, "value");
        this.a = c;
        this.b = value;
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
        return null;
    }

    @Override
    public List<String> i() {
        return null;
    }

    @Override
    public <T> T j(Function1 block) {
        p.f(block, "block");
        return null;
    }

    @Override
    public <T> T k(String key, Function1 block) {
        p.f(key, "key");
        p.f(block, "block");
        return null;
    }

    @Override
    public <T> T l(a3.a<T> deserializable) {
        p.f(deserializable, "deserializable");
        return null;
    }

    @Override
    public <T> List<T> m(String key, Function1 iterator) {
        p.f(key, "key");
        p.f(iterator, "iterator");
        return null;
    }

    @Override
    public boolean n() {
        return false;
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

    public e(b entry, String packed) {
        p.f(entry, "entry");
        p.f(packed, "packed");
        char type = entry.a();
        String value = packed.substring(entry.d(), entry.c());
        p.e(value, "substring(...)");
        this.a = type;
        this.b = value;
    }
}
