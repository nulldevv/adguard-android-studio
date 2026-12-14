package A8;

/** TypeAttributes.kt */
public final class e0 {
    private e0() {}

    public static final A8.d0 a(A8.d0 item, K7.g newAnnotations) {
        kotlin.jvm.internal.p.g((Object) item, "<this>");
        kotlin.jvm.internal.p.g((Object) newAnnotations, "newAnnotations");
        K7.g item2 = A8.k.a(item);
        if (item2 != newAnnotations) {
            A8.j item3 = A8.k.b(item);
            if (item3 == null) {
                java.util.Iterator iterator = ((Iterable) newAnnotations).iterator();
                boolean flag = iterator.hasNext();
                if (flag) {
                    A8.j item4 = new A8.j(newAnnotations);
                    return item.k((A8.b0) item4);
                }
                boolean flag2 = newAnnotations.isEmpty();
                if (!flag2) {
                    A8.j item5 = new A8.j(newAnnotations);
                    return item.k((A8.b0) item5);
                }
                return item;
            }
            A8.d0 item6 = item.l((A8.b0) item3);
            if (item6 != null) {
                java.util.Iterator iterator2 = ((Iterable) newAnnotations).iterator();
                boolean flag3 = iterator2.hasNext();
                if (flag3) {
                    A8.j item7 = new A8.j(newAnnotations);
                    return item6.k((A8.b0) item7);
                }
                boolean flag4 = newAnnotations.isEmpty();
                if (!flag4) {
                    A8.j item8 = new A8.j(newAnnotations);
                    return item6.k((A8.b0) item8);
                }
                return item6;
            }
            java.util.Iterator iterator3 = ((Iterable) newAnnotations).iterator();
            boolean flag5 = iterator3.hasNext();
            if (flag5) {
                A8.j item9 = new A8.j(newAnnotations);
                return item.k((A8.b0) item9);
            }
            boolean flag6 = newAnnotations.isEmpty();
            if (!flag6) {
                A8.j item10 = new A8.j(newAnnotations);
                return item.k((A8.b0) item10);
            }
            return item;
        }
        return item;
    }

    public static final A8.d0 b(K7.g item) {
        kotlin.jvm.internal.p.g((Object) item, "<this>");
        A8.o item2 = A8.o.a;
        return A8.c0$a.a((A8.c0) item2, item, (A8.h0) null, (J7.m) null, 6, (Object) null);
    }
}
