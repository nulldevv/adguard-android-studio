package p164Q3;

import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: Q3.r */
/* JADX INFO: compiled from: Exceptions.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m34209d2 = {"LQ3/r;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "", "limit", "", "url", "<init>", "(JLjava/lang/String;)V", "http_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class C1833r extends Exception {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1833r(long j10, String url) {
        super("The response from " + url + " exceeded the limit of " + j10 + " bytes");
        Intrinsics3.m34267g(url, "url");
    }
}
