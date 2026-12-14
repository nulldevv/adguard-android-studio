package V7;

/** resolvers.kt */
public final class h$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final V7.h e;

    public h$a(V7.h item) {
        super(1);
        this.e = item;
    }

    public final W7.n a(Z7.y typeParameter) {
        kotlin.jvm.internal.p.g((Object) typeParameter, "typeParameter");
        V7.h item = this.e;
        java.util.Map map = V7.h.d(item);
        Object object = map.get((Object) typeParameter);
        Integer integer = (Integer) object;
        if (integer == null) {
            return null;
        }
        V7.h item2 = this.e;
        int value = ((Number) integer).intValue();
        V7.g item3 = V7.h.b(item2);
        V7.g item4 = V7.a.b(item3, (V7.k) item2);
        J7.m item5 = V7.h.c(item2);
        K7.g item6 = ((K7.a) item5).getAnnotations();
        V7.g item7 = V7.a.h(item4, item6);
        int value2 = V7.h.e(item2);
        int value3 = (value2 + value);
        J7.m item8 = V7.h.c(item2);
        W7.n item9 = new W7.n(item7, typeParameter, value3, item8);
        return item9;
    }

    public Object invoke(Object object) {
        Z7.y item = (Z7.y) object;
        W7.n item2 = this.a(item);
        return item2;
    }
}
