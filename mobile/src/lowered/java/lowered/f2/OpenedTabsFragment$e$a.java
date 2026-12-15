package lowered.f2;

/** OpenedTabsFragment.kt (f2.w$e$a) */
public final class OpenedTabsFragment$e$a {
    /** LC5/b; */
    public Object e;
    /** Lf2/w; */
    public Object i;

    /** <init>(LC5/b;Lf2/w;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.f2.OpenedTabsFragment$e$a) self).e = arg1;
        ((api.f2.OpenedTabsFragment$e$a) self).i = arg2;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.java.util.List.class);
        ((api.f2.OpenedTabsFragment$e$a) self).invoke(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }

    /** invoke(Ljava/util/List;)V */
    public static void invoke$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$this$entities";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = ((api.f2.OpenedTabsFragment$e$a) self).e;
                    o0 = ((api.C5.OptionalHolder) o0).a();
                    o0 = bridge.Runtime.cast(o0, api.java.util.List.class);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i1 = ((api.java.util.List) o0).isEmpty();
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    arg1 = ((api.f2.OpenedTabsFragment$e$a) self).i;
                    arg1 = api.f2.OpenedTabsFragment.E(arg1);
                    ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) arg1).Y();
                    return;
                case 4:
                    o6 = ((api.f2.OpenedTabsFragment$e$a) self).i;
                    o7 = api.java.util.ArrayList.$allocate();
                    i1 = 10;
                    i1 = api.f7.q.x(o0, i1);
                    ((api.java.util.ArrayList) o7).$init(i1);
                    o8 = ((api.java.lang.Iterable) o0).iterator();
                case 5:
                    i0 = ((api.java.util.Iterator) o8).hasNext();
                    if (i0 == 0) { block = 13; continue; }
                case 6:
                    o0 = ((api.java.util.Iterator) o8).next();
                    o0 = bridge.Runtime.cast(o0, api.s1.Tab.class);
                    o9 = api.f2.OpenedTabsFragment$b.$allocate();
                    o2 = ((api.s1.Tab) o0).getSessionId();
                    o1 = ((api.s1.Tab) o0).getTitle();
                    if (o1 == null) { block = 10; continue; }
                case 7:
                    o1 = api.x3.StringExtensions.e(o1);
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    if (o1 != null) { block = 9; continue; }
                case 8:
                    block = 10; continue;
                case 9:
                    o3 = o1;
                    block = 12; continue;
                case 10:
                    o1 = ((api.s1.Tab) o0).getUrl();
                    o1 = api.android.net.Uri.parse(o1);
                    o1 = ((api.android.net.Uri) o1).getHost();
                    if (o1 != null) { block = 9; continue; }
                case 11:
                    o1 = ((api.s1.Tab) o0).getUrl();
                    block = 9; continue;
                case 12:
                    o4 = ((api.s1.Tab) o0).getUrl();
                    o5 = ((api.s1.Tab) o0).getIcon();
                    o0 = o9;
                    o1 = o6;
                    ((api.f2.OpenedTabsFragment$b) o0).$init(o1, o2, o3, o4, o5);
                    ((api.java.util.Collection) o7).add(o9);
                    block = 5; continue;
                case 13:
                    ((api.java.util.List) arg1).addAll(o7);
                    return;
            }
        }
    }
}
