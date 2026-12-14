package io.sentry.android.replay;

/** R8$$SyntheticClass */
public final class g implements java.io.FilenameFilter {
    public final io.sentry.android.replay.h a;

    public g(io.sentry.android.replay.h item) {
        this.a = item;
    }

    public final boolean accept(java.io.File file, String text) {
        io.sentry.android.replay.h item = this.a;
        return io.sentry.android.replay.h$a.a(item, file, text);
    }
}
