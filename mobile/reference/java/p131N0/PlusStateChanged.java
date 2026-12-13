package p131N0;

import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: N0.l, reason: use source file name */
/* JADX INFO: compiled from: PlusStateChanged.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\b\u001a\u0004\b\u0007\u0010\n¨\u0006\u000b"}, m34209d2 = {"LN0/l;", "", "LN0/k;", "old", "new", "<init>", "(LN0/k;LN0/k;)V", "a", "LN0/k;", "b", "()LN0/k;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class PlusStateChanged {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final PlusState old;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final PlusState new;

    public PlusStateChanged(PlusState old, PlusState plusState) {
        Intrinsics3.m34267g(old, "old");
        Intrinsics3.m34267g(plusState, "new");
        this.old = old;
        this.new = plusState;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final PlusState getNew() {
        return this.new;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final PlusState getOld() {
        return this.old;
    }
}
