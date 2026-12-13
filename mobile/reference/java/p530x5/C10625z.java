package p530x5;

import java.net.URLDecoder;
import java.net.URLEncoder;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: x5.z */
/* JADX INFO: compiled from: UrlizerExtensions.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\u001a\u001d\u0010\u0003\u001a\u0004\u0018\u00010\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001d\u0010\u0005\u001a\u0004\u0018\u00010\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0005\u0010\u0004¨\u0006\u0006"}, m34209d2 = {"Lx5/y;", "", "str", "b", "(Lx5/y;Ljava/lang/String;)Ljava/lang/String;", "a", "common_release"}, m34210k = 2, m34211mv = {1, 9, 0})
public final class C10625z {
    /* JADX INFO: renamed from: a */
    public static final String m39973a(Urlizer urlizer, String str) {
        Intrinsics3.m34267g(urlizer, "<this>");
        Intrinsics3.m34267g(str, "str");
        return URLDecoder.decode(str, "UTF-8");
    }

    /* JADX INFO: renamed from: b */
    public static final String m39974b(Urlizer urlizer, String str) {
        Intrinsics3.m34267g(urlizer, "<this>");
        Intrinsics3.m34267g(str, "str");
        return URLEncoder.encode(str, "UTF-8");
    }
}
