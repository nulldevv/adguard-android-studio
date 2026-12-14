package D0;

/** PeriodicUpdateJobFactory.kt */
public final class a$g$a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final kotlin.jvm.functions.Function1 e;

    public a$g$a$a(kotlin.jvm.functions.Function1 function1) {
        super(1);
        this.e = function1;
    }

    public final void a(P2.d it) {
        kotlin.jvm.internal.p.f((Object) it, "it");
        boolean flag = it instanceof e1.c;
        if (!flag) {
            boolean flag2 = it instanceof e1.b;
            if (flag2) {
                e1.b item = (e1.b) it;
                boolean flag3 = item.a();
                if (flag3) {
                    kotlin.jvm.functions.Function1 function1 = this.e;
                    Boolean item2 = Boolean.valueOf(false);
                    function1.invoke((Object) item2);
                    return;
                }
                java.util.Map map = item.b();
                java.util.Collection collection = map.values();
                Boolean item3 = Boolean.TRUE;
                boolean flag4 = collection.contains((Object) item3);
                if (!flag4) {
                    kotlin.jvm.functions.Function1 function12 = this.e;
                    Boolean item4 = Boolean.valueOf(false);
                    function12.invoke((Object) item4);
                    return;
                }
                kotlin.jvm.functions.Function1 function13 = this.e;
                Boolean item5 = Boolean.valueOf(true);
                function13.invoke((Object) item5);
                return;
            }
            kotlin.jvm.functions.Function1 function14 = this.e;
            Boolean item6 = Boolean.valueOf(false);
            function14.invoke((Object) item6);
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
