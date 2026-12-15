package x5;

import java.net.URLDecoder;
import java.net.URLEncoder;
import kotlin.jvm.internal.p;

/** UrlizerExtensions.android.kt */
@kotlin.Metadata(
    d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\u001a\u001d\u0010\u0003\u001a\u0004\u0018\u00010\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000\u00a2\u0006\u0004\b\u0003\u0010\u0004\u001a\u001d\u0010\u0005\u001a\u0004\u0018\u00010\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000\u00a2\u0006\u0004\b\u0005\u0010\u0004\u00a8\u0006\u0006"},
    d2 = {"Lx5/y;", "", "str", "b", "(Lx5/y;Ljava/lang/String;)Ljava/lang/String;", "a", "common_release"},
    k = 2,
    mv = {1, 9, 0}
)
public final class z {
    private z() {}

    public static final String a(y value, String str) throws java.io.UnsupportedEncodingException {
        p.g(value, "<this>");
        p.g(str, "str");
        return URLDecoder.decode(str, "UTF-8");
    }

    public static final String b(y value, String str) throws java.io.UnsupportedEncodingException {
        p.g(value, "<this>");
        p.g(str, "str");
        return URLEncoder.encode(str, "UTF-8");
    }
}
