package P7;

/** ReflectJavaAnnotationArguments.kt */
public final class m extends P7.f implements Z7.h {
    public final Class c;

    public m(i8.f item, Class klass) {
        super(item, (kotlin.jvm.internal.h) null);
        kotlin.jvm.internal.p.g((Object) klass, "klass");
        this.c = klass;
    }

    public Z7.x c() {
        P7.z$a item = P7.z.a;
        Class type = this.c;
        P7.z item2 = item.a((java.lang.reflect.Type) type);
        return item2;
    }
}
