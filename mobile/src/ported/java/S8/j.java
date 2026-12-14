package S8;

/** Context.kt */
public final class j {
    private j() {}

    public static final void a(j7.g item) {
        P8.n0$b item2 = P8.n0.d;
        j7.g$b item3 = item.get((j7.g$c) item2);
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

    public static final S8.e b(S8.e item, j7.g item2) {
        S8.j.a(item2);
        j7.h item3 = j7.h.e;
        boolean flag = kotlin.jvm.internal.p.b((Object) item2, (Object) item3);
        if (!flag) {
            boolean flag2 = item instanceof T8.m;
            if (!flag2) {
                T8.g item4 = new T8.g(item, item2, 0, (R8.a) null, 12, (kotlin.jvm.internal.h) null);
                return item4;
            }
            T8.m item5 = (T8.m) item;
            S8.e item6 = T8.m$a.a(item5, item2, 0, (R8.a) null, 6, (Object) null);
            return item6;
        }
        return item;
    }
}
