package com.adguard.mobile.multikit.common.ui.extension;

/** ServiceExtensions.kt */
public final class h {
    private h() {}

    public static final void a(android.app.Service service, int value, android.app.Notification notification, int value2) {
        kotlin.jvm.internal.p.f((Object) service, "<this>");
        kotlin.jvm.internal.p.f((Object) notification, "notification");
        n2.a item = n2.a.a;
        boolean flag = item.e();
        if (!flag) {
            service.startForeground(value, notification);
            return;
        }
        com.adguard.mobile.multikit.common.ui.extension.g.a(service, value, notification, value2);
    }
}
