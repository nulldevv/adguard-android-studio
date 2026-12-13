package p267c8;

import ch.qos.logback.core.joran.action.ActionConst;
import p522kotlin.Metadata;

/* JADX INFO: renamed from: c8.z, reason: use source file name */
/* JADX INFO: compiled from: LockFreeLinkedList.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001B\u0013\u0012\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tR\u0018\u0010\u0004\u001a\u00060\u0002j\u0002`\u00038\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\f"}, m19802d2 = {"Lc8/z;", "", "Lc8/q;", "Lkotlinx/coroutines/internal/Node;", ActionConst.REF_ATTRIBUTE, "<init>", "(Lc8/q;)V", "", "toString", "()Ljava/lang/String;", "a", "Lc8/q;", "kotlinx-coroutines-core"}, m19803k = 1, m19804mv = {1, 8, 0})
public final class LockFreeLinkedList4 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final LockFreeLinkedList3 ref;

    public LockFreeLinkedList4(LockFreeLinkedList3 lockFreeLinkedList3) {
        this.ref = lockFreeLinkedList3;
    }

    public String toString() {
        return "Removed[" + this.ref + ']';
    }
}
