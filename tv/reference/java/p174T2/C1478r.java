package p174T2;

import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: T2.r */
/* JADX INFO: compiled from: Exceptions.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m19802d2 = {"LT2/r;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "", "limit", "", "url", "<init>", "(JLjava/lang/String;)V", "http_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class C1478r extends Exception {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1478r(long j9, String url) {
        super("The response from " + url + " exceeded the limit of " + j9 + " bytes");
        Intrinsics.m19859f(url, "url");
    }
}
