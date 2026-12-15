package lowered.j1;

/** UiSettingsDataResolverImpl.kt (j1.b) */
public final class UiSettingsDataResolverImpl {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(Ljava/lang/String;)Lcom/adguard/android/model/Card; */
    public static Object a(Object self, Object name) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.adguard.android.model.Card.getEntries();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o2 = o1;
                    o2 = bridge.Runtime.cast(o2, api.com.adguard.android.model.Card.class);
                    o2 = ((api.java.lang.Enum) o2).name();
                    i2 = api.kotlin.jvm.internal.Intrinsics.b(o2, name);
                    if (i2 == 0) { block = 1; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    i1 = 0;
                    o1 = null;
                case 5:
                    o1 = bridge.Runtime.cast(o1, api.com.adguard.android.model.Card.class);
                    if (o1 != null) { block = 7; continue; }
                case 6:
                    name = api.j1.UiSettingsDataResolverImpl$a.a;
                    o1 = ((api.j1.UiSettingsDataResolverImpl$a) name).a();
                case 7:
                    return o1;
            }
        }
    }
}
