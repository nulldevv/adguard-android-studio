package Q3;

import java.net.URLEncoder;
import kotlin.jvm.internal.p;

/** HttpUrls.android.kt */
@kotlin.Metadata(
    d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0004\u001a\u0017\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\u0000\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"},
    d2 = {"", "value", "a", "(Ljava/lang/String;)Ljava/lang/String;", "http_release"},
    k = 2,
    mv = {1, 9, 0}
)
public final class q {
    private q() {}

    public static final String a(String value) throws java.io.UnsupportedEncodingException {
        p.g(value, "value");
        value = URLEncoder.encode(value, "UTF-8");
        p.f(value, "encode(...)");
        return value;
    }
}
