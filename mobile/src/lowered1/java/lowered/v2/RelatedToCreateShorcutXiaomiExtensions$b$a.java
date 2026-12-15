package lowered.v2;

/** RelatedToCreateShorcutXiaomiExtensions.kt (v2.q$b$a) */
public final class RelatedToCreateShorcutXiaomiExtensions$b$a {
    /** Lv2/q$b$a; */
    public static Object e;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.v2.RelatedToCreateShorcutXiaomiExtensions$b$a.$allocate();
        ((api.v2.RelatedToCreateShorcutXiaomiExtensions$b$a) o0).$init();
        api.v2.RelatedToCreateShorcutXiaomiExtensions$b$a.e = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(i0);
        return;
    }

    /** a(Landroid/content/Context;)Ljava/lang/CharSequence; */
    public static Object a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$this$null";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    i0 = api.e.l.Kz;
                    i1 = 0;
                    o1 = null;
                    o2 = new api.java.lang.Object[i1];
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    block = 3; continue;
                case 2:
                    o1 = api.java.util.Arrays.copyOf(o2, i1);
                    arg1 = ((api.android.content.Context) arg1).getString(i0, o1);
                    i0 = 63;
                    arg1 = api.androidx.core.text.HtmlCompat.fromHtml(arg1, i0);
                case 3:
                    if (arg1 == null) { block = 6; continue; }
                case 4:
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                    if (arg1 == null) { block = 6; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    arg1 = "";
                case 7:
                    return arg1;
            }
        }
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.android.content.Context.class);
        arg1 = ((api.v2.RelatedToCreateShorcutXiaomiExtensions$b$a) self).a(arg1);
        return arg1;
    }
}
