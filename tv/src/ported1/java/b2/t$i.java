package b2;

/** TvDialogUpdatesViewModel.kt */
public final class t$i extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final kotlin.jvm.internal.F e;
    public final java.util.concurrent.CountDownLatch i;

    public t$i(kotlin.jvm.internal.F item, java.util.concurrent.CountDownLatch countDownLatch) {
        super(1);
        this.e = item;
        this.i = countDownLatch;
    }

    public final void a(P2.d it) {
        kotlin.jvm.internal.p.f((Object) it, "it");
        boolean flag = it instanceof e1.c;
        if (!flag) {
            boolean flag2 = it instanceof e1.b;
            if (flag2) {
                e1.b item = (e1.b) it;
                boolean flag3 = item.a();
                if (!flag3) {
                    java.util.Map map = item.b();
                    b2.t$i$a item2 = b2.t$i$a.e;
                    java.util.Map.Entry entry = A2.o.a(map, (kotlin.jvm.functions.Function2) item2);
                    if (entry != null) {
                        b2.t$c$d item3 = b2.t$c$d.a;
                        b2.t$c$c item4 = b2.t$c$c.a;
                        boolean flag4 = kotlin.jvm.internal.p.a((Object) item3, (Object) item4);
                        if (flag4) {
                            return;
                        }
                        kotlin.jvm.internal.F item5 = this.e;
                        item5.e = item3;
                        java.util.concurrent.CountDownLatch countDownLatch = this.i;
                        countDownLatch.countDown();
                        return;
                    }
                    boolean flag5 = map.isEmpty();
                    boolean flag6 = (flag5 ^ true);
                    if (!flag6) {
                        b2.t$c$d item6 = b2.t$c$d.a;
                        b2.t$c$c item7 = b2.t$c$c.a;
                        boolean flag7 = kotlin.jvm.internal.p.a((Object) item6, (Object) item7);
                        if (flag7) {
                            return;
                        }
                        kotlin.jvm.internal.F item8 = this.e;
                        item8.e = item6;
                        java.util.concurrent.CountDownLatch countDownLatch2 = this.i;
                        countDownLatch2.countDown();
                        return;
                    }
                    b2.t$c$a item9 = b2.t$c$a.a;
                    b2.t$c$c item10 = b2.t$c$c.a;
                    boolean flag8 = kotlin.jvm.internal.p.a((Object) item9, (Object) item10);
                    if (flag8) {
                        return;
                    }
                    kotlin.jvm.internal.F item11 = this.e;
                    item11.e = item9;
                    java.util.concurrent.CountDownLatch countDownLatch3 = this.i;
                    countDownLatch3.countDown();
                    return;
                }
                b2.t$c$a item12 = b2.t$c$a.a;
                b2.t$c$c item13 = b2.t$c$c.a;
                boolean flag9 = kotlin.jvm.internal.p.a((Object) item12, (Object) item13);
                if (flag9) {
                    return;
                }
                kotlin.jvm.internal.F item14 = this.e;
                item14.e = item12;
                java.util.concurrent.CountDownLatch countDownLatch4 = this.i;
                countDownLatch4.countDown();
                return;
            }
            b2.t$c$a item15 = b2.t$c$a.a;
            b2.t$c$c item16 = b2.t$c$c.a;
            boolean flag10 = kotlin.jvm.internal.p.a((Object) item15, (Object) item16);
            if (flag10) {
                return;
            }
            kotlin.jvm.internal.F item17 = this.e;
            item17.e = item15;
            java.util.concurrent.CountDownLatch countDownLatch5 = this.i;
            countDownLatch5.countDown();
            return;
        }
        b2.t$c$c item18 = b2.t$c$c.a;
        b2.t$c$c item19 = b2.t$c$c.a;
        boolean flag11 = kotlin.jvm.internal.p.a((Object) item18, (Object) item19);
        if (flag11) {
            return;
        }
        kotlin.jvm.internal.F item20 = this.e;
        item20.e = item18;
        java.util.concurrent.CountDownLatch countDownLatch6 = this.i;
        countDownLatch6.countDown();
    }

    public Object invoke(Object object) {
        P2.d item = (P2.d) object;
        this.a(item);
        m6.E item2 = m6.E.a;
        return item2;
    }
}
