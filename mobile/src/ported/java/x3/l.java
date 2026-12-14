package x3;

/** HttpResponseExtensions.kt */
public final class l {
    private l() {}

    public static final void a(Q3.l item, C3.n logger) {
        kotlin.jvm.internal.p.g((Object) item, "<this>");
        kotlin.jvm.internal.p.g((Object) logger, "logger");
        boolean flag = logger.c();
        if (flag) {
            String[] array = new String[] {"Name", "Value"};
            java.util.List list = f7.q.p((Object[]) array);
            x3.l$a item2 = new x3.l$a((Object) logger);
            x3.l$b item3 = new x3.l$b(item);
            U3.f.a(list, (kotlin.jvm.functions.Function1) item2, (kotlin.jvm.functions.Function1) item3);
            return;
        }
    }
}
