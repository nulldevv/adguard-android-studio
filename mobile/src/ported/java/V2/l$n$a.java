package V2;

/** RecentActivityViewModel.kt */
public final class l$n$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final V2.l e;
    public final G.k i;
    public final java.util.HashMap j;
    public final java.util.Set k;
    public final String l;
    public final java.util.HashMap m;

    public l$n$a(V2.l item, G.k item2, java.util.HashMap hashMap, java.util.Set set, String text, java.util.HashMap hashMap2) {
        super(1);
        this.e = item;
        this.i = item2;
        this.j = hashMap;
        this.k = set;
        this.l = text;
        this.m = hashMap2;
    }

    public final Boolean invoke(e7.n item) {
        kotlin.jvm.internal.p.g((Object) item, "<name for destructuring parameter 0>");
        Object object = item.b();
        G.h item2 = (G.h) object;
        V2.l item3 = this.e;
        String text = V2.l.r(item3, item2);
        if (text == null) {
            return Boolean.FALSE;
        }
        V2.l item4 = this.e;
        java.util.Set set = V2.l.u(item4);
        boolean flag = set.contains((Object) text);
        if (!flag) {
            G.k item5 = this.i;
            boolean flag2 = item5.b(item2);
            if (flag2) {
                V2.l item6 = this.e;
                java.util.HashMap hashMap = this.j;
                java.util.Set set2 = this.k;
                boolean flag3 = V2.l.A(item6, text, hashMap, set2);
                if (flag3) {
                    String text2 = this.l;
                    if (text2 == null) {
                        return Boolean.valueOf(true);
                    }
                    V2.l item7 = this.e;
                    java.util.HashMap hashMap2 = this.m;
                    java.util.HashMap hashMap3 = this.j;
                    boolean flag4 = V2.l.z(item7, item2, text2, hashMap2, hashMap3);
                    if (!flag4) {
                        return Boolean.valueOf(false);
                    }
                    return Boolean.valueOf(true);
                }
                return Boolean.FALSE;
            }
            return Boolean.FALSE;
        }
        return Boolean.FALSE;
    }

    public Object invoke(Object object) {
        e7.n item = (e7.n) object;
        Boolean item2 = this.invoke(item);
        return item2;
    }
}
