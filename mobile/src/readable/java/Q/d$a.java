package Q;

import N8.o;
import android.net.Uri;
import androidx.core.net.UriKt;
import java.io.File;
import kotlin.jvm.internal.h;
import kotlin.jvm.internal.p;
import q7.i;

/** ImpExFileExtension.kt */
@kotlin.Metadata(
    d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u00a2\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\n\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\u0004\u00a2\u0006\u0004\b\n\u0010\bJ\u0017\u0010\r\u001a\u0004\u0018\u00010\u00062\u0006\u0010\f\u001a\u00020\u000b\u00a2\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0010\u001a\u00020\u000f\u00a2\u0006\u0004\b\u0011\u0010\u0012\u00a8\u0006\u0013"},
    d2 = {"LQ/d$a;", "", "<init>", "()V", "", "mimeType", "LQ/d;", "d", "(Ljava/lang/String;)LQ/d;", "displayName", "a", "Landroid/net/Uri;", "uri", "c", "(Landroid/net/Uri;)LQ/d;", "Ljava/io/File;", "file", "b", "(Ljava/io/File;)LQ/d;", "base_mobileRelease"},
    k = 1,
    mv = {1, 9, 0}
)
public final class d$a {
    public d$a() {
    }

    public d$a(h value) {
        this();
    }

    public final d a(String displayName) {
        Object value = null;
        d value2;
        if (displayName != null && o.w(displayName, ".zip", false, 2, null)) {
            value2 = d.Zip;
        } else {
            value2 = (d)value;
            if (displayName != null) {
                value2 = (d)value;
                if (o.w(displayName, ".json", false, 2, null)) {
                    value2 = d.Json;
                }
            }
        }

        return value2;
    }

    public final d b(File file) {
        p.g(file, "file");
        d value;
        if (p.b(i.m(file), "zip")) {
            value = d.Zip;
        } else if (p.b(i.m(file), "json")) {
            value = d.Json;
        } else {
            value = null;
        }

        return value;
    }

    public final d c(Uri uri) {
        p.g(uri, "uri");

        try {
            return this.b(UriKt.toFile(uri));
        } finally {
            ;
        }
    }

    public final d d(String mimeType) {
        d value;
        if (p.b(mimeType, "Application_Json")) {
            value = d.Json;
        } else if (p.b(mimeType, "Application_Zip")) {
            value = d.Zip;
        } else {
            value = null;
        }

        return value;
    }
}
