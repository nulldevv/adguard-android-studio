package X6;

/** ReflectJavaAnnotationArguments.kt */
public final class m extends X6.f implements h7.h {
    public final Class c;

    public m(q7.f item, Class klass) {
        super(item, (kotlin.jvm.internal.h) null);
        kotlin.jvm.internal.p.f((Object) klass, "klass");
        this.c = klass;
    }

    public h7.x c() {
        X6.z$a item = X6.z.a;
        Class type = this.c;
        X6.z item2 = item.a((java.lang.reflect.Type) type);
        return item2;
    }
}
