package A8;

/** TypeAttributeTranslator.kt */
public final class o implements A8.c0 {
    public static final A8.o a;

    static {
        A8.o item = new A8.o();
        a = item;
    }

    public o() {}

    public A8.d0 a(K7.g annotations, A8.h0 item, J7.m item2) {
        kotlin.jvm.internal.p.g((Object) annotations, "annotations");
        boolean flag = annotations.isEmpty();
        if (!flag) {
            A8.d0$a item3 = A8.d0.i;
            A8.j item4 = new A8.j(annotations);
            java.util.List list = f7.q.e((Object) item4);
            return item3.h(list);
        }
        A8.d0$a item5 = A8.d0.i;
        A8.d0 item6 = item5.i();
        return item6;
    }
}
