package J0;

/** PeriodicUpdateJobFactory.kt */
public final class a$f$a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final kotlin.jvm.functions.Function1 e;

    public a$f$a$a(kotlin.jvm.functions.Function1 function1) {
        super(1);
        this.e = function1;
    }

    public final void a(M3.d it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        boolean flag = it instanceof C.f;
        if (!flag) {
            boolean flag2 = it instanceof C.e;
            if (flag2) {
                C.e item = (C.e) it;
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
        M3.d item = (M3.d) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
