package io.sentry.android.ndk;

/** R8$$SyntheticClass */
public final class e implements Runnable {
    public final io.sentry.android.ndk.f e;
    public final String i;
    public final String j;

    public e(io.sentry.android.ndk.f item, String text, String text2) {
        this.e = item;
        this.i = text;
        this.j = text2;
    }

    public final void run() {
        io.sentry.android.ndk.f item = this.e;
        String text = this.i;
        String text2 = this.j;
        io.sentry.android.ndk.f.m(item, text, text2);
    }
}
