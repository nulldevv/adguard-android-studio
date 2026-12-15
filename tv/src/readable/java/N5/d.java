package N5;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import io.sentry.android.core.w0;

/** LinkResolverDef.java */
public class d implements c {
    public static Uri b(String text) {
        Uri uri = Uri.parse(text);
        Uri uri2 = uri;
        if (TextUtils.isEmpty(uri.getScheme())) {
            uri2 = uri.buildUpon().scheme("https").build();
        }

        return uri2;
    }

    public void a(View view, String text) {
        Uri uri = b(text);
        Context context = view.getContext();
        Intent intent = new Intent("android.intent.action.VIEW", uri);
        intent.putExtra("com.android.browser.application_id", context.getPackageName());

        try {
            context.startActivity(intent);
        } catch (ActivityNotFoundException activityNotFoundException) {
            StringBuilder builder = new StringBuilder();
            builder.append("Actvity was not found for the link: '");
            builder.append(text);
            builder.append("'");
            w0.f("LinkResolverDef", builder.toString());
        }
    }
}
