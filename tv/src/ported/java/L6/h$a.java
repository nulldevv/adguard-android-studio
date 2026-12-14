package L6;

/** RuntimeTypeMapper.kt */
public final class h$a extends L6.h {
    public final Class a;
    public final java.util.List b;

    public h$a(Class jClass) {
        super((kotlin.jvm.internal.h) null);
        kotlin.jvm.internal.p.f((Object) jClass, "jClass");
        this.a = jClass;
        java.lang.reflect.Method[] array = jClass.getDeclaredMethods();
        kotlin.jvm.internal.p.e((Object) array, "getDeclaredMethods(...)");
        L6.h$a$b item = new L6.h$a$b();
        java.util.List list = n6.i.k0((Object[]) array, (java.util.Comparator) item);
        this.b = list;
    }

    public String a() {
        java.util.List list = this.b;
        L6.h$a$a item = L6.h$a$a.e;
        return n6.q.v0((Iterable) list, (CharSequence) "", (CharSequence) "<init>(", (CharSequence) ")V", 0, (CharSequence) null, (kotlin.jvm.functions.Function1) item, 24, (Object) null);
    }

    public final java.util.List b() {
        return this.b;
    }
}
