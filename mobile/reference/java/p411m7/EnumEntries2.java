package p411m7;

import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: m7.b, reason: use source file name */
/* JADX INFO: compiled from: EnumEntries.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a3\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\"\u000e\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0001¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m34209d2 = {"", "E", "", "entries", "Lm7/a;", "a", "([Ljava/lang/Enum;)Lm7/a;", "kotlin-stdlib"}, m34210k = 2, m34211mv = {1, 9, 0})
public final class EnumEntries2 {
    /* JADX INFO: renamed from: a */
    public static final <E extends Enum<E>> EnumEntries<E> m35125a(E[] entries) {
        Intrinsics3.m34267g(entries, "entries");
        return new EnumEntries3(entries);
    }
}
