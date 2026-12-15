package lowered.com.adguard.android.ui.fragment.protection.tracking_protection;

/** TrackingProtectionClientHelloFragment.kt (com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionClientHelloFragment$g$a) */
public final class TrackingProtectionClientHelloFragment$g$a {
    /** LC5/b; */
    public Object e;
    /** Lcom/adguard/android/ui/fragment/protection/tracking_protection/TrackingProtectionClientHelloFragment; */
    public Object i;

    /** <init>(LC5/b;Lcom/adguard/android/ui/fragment/protection/tracking_protection/TrackingProtectionClientHelloFragment;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionClientHelloFragment$g$a) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionClientHelloFragment$g$a) self).i = arg2;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.java.util.List.class);
        ((api.com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionClientHelloFragment$g$a) self).invoke(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }

    /** invoke(Ljava/util/List;)V */
    public static void invoke$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null, o9 = null;
        int i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$this$entities";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = ((api.com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionClientHelloFragment$g$a) self).e;
                    o0 = ((api.C5.OptionalHolder) o0).a();
                    o0 = bridge.Runtime.cast(o0, api.I2.TrackingProtectionClientHelloViewModel$b.class);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o1 = ((api.com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionClientHelloFragment$g$a) self).i;
                    o1 = api.com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionClientHelloFragment.D(o1);
                    if (o1 == null) { block = 4; continue; }
                case 3:
                    ((api.A2.TransitiveWarningHandler) o1).c();
                case 4:
                    o1 = api.com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionClientHelloFragment$a.$allocate();
                    o3 = ((api.com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionClientHelloFragment$g$a) self).i;
                    i4 = api.e.l.TB;
                    i5 = api.e.l.SB;
                    i6 = api.e.l.LB;
                    i7 = ((api.I2.TrackingProtectionClientHelloViewModel$b) o0).b();
                    o8 = api.com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionClientHelloFragment$g$a$a.$allocate();
                    o2 = ((api.com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionClientHelloFragment$g$a) self).i;
                    ((api.com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionClientHelloFragment$g$a$a) o8).$init(o2);
                    o9 = ((api.I2.TrackingProtectionClientHelloViewModel$b) o0).a();
                    o2 = o1;
                    ((api.com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionClientHelloFragment$a) o2).$init(o3, i4, i5, i6, i7, o8, o9);
                    ((api.java.util.List) arg1).add(o1);
                    o1 = api.com.adguard.android.management.filtering.ClientHelloSplitStrategy.getEntries();
                    o2 = ((api.com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionClientHelloFragment$g$a) self).i;
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 5:
                    i3 = ((api.java.util.Iterator) o1).hasNext();
                    if (i3 == 0) { block = 13; continue; }
                case 6:
                    o3 = ((api.java.util.Iterator) o1).next();
                    o3 = bridge.Runtime.cast(o3, api.com.adguard.android.management.filtering.ClientHelloSplitStrategy.class);
                    o4 = ((api.I2.TrackingProtectionClientHelloViewModel$b) o0).a();
                    o5 = ((api.I2.TrackingProtectionClientHelloViewModel$b) o0).d();
                    if (o5 != o3) { block = 8; continue; }
                case 7:
                    i5 = 1;
                    block = 9; continue;
                case 8:
                    i5 = 0;
                    o5 = null;
                case 9:
                    o6 = api.com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionClientHelloFragment$c.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionClientHelloFragment$c) o6).$init(o2, o3, i5, o4);
                    ((api.java.util.List) arg1).add(o6);
                    o4 = ((api.I2.TrackingProtectionClientHelloViewModel$b) o0).d();
                    if (o4 != o3) { block = 5; continue; }
                case 10:
                    o4 = api.com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionClientHelloFragment$g$a$c.a;
                    i3 = ((api.java.lang.Enum) o3).ordinal();
                    i3 = ((int[]) o4)[i3];
                    switch (i3) {
                        case 1: block = 12; continue;
                        case 2: block = 12; continue;
                        case 3: block = 5; continue;
                        case 4: block = 5; continue;
                        case 5: block = 5; continue;
                        case 6: block = 5; continue;
                    }
                case 11:
                    block = 5; continue;
                case 12:
                    o3 = api.com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionClientHelloFragment$b.$allocate();
                    i4 = ((api.I2.TrackingProtectionClientHelloViewModel$b) o0).c();
                    o5 = ((api.I2.TrackingProtectionClientHelloViewModel$b) o0).g();
                    o6 = api.com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionClientHelloFragment$g$a$b.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionClientHelloFragment$g$a$b) o6).$init(o2);
                    ((api.com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionClientHelloFragment$b) o3).$init(o2, i4, o5, o6);
                    ((api.java.util.List) arg1).add(o3);
                    block = 5; continue;
                case 13:
                    return;
            }
        }
    }
}
