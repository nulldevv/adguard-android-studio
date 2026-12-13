package p057F6;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import androidx.annotation.NonNull;
import io.sentry.android.core.SentryLogcatAdapter;

/* JADX INFO: renamed from: F6.d, reason: use source file name */
/* JADX INFO: compiled from: LinkResolverDef.java */
/* JADX INFO: loaded from: classes3.dex */
public class LinkResolverDef implements LinkResolver {
    @NonNull
    /* JADX INFO: renamed from: b */
    public static Uri m3210b(@NonNull String str) {
        Uri uri = Uri.parse(str);
        return TextUtils.isEmpty(uri.getScheme()) ? uri.buildUpon().scheme("https").build() : uri;
    }

    @Override // p057F6.LinkResolver
    /* JADX INFO: renamed from: a */
    public void mo3209a(@NonNull View view, @NonNull String str) {
        Uri uriM3210b = m3210b(str);
        Context context = view.getContext();
        Intent intent = new Intent("android.intent.action.VIEW", uriM3210b);
        intent.putExtra("com.android.browser.application_id", context.getPackageName());
        try {
            context.startActivity(intent);
        } catch (ActivityNotFoundException unused) {
            SentryLogcatAdapter.m31127f("LinkResolverDef", "Actvity was not found for the link: '" + str + "'");
        }
    }
}
