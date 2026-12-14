package g;
import g.n$a;
import e.l;

/** StatisticsSortedByExtensions.kt */
public final class n {
    private n() {}

    public static final String a(com.adguard.android.ui.viewmodel.statistics.support.GroupedStatisticsSortedBy groupedStatisticsSortedBy, android.content.Context context) {
        kotlin.jvm.internal.p.g((Object) groupedStatisticsSortedBy, "<this>");
        kotlin.jvm.internal.p.g((Object) context, "context");
        int[] array = n$a.a;
        int value = ((Enum) groupedStatisticsSortedBy).ordinal();
        int value2 = array[value];
        if (value2 == 1) {
            int value3 = l.fB;
            String text = context.getString(value3);
            kotlin.jvm.internal.p.f((Object) text, "getString(...)");
            return text;
        }
        if (value2 == 2) {
            int value4 = l.gB;
            String text2 = context.getString(value4);
            kotlin.jvm.internal.p.f((Object) text2, "getString(...)");
            return text2;
        }
        if (value2 != 3) {
            e7.l item = new e7.l();
            throw item;
        }
        int value5 = l.eB;
        String text3 = context.getString(value5);
        kotlin.jvm.internal.p.f((Object) text3, "getString(...)");
        return text3;
    }
}
