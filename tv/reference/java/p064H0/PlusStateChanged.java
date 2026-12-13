package p064H0;

import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: H0.j, reason: use source file name */
/* JADX INFO: compiled from: PlusStateChanged.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\b\u001a\u0004\b\u0007\u0010\n¨\u0006\f"}, m19802d2 = {"LH0/j;", "", "LH0/i;", "old", "new", "<init>", "(LH0/i;LH0/i;)V", "a", "LH0/i;", "getOld", "()LH0/i;", "b", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class PlusStateChanged {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final PlusState old;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final PlusState new;

    public PlusStateChanged(PlusState old, PlusState plusState) {
        Intrinsics.m19859f(old, "old");
        Intrinsics.m19859f(plusState, "new");
        this.old = old;
        this.new = plusState;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final PlusState getNew() {
        return this.new;
    }
}
