package p154P3;

import java.io.IOException;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: P3.s */
/* JADX INFO: compiled from: Exceptions.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m34209d2 = {"LP3/s;", "Ljava/io/IOException;", "", "limit", "", "url", "<init>", "(JLjava/lang/String;)V", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class C1636s extends IOException {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1636s(long j10, String url) {
        super("The response from " + url + " exceeded the limit of " + j10 + " bytes");
        Intrinsics3.m34267g(url, "url");
    }
}
