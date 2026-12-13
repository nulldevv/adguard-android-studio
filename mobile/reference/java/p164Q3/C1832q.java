package p164Q3;

import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: Q3.q */
/* JADX INFO: compiled from: HttpUrls.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0004\u001a\u0017\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m34209d2 = {"", "value", "a", "(Ljava/lang/String;)Ljava/lang/String;", "http_release"}, m34210k = 2, m34211mv = {1, 9, 0})
public final class C1832q {
    /* JADX INFO: renamed from: a */
    public static final String m10225a(String value) throws UnsupportedEncodingException {
        Intrinsics3.m34267g(value, "value");
        String strEncode = URLEncoder.encode(value, "UTF-8");
        Intrinsics3.m34266f(strEncode, "encode(...)");
        return strEncode;
    }
}
