package io.sentry.android.core;

/** PhoneStateBreadcrumbsIntegration.java */
public final class PhoneStateBreadcrumbsIntegration$a extends android.telephony.PhoneStateListener {
    public final io.sentry.O a;

    public PhoneStateBreadcrumbsIntegration$a(io.sentry.O item) {
        super();
        this.a = item;
    }

    public void onCallStateChanged(int value, String text) {
        if (value != 1) {
            return;
        }
        io.sentry.e item = new io.sentry.e();
        item.q("system");
        item.m("device.event");
        item.n("action", (Object) "CALL_STATE_RINGING");
        item.p("Device ringing");
        io.sentry.h2 item2 = io.sentry.h2.INFO;
        item.o(item2);
        io.sentry.O item3 = this.a;
        item3.l(item);
    }
}
