package T0;

/** ProtectionManager.kt */
public final class g$Y extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final T0.g e;

    public g$Y(T0.g item) {
        super(1);
        this.e = item;
    }

    public final Boolean a(o3.i it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        T0.g item = this.e;
        boolean flag = T0.g.E(item);
        if (flag) {
            T0.g item2 = this.e;
            if (1 != 0) {
                return Boolean.valueOf(true);
            }
            C3.a item3 = T0.g.v();
            T0.i item4 = T0.g.C(item2);
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Won\'t process the \'pause\' request, current state: ");
            stringBuilder.append((Object) item4);
            String text = stringBuilder.toString();
            item3.info(text);
            return Boolean.valueOf(true);
        }
        T0.g item5 = this.e;
        T0.i$d item6 = T0.i$d.Stopped;
        T0.i$d item7 = T0.i$d.Paused;
        T0.i$d[] array = new T0.i$d[] {item6, item7};
        boolean flag2 = T0.g.j(item5, array);
        if (!flag2) {
            T0.g item8 = this.e;
            if (0 != 0) {
                return Boolean.valueOf(false);
            }
            C3.a item9 = T0.g.v();
            T0.i item10 = T0.g.C(item8);
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("Won\'t process the \'pause\' request, current state: ");
            stringBuilder2.append((Object) item10);
            String text2 = stringBuilder2.toString();
            item9.info(text2);
            return Boolean.valueOf(false);
        }
        T0.g item11 = this.e;
        if (1 != 0) {
            return Boolean.valueOf(true);
        }
        C3.a item12 = T0.g.v();
        T0.i item13 = T0.g.C(item11);
        StringBuilder stringBuilder3 = new StringBuilder();
        stringBuilder3.append("Won\'t process the \'pause\' request, current state: ");
        stringBuilder3.append((Object) item13);
        String text3 = stringBuilder3.toString();
        item12.info(text3);
        return Boolean.valueOf(true);
    }

    public Object invoke(Object object) {
        o3.i item = (o3.i) object;
        Boolean item2 = this.a(item);
        return item2;
    }
}
