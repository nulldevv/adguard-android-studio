package lowered.io.sentry.android.core;

/** io.sentry.android.core.NetworkBreadcrumbsIntegration$b */
public final class NetworkBreadcrumbsIntegration$b {
    public int a;
    public int b;
    public int c;
    public long d;
    public boolean e;
    public String f;

    /** <init>(Landroid/net/NetworkCapabilities;Lio/sentry/android/core/T;J)V */
    public static void initialize(Object self, Object arg1, Object arg2, long arg3) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    o0 = "NetworkCapabilities is required";
                    api.io.sentry.util.p.c(arg1, o0);
                    o0 = "BuildInfoProvider is required";
                    api.io.sentry.util.p.c(arg2, o0);
                    i0 = ((api.android.net.NetworkCapabilities) arg1).getLinkDownstreamBandwidthKbps();
                    ((api.io.sentry.android.core.NetworkBreadcrumbsIntegration$b) self).a = i0;
                    i0 = ((api.android.net.NetworkCapabilities) arg1).getLinkUpstreamBandwidthKbps();
                    ((api.io.sentry.android.core.NetworkBreadcrumbsIntegration$b) self).b = i0;
                    i0 = ((api.io.sentry.android.core.T) arg2).d();
                    i1 = 29;
                    i2 = 0;
                    o2 = null;
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    i0 = api.io.sentry.android.core.l0.a(arg1);
                    block = 3; continue;
                case 2:
                    i0 = i2;
                case 3:
                    i1 = -100;
                    if (i0 <= i1) { block = 5; continue; }
                case 4:
                    i2 = i0;
                case 5:
                    ((api.io.sentry.android.core.NetworkBreadcrumbsIntegration$b) self).c = i2;
                    i0 = 4;
                    i0 = ((api.android.net.NetworkCapabilities) arg1).hasTransport(i0);
                    ((api.io.sentry.android.core.NetworkBreadcrumbsIntegration$b) self).e = i0;
                    arg1 = api.io.sentry.android.core.internal.util.a.g(arg1, arg2);
                    if (arg1 == null) { block = 7; continue; }
                case 6:
                    block = 8; continue;
                case 7:
                    arg1 = "";
                case 8:
                    ((api.io.sentry.android.core.NetworkBreadcrumbsIntegration$b) self).f = arg1;
                    ((api.io.sentry.android.core.NetworkBreadcrumbsIntegration$b) self).d = arg3;
                    return;
            }
        }
    }

    /** a(Lio/sentry/android/core/NetworkBreadcrumbsIntegration$b;)Z */
    public static int a(Object self, Object arg1) throws Throwable {
        Object o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i10 = 0, iA1 = 0;
        long l2 = 0L, l3 = 0L, l5 = 0L, l6 = 0L, l8 = 0L, l10 = 0L, l12 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.io.sentry.android.core.NetworkBreadcrumbsIntegration$b) self).c;
                    i1 = ((api.io.sentry.android.core.NetworkBreadcrumbsIntegration$b) arg1).c;
                    i0 = i0 - i1;
                    i0 = api.java.lang.Math.abs(i0);
                    i1 = ((api.io.sentry.android.core.NetworkBreadcrumbsIntegration$b) self).a;
                    i2 = ((api.io.sentry.android.core.NetworkBreadcrumbsIntegration$b) arg1).a;
                    i1 = i1 - i2;
                    i1 = api.java.lang.Math.abs(i1);
                    i2 = ((api.io.sentry.android.core.NetworkBreadcrumbsIntegration$b) self).b;
                    i3 = ((api.io.sentry.android.core.NetworkBreadcrumbsIntegration$b) arg1).b;
                    i2 = i2 - i3;
                    i2 = api.java.lang.Math.abs(i2);
                    l3 = ((api.io.sentry.android.core.NetworkBreadcrumbsIntegration$b) self).d;
                    l5 = ((api.io.sentry.android.core.NetworkBreadcrumbsIntegration$b) arg1).d;
                    l3 = l3 - l5;
                    l3 = api.java.lang.Math.abs(l3);
                    l3 = Double.doubleToRawLongBits((double) l3);
                    l3 = Double.doubleToRawLongBits(api.io.sentry.j.k(Double.longBitsToDouble(l3)));
                    l5 = 4662219572839972864L;
                    i3 = bridge.Runtime.cmpg(Double.longBitsToDouble(l3), Double.longBitsToDouble(l5));
                    i4 = 0;
                    o4 = null;
                    i5 = 1;
                    if (i3 >= 0) { block = 2; continue; }
                case 1:
                    i3 = i5;
                    block = 3; continue;
                case 2:
                    i3 = i4;
                case 3:
                    if (i3 != 0) { block = 7; continue; }
                case 4:
                    i6 = 5;
                    if (i0 > i6) { block = 6; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    i0 = i4;
                    block = 8; continue;
                case 7:
                    i0 = i5;
                case 8:
                    l6 = 4591870180066957722L;
                    l8 = 4652007308841189376L;
                    if (i3 != 0) { block = 12; continue; }
                case 9:
                    l10 = Double.doubleToRawLongBits((double) i1);
                    i1 = ((api.io.sentry.android.core.NetworkBreadcrumbsIntegration$b) self).a;
                    i1 = api.java.lang.Math.abs(i1);
                    l12 = Double.doubleToRawLongBits((double) i1);
                    l12 = Double.doubleToRawLongBits(Double.longBitsToDouble(l12) * Double.longBitsToDouble(l6));
                    l12 = Double.doubleToRawLongBits(api.java.lang.Math.max(Double.longBitsToDouble(l8), Double.longBitsToDouble(l12)));
                    i1 = bridge.Runtime.cmpg(Double.longBitsToDouble(l10), Double.longBitsToDouble(l12));
                    if (i1 > 0) { block = 11; continue; }
                case 10:
                    block = 12; continue;
                case 11:
                    i1 = i4;
                    block = 13; continue;
                case 12:
                    i1 = i5;
                case 13:
                    if (i3 != 0) { block = 17; continue; }
                case 14:
                    l2 = Double.doubleToRawLongBits((double) i2);
                    i10 = ((api.io.sentry.android.core.NetworkBreadcrumbsIntegration$b) self).b;
                    i10 = api.java.lang.Math.abs(i10);
                    l10 = Double.doubleToRawLongBits((double) i10);
                    l10 = Double.doubleToRawLongBits(Double.longBitsToDouble(l10) * Double.longBitsToDouble(l6));
                    l6 = Double.doubleToRawLongBits(api.java.lang.Math.max(Double.longBitsToDouble(l8), Double.longBitsToDouble(l10)));
                    i2 = bridge.Runtime.cmpg(Double.longBitsToDouble(l2), Double.longBitsToDouble(l6));
                    if (i2 > 0) { block = 16; continue; }
                case 15:
                    block = 17; continue;
                case 16:
                    i2 = i4;
                    block = 18; continue;
                case 17:
                    i2 = i5;
                case 18:
                    i3 = ((api.io.sentry.android.core.NetworkBreadcrumbsIntegration$b) self).e;
                    i6 = ((api.io.sentry.android.core.NetworkBreadcrumbsIntegration$b) arg1).e;
                    if (i3 != i6) { block = 24; continue; }
                case 19:
                    o3 = ((api.io.sentry.android.core.NetworkBreadcrumbsIntegration$b) self).f;
                    arg1 = ((api.io.sentry.android.core.NetworkBreadcrumbsIntegration$b) arg1).f;
                    iA1 = ((api.java.lang.String) o3).$equals(arg1);
                    if (iA1 == 0) { block = 24; continue; }
                case 20:
                    if (i0 == 0) { block = 24; continue; }
                case 21:
                    if (i1 == 0) { block = 24; continue; }
                case 22:
                    if (i2 == 0) { block = 24; continue; }
                case 23:
                    i4 = i5;
                case 24:
                    return i4;
            }
        }
    }
}
