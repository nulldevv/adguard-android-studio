package L6;

/** RuntimeTypeMapper.kt */
public final class h$c extends L6.h {
    public final java.lang.reflect.Method a;

    public h$c(java.lang.reflect.Method method) {
        super((kotlin.jvm.internal.h) null);
        kotlin.jvm.internal.p.f((Object) method, "method");
        this.a = method;
    }

    public String a() {
        java.lang.reflect.Method method = this.a;
        return L6.L.a(method);
    }

    public final java.lang.reflect.Method b() {
        return this.a;
    }
}
