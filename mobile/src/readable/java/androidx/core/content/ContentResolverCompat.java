package androidx.core.content;

import android.content.ContentResolver;
import android.database.Cursor;
import android.net.Uri;
import android.os.CancellationSignal;
import android.os.OperationCanceledException;

public final class ContentResolverCompat {
    private ContentResolverCompat() {
    }

    public static Cursor query(ContentResolver contentResolver, Uri uri, String[] strings, String text, String[] strings2, String text2, CancellationSignal cancellationSignal) {
        try {
            return contentResolver.query(uri, strings, text, strings2, text2, cancellationSignal);
        } catch (Exception error) {
            if (error instanceof OperationCanceledException) {
                throw new androidx.core.os.OperationCanceledException();
            } else {
                throw error;
            }
        }
    }

    public static Cursor query(ContentResolver contentResolver, Uri uri, String[] strings, String text, String[] strings2, String text2, androidx.core.os.CancellationSignal cancellationSignal) {
        CancellationSignal cancellationSignal2;
        if (cancellationSignal != null) {
            cancellationSignal2 = (CancellationSignal)cancellationSignal.getCancellationSignalObject();
        } else {
            cancellationSignal2 = null;
        }

        return query(contentResolver, uri, strings, text, strings2, text2, cancellationSignal2);
    }
}
