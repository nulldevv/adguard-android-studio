package I7;

/** TypeAttributeTranslator.kt */
public final class o implements I7.c0 {
    public static final I7.o a;

    static {
        I7.o item = new I7.o();
        a = item;
    }

    public o() {}

    public I7.d0 a(S6.g annotations, I7.h0 item, R6.m item2) {
        kotlin.jvm.internal.p.f((Object) annotations, "annotations");
        boolean flag = annotations.isEmpty();
        if (!flag) {
            I7.d0$a item3 = I7.d0.i;
            I7.j item4 = new I7.j(annotations);
            java.util.List list = n6.q.e((Object) item4);
            return item3.h(list);
        }
        I7.d0$a item5 = I7.d0.i;
        I7.d0 item6 = item5.i();
        return item6;
    }
}
