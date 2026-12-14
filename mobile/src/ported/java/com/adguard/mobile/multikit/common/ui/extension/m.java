package com.adguard.mobile.multikit.common.ui.extension;

/** ServiceExtensions.kt */
public final class m {
    private m() {}

    public static final void a(android.app.Service service, int value, android.app.Notification notification, int value2) {
        kotlin.jvm.internal.p.g((Object) service, "<this>");
        kotlin.jvm.internal.p.g((Object) notification, "notification");
        k3.a item = k3.a.a;
        boolean flag = item.e();
        if (!flag) {
            service.startForeground(value, notification);
            return;
        }
        com.adguard.mobile.multikit.common.ui.extension.l.a(service, value, notification, value2);
    }
}
