package lowered.com.adguard.android.ui.fragment.low_level;

/** com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFallbackUpstreamsDetailsFragment$g$a */
public final class LowLevelPreferencesFallbackUpstreamsDetailsFragment$g$a {
    /** LC5/b; */
    public Object e;
    /** Lcom/adguard/android/ui/fragment/low_level/LowLevelPreferencesFallbackUpstreamsDetailsFragment; */
    public Object i;

    /** <init>(LC5/b;Lcom/adguard/android/ui/fragment/low_level/LowLevelPreferencesFallbackUpstreamsDetailsFragment;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFallbackUpstreamsDetailsFragment$g$a) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFallbackUpstreamsDetailsFragment$g$a) self).i = arg2;
        iA1 = 1;
        ((api.kotlin.jvm.internal.r) self).$init(iA1);
        return;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.java.util.List.class);
        ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFallbackUpstreamsDetailsFragment$g$a) self).invoke(arg1);
        arg1 = api.e7.E.a;
        return arg1;
    }

    /** invoke(Ljava/util/List;)V */
    public static void invoke$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o16 = null, o18 = null;
        int i5 = 0, i6 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i17 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = arg1;
                    o2 = "$this$entities";
                    api.kotlin.jvm.internal.p.g(o1, o2);
                    o2 = ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFallbackUpstreamsDetailsFragment$g$a) o0).e;
                    o2 = ((api.C5.b) o2).a();
                    o2 = bridge.Runtime.cast(o2, api.P2.c$b.class);
                    if (o2 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o3 = api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFallbackUpstreamsDetailsFragment$b.$allocate();
                    o4 = ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFallbackUpstreamsDetailsFragment$g$a) o0).i;
                    i5 = api.e.l.Xn;
                    i6 = api.e.l.Tn;
                    ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFallbackUpstreamsDetailsFragment$b) o3).$init(o4, i5, i6);
                    ((api.java.util.List) o1).add(o3);
                    o3 = api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFallbackUpstreamsDetailsFragment$a.$allocate();
                    o8 = ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFallbackUpstreamsDetailsFragment$g$a) o0).i;
                    i9 = api.e.l.Rn;
                    o10 = api.com.adguard.android.storage.DnsFallbackUpstreamsType.Automatic;
                    o4 = ((api.P2.c$b) o2).b();
                    i5 = 0;
                    o5 = null;
                    i6 = 1;
                    if (o4 != o10) { block = 4; continue; }
                case 3:
                    i11 = i6;
                    block = 5; continue;
                case 4:
                    i11 = i5;
                case 5:
                    o12 = ((api.P2.c$b) o2).a();
                    o7 = o3;
                    ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFallbackUpstreamsDetailsFragment$a) o7).$init(o8, i9, o10, i11, o12);
                    ((api.java.util.List) o1).add(o3);
                    o3 = api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFallbackUpstreamsDetailsFragment$a.$allocate();
                    o14 = ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFallbackUpstreamsDetailsFragment$g$a) o0).i;
                    i15 = api.e.l.Wn;
                    o4 = api.com.adguard.android.storage.DnsFallbackUpstreamsType.None;
                    o7 = ((api.P2.c$b) o2).b();
                    if (o7 != o4) { block = 7; continue; }
                case 6:
                    i17 = i6;
                    block = 8; continue;
                case 7:
                    i17 = i5;
                case 8:
                    o18 = ((api.P2.c$b) o2).a();
                    o13 = o3;
                    o16 = o4;
                    ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFallbackUpstreamsDetailsFragment$a) o13).$init(o14, i15, o16, i17, o18);
                    ((api.java.util.List) o1).add(o3);
                    o3 = api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFallbackUpstreamsDetailsFragment$a.$allocate();
                    o8 = ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFallbackUpstreamsDetailsFragment$g$a) o0).i;
                    i9 = api.e.l.Sn;
                    o4 = api.com.adguard.android.storage.DnsFallbackUpstreamsType.CustomDns;
                    o7 = ((api.P2.c$b) o2).b();
                    if (o7 != o4) { block = 10; continue; }
                case 9:
                    i11 = i6;
                    block = 11; continue;
                case 10:
                    i11 = i5;
                case 11:
                    o12 = ((api.P2.c$b) o2).a();
                    o7 = o3;
                    o10 = o4;
                    ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFallbackUpstreamsDetailsFragment$a) o7).$init(o8, i9, o10, i11, o12);
                    ((api.java.util.List) o1).add(o3);
                    o3 = ((api.P2.c$b) o2).b();
                    if (o3 != o4) { block = 13; continue; }
                case 12:
                    o3 = api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFallbackUpstreamsDetailsFragment$c.$allocate();
                    o4 = ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFallbackUpstreamsDetailsFragment$g$a) o0).i;
                    i5 = api.e.l.Uo;
                    o6 = ((api.P2.c$b) o2).d();
                    i13 = 62;
                    i14 = 0;
                    o14 = null;
                    o7 = "\n";
                    i8 = 0;
                    o8 = null;
                    i9 = 0;
                    o9 = null;
                    i10 = 0;
                    o10 = null;
                    i11 = 0;
                    o11 = null;
                    i12 = 0;
                    o12 = null;
                    o2 = api.f7.q.u0(o6, o7, o8, o9, i10, o11, o12, i13, o14);
                    o6 = api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFallbackUpstreamsDetailsFragment$g$a$a.$allocate();
                    o7 = ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFallbackUpstreamsDetailsFragment$g$a) o0).i;
                    ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFallbackUpstreamsDetailsFragment$g$a$a) o6).$init(o7);
                    ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFallbackUpstreamsDetailsFragment$c) o3).$init(o4, i5, o2, o6);
                    ((api.java.util.List) o1).add(o3);
                case 13:
                    return;
            }
        }
    }
}
