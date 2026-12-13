package p444t4;

import java.net.URLDecoder;
import java.net.URLEncoder;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: t4.y */
/* JADX INFO: compiled from: UrlizerExtensions.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\u001a\u001d\u0010\u0003\u001a\u0004\u0018\u00010\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001d\u0010\u0005\u001a\u0004\u0018\u00010\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0005\u0010\u0004¨\u0006\u0006"}, m19802d2 = {"Lt4/x;", "", "str", "b", "(Lt4/x;Ljava/lang/String;)Ljava/lang/String;", "a", "common_release"}, m19803k = 2, m19804mv = {1, 9, 0})
public final class C7195y {
    /* JADX INFO: renamed from: a */
    public static final String m24778a(Urlizer urlizer, String str) {
        Intrinsics.m19859f(urlizer, "<this>");
        Intrinsics.m19859f(str, "str");
        return URLDecoder.decode(str, "UTF-8");
    }

    /* JADX INFO: renamed from: b */
    public static final String m24779b(Urlizer urlizer, String str) {
        Intrinsics.m19859f(urlizer, "<this>");
        Intrinsics.m19859f(str, "str");
        return URLEncoder.encode(str, "UTF-8");
    }
}
