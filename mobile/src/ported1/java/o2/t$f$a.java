package o2;

/** FiltersCatalog.kt */
public final class t$f$a extends kotlin.jvm.internal.r implements t7.a {
    public final com.adguard.android.management.filtering.a e;
    public final int i;
    public final boolean j;

    public t$f$a(com.adguard.android.management.filtering.a item, int value, boolean flag) {
        super(0);
        this.e = item;
        this.i = value;
        this.j = flag;
    }

    public final o2.N0 a() {
        com.adguard.android.management.filtering.a item = this.e;
        int value = this.i;
        p1.d item2 = item.L3(value);
        if (item2 != null) {
            com.adguard.android.management.filtering.a item3 = this.e;
            boolean flag = this.j;
            boolean flag2 = t2.a.b(item3, item2, flag);
            if (!flag2) {
                com.adguard.android.management.filtering.a item4 = this.e;
                boolean flag3 = this.j;
                item4.Y9(item2, flag3);
                o2.N0$a item5 = o2.N0$a.a;
                return item5;
            }
            int value2 = this.i;
            o2.w0$a item6 = new o2.w0$a(value2);
            o2.N0$c item7 = new o2.N0$c((o2.w0) item6);
            return item7;
        }
        o2.N0$a item8 = o2.N0$a.a;
        int value3 = this.i;
        C3.a item9 = o2.t.j();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("The filter ");
        stringBuilder.append(value3);
        stringBuilder.append(" is gone, nothing to switch");
        String text = stringBuilder.toString();
        item9.warn(text);
        return item8;
    }

    public Object invoke() {
        o2.N0 item = this.a();
        return item;
    }
}
