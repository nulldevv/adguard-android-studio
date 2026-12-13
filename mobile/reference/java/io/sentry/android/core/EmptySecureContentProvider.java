package io.sentry.android.core;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;
import io.sentry.android.core.internal.util.ContentProviderSecurityChecker;

/* JADX INFO: renamed from: io.sentry.android.core.b0, reason: use source file name */
/* JADX INFO: compiled from: EmptySecureContentProvider.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class EmptySecureContentProvider extends ContentProvider {

    /* JADX INFO: renamed from: e */
    public final ContentProviderSecurityChecker f34459e = new ContentProviderSecurityChecker();

    @Override // android.content.ContentProvider
    public final int delete(Uri uri, String str, String[] strArr) {
        this.f34459e.m30997a(this);
        return 0;
    }

    @Override // android.content.ContentProvider
    public final Uri insert(Uri uri, ContentValues contentValues) {
        this.f34459e.m30997a(this);
        return null;
    }

    @Override // android.content.ContentProvider
    public final Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        this.f34459e.m30997a(this);
        return null;
    }

    @Override // android.content.ContentProvider
    public final int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        this.f34459e.m30997a(this);
        return 0;
    }
}
