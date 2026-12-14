package o2;
import o2.r;
import o2.F0$g;
import o2.F0$f;
import o2.F0$c;
import o2.F0;
import f7.q;
import F5.f;
import C.c;
import C.a;

/** ExtensionsCatalog.kt */
public final class r$a extends kotlin.jvm.internal.r implements t7.a {
    public final int e;
    public final a i;
    public final r j;

    public r$a(int value, a item, r item2) {
        super(0);
        this.e = value;
        this.i = item;
        this.j = item2;
    }

    public final F0 a() {
        int value = this.e;
        F0$g item = new F0$g(value, (java.util.List) null, 2, (kotlin.jvm.internal.h) null);
        a item2 = this.i;
        c item3 = item2.d();
        r item4 = this.j;
        f item5 = r.d(item4);
        String text = item3.f(item5);
        if (text != null) {
            F0$f item6 = new F0$f(text, (String) null);
            F0[] array = new F0[2];
            array[0] = item;
            array[1] = item6;
            java.util.List list = q.p((Object[]) array);
            F0$c item7 = new F0$c(list, (String) null, 2, (kotlin.jvm.internal.h) null);
            return item7;
        }
        F0$f item8 = new F0$f("", (String) null);
        F0[] array2 = new F0[2];
        array2[0] = item;
        array2[1] = item8;
        java.util.List list2 = q.p((Object[]) array2);
        F0$c item9 = new F0$c(list2, (String) null, 2, (kotlin.jvm.internal.h) null);
        return item9;
    }

    public Object invoke() {
        F0 item = this.a();
        return item;
    }
}
