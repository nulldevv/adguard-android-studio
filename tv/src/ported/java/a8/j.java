package a8;

/** Context.kt */
public final class j {
    private j() {}

    public static final void a(r6.g item) {
        X7.n0$b item2 = X7.n0.d;
        r6.g$b item3 = item.get((r6.g$c) item2);
        if (item3 != null) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Flow context cannot contain job in it. Had ");
            stringBuilder.append((Object) item);
            String text = stringBuilder.toString();
            String text2 = text.toString();
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException(text2);
            throw illegalArgumentException;
        }
    }

    public static final a8.e b(a8.e item, r6.g item2) {
        a8.j.a(item2);
        r6.h item3 = r6.h.e;
        boolean flag = kotlin.jvm.internal.p.a((Object) item2, (Object) item3);
        if (!flag) {
            boolean flag2 = item instanceof b8.m;
            if (!flag2) {
                b8.g item4 = new b8.g(item, item2, 0, (Z7.a) null, 12, (kotlin.jvm.internal.h) null);
                return item4;
            }
            b8.m item5 = (b8.m) item;
            a8.e item6 = b8.m$a.a(item5, item2, 0, (Z7.a) null, 6, (Object) null);
            return item6;
        }
        return item;
    }
}
