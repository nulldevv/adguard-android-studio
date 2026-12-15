package androidx.core.provider;

import android.content.ContentProviderClient;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.CancellationSignal;
import android.os.RemoteException;
import androidx.core.provider.FontProvider$ContentQueryWrapper;
import io.sentry.android.core.w0;

/** FontProvider.java */
class FontProvider$ContentQueryWrapperApi16Impl implements FontProvider$ContentQueryWrapper {
    private final ContentProviderClient mClient;

    public FontProvider$ContentQueryWrapperApi16Impl(Context context, Uri uri) {
        this.mClient = context.getContentResolver().acquireUnstableContentProviderClient(uri);
    }

    public void close() {
        ContentProviderClient mClient = this.mClient;
        if (mClient != null) {
            mClient.release();
        }
    }

    public Cursor query(Uri uri, String[] strings, String text, String[] strings2, String text2, CancellationSignal cancellationSignal) {
        ContentProviderClient mClient = this.mClient;
        if (mClient == null) {
            return null;
        } else {
            try {
                return mClient.query(uri, strings, text, strings2, text2, cancellationSignal);
            } catch (RemoteException remoteException) {
                w0.g("FontsProvider", "Unable to query the content provider", remoteException);
                return null;
            }
        }
    }
}
