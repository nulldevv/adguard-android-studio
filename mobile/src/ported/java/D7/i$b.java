package D7;

/** RuntimeTypeMapper.kt */
public final class i$b extends D7.i {
    public final java.lang.reflect.Method a;
    public final java.lang.reflect.Method b;

    public i$b(java.lang.reflect.Method getterMethod, java.lang.reflect.Method method) {
        super((kotlin.jvm.internal.h) null);
        kotlin.jvm.internal.p.g((Object) getterMethod, "getterMethod");
        this.a = getterMethod;
        this.b = method;
    }

    public String a() {
        java.lang.reflect.Method method = this.a;
        return D7.L.a(method);
    }

    public final java.lang.reflect.Method b() {
        return this.a;
    }

    public final java.lang.reflect.Method c() {
        return this.b;
    }
}
