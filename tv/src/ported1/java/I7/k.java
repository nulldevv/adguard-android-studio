package I7;

/** AnnotationsTypeAttribute.kt */
public final class k {
    public static final I6.k[] a;
    public static final E6.c b;

    private k() {}

    static {
        Class type = I7.k.class;
        I6.e item = kotlin.jvm.internal.G.d(type, "descriptors");
        kotlin.jvm.internal.B item2 = new kotlin.jvm.internal.B(item, "annotationsAttribute", "getAnnotationsAttribute(Lorg/jetbrains/kotlin/types/TypeAttributes;)Lorg/jetbrains/kotlin/types/AnnotationsTypeAttribute;");
        I6.m item3 = kotlin.jvm.internal.G.h((kotlin.jvm.internal.A) item2);
        I6.k[] array = new I6.k[1];
        array[0] = item3;
        a = array;
        I7.d0$a item4 = I7.d0.i;
        Class type2 = I7.j.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type2);
        P7.n item5 = ((P7.s) item4).c(kClass);
        kotlin.jvm.internal.p.d((Object) item5, "null cannot be cast to non-null type kotlin.properties.ReadOnlyProperty<org.jetbrains.kotlin.types.TypeAttributes, T of org.jetbrains.kotlin.types.TypeAttributes.Companion.attributeAccessor?>");
        b = item5;
    }

    public static final S6.g a(I7.d0 item) {
        kotlin.jvm.internal.p.f((Object) item, "<this>");
        I7.j item2 = I7.k.b(item);
        if (item2 == null) {
            S6.g$a item3 = S6.g.b;
            return item3.b();
        }
        S6.g item4 = item2.e();
        if (item4 != null) {
            return item4;
        }
        S6.g$a item5 = S6.g.b;
        return item5.b();
    }

    public static final I7.j b(I7.d0 item) {
        kotlin.jvm.internal.p.f((Object) item, "<this>");
        E6.c item2 = I7.k.b;
        I6.k[] array = I7.k.a;
        I6.k item3 = array[0];
        Object object = item2.a((Object) item, item3);
        return (I7.j) object;
    }
}
