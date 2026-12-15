package androidx.browser.trusted;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import androidx.core.content.ContextCompat;
import java.util.List;

public final class TrustedWebActivityIntent {
    private final Intent mIntent;
    private final List mSharedFileUris;

    public TrustedWebActivityIntent(Intent mIntent, List mSharedFileUris) {
        this.mIntent = mIntent;
        this.mSharedFileUris = mSharedFileUris;
    }

    private void grantUriPermissionToProvider(Context context) {
        for (Object elementOfvar2 : this.mSharedFileUris) {
            Uri uri = (Uri) elementOfvar2;
            context.grantUriPermission(this.mIntent.getPackage(), uri, 1);
        }
    }

    public Intent getIntent() {
        return this.mIntent;
    }

    public void launchTrustedWebActivity(Context context) {
        this.grantUriPermissionToProvider(context);
        ContextCompat.startActivity(context, this.mIntent, null);
    }
}
