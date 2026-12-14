package io.sentry.android.core;

/** R8$$SyntheticClass */
public final class B0 implements Runnable {
    public final io.sentry.android.core.SystemEventsBreadcrumbsIntegration$a e;
    public final long i;
    public final android.content.Intent j;
    public final String k;
    public final boolean l;

    public B0(io.sentry.android.core.SystemEventsBreadcrumbsIntegration$a item, long value, android.content.Intent intent, String text, boolean flag) {
        this.e = item;
        this.i = value;
        this.j = intent;
        this.k = text;
        this.l = flag;
    }

    public final void run() {
        io.sentry.android.core.SystemEventsBreadcrumbsIntegration$a item = this.e;
        long value = this.i;
        android.content.Intent intent = this.j;
        String text = this.k;
        boolean flag = this.l;
        io.sentry.android.core.SystemEventsBreadcrumbsIntegration$a.a(item, value, intent, text, flag);
    }
}
