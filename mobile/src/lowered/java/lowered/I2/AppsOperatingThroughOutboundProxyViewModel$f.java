package lowered.I2;

/** AppsOperatingThroughOutboundProxyViewModel.kt (I2.l$f) */
public final class AppsOperatingThroughOutboundProxyViewModel$f {
    /** LI2/l; */
    public Object e;
    public int i;
    public boolean j;

    /** <init>(LI2/l;IZ)V */
    public static void initialize(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        int iA1 = 0;
        ((api.I2.AppsOperatingThroughOutboundProxyViewModel$f) self).e = arg1;
        ((api.I2.AppsOperatingThroughOutboundProxyViewModel$f) self).i = arg2;
        ((api.I2.AppsOperatingThroughOutboundProxyViewModel$f) self).j = arg3;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.I2.AppsOperatingThroughOutboundProxyViewModel$f) self).invoke();
        o0 = api.e7.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.I2.AppsOperatingThroughOutboundProxyViewModel$f) self).e;
                    o0 = api.I2.AppsOperatingThroughOutboundProxyViewModel.b(o0);
                    i1 = ((api.I2.AppsOperatingThroughOutboundProxyViewModel$f) self).i;
                    i2 = ((api.I2.AppsOperatingThroughOutboundProxyViewModel$f) self).j;
                    o0 = ((api.I0.OutboundProxyManager) o0).j9(i1, i2);
                    ((api.m3.Future) o0).c();
                    o0 = ((api.I2.AppsOperatingThroughOutboundProxyViewModel$f) self).e;
                    o0 = api.I2.AppsOperatingThroughOutboundProxyViewModel.a(o0);
                    o0 = ((api.C5.OptionalHolder) o0).a();
                    o0 = bridge.Runtime.cast(o0, api.I2.AppsOperatingThroughOutboundProxyViewModel$e.class);
                    if (o0 == null) { block = 9; continue; }
                case 1:
                    i1 = ((api.I2.AppsOperatingThroughOutboundProxyViewModel$f) self).j;
                    i2 = ((api.I2.AppsOperatingThroughOutboundProxyViewModel$f) self).i;
                    o0 = ((api.I2.AppsOperatingThroughOutboundProxyViewModel$e) o0).b();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 2:
                    i3 = ((api.java.util.Iterator) o0).hasNext();
                    if (i3 == 0) { block = 5; continue; }
                case 3:
                    o3 = ((api.java.util.Iterator) o0).next();
                    o4 = o3;
                    o4 = bridge.Runtime.cast(o4, api.I2.AppsOperatingThroughOutboundProxyViewModel$d.class);
                    o4 = ((api.I2.AppsOperatingThroughOutboundProxyViewModel$d) o4).a();
                    i4 = ((api.h.AppsProvider$d) o4).c();
                    if (i4 != i2) { block = 2; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    i3 = 0;
                    o3 = null;
                case 6:
                    o3 = bridge.Runtime.cast(o3, api.I2.AppsOperatingThroughOutboundProxyViewModel$d.class);
                    if (o3 != null) { block = 8; continue; }
                case 7:
                    block = 9; continue;
                case 8:
                    ((api.I2.AppsOperatingThroughOutboundProxyViewModel$d) o3).d(i1);
                case 9:
                    return;
            }
        }
    }
}
