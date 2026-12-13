package p259Z8;

import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: Z8.i, reason: use source file name */
/* JADX INFO: compiled from: Okio.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0006\u001a\u00020\u0005*\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m34209d2 = {"LZ8/s;", "LZ8/d;", "b", "(LZ8/s;)LZ8/d;", "LZ8/r;", "LZ8/c;", "a", "(LZ8/r;)LZ8/c;", "okio"}, m34210k = 5, m34211mv = {1, 9, 0}, m34214xs = "okio/Okio")
public final /* synthetic */ class Okio {
    /* JADX INFO: renamed from: a */
    public static final BufferedSink m14192a(Sink sink) {
        Intrinsics3.m34267g(sink, "<this>");
        return new buffer(sink);
    }

    /* JADX INFO: renamed from: b */
    public static final BufferedSource m14193b(Source2 source2) {
        Intrinsics3.m34267g(source2, "<this>");
        return new buffer(source2);
    }
}
