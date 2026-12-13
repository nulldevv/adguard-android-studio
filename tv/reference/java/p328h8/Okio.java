package p328h8;

import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: h8.i, reason: use source file name */
/* JADX INFO: compiled from: Okio.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0006\u001a\u00020\u0005*\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m19802d2 = {"Lh8/s;", "Lh8/d;", "b", "(Lh8/s;)Lh8/d;", "Lh8/r;", "Lh8/c;", "a", "(Lh8/r;)Lh8/c;", "okio"}, m19803k = 5, m19804mv = {1, 9, 0}, m19807xs = "okio/Okio")
public final /* synthetic */ class Okio {
    /* JADX INFO: renamed from: a */
    public static final BufferedSink m15472a(Sink sink) {
        Intrinsics.m19859f(sink, "<this>");
        return new buffer(sink);
    }

    /* JADX INFO: renamed from: b */
    public static final BufferedSource m15473b(Source2 source2) {
        Intrinsics.m19859f(source2, "<this>");
        return new buffer(source2);
    }
}
