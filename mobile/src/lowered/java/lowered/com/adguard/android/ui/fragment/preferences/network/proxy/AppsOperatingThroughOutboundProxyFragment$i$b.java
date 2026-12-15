package lowered.com.adguard.android.ui.fragment.preferences.network.proxy;

/** AppsOperatingThroughOutboundProxyFragment.kt (com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$i$b) */
public final class AppsOperatingThroughOutboundProxyFragment$i$b {
    /** LC5/b; */
    public Object e;
    /** Lcom/adguard/android/ui/fragment/preferences/network/proxy/AppsOperatingThroughOutboundProxyFragment; */
    public Object i;

    /** <init>(LC5/b;Lcom/adguard/android/ui/fragment/preferences/network/proxy/AppsOperatingThroughOutboundProxyFragment;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$i$b) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$i$b) self).i = arg2;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.java.util.List.class);
        ((api.com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$i$b) self).invoke(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }

    /** invoke(Ljava/util/List;)V */
    public static void invoke$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o13 = null, o14 = null, o15 = null;
        int i5 = 0, i6 = 0, i7 = 0, i11 = 0, i12 = 0, i13 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = arg1;
                    o2 = "$this$entities";
                    api.kotlin.jvm.internal.Intrinsics.g(o1, o2);
                    o2 = ((api.com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$i$b) o0).e;
                    o2 = ((api.C5.OptionalHolder) o2).a();
                    o2 = bridge.Runtime.cast(o2, api.I2.AppsOperatingThroughOutboundProxyViewModel$e.class);
                    if (o2 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o3 = ((api.I2.AppsOperatingThroughOutboundProxyViewModel$e) o2).a();
                    o4 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o4).$init();
                    o3 = ((api.java.lang.Iterable) o3).iterator();
                case 3:
                    i5 = ((api.java.util.Iterator) o3).hasNext();
                    if (i5 == 0) { block = 6; continue; }
                case 4:
                    o5 = ((api.java.util.Iterator) o3).next();
                    o6 = o5;
                    o6 = bridge.Runtime.cast(o6, api.I2.AppsOperatingThroughOutboundProxyViewModel$c.class);
                    i6 = ((api.I2.AppsOperatingThroughOutboundProxyViewModel$c) o6).b();
                    if (i6 == 0) { block = 3; continue; }
                case 5:
                    ((api.java.util.Collection) o4).add(o5);
                    block = 3; continue;
                case 6:
                    o3 = ((api.com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$i$b) o0).i;
                    o5 = api.java.util.ArrayList.$allocate();
                    i6 = 10;
                    i7 = api.f7.q.x(o4, i6);
                    ((api.java.util.ArrayList) o5).$init(i7);
                    o4 = ((api.java.lang.Iterable) o4).iterator();
                case 7:
                    i7 = ((api.java.util.Iterator) o4).hasNext();
                    if (i7 == 0) { block = 9; continue; }
                case 8:
                    o7 = ((api.java.util.Iterator) o4).next();
                    o7 = bridge.Runtime.cast(o7, api.I2.AppsOperatingThroughOutboundProxyViewModel$c.class);
                    o8 = ((api.I2.AppsOperatingThroughOutboundProxyViewModel$e) o2).c();
                    o7 = api.com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment.C(o3, o7, o8);
                    ((api.java.util.Collection) o5).add(o7);
                    block = 7; continue;
                case 9:
                    o3 = api.com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$i$b$a.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$i$b$a) o3).$init();
                    o3 = api.f7.q.S0(o5, o3);
                    ((api.java.util.List) o1).addAll(o3);
                    o3 = ((api.I2.AppsOperatingThroughOutboundProxyViewModel$e) o2).b();
                    o4 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o4).$init();
                    o3 = ((api.java.lang.Iterable) o3).iterator();
                case 10:
                    i5 = ((api.java.util.Iterator) o3).hasNext();
                    if (i5 == 0) { block = 13; continue; }
                case 11:
                    o5 = ((api.java.util.Iterator) o3).next();
                    o7 = o5;
                    o7 = bridge.Runtime.cast(o7, api.I2.AppsOperatingThroughOutboundProxyViewModel$d.class);
                    i7 = ((api.I2.AppsOperatingThroughOutboundProxyViewModel$d) o7).b();
                    if (i7 == 0) { block = 10; continue; }
                case 12:
                    ((api.java.util.Collection) o4).add(o5);
                    block = 10; continue;
                case 13:
                    o3 = ((api.com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$i$b) o0).i;
                    o5 = api.java.util.ArrayList.$allocate();
                    i7 = api.f7.q.x(o4, i6);
                    ((api.java.util.ArrayList) o5).$init(i7);
                    o4 = ((api.java.lang.Iterable) o4).iterator();
                case 14:
                    i7 = ((api.java.util.Iterator) o4).hasNext();
                    if (i7 == 0) { block = 16; continue; }
                case 15:
                    o7 = ((api.java.util.Iterator) o4).next();
                    o7 = bridge.Runtime.cast(o7, api.I2.AppsOperatingThroughOutboundProxyViewModel$d.class);
                    o15 = api.com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$a.$allocate();
                    o8 = ((api.I2.AppsOperatingThroughOutboundProxyViewModel$d) o7).a();
                    o10 = ((api.h.AppsProvider$d) o8).a();
                    o8 = ((api.I2.AppsOperatingThroughOutboundProxyViewModel$d) o7).a();
                    o11 = ((api.h.AppsProvider$d) o8).b();
                    o8 = ((api.I2.AppsOperatingThroughOutboundProxyViewModel$d) o7).a();
                    i12 = ((api.h.AppsProvider$d) o8).c();
                    i13 = ((api.I2.AppsOperatingThroughOutboundProxyViewModel$d) o7).c();
                    o14 = api.C5.Holder.$allocate();
                    i7 = ((api.I2.AppsOperatingThroughOutboundProxyViewModel$d) o7).b();
                    o7 = api.java.lang.Boolean.valueOf(i7);
                    ((api.C5.Holder) o14).$init(o7);
                    o7 = ((api.I2.AppsOperatingThroughOutboundProxyViewModel$e) o2).c();
                    o8 = o15;
                    o9 = o3;
                    o6 = o15;
                    o15 = o7;
                    ((api.com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$a) o8).$init(o9, o10, o11, i12, i13, o14, o15);
                    ((api.java.util.Collection) o5).add(o6);
                    i6 = 10;
                    block = 14; continue;
                case 16:
                    o3 = api.com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$i$b$b.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$i$b$b) o3).$init();
                    o3 = api.f7.q.S0(o5, o3);
                    ((api.java.util.List) o1).addAll(o3);
                    o3 = ((api.I2.AppsOperatingThroughOutboundProxyViewModel$e) o2).a();
                    o4 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o4).$init();
                    o3 = ((api.java.lang.Iterable) o3).iterator();
                case 17:
                    i5 = ((api.java.util.Iterator) o3).hasNext();
                    if (i5 == 0) { block = 20; continue; }
                case 18:
                    o5 = ((api.java.util.Iterator) o3).next();
                    o6 = o5;
                    o6 = bridge.Runtime.cast(o6, api.I2.AppsOperatingThroughOutboundProxyViewModel$c.class);
                    i6 = ((api.I2.AppsOperatingThroughOutboundProxyViewModel$c) o6).b();
                    i6 = i6 ^ 1;
                    if (i6 == 0) { block = 17; continue; }
                case 19:
                    ((api.java.util.Collection) o4).add(o5);
                    block = 17; continue;
                case 20:
                    o3 = ((api.com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$i$b) o0).i;
                    o5 = api.java.util.ArrayList.$allocate();
                    i6 = 10;
                    i7 = api.f7.q.x(o4, i6);
                    ((api.java.util.ArrayList) o5).$init(i7);
                    o4 = ((api.java.lang.Iterable) o4).iterator();
                case 21:
                    i6 = ((api.java.util.Iterator) o4).hasNext();
                    if (i6 == 0) { block = 23; continue; }
                case 22:
                    o6 = ((api.java.util.Iterator) o4).next();
                    o6 = bridge.Runtime.cast(o6, api.I2.AppsOperatingThroughOutboundProxyViewModel$c.class);
                    o7 = ((api.I2.AppsOperatingThroughOutboundProxyViewModel$e) o2).c();
                    o6 = api.com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment.C(o3, o6, o7);
                    ((api.java.util.Collection) o5).add(o6);
                    block = 21; continue;
                case 23:
                    o3 = api.com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$i$b$c.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$i$b$c) o3).$init();
                    o3 = api.f7.q.S0(o5, o3);
                    ((api.java.util.List) o1).addAll(o3);
                    o3 = ((api.I2.AppsOperatingThroughOutboundProxyViewModel$e) o2).b();
                    o4 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o4).$init();
                    o3 = ((api.java.lang.Iterable) o3).iterator();
                case 24:
                    i5 = ((api.java.util.Iterator) o3).hasNext();
                    if (i5 == 0) { block = 27; continue; }
                case 25:
                    o5 = ((api.java.util.Iterator) o3).next();
                    o6 = o5;
                    o6 = bridge.Runtime.cast(o6, api.I2.AppsOperatingThroughOutboundProxyViewModel$d.class);
                    i6 = ((api.I2.AppsOperatingThroughOutboundProxyViewModel$d) o6).b();
                    i6 = i6 ^ 1;
                    if (i6 == 0) { block = 24; continue; }
                case 26:
                    ((api.java.util.Collection) o4).add(o5);
                    block = 24; continue;
                case 27:
                    o3 = ((api.com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$i$b) o0).i;
                    o5 = api.java.util.ArrayList.$allocate();
                    i6 = 10;
                    i6 = api.f7.q.x(o4, i6);
                    ((api.java.util.ArrayList) o5).$init(i6);
                    o4 = ((api.java.lang.Iterable) o4).iterator();
                case 28:
                    i6 = ((api.java.util.Iterator) o4).hasNext();
                    if (i6 == 0) { block = 30; continue; }
                case 29:
                    o6 = ((api.java.util.Iterator) o4).next();
                    o6 = bridge.Runtime.cast(o6, api.I2.AppsOperatingThroughOutboundProxyViewModel$d.class);
                    o15 = api.com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$a.$allocate();
                    o7 = ((api.I2.AppsOperatingThroughOutboundProxyViewModel$d) o6).a();
                    o9 = ((api.h.AppsProvider$d) o7).a();
                    o7 = ((api.I2.AppsOperatingThroughOutboundProxyViewModel$d) o6).a();
                    o10 = ((api.h.AppsProvider$d) o7).b();
                    o7 = ((api.I2.AppsOperatingThroughOutboundProxyViewModel$d) o6).a();
                    i11 = ((api.h.AppsProvider$d) o7).c();
                    i12 = ((api.I2.AppsOperatingThroughOutboundProxyViewModel$d) o6).c();
                    o13 = api.C5.Holder.$allocate();
                    i6 = ((api.I2.AppsOperatingThroughOutboundProxyViewModel$d) o6).b();
                    o6 = api.java.lang.Boolean.valueOf(i6);
                    ((api.C5.Holder) o13).$init(o6);
                    o14 = ((api.I2.AppsOperatingThroughOutboundProxyViewModel$e) o2).c();
                    o7 = o15;
                    o8 = o3;
                    ((api.com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$a) o7).$init(o8, o9, o10, i11, i12, o13, o14);
                    ((api.java.util.Collection) o5).add(o15);
                    block = 28; continue;
                case 30:
                    o2 = api.com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$i$b$d.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$i$b$d) o2).$init();
                    o2 = api.f7.q.S0(o5, o2);
                    ((api.java.util.List) o1).addAll(o2);
                    return;
            }
        }
    }
}
