package p123N5;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import androidx.annotation.NonNull;
import io.sentry.android.core.SentryLogcatAdapter;

/* JADX INFO: renamed from: N5.d, reason: use source file name */
/* JADX INFO: compiled from: LinkResolverDef.java */
/* JADX INFO: loaded from: classes2.dex */
public class LinkResolverDef implements LinkResolver {
    @NonNull
    /* JADX INFO: renamed from: b */
    public static Uri m4581b(@NonNull String str) {
        Uri uri = Uri.parse(str);
        return TextUtils.isEmpty(uri.getScheme()) ? uri.buildUpon().scheme("https").build() : uri;
    }

    @Override // p123N5.LinkResolver
    /* JADX INFO: renamed from: a */
    public void mo4580a(@NonNull View view, @NonNull String str) {
        Uri uriM4581b = m4581b(str);
        Context context = view.getContext();
        Intent intent = new Intent("android.intent.action.VIEW", uriM4581b);
        intent.putExtra("com.android.browser.application_id", context.getPackageName());
        try {
            context.startActivity(intent);
        } catch (ActivityNotFoundException unused) {
            SentryLogcatAdapter.m16948f("LinkResolverDef", "Actvity was not found for the link: '" + str + "'");
        }
    }
}
