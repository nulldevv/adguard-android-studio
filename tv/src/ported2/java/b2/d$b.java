package b2;
import w.b;
import m6.l;
import b2.d$b$c;
import b2.d$b$b;
import b2.d$b$a;
import b2.d$a;
import b2.d;
import B6.a;

/** TvAddUserRuleViewModel.kt */
public final class d$b extends kotlin.jvm.internal.r implements a {
    public final c2.a e;
    public final d i;
    public final String j;

    public d$b(c2.a item, d item2, String text) {
        super(0);
        this.e = item;
        this.i = item2;
        this.j = text;
    }

    public final d$a a() {
        c2.a item = this.e;
        int[] array = d$b$c.a;
        int value = ((Enum) item).ordinal();
        int value2 = array[value];
        if (value2 == 1) {
            d item2 = this.i;
            String text = this.j;
            com.adguard.android.management.filtering.a item3 = d.c(item2);
            java.util.List list = item3.a();
            d item4 = this.i;
            d$b$a item5 = new d$b$a(item4);
            return d.a(item2, text, list, (kotlin.jvm.functions.Function1) item5);
        }
        if (value2 != 2) {
            l item6 = new l();
            throw item6;
        }
        d item7 = this.i;
        String text2 = this.j;
        b item8 = d.b(item7);
        java.util.List list2 = item8.a();
        d item9 = this.i;
        d$b$b item10 = new d$b$b(item9);
        return d.a(item7, text2, list2, (kotlin.jvm.functions.Function1) item10);
    }

    public Object invoke() {
        d$a item = this.a();
        return item;
    }
}
