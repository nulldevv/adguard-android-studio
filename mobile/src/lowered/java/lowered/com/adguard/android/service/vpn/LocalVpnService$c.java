package lowered.com.adguard.android.service.vpn;

/** LocalVpnService.kt (com.adguard.android.service.vpn.LocalVpnService$c) */
public final class LocalVpnService$c {
    /** Lcom/adguard/android/service/vpn/LocalVpnService; */
    public Object e;
    /** Landroid/content/Intent; */
    public Object i;
    public int j;
    public int k;

    /** <init>(Lcom/adguard/android/service/vpn/LocalVpnService;Landroid/content/Intent;II)V */
    public static void initialize(Object self, Object arg1, Object arg2, int arg3, int arg4) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.service.vpn.LocalVpnService$c) self).e = arg1;
        ((api.com.adguard.android.service.vpn.LocalVpnService$c) self).i = arg2;
        ((api.com.adguard.android.service.vpn.LocalVpnService$c) self).j = arg3;
        ((api.com.adguard.android.service.vpn.LocalVpnService$c) self).k = arg4;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.com.adguard.android.service.vpn.LocalVpnService$c) self).invoke();
        o0 = api.e7.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.W3.Respawner.a;
                    o1 = ((api.com.adguard.android.service.vpn.LocalVpnService$c) self).e;
                    o1 = api.G2.ContextExtensions.a(o1);
                    o0 = ((api.W3.Respawner) o0).g(o1);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.m3.Future) o0).c();
                case 2:
                    o0 = ((api.com.adguard.android.service.vpn.LocalVpnService$c) self).i;
                    api.kotlin.jvm.internal.Intrinsics.d(o0);
                    o0 = ((api.android.content.Intent) o0).getAction();
                    o1 = api.com.adguard.android.service.vpn.LocalVpnService.G;
                    o2 = api.com.adguard.android.service.vpn.LocalVpnService$a.n(o1);
                    i3 = ((api.com.adguard.android.service.vpn.LocalVpnService$c) self).j;
                    i4 = ((api.com.adguard.android.service.vpn.LocalVpnService$c) self).k;
                    o5 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o5).$init();
                    o6 = "Start executing action=";
                    ((api.java.lang.StringBuilder) o5).append(o6);
                    ((api.java.lang.StringBuilder) o5).append(o0);
                    o6 = " flags=";
                    ((api.java.lang.StringBuilder) o5).append(o6);
                    ((api.java.lang.StringBuilder) o5).append(i3);
                    o3 = " startId=";
                    ((api.java.lang.StringBuilder) o5).append(o3);
                    ((api.java.lang.StringBuilder) o5).append(i4);
                    o3 = ((api.java.lang.StringBuilder) o5).$toString();
                    ((api.C3.AsyncLoggerDecorator) o2).info(o3);
                    o2 = api.com.adguard.android.service.vpn.LocalVpnService$a.l(o1);
                    i2 = api.kotlin.jvm.internal.Intrinsics.b(o0, o2);
                    if (i2 == 0) { block = 4; continue; }
                case 3:
                    o2 = ((api.com.adguard.android.service.vpn.LocalVpnService$c) self).e;
                    api.com.adguard.android.service.vpn.LocalVpnService.l(o2);
                    block = 21; continue;
                case 4:
                    o2 = api.com.adguard.android.service.vpn.LocalVpnService$a.m(o1);
                    i2 = api.kotlin.jvm.internal.Intrinsics.b(o0, o2);
                    i3 = 0;
                    o3 = null;
                    if (i2 == 0) { block = 6; continue; }
                case 5:
                    o2 = ((api.com.adguard.android.service.vpn.LocalVpnService$c) self).e;
                    ((api.com.adguard.android.service.vpn.LocalVpnService) o2).c(i3);
                    block = 21; continue;
                case 6:
                    o2 = ((api.com.adguard.android.service.vpn.LocalVpnService$c) self).e;
                    o2 = api.com.adguard.android.service.vpn.LocalVpnService.j(o2);
                    o2 = ((api.com.adguard.android.service.vpn.SupportClasses) o2).getState();
                    o4 = api.com.adguard.android.service.vpn.SupportClasses$b.Started;
                    if (o2 != o4) { block = 8; continue; }
                case 7:
                    o1 = api.com.adguard.android.service.vpn.LocalVpnService$a.n(o1);
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "VPN already started, ignoring system intent (action=";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    o0 = ")";
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.C3.AsyncLoggerDecorator) o1).info(o0);
                    return;
                case 8:
                    o2 = api.com.adguard.android.service.vpn.LocalVpnService$a.n(o1);
                    o4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o4).$init();
                    o5 = "VPN service started with unknown action=";
                    ((api.java.lang.StringBuilder) o4).append(o5);
                    ((api.java.lang.StringBuilder) o4).append(o0);
                    o5 = ", checking restore conditions";
                    ((api.java.lang.StringBuilder) o4).append(o5);
                    o4 = ((api.java.lang.StringBuilder) o4).$toString();
                    ((api.C3.AsyncLoggerDecorator) o2).info(o4);
                    o2 = ((api.com.adguard.android.service.vpn.LocalVpnService$c) self).e;
                    o2 = api.com.adguard.android.service.vpn.LocalVpnService.h(o2);
                    i2 = ((api.Y0.ProtectionSettingsManager) o2).d0();
                    i4 = 1;
                    if (i2 == 0) { block = 12; continue; }
                case 9:
                    o2 = ((api.com.adguard.android.service.vpn.LocalVpnService$c) self).e;
                    o2 = api.com.adguard.android.service.vpn.LocalVpnService.i(o2);
                    i2 = ((api.a1.SettingsManager) o2).getAutoStart();
                    if (i2 == 0) { block = 12; continue; }
                case 10:
                    o2 = ((api.com.adguard.android.service.vpn.LocalVpnService$c) self).e;
                    o2 = ((api.android.content.Context) o2).getApplicationContext();
                    o5 = "getApplicationContext(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o2, o5);
                    i2 = ((api.com.adguard.android.service.vpn.LocalVpnService$a) o1).o(o2);
                    if (i2 == 0) { block = 12; continue; }
                case 11:
                    i2 = i4;
                    block = 13; continue;
                case 12:
                    i2 = i3;
                case 13:
                    o5 = api.k3.AndroidVersion.a;
                    i5 = ((api.k3.AndroidVersion) o5).isAndroidQOrNewer();
                    if (i5 == 0) { block = 15; continue; }
                case 14:
                    o5 = ((api.com.adguard.android.service.vpn.LocalVpnService$c) self).e;
                    i5 = api.y1.f.a(o5);
                    block = 16; continue;
                case 15:
                    o5 = "android.net.VpnService";
                    i5 = api.kotlin.jvm.internal.Intrinsics.b(o0, o5);
                case 16:
                    if (i2 == 0) { block = 18; continue; }
                case 17:
                    o2 = api.com.adguard.android.service.vpn.LocalVpnService$a.n(o1);
                    o3 = "Restoring protection after system VPN start";
                    ((api.C3.AsyncLoggerDecorator) o2).info(o3);
                    o2 = ((api.com.adguard.android.service.vpn.LocalVpnService$c) self).e;
                    o2 = api.com.adguard.android.service.vpn.LocalVpnService.g(o2);
                    i3 = 0;
                    o3 = null;
                    api.T0.ProtectionStarter$a.a(o2, o3, i4, o3);
                    block = 21; continue;
                case 18:
                    if (i5 == 0) { block = 20; continue; }
                case 19:
                    o2 = api.com.adguard.android.service.vpn.LocalVpnService$a.n(o1);
                    o3 = "Always-on VPN is enabled but restore conditions not met, keeping service alive to avoid restart loop";
                    ((api.C3.AsyncLoggerDecorator) o2).info(o3);
                    block = 21; continue;
                case 20:
                    o2 = api.com.adguard.android.service.vpn.LocalVpnService$a.n(o1);
                    o4 = "Protection restore conditions not met, stopping service";
                    ((api.C3.AsyncLoggerDecorator) o2).info(o4);
                    o2 = ((api.com.adguard.android.service.vpn.LocalVpnService$c) self).e;
                    ((api.com.adguard.android.service.vpn.LocalVpnService) o2).c(i3);
                    o2 = ((api.com.adguard.android.service.vpn.LocalVpnService$c) self).e;
                    ((api.android.app.Service) o2).stopSelf();
                case 21:
                    o1 = api.com.adguard.android.service.vpn.LocalVpnService$a.n(o1);
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Command ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    o0 = " for the VPN has been executed";
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.C3.AsyncLoggerDecorator) o1).info(o0);
                    return;
            }
        }
    }
}
