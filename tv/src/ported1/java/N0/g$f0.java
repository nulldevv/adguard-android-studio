package N0;

/** ProtectionManager.kt */
public final class g$f0 extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final N0.g e;

    public g$f0(N0.g item) {
        super(1);
        this.e = item;
    }

    public final Boolean a(r2.i it) {
        kotlin.jvm.internal.p.f((Object) it, "it");
        N0.g item = this.e;
        N0.i item2 = N0.g.C(item);
        N0.i$d item3 = item2.f();
        N0.i$d item4 = N0.i$d.Started;
        if (item3 == item4) {
            N0.g item5 = this.e;
            if (1 != 0) {
                return Boolean.valueOf(true);
            }
            F2.a item6 = N0.g.v();
            N0.i item7 = N0.g.C(item5);
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Can\'t process \'pause for duration\', current state: ");
            stringBuilder.append((Object) item7);
            String text = stringBuilder.toString();
            item6.info(text);
            return Boolean.valueOf(true);
        }
        N0.g item8 = this.e;
        boolean flag = N0.g.E(item8);
        if (!flag) {
            N0.g item9 = this.e;
            if (0 != 0) {
                return Boolean.valueOf(false);
            }
            F2.a item10 = N0.g.v();
            N0.i item11 = N0.g.C(item9);
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("Can\'t process \'pause for duration\', current state: ");
            stringBuilder2.append((Object) item11);
            String text2 = stringBuilder2.toString();
            item10.info(text2);
            return Boolean.valueOf(false);
        }
        N0.g item12 = this.e;
        if (1 != 0) {
            return Boolean.valueOf(true);
        }
        F2.a item13 = N0.g.v();
        N0.i item14 = N0.g.C(item12);
        StringBuilder stringBuilder3 = new StringBuilder();
        stringBuilder3.append("Can\'t process \'pause for duration\', current state: ");
        stringBuilder3.append((Object) item14);
        String text3 = stringBuilder3.toString();
        item13.info(text3);
        return Boolean.valueOf(true);
    }

    public Object invoke(Object object) {
        r2.i item = (r2.i) object;
        Boolean item2 = this.a(item);
        return item2;
    }
}
