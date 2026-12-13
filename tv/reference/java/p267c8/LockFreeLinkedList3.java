package p267c8;

import androidx.concurrent.futures.C2335a;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p215X7.DebugStrings;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.PropertyReference0Impl;

/* JADX INFO: renamed from: c8.q, reason: use source file name */
/* JADX INFO: compiled from: LockFreeLinkedList.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0017\u0018\u00002\u00020\u0001:\u0001/B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\n\u0010\u0005\u001a\u00060\u0000j\u0002`\u0004¢\u0006\u0004\b\u0007\u0010\bJ/\u0010\r\u001a\u00020\f2\n\u0010\u0005\u001a\u00060\u0000j\u0002`\u00042\n\u0010\t\u001a\u00060\u0000j\u0002`\u00042\u0006\u0010\u000b\u001a\u00020\nH\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\n\u0018\u00010\u0000j\u0004\u0018\u0001`\u0004H\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J \u0010\u001a\u001a\u00060\u0000j\u0002`\u00042\n\u0010\u0019\u001a\u00060\u0000j\u0002`\u0004H\u0082\u0010¢\u0006\u0004\b\u001a\u0010\u001bJ\u001b\u0010\u001d\u001a\u00020\u001c2\n\u0010\t\u001a\u00060\u0000j\u0002`\u0004H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\"\u0010!\u001a\n\u0018\u00010\u0000j\u0004\u0018\u0001`\u00042\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0082\u0010¢\u0006\u0004\b!\u0010\"R\u0014\u0010$\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b#\u0010\u0010R\u0011\u0010\t\u001a\u00020\u00018F¢\u0006\u0006\u001a\u0004\b%\u0010&R\u0015\u0010(\u001a\u00060\u0000j\u0002`\u00048F¢\u0006\u0006\u001a\u0004\b'\u0010\u0012R\u0015\u0010*\u001a\u00060\u0000j\u0002`\u00048F¢\u0006\u0006\u001a\u0004\b)\u0010\u0012R\u0011\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00010+8\u0002X\u0082\u0004R\u0011\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00000+8\u0002X\u0082\u0004R\u0013\u0010.\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00160+8\u0002X\u0082\u0004¨\u00060"}, m19802d2 = {"Lc8/q;", "", "<init>", "()V", "Lkotlinx/coroutines/internal/Node;", "node", "", "e", "(Lc8/q;)Z", "next", "Lc8/q$a;", "condAdd", "", "s", "(Lc8/q;Lc8/q;Lc8/q$a;)I", "p", "()Z", "q", "()Lc8/q;", "", "toString", "()Ljava/lang/String;", "Lc8/z;", "r", "()Lc8/z;", "current", "h", "(Lc8/q;)Lc8/q;", "Lm6/E;", "j", "(Lc8/q;)V", "Lc8/y;", "op", "g", "(Lc8/y;)Lc8/q;", "o", "isRemoved", "k", "()Ljava/lang/Object;", "l", "nextNode", "n", "prevNode", "Lkotlinx/atomicfu/AtomicRef;", "_next", "_prev", "_removedRef", "a", "kotlinx-coroutines-core"}, m19803k = 1, m19804mv = {1, 8, 0})
public class LockFreeLinkedList3 {

    /* JADX INFO: renamed from: e */
    public static final AtomicReferenceFieldUpdater f8607e = AtomicReferenceFieldUpdater.newUpdater(LockFreeLinkedList3.class, Object.class, "_next");

    /* JADX INFO: renamed from: i */
    public static final AtomicReferenceFieldUpdater f8608i = AtomicReferenceFieldUpdater.newUpdater(LockFreeLinkedList3.class, Object.class, "_prev");

    /* JADX INFO: renamed from: j */
    public static final AtomicReferenceFieldUpdater f8609j = AtomicReferenceFieldUpdater.newUpdater(LockFreeLinkedList3.class, Object.class, "_removedRef");
    private volatile Object _next = this;
    private volatile Object _prev = this;
    private volatile Object _removedRef;

    /* JADX INFO: renamed from: c8.q$a */
    /* JADX INFO: compiled from: LockFreeLinkedList.kt */
    @Metadata(m19801d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b!\u0018\u00002\f\u0012\b\u0012\u00060\u0002j\u0002`\u00030\u0001B\u0013\u0012\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003¢\u0006\u0004\b\u0005\u0010\u0006J%\u0010\u000b\u001a\u00020\n2\n\u0010\u0007\u001a\u00060\u0002j\u0002`\u00032\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0018\u0010\u0004\u001a\u00060\u0002j\u0002`\u00038\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u001e\u0010\u0010\u001a\n\u0018\u00010\u0002j\u0004\u0018\u0001`\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u000e¨\u0006\u0011"}, m19802d2 = {"Lc8/q$a;", "Lc8/b;", "Lc8/q;", "Lkotlinx/coroutines/internal/Node;", "newNode", "<init>", "(Lc8/q;)V", "affected", "", "failure", "Lm6/E;", "e", "(Lc8/q;Ljava/lang/Object;)V", "b", "Lc8/q;", "c", "oldNext", "kotlinx-coroutines-core"}, m19803k = 1, m19804mv = {1, 8, 0})
    public static abstract class a extends Atomic2<LockFreeLinkedList3> {

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final LockFreeLinkedList3 newNode;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public LockFreeLinkedList3 oldNext;

        public a(LockFreeLinkedList3 lockFreeLinkedList3) {
            this.newNode = lockFreeLinkedList3;
        }

        @Override // p267c8.Atomic2
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public void mo10357b(LockFreeLinkedList3 affected, Object failure) {
            boolean z9 = failure == null;
            LockFreeLinkedList3 lockFreeLinkedList3 = z9 ? this.newNode : this.oldNext;
            if (lockFreeLinkedList3 != null && C2335a.m9216a(LockFreeLinkedList3.f8607e, affected, this, lockFreeLinkedList3) && z9) {
                LockFreeLinkedList3 lockFreeLinkedList4 = this.newNode;
                LockFreeLinkedList3 lockFreeLinkedList5 = this.oldNext;
                Intrinsics.m19856c(lockFreeLinkedList5);
                lockFreeLinkedList4.m10405j(lockFreeLinkedList5);
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public final boolean m10402e(LockFreeLinkedList3 node) {
        f8608i.lazySet(node, this);
        f8607e.lazySet(node, this);
        while (m10406k() == this) {
            if (C2335a.m9216a(f8607e, this, this, node)) {
                node.m10405j(this);
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: g */
    public final LockFreeLinkedList3 m10403g(Atomic3 op) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        Object obj;
        while (true) {
            LockFreeLinkedList3 lockFreeLinkedList3 = (LockFreeLinkedList3) f8608i.get(this);
            LockFreeLinkedList3 lockFreeLinkedList4 = lockFreeLinkedList3;
            while (true) {
                LockFreeLinkedList3 lockFreeLinkedList5 = null;
                while (true) {
                    atomicReferenceFieldUpdater = f8607e;
                    obj = atomicReferenceFieldUpdater.get(lockFreeLinkedList4);
                    if (obj == this) {
                        if (lockFreeLinkedList3 == lockFreeLinkedList4) {
                            return lockFreeLinkedList4;
                        }
                        if (!C2335a.m9216a(f8608i, this, lockFreeLinkedList3, lockFreeLinkedList4)) {
                            break;
                        }
                        return lockFreeLinkedList4;
                    }
                    if (mo10397o()) {
                        return null;
                    }
                    if (obj == op) {
                        return lockFreeLinkedList4;
                    }
                    if (obj instanceof Atomic3) {
                        ((Atomic3) obj).mo10356a(lockFreeLinkedList4);
                        break;
                    }
                    if (!(obj instanceof LockFreeLinkedList4)) {
                        Intrinsics.m19857d(obj, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }");
                        lockFreeLinkedList5 = lockFreeLinkedList4;
                        lockFreeLinkedList4 = (LockFreeLinkedList3) obj;
                    } else {
                        if (lockFreeLinkedList5 != null) {
                            break;
                        }
                        lockFreeLinkedList4 = (LockFreeLinkedList3) f8608i.get(lockFreeLinkedList4);
                    }
                }
                if (!C2335a.m9216a(atomicReferenceFieldUpdater, lockFreeLinkedList5, lockFreeLinkedList4, ((LockFreeLinkedList4) obj).ch.qos.logback.core.joran.action.ActionConst.REF_ATTRIBUTE java.lang.String)) {
                    break;
                }
                lockFreeLinkedList4 = lockFreeLinkedList5;
            }
        }
    }

    /* JADX INFO: renamed from: h */
    public final LockFreeLinkedList3 m10404h(LockFreeLinkedList3 current) {
        while (current.mo10397o()) {
            current = (LockFreeLinkedList3) f8608i.get(current);
        }
        return current;
    }

    /* JADX INFO: renamed from: j */
    public final void m10405j(LockFreeLinkedList3 next) {
        LockFreeLinkedList3 lockFreeLinkedList3;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f8608i;
        do {
            lockFreeLinkedList3 = (LockFreeLinkedList3) atomicReferenceFieldUpdater.get(next);
            if (m10406k() != next) {
                return;
            }
        } while (!C2335a.m9216a(f8608i, next, lockFreeLinkedList3, this));
        if (mo10397o()) {
            next.m10403g(null);
        }
    }

    /* JADX INFO: renamed from: k */
    public final Object m10406k() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f8607e;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (!(obj instanceof Atomic3)) {
                return obj;
            }
            ((Atomic3) obj).mo10356a(this);
        }
    }

    /* JADX INFO: renamed from: l */
    public final LockFreeLinkedList3 m10407l() {
        return LockFreeLinkedList2.m10399b(m10406k());
    }

    /* JADX INFO: renamed from: n */
    public final LockFreeLinkedList3 m10408n() {
        LockFreeLinkedList3 lockFreeLinkedList3M10403g = m10403g(null);
        return lockFreeLinkedList3M10403g == null ? m10404h((LockFreeLinkedList3) f8608i.get(this)) : lockFreeLinkedList3M10403g;
    }

    /* JADX INFO: renamed from: o */
    public boolean mo10397o() {
        return m10406k() instanceof LockFreeLinkedList4;
    }

    /* JADX INFO: renamed from: p */
    public boolean m10409p() {
        return m10410q() == null;
    }

    /* JADX INFO: renamed from: q */
    public final LockFreeLinkedList3 m10410q() {
        Object objM10406k;
        LockFreeLinkedList3 lockFreeLinkedList3;
        do {
            objM10406k = m10406k();
            if (objM10406k instanceof LockFreeLinkedList4) {
                return ((LockFreeLinkedList4) objM10406k).ch.qos.logback.core.joran.action.ActionConst.REF_ATTRIBUTE java.lang.String;
            }
            if (objM10406k == this) {
                return (LockFreeLinkedList3) objM10406k;
            }
            Intrinsics.m19857d(objM10406k, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }");
            lockFreeLinkedList3 = (LockFreeLinkedList3) objM10406k;
        } while (!C2335a.m9216a(f8607e, this, objM10406k, lockFreeLinkedList3.m10411r()));
        lockFreeLinkedList3.m10403g(null);
        return null;
    }

    /* JADX INFO: renamed from: r */
    public final LockFreeLinkedList4 m10411r() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f8609j;
        LockFreeLinkedList4 lockFreeLinkedList4 = (LockFreeLinkedList4) atomicReferenceFieldUpdater.get(this);
        if (lockFreeLinkedList4 != null) {
            return lockFreeLinkedList4;
        }
        LockFreeLinkedList4 lockFreeLinkedList5 = new LockFreeLinkedList4(this);
        atomicReferenceFieldUpdater.lazySet(this, lockFreeLinkedList5);
        return lockFreeLinkedList5;
    }

    /* JADX INFO: renamed from: s */
    public final int m10412s(LockFreeLinkedList3 node, LockFreeLinkedList3 next, a condAdd) {
        f8608i.lazySet(node, this);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f8607e;
        atomicReferenceFieldUpdater.lazySet(node, next);
        condAdd.oldNext = next;
        if (C2335a.m9216a(atomicReferenceFieldUpdater, this, next, condAdd)) {
            return condAdd.mo10356a(this) == null ? 1 : 2;
        }
        return 0;
    }

    public String toString() {
        return new PropertyReference0Impl(this) { // from class: c8.q.b
            @Override // p522kotlin.jvm.internal.PropertyReference0Impl, p079I6.KProperty5
            public Object get() {
                return DebugStrings.m7841a(this.receiver);
            }
        } + '@' + DebugStrings.m7842b(this);
    }
}
