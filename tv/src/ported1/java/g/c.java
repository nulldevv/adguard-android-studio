package g;
import g.c$a;
import H4.l;
import H4.f;
import H4.e;
import H4.d;
import H4.a;

/** DatePeriodExtensions.kt */
public final class c {
    private c() {}

    public static final l a(com.adguard.android.storage.DatePeriod datePeriod) {
        kotlin.jvm.internal.p.f((Object) datePeriod, "<this>");
        int[] array = c$a.a;
        int value = ((Enum) datePeriod).ordinal();
        int value2 = array[value];
        if (value2 == 1) {
            d item = new d();
            return item;
        }
        if (value2 == 2) {
            f item2 = new f();
            return item2;
        }
        if (value2 == 3) {
            e item3 = new e();
            return item3;
        }
        if (value2 != 4) {
            m6.l item4 = new m6.l();
            throw item4;
        }
        a item5 = new a();
        return item5;
    }
}
