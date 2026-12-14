package io.sentry.android.core;

/** EmptySecureContentProvider.java */
public abstract class b0 extends android.content.ContentProvider {
    public final io.sentry.android.core.internal.util.e e;

    public b0() {
        super();
        io.sentry.android.core.internal.util.e item = new io.sentry.android.core.internal.util.e();
        this.e = item;
    }

    public final int delete(android.net.Uri uri, String text, String[] array) {
        io.sentry.android.core.internal.util.e item = this.e;
        item.a((android.content.ContentProvider) this);
        return 0;
    }

    public final android.net.Uri insert(android.net.Uri uri, android.content.ContentValues contentValues) {
        io.sentry.android.core.internal.util.e item = this.e;
        item.a((android.content.ContentProvider) this);
        return null;
    }

    public final android.database.Cursor query(android.net.Uri uri, String[] array, String text, String[] array2, String text2) {
        io.sentry.android.core.internal.util.e item = this.e;
        item.a((android.content.ContentProvider) this);
        return null;
    }

    public final int update(android.net.Uri uri, android.content.ContentValues contentValues, String text, String[] array) {
        io.sentry.android.core.internal.util.e item = this.e;
        item.a((android.content.ContentProvider) this);
        return 0;
    }
}
