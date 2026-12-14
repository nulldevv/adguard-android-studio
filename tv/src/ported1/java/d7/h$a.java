package d7;

/** resolvers.kt */
public final class h$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final d7.h e;

    public h$a(d7.h item) {
        super(1);
        this.e = item;
    }

    public final e7.n a(h7.y typeParameter) {
        kotlin.jvm.internal.p.f((Object) typeParameter, "typeParameter");
        d7.h item = this.e;
        java.util.Map map = d7.h.d(item);
        Object object = map.get((Object) typeParameter);
        Integer integer = (Integer) object;
        if (integer == null) {
            return null;
        }
        d7.h item2 = this.e;
        int value = ((Number) integer).intValue();
        d7.g item3 = d7.h.b(item2);
        d7.g item4 = d7.a.b(item3, (d7.k) item2);
        R6.m item5 = d7.h.c(item2);
        S6.g item6 = ((S6.a) item5).getAnnotations();
        d7.g item7 = d7.a.h(item4, item6);
        int value2 = d7.h.e(item2);
        int value3 = (value2 + value);
        R6.m item8 = d7.h.c(item2);
        e7.n item9 = new e7.n(item7, typeParameter, value3, item8);
        return item9;
    }

    public Object invoke(Object object) {
        h7.y item = (h7.y) object;
        e7.n item2 = this.a(item);
        return item2;
    }
}
