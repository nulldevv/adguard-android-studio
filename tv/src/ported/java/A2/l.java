package A2;

/** HttpResponseExtensions.kt */
public final class l {
    private l() {}

    public static final void a(T2.l item, F2.n logger) {
        kotlin.jvm.internal.p.f((Object) item, "<this>");
        kotlin.jvm.internal.p.f((Object) logger, "logger");
        boolean flag = logger.d();
        if (flag) {
            String[] array = new String[] {"Name", "Value"};
            java.util.List list = n6.q.p((Object[]) array);
            A2.l$a item2 = new A2.l$a((Object) logger);
            A2.l$b item3 = new A2.l$b(item);
            X2.f.a(list, (kotlin.jvm.functions.Function1) item2, (kotlin.jvm.functions.Function1) item3);
            return;
        }
    }
}
