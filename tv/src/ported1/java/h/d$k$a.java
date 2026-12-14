package h;
import m6.E;
import l1.d$b;
import h.d$g;
import h.d;
import F2.n;

/** AppsProvider.kt */
public final class d$k$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final d$b e;
    public final d i;

    public d$k$a(d$b item, d item2) {
        super(1);
        this.e = item;
        this.i = item2;
    }

    public final void a(d$g item) {
        if (item != null) {
            d$b item2 = this.e;
            String text = item2.c();
            d item3 = this.i;
            android.content.Context context = d.d(item3);
            String text2 = context.getPackageName();
            boolean flag = kotlin.jvm.internal.p.a((Object) text, (Object) text2);
            if (!flag) {
                d$b item4 = this.e;
                String text3 = item4.a();
                boolean flag2 = kotlin.jvm.internal.p.a((Object) text3, (Object) "android.intent.action.PACKAGE_ADDED");
                if (!flag2) {
                    boolean flag3 = kotlin.jvm.internal.p.a((Object) text3, (Object) "android.intent.action.PACKAGE_FULLY_REMOVED");
                    if (!flag3) {
                        n item5 = d.e();
                        d$b item6 = this.e;
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("Bad event received: ");
                        stringBuilder.append((Object) item6);
                        String text4 = stringBuilder.toString();
                        item5.debug(text4);
                        return;
                    }
                    d item7 = this.i;
                    d.g(item7, item, text);
                    return;
                }
                d item8 = this.i;
                d.f(item8, item, text);
                return;
            }
            return;
        }
    }

    public Object invoke(Object object) {
        d$g item = (d$g) object;
        this.a(item);
        E item2 = E.a;
        return item2;
    }
}
