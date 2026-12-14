package L6;

/** RuntimeTypeMapper.kt */
public final class h$b extends L6.h {
    public final java.lang.reflect.Constructor a;

    public h$b(java.lang.reflect.Constructor constructor) {
        super((kotlin.jvm.internal.h) null);
        kotlin.jvm.internal.p.f((Object) constructor, "constructor");
        this.a = constructor;
    }

    public String a() {
        java.lang.reflect.Constructor constructor = this.a;
        Class[] array = constructor.getParameterTypes();
        kotlin.jvm.internal.p.e((Object) array, "getParameterTypes(...)");
        L6.h$b$a item = L6.h$b$a.e;
        return n6.i.b0((Object[]) array, (CharSequence) "", (CharSequence) "<init>(", (CharSequence) ")V", 0, (CharSequence) null, (kotlin.jvm.functions.Function1) item, 24, (Object) null);
    }

    public final java.lang.reflect.Constructor b() {
        return this.a;
    }
}
