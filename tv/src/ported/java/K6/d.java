package K6;

/** reflectLambda.kt */
public final class d {
    private d() {}

    public static final I6.f a(kotlin.Function function) {
        kotlin.jvm.internal.p.f((Object) function, "<this>");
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
                    m6.n item = p7.i.j(array, array2);
                    Object object = item.a();
                    p7.f item2 = (p7.f) object;
                    Object object2 = item.b();
                    l7.i item3 = (l7.i) object2;
                    int[] array3 = metadata.mv();
                    int value = metadata.xi();
                    int value2 = (value & 8);
                    if (value2 == 0) {
                        p7.e item4 = new p7.e(array3, false);
                        Class type3 = function.getClass();
                        l7.t item5 = item3.n0();
                        kotlin.jvm.internal.p.e((Object) item5, "getTypeTable(...)");
                        n7.g item6 = new n7.g(item5);
                        K6.d$a item7 = K6.d$a.e;
                        R6.a item8 = L6.N.h(type3, (s7.q) item3, (n7.c) item2, item6, (n7.a) item4, (kotlin.jvm.functions.Function2) item7);
                        R6.a0 item9 = (R6.a0) item8;
                        L6.f item10 = L6.f.k;
                        L6.o item11 = new L6.o((L6.n) item10, (R6.y) item9);
                        return item11;
                    }
                    p7.e item12 = new p7.e(array3, true);
                    Class type4 = function.getClass();
                    l7.t item13 = item3.n0();
                    kotlin.jvm.internal.p.e((Object) item13, "getTypeTable(...)");
                    n7.g item14 = new n7.g(item13);
                    K6.d$a item15 = K6.d$a.e;
                    R6.a item16 = L6.N.h(type4, (s7.q) item3, (n7.c) item2, item14, (n7.a) item12, (kotlin.jvm.functions.Function2) item15);
                    R6.a0 item17 = (R6.a0) item16;
                    L6.f item18 = L6.f.k;
                    L6.o item19 = new L6.o((L6.n) item18, (R6.y) item17);
                    return item19;
                }
                return null;
            }
            if (0 != 0) {
                String[] array4 = metadata.d2();
                m6.n item20 = p7.i.j((String[]) null, array4);
                Object object3 = item20.a();
                p7.f item21 = (p7.f) object3;
                Object object4 = item20.b();
                l7.i item22 = (l7.i) object4;
                int[] array5 = metadata.mv();
                int value3 = metadata.xi();
                int value4 = (value3 & 8);
                if (value4 == 0) {
                    p7.e item23 = new p7.e(array5, false);
                    Class type5 = function.getClass();
                    l7.t item24 = item22.n0();
                    kotlin.jvm.internal.p.e((Object) item24, "getTypeTable(...)");
                    n7.g item25 = new n7.g(item24);
                    K6.d$a item26 = K6.d$a.e;
                    R6.a item27 = L6.N.h(type5, (s7.q) item22, (n7.c) item21, item25, (n7.a) item23, (kotlin.jvm.functions.Function2) item26);
                    R6.a0 item28 = (R6.a0) item27;
                    L6.f item29 = L6.f.k;
                    L6.o item30 = new L6.o((L6.n) item29, (R6.y) item28);
                    return item30;
                }
                p7.e item31 = new p7.e(array5, true);
                Class type6 = function.getClass();
                l7.t item32 = item22.n0();
                kotlin.jvm.internal.p.e((Object) item32, "getTypeTable(...)");
                n7.g item33 = new n7.g(item32);
                K6.d$a item34 = K6.d$a.e;
                R6.a item35 = L6.N.h(type6, (s7.q) item22, (n7.c) item21, item33, (n7.a) item31, (kotlin.jvm.functions.Function2) item34);
                R6.a0 item36 = (R6.a0) item35;
                L6.f item37 = L6.f.k;
                L6.o item38 = new L6.o((L6.n) item37, (R6.y) item36);
                return item38;
            }
            return null;
        }
        return null;
    }
}
