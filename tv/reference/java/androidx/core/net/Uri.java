package androidx.core.net;

import ch.qos.logback.core.joran.action.Action;
import java.io.File;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: androidx.core.net.UriKt, reason: use source file name */
/* JADX INFO: compiled from: Uri.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002\u001a\r\u0010\u0003\u001a\u00020\u0002*\u00020\u0001H\u0086\b\u001a\r\u0010\u0003\u001a\u00020\u0002*\u00020\u0004H\u0086\b¨\u0006\u0005"}, m19802d2 = {"toFile", "Ljava/io/File;", "Landroid/net/Uri;", "toUri", "", "core-ktx_release"}, m19803k = 2, m19804mv = {1, 8, 0}, m19806xi = 48)
public final class Uri {
    public static final File toFile(android.net.Uri uri) {
        if (!Intrinsics.m19854a(uri.getScheme(), Action.FILE_ATTRIBUTE)) {
            throw new IllegalArgumentException(("Uri lacks 'file' scheme: " + uri).toString());
        }
        String path = uri.getPath();
        if (path != null) {
            return new File(path);
        }
        throw new IllegalArgumentException(("Uri path is null: " + uri).toString());
    }

    public static final android.net.Uri toUri(String str) {
        return android.net.Uri.parse(str);
    }

    public static final android.net.Uri toUri(File file) {
        return android.net.Uri.fromFile(file);
    }
}
