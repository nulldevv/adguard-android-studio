package lowered.com.adguard.android.ui.fragment.statistics;

/** FilterRequestsFragment.kt (com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$e$a) */
public final class FilterRequestsFragment$e$a {
    /** Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment; */
    public Object e;

    /** <init>(Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$e$a) self).e = arg1;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.java.util.List.class);
        ((api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$e$a) self).invoke(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }

    /** invoke(Ljava/util/List;)V */
    public static void invoke$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$this$entities";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$e$l.$allocate();
                    i1 = api.e.l.l7;
                    ((api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$e$l) o0).$init(i1);
                    ((api.java.util.List) arg1).add(o0);
                    o0 = api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$e$c.$allocate();
                    i1 = api.e.l.j7;
                    o2 = api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$e$a$a.$allocate();
                    o3 = ((api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$e$a) self).e;
                    ((api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$e$a$a) o2).$init(o3);
                    ((api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$e$c) o0).$init(i1, o2);
                    ((api.java.util.List) arg1).add(o0);
                    o0 = ((api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$e$a) self).e;
                    o0 = api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment.L(o0);
                    o0 = ((api.V2.FilterRequestsViewModel$k) o0).l();
                    o1 = ((api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$e$a) self).e;
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 3; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.h.AppsProvider$d.class);
                    o3 = api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$e$h.$allocate();
                    ((api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$e$h) o3).$init(o1, o2);
                    ((api.java.util.List) arg1).add(o3);
                    block = 1; continue;
                case 3:
                    o0 = api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$e$l.$allocate();
                    i1 = api.e.l.m7;
                    ((api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$e$l) o0).$init(i1);
                    ((api.java.util.List) arg1).add(o0);
                    o0 = api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$e$c.$allocate();
                    i1 = api.e.l.k7;
                    o2 = api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$e$a$b.$allocate();
                    o3 = ((api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$e$a) self).e;
                    ((api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$e$a$b) o2).$init(o3);
                    ((api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$e$c) o0).$init(i1, o2);
                    ((api.java.util.List) arg1).add(o0);
                    o0 = ((api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$e$a) self).e;
                    o0 = api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment.L(o0);
                    o0 = ((api.V2.FilterRequestsViewModel$k) o0).m();
                    o1 = ((api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$e$a) self).e;
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 4:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 6; continue; }
                case 5:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.t1.Company.class);
                    o3 = api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$e$i.$allocate();
                    ((api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$e$i) o3).$init(o1, o2);
                    ((api.java.util.List) arg1).add(o3);
                    block = 4; continue;
                case 6:
                    o0 = api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$e$l.$allocate();
                    i1 = api.e.l.Q7;
                    ((api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$e$l) o0).$init(i1);
                    ((api.java.util.List) arg1).add(o0);
                    o0 = api.G.FilterRequestType.getEntries();
                    o1 = ((api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$e$a) self).e;
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 7:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 9; continue; }
                case 8:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.G.FilterRequestType.class);
                    o3 = api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$e$f.$allocate();
                    i4 = api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment.K(o1, o2);
                    ((api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$e$f) o3).$init(o1, o2, i4);
                    ((api.java.util.List) arg1).add(o3);
                    block = 7; continue;
                case 9:
                    o0 = api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$e$l.$allocate();
                    i1 = api.e.l.D7;
                    ((api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$e$l) o0).$init(i1);
                    ((api.java.util.List) arg1).add(o0);
                    o0 = api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$e$d.$allocate();
                    o1 = ((api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$e$a) self).e;
                    o2 = api.G.FilterEventType.DNS;
                    i3 = api.e.l.H7;
                    ((api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$e$d) o0).$init(o1, o2, i3);
                    ((api.java.util.List) arg1).add(o0);
                    o0 = api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$b.$allocate();
                    o1 = ((api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$e$a) self).e;
                    ((api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$b) o0).$init(o1);
                    ((api.java.util.List) arg1).add(o0);
                    o0 = api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$e$g.$allocate();
                    o1 = ((api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$e$a) self).e;
                    o2 = api.d3.ResourceType.DOCUMENT;
                    i3 = api.e.l.u7;
                    ((api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$e$g) o0).$init(o1, o2, i3);
                    ((api.java.util.List) arg1).add(o0);
                    o0 = api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$e$g.$allocate();
                    o1 = ((api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$e$a) self).e;
                    o2 = api.d3.ResourceType.STYLESHEET;
                    i3 = api.e.l.s7;
                    ((api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$e$g) o0).$init(o1, o2, i3);
                    ((api.java.util.List) arg1).add(o0);
                    o0 = api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$e$g.$allocate();
                    o1 = ((api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$e$a) self).e;
                    o2 = api.d3.ResourceType.XML_HTTP_REQUEST;
                    i3 = api.e.l.r7;
                    ((api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$e$g) o0).$init(o1, o2, i3);
                    ((api.java.util.List) arg1).add(o0);
                    o0 = api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$e$g.$allocate();
                    o1 = ((api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$e$a) self).e;
                    o2 = api.d3.ResourceType.IMAGE;
                    i3 = api.e.l.v7;
                    ((api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$e$g) o0).$init(o1, o2, i3);
                    ((api.java.util.List) arg1).add(o0);
                    o0 = api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$e$g.$allocate();
                    o1 = ((api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$e$a) self).e;
                    o2 = api.d3.ResourceType.MEDIA;
                    i3 = api.e.l.w7;
                    ((api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$e$g) o0).$init(o1, o2, i3);
                    ((api.java.util.List) arg1).add(o0);
                    o0 = api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$e$g.$allocate();
                    o1 = ((api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$e$a) self).e;
                    o2 = api.d3.ResourceType.FONT;
                    i3 = api.e.l.t7;
                    ((api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$e$g) o0).$init(o1, o2, i3);
                    ((api.java.util.List) arg1).add(o0);
                    o0 = api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$e$g.$allocate();
                    o1 = ((api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$e$a) self).e;
                    o2 = api.d3.ResourceType.OBJECT;
                    i3 = api.e.l.x7;
                    ((api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$e$g) o0).$init(o1, o2, i3);
                    ((api.java.util.List) arg1).add(o0);
                    o0 = api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$e$g.$allocate();
                    o1 = ((api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$e$a) self).e;
                    o2 = api.d3.ResourceType.PING;
                    i3 = api.e.l.z7;
                    ((api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$e$g) o0).$init(o1, o2, i3);
                    ((api.java.util.List) arg1).add(o0);
                    o0 = api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$e$g.$allocate();
                    o1 = ((api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$e$a) self).e;
                    o2 = api.d3.ResourceType.SCRIPT;
                    i3 = api.e.l.A7;
                    ((api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$e$g) o0).$init(o1, o2, i3);
                    ((api.java.util.List) arg1).add(o0);
                    o0 = api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$e$g.$allocate();
                    o1 = ((api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$e$a) self).e;
                    o2 = api.d3.ResourceType.SUBDOCUMENT;
                    i3 = api.e.l.B7;
                    ((api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$e$g) o0).$init(o1, o2, i3);
                    ((api.java.util.List) arg1).add(o0);
                    o0 = api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$e$g.$allocate();
                    o1 = ((api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$e$a) self).e;
                    o2 = api.d3.ResourceType.WEBSOCKET;
                    i3 = api.e.l.C7;
                    ((api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$e$g) o0).$init(o1, o2, i3);
                    ((api.java.util.List) arg1).add(o0);
                    o0 = api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$e$g.$allocate();
                    o1 = ((api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$e$a) self).e;
                    o2 = api.d3.ResourceType.OTHER;
                    i3 = api.e.l.y7;
                    ((api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$e$g) o0).$init(o1, o2, i3);
                    ((api.java.util.List) arg1).add(o0);
                    o0 = api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$a.$allocate();
                    o1 = ((api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$e$a) self).e;
                    ((api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$a) o0).$init(o1);
                    ((api.java.util.List) arg1).add(o0);
                    o0 = api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$e$k.$allocate();
                    o1 = ((api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$e$a) self).e;
                    o2 = api.G.FilterEventType.Firewall;
                    i3 = api.e.l.I7;
                    ((api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$e$k) o0).$init(o1, o2, i3);
                    ((api.java.util.List) arg1).add(o0);
                    o0 = api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$e$k.$allocate();
                    o1 = ((api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$e$a) self).e;
                    o2 = api.G.FilterEventType.Connection;
                    i3 = api.e.l.F7;
                    ((api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$e$k) o0).$init(o1, o2, i3);
                    ((api.java.util.List) arg1).add(o0);
                    o0 = api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$e$d.$allocate();
                    o1 = ((api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$e$a) self).e;
                    o2 = api.G.FilterEventType.HttpsTunnel;
                    i3 = api.e.l.J7;
                    ((api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$e$d) o0).$init(o1, o2, i3);
                    ((api.java.util.List) arg1).add(o0);
                    o0 = api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$e$d.$allocate();
                    o1 = ((api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$e$a) self).e;
                    o2 = api.G.FilterEventType.CookieModified;
                    i3 = api.e.l.G7;
                    ((api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$e$d) o0).$init(o1, o2, i3);
                    ((api.java.util.List) arg1).add(o0);
                    o0 = api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$e$d.$allocate();
                    o1 = ((api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$e$a) self).e;
                    o2 = api.G.FilterEventType.RemovedHtmlElement;
                    i3 = api.e.l.K7;
                    ((api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$e$d) o0).$init(o1, o2, i3);
                    ((api.java.util.List) arg1).add(o0);
                    o0 = api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$e$l.$allocate();
                    i1 = api.e.l.N7;
                    ((api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$e$l) o0).$init(i1);
                    ((api.java.util.List) arg1).add(o0);
                    o0 = api.G.FilterRequestOrigin.getEntries();
                    o1 = ((api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$e$a) self).e;
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 10:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 12; continue; }
                case 11:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.G.FilterRequestOrigin.class);
                    o3 = api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$e$e.$allocate();
                    i4 = api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment.J(o1, o2);
                    ((api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$e$e) o3).$init(o1, o2, i4);
                    ((api.java.util.List) arg1).add(o3);
                    block = 10; continue;
                case 12:
                    o0 = api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$e$l.$allocate();
                    i1 = api.e.l.M7;
                    ((api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$e$l) o0).$init(i1);
                    ((api.java.util.List) arg1).add(o0);
                    o0 = api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$e$j.$allocate();
                    o1 = ((api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$e$a) self).e;
                    ((api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$e$j) o0).$init(o1);
                    ((api.java.util.List) arg1).add(o0);
                    return;
            }
        }
    }
}
