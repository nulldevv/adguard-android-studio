package S1;
import m6.l;
import e.k;
import S1.h$a;
import S1.b;
import S1.a;

/** TvThemeResolver.kt */
public final class h implements a {
    public final U0.a a;

    public h(U0.a settingsManager) {
        kotlin.jvm.internal.p.f((Object) settingsManager, "settingsManager");
        this.a = settingsManager;
    }

    public b a() {
        U0.a item = this.a;
        com.adguard.android.storage.TVTheme tVTheme = item.y();
        int[] array = h$a.a;
        int value = ((Enum) tVTheme).ordinal();
        int value2 = array[value];
        if (value2 != 1) {
            l item2 = new l();
            throw item2;
        }
        int value3 = k.b;
        return new b(value3, (Integer) null, 2, (kotlin.jvm.internal.h) null);
    }
}
