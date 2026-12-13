package p174T2;

import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: T2.q */
/* JADX INFO: compiled from: HttpUrls.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0004\u001a\u0017\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m19802d2 = {"", "value", "a", "(Ljava/lang/String;)Ljava/lang/String;", "http_release"}, m19803k = 2, m19804mv = {1, 9, 0})
public final class C1477q {
    /* JADX INFO: renamed from: a */
    public static final String m6288a(String value) throws UnsupportedEncodingException {
        Intrinsics.m19859f(value, "value");
        String strEncode = URLEncoder.encode(value, "UTF-8");
        Intrinsics.m19858e(strEncode, "encode(...)");
        return strEncode;
    }
}
