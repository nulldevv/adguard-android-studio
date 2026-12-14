package C7;

/** reflectLambda.kt */
public final class d {
    private d() {}

    public static final A7.f a(kotlin.Function function) {
        kotlin.jvm.internal.p.g((Object) function, "<this>");
        Class type = function.getClass();
        Class type2 = kotlin.Metadata.class;
        java.lang.annotation.Annotation annotation = type.getAnnotation(type2);
        kotlin.Metadata metadata = (kotlin.Metadata) annotation;
        if (metadata != null) {
            String[] array = metadata.d1();
            int length = array.length;
            if (length != 0) {
                if (array != null) {
                    String[] array2 = metadata.d2();
                    e7.n item = h8.i.j(array, array2);
                    Object object = item.a();
                    h8.f item2 = (h8.f) object;
                    Object object2 = item.b();
                    d8.i item3 = (d8.i) object2;
                    int[] array3 = metadata.mv();
                    int value = metadata.xi();
                    int value2 = (value & 8);
                    if (value2 == 0) {
                        h8.e item4 = new h8.e(array3, false);
                        Class type3 = function.getClass();
                        d8.t item5 = item3.n0();
                        kotlin.jvm.internal.p.f((Object) item5, "getTypeTable(...)");
                        f8.g item6 = new f8.g(item5);
                        C7.d$a item7 = C7.d$a.e;
                        J7.a item8 = D7.N.h(type3, (k8.q) item3, (f8.c) item2, item6, (f8.a) item4, (kotlin.jvm.functions.Function2) item7);
                        J7.a0 item9 = (J7.a0) item8;
                        D7.f item10 = D7.f.k;
                        D7.o item11 = new D7.o((D7.n) item10, (J7.y) item9);
                        return item11;
                    }
                    h8.e item12 = new h8.e(array3, true);
                    Class type4 = function.getClass();
                    d8.t item13 = item3.n0();
                    kotlin.jvm.internal.p.f((Object) item13, "getTypeTable(...)");
                    f8.g item14 = new f8.g(item13);
                    C7.d$a item15 = C7.d$a.e;
                    J7.a item16 = D7.N.h(type4, (k8.q) item3, (f8.c) item2, item14, (f8.a) item12, (kotlin.jvm.functions.Function2) item15);
                    J7.a0 item17 = (J7.a0) item16;
                    D7.f item18 = D7.f.k;
                    D7.o item19 = new D7.o((D7.n) item18, (J7.y) item17);
                    return item19;
                }
                return null;
            }
            if (0 != 0) {
                String[] array4 = metadata.d2();
                e7.n item20 = h8.i.j((String[]) null, array4);
                Object object3 = item20.a();
                h8.f item21 = (h8.f) object3;
                Object object4 = item20.b();
                d8.i item22 = (d8.i) object4;
                int[] array5 = metadata.mv();
                int value3 = metadata.xi();
                int value4 = (value3 & 8);
                if (value4 == 0) {
                    h8.e item23 = new h8.e(array5, false);
                    Class type5 = function.getClass();
                    d8.t item24 = item22.n0();
                    kotlin.jvm.internal.p.f((Object) item24, "getTypeTable(...)");
                    f8.g item25 = new f8.g(item24);
                    C7.d$a item26 = C7.d$a.e;
                    J7.a item27 = D7.N.h(type5, (k8.q) item22, (f8.c) item21, item25, (f8.a) item23, (kotlin.jvm.functions.Function2) item26);
                    J7.a0 item28 = (J7.a0) item27;
                    D7.f item29 = D7.f.k;
                    D7.o item30 = new D7.o((D7.n) item29, (J7.y) item28);
                    return item30;
                }
                h8.e item31 = new h8.e(array5, true);
                Class type6 = function.getClass();
                d8.t item32 = item22.n0();
                kotlin.jvm.internal.p.f((Object) item32, "getTypeTable(...)");
                f8.g item33 = new f8.g(item32);
                C7.d$a item34 = C7.d$a.e;
                J7.a item35 = D7.N.h(type6, (k8.q) item22, (f8.c) item21, item33, (f8.a) item31, (kotlin.jvm.functions.Function2) item34);
                J7.a0 item36 = (J7.a0) item35;
                D7.f item37 = D7.f.k;
                D7.o item38 = new D7.o((D7.n) item37, (J7.y) item36);
                return item38;
            }
            return null;
        }
        return null;
    }
}
