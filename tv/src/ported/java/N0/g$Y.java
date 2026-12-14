package N0;

/** ProtectionManager.kt */
public final class g$Y extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final N0.g e;

    public g$Y(N0.g item) {
        super(1);
        this.e = item;
    }

    public final Boolean a(r2.i it) {
        kotlin.jvm.internal.p.f((Object) it, "it");
        N0.g item = this.e;
        boolean flag = N0.g.E(item);
        if (flag) {
            N0.g item2 = this.e;
            if (1 != 0) {
                return Boolean.valueOf(true);
            }
            F2.a item3 = N0.g.v();
            N0.i item4 = N0.g.C(item2);
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Won\'t process the \'pause\' request, current state: ");
            stringBuilder.append((Object) item4);
            String text = stringBuilder.toString();
            item3.info(text);
            return Boolean.valueOf(true);
        }
        N0.g item5 = this.e;
        N0.i$d item6 = N0.i$d.Stopped;
        N0.i$d item7 = N0.i$d.Paused;
        N0.i$d[] array = new N0.i$d[] {item6, item7};
        boolean flag2 = N0.g.j(item5, array);
        if (!flag2) {
            N0.g item8 = this.e;
            if (0 != 0) {
                return Boolean.valueOf(false);
            }
            F2.a item9 = N0.g.v();
            N0.i item10 = N0.g.C(item8);
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("Won\'t process the \'pause\' request, current state: ");
            stringBuilder2.append((Object) item10);
            String text2 = stringBuilder2.toString();
            item9.info(text2);
            return Boolean.valueOf(false);
        }
        N0.g item11 = this.e;
        if (1 != 0) {
            return Boolean.valueOf(true);
        }
        F2.a item12 = N0.g.v();
        N0.i item13 = N0.g.C(item11);
        StringBuilder stringBuilder3 = new StringBuilder();
        stringBuilder3.append("Won\'t process the \'pause\' request, current state: ");
        stringBuilder3.append((Object) item13);
        String text3 = stringBuilder3.toString();
        item12.info(text3);
        return Boolean.valueOf(true);
    }

    public Object invoke(Object object) {
        r2.i item = (r2.i) object;
        Boolean item2 = this.a(item);
        return item2;
    }
}
