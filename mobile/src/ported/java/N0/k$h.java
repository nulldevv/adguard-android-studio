package N0;

/** PlusState.kt */
public final class k$h {
    private k$h() {}

    public static void a(N0.k item, c4.b view) {
        kotlin.jvm.internal.p.g((Object) view, "view");
        boolean flag = item instanceof N0.k$f;
        if (!flag) {
            boolean flag2 = item instanceof N0.k$e;
            if (!flag2) {
                N0.k$d item2 = N0.k$d.e;
                boolean flag3 = kotlin.jvm.internal.p.b((Object) item, (Object) item2);
                if (!flag3) {
                    N0.k$h$d item3 = N0.k$h$d.e;
                    view.b("unknown", (kotlin.jvm.functions.Function1) item3);
                    return;
                }
                N0.k$h$c item4 = N0.k$h$c.e;
                view.b("cachedFree", (kotlin.jvm.functions.Function1) item4);
                return;
            }
            N0.k$h$b item5 = new N0.k$h$b(item);
            view.b("cachedPaid", (kotlin.jvm.functions.Function1) item5);
            return;
        }
        N0.k$h$a item6 = new N0.k$h$a(item, view);
        view.b("cachedTrial", (kotlin.jvm.functions.Function1) item6);
    }
}
