package p169S6;

import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: S6.i, reason: use source file name */
/* JADX INFO: compiled from: Annotations.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class Annotations4 {
    /* JADX INFO: renamed from: a */
    public static final Annotations3 m6148a(Annotations3 first, Annotations3 second) {
        Intrinsics.m19859f(first, "first");
        Intrinsics.m19859f(second, "second");
        if (first.isEmpty()) {
            return second;
        }
        return second.isEmpty() ? first : new Annotations5(first, second);
    }
}
