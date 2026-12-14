package H0;

/** PlusState.kt */
public final class i$h {
    private i$h() {}

    public static void a(H0.i item, f3.b view) {
        kotlin.jvm.internal.p.f((Object) view, "view");
        boolean flag = item instanceof H0.i$f;
        if (!flag) {
            boolean flag2 = item instanceof H0.i$e;
            if (!flag2) {
                H0.i$d item2 = H0.i$d.e;
                boolean flag3 = kotlin.jvm.internal.p.a((Object) item, (Object) item2);
                if (!flag3) {
                    H0.i$h$d item3 = H0.i$h$d.e;
                    view.a("unknown", (kotlin.jvm.functions.Function1) item3);
                    return;
                }
                H0.i$h$c item4 = H0.i$h$c.e;
                view.a("cachedFree", (kotlin.jvm.functions.Function1) item4);
                return;
            }
            H0.i$h$b item5 = new H0.i$h$b(item);
            view.a("cachedPaid", (kotlin.jvm.functions.Function1) item5);
            return;
        }
        H0.i$h$a item6 = new H0.i$h$a(item, view);
        view.a("cachedTrial", (kotlin.jvm.functions.Function1) item6);
    }
}
