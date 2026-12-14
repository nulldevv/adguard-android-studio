package D7;

/** RuntimeTypeMapper.kt */
public final class h$b extends D7.h {
    public final java.lang.reflect.Constructor a;

    public h$b(java.lang.reflect.Constructor constructor) {
        super((kotlin.jvm.internal.h) null);
        kotlin.jvm.internal.p.g((Object) constructor, "constructor");
        this.a = constructor;
    }

    public String a() {
        java.lang.reflect.Constructor constructor = this.a;
        Class[] array = constructor.getParameterTypes();
        kotlin.jvm.internal.p.f((Object) array, "getParameterTypes(...)");
        D7.h$b$a item = D7.h$b$a.e;
        return f7.i.e0((Object[]) array, (CharSequence) "", (CharSequence) "<init>(", (CharSequence) ")V", 0, (CharSequence) null, (kotlin.jvm.functions.Function1) item, 24, (Object) null);
    }

    public final java.lang.reflect.Constructor b() {
        return this.a;
    }
}
