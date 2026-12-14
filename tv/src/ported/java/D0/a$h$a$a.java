package D0;

/** PeriodicUpdateJobFactory.kt */
public final class a$h$a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final kotlin.jvm.functions.Function1 e;

    public a$h$a$a(kotlin.jvm.functions.Function1 function1) {
        super(1);
        this.e = function1;
    }

    public final void a(P2.d it) {
        kotlin.jvm.internal.p.f((Object) it, "it");
        boolean flag = it instanceof com.adguard.android.management.filtering.a$f;
        if (!flag) {
            boolean flag2 = null instanceof com.adguard.android.management.filtering.a$f$b;
            if (!flag2) {
                boolean flag3 = null instanceof com.adguard.android.management.filtering.a$f$a;
                if (!flag3) {
                    if (0 != 0) {
                        m6.l item = new m6.l();
                        throw item;
                    }
                    kotlin.jvm.functions.Function1 function1 = this.e;
                    Boolean item2 = Boolean.valueOf(false);
                    function1.invoke((Object) item2);
                    return;
                }
                com.adguard.android.management.filtering.a$f$a item3 = (com.adguard.android.management.filtering.a$f$a) null;
                com.adguard.android.management.filtering.a$e item4 = item3.a();
                boolean flag4 = item4 instanceof com.adguard.android.management.filtering.a$e$a;
                boolean flag5 = (flag4 ^ true);
                kotlin.jvm.functions.Function1 function12 = this.e;
                Boolean item5 = Boolean.valueOf(flag5);
                function12.invoke((Object) item5);
                return;
            }
            return;
        }
        com.adguard.android.management.filtering.a$f item6 = (com.adguard.android.management.filtering.a$f) it;
        boolean flag6 = item6 instanceof com.adguard.android.management.filtering.a$f$b;
        if (!flag6) {
            boolean flag7 = item6 instanceof com.adguard.android.management.filtering.a$f$a;
            if (!flag7) {
                if (item6 != null) {
                    m6.l item7 = new m6.l();
                    throw item7;
                }
                kotlin.jvm.functions.Function1 function13 = this.e;
                Boolean item8 = Boolean.valueOf(false);
                function13.invoke((Object) item8);
                return;
            }
            com.adguard.android.management.filtering.a$f$a item9 = (com.adguard.android.management.filtering.a$f$a) item6;
            com.adguard.android.management.filtering.a$e item10 = item9.a();
            boolean flag8 = item10 instanceof com.adguard.android.management.filtering.a$e$a;
            boolean flag9 = (flag8 ^ true);
            kotlin.jvm.functions.Function1 function14 = this.e;
            Boolean item11 = Boolean.valueOf(flag9);
            function14.invoke((Object) item11);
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
