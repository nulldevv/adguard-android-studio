package I7;

/** TypeAttributes.kt */
public final class e0 {
    private e0() {}

    public static final I7.d0 a(I7.d0 item, S6.g newAnnotations) {
        kotlin.jvm.internal.p.f((Object) item, "<this>");
        kotlin.jvm.internal.p.f((Object) newAnnotations, "newAnnotations");
        S6.g item2 = I7.k.a(item);
        if (item2 != newAnnotations) {
            I7.j item3 = I7.k.b(item);
            if (item3 == null) {
                java.util.Iterator iterator = ((Iterable) newAnnotations).iterator();
                boolean flag = iterator.hasNext();
                if (flag) {
                    I7.j item4 = new I7.j(newAnnotations);
                    return item.k((I7.b0) item4);
                }
                boolean flag2 = newAnnotations.isEmpty();
                if (!flag2) {
                    I7.j item5 = new I7.j(newAnnotations);
                    return item.k((I7.b0) item5);
                }
                return item;
            }
            I7.d0 item6 = item.l((I7.b0) item3);
            if (item6 != null) {
                java.util.Iterator iterator2 = ((Iterable) newAnnotations).iterator();
                boolean flag3 = iterator2.hasNext();
                if (flag3) {
                    I7.j item7 = new I7.j(newAnnotations);
                    return item6.k((I7.b0) item7);
                }
                boolean flag4 = newAnnotations.isEmpty();
                if (!flag4) {
                    I7.j item8 = new I7.j(newAnnotations);
                    return item6.k((I7.b0) item8);
                }
                return item6;
            }
            java.util.Iterator iterator3 = ((Iterable) newAnnotations).iterator();
            boolean flag5 = iterator3.hasNext();
            if (flag5) {
                I7.j item9 = new I7.j(newAnnotations);
                return item.k((I7.b0) item9);
            }
            boolean flag6 = newAnnotations.isEmpty();
            if (!flag6) {
                I7.j item10 = new I7.j(newAnnotations);
                return item.k((I7.b0) item10);
            }
            return item;
        }
        return item;
    }

    public static final I7.d0 b(S6.g item) {
        kotlin.jvm.internal.p.f((Object) item, "<this>");
        I7.o item2 = I7.o.a;
        return I7.c0$a.a((I7.c0) item2, item, (I7.h0) null, (R6.m) null, 6, (Object) null);
    }
}
