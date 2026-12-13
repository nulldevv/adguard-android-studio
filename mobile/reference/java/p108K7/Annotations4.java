package p108K7;

import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: K7.i, reason: use source file name */
/* JADX INFO: compiled from: Annotations.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class Annotations4 {
    /* JADX INFO: renamed from: a */
    public static final Annotations3 m7222a(Annotations3 first, Annotations3 second) {
        Intrinsics3.m34267g(first, "first");
        Intrinsics3.m34267g(second, "second");
        if (first.isEmpty()) {
            return second;
        }
        return second.isEmpty() ? first : new Annotations5(first, second);
    }
}
