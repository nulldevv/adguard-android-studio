package A8;

/** AnnotationsTypeAttribute.kt */
public final class k {
    public static final A7.k[] a;
    public static final w7.c b;

    private k() {}

    static {
        Class type = A8.k.class;
        A7.e item = kotlin.jvm.internal.H.d(type, "descriptors");
        kotlin.jvm.internal.B item2 = new kotlin.jvm.internal.B(item, "annotationsAttribute", "getAnnotationsAttribute(Lorg/jetbrains/kotlin/types/TypeAttributes;)Lorg/jetbrains/kotlin/types/AnnotationsTypeAttribute;");
        A7.m item3 = kotlin.jvm.internal.H.h((kotlin.jvm.internal.A) item2);
        A7.k[] array = new A7.k[1];
        array[0] = item3;
        a = array;
        A8.d0$a item4 = A8.d0.i;
        Class type2 = A8.j.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type2);
        H8.n item5 = ((H8.s) item4).c(kClass);
        kotlin.jvm.internal.p.e((Object) item5, "null cannot be cast to non-null type kotlin.properties.ReadOnlyProperty<org.jetbrains.kotlin.types.TypeAttributes, T of org.jetbrains.kotlin.types.TypeAttributes.Companion.attributeAccessor?>");
        b = item5;
    }

    public static final K7.g a(A8.d0 item) {
        kotlin.jvm.internal.p.g((Object) item, "<this>");
        A8.j item2 = A8.k.b(item);
        if (item2 == null) {
            K7.g$a item3 = K7.g.a;
            return item3.b();
        }
        K7.g item4 = item2.e();
        if (item4 != null) {
            return item4;
        }
        K7.g$a item5 = K7.g.a;
        return item5.b();
    }

    public static final A8.j b(A8.d0 item) {
        kotlin.jvm.internal.p.g((Object) item, "<this>");
        w7.c item2 = A8.k.b;
        A7.k[] array = A8.k.a;
        A7.k item3 = array[0];
        Object object = item2.a((Object) item, item3);
        return (A8.j) object;
    }
}
