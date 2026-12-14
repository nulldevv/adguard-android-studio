package D0;

/** PeriodicUpdateJobFactory.kt */
public final class a$f$a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final kotlin.jvm.functions.Function1 e;

    public a$f$a$a(kotlin.jvm.functions.Function1 function1) {
        super(1);
        this.e = function1;
    }

    public final void a(P2.d it) {
        kotlin.jvm.internal.p.f((Object) it, "it");
        boolean flag = it instanceof A.e;
        if (!flag) {
            boolean flag2 = it instanceof A.d;
            if (flag2) {
                A.d item = (A.d) it;
                java.util.Map map = item.a();
                java.util.Collection collection = map.values();
                Boolean item2 = Boolean.TRUE;
                boolean flag3 = collection.contains((Object) item2);
                kotlin.jvm.functions.Function1 function1 = this.e;
                Boolean item3 = Boolean.valueOf(flag3);
                function1.invoke((Object) item3);
                return;
            }
            kotlin.jvm.functions.Function1 function12 = this.e;
            Boolean item4 = Boolean.valueOf(false);
            function12.invoke((Object) item4);
            return;
        }
    }

    public Object invoke(Object object) {
        P2.d item = (P2.d) object;
        this.a(item);
        m6.E item2 = m6.E.a;
        return item2;
    }
}
