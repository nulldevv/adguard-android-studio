package p267c8;

import androidx.core.internal.view.SupportMenu;
import ch.qos.logback.core.CoreConstants;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import p215X7.CancellableContinuationImpl;
import p267c8.ConcurrentLinkedList;
import p426r6.CoroutineContext4;
import p522kotlin.Metadata;

/* JADX INFO: renamed from: c8.C, reason: use source file name */
/* JADX INFO: compiled from: ConcurrentLinkedList.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\b \u0018\u0000*\u000e\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00002\b\u0012\u0004\u0012\u00028\u00000\u00022\u00020\u0003B!\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00018\u0000\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0000¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0000¢\u0006\u0004\b\u000e\u0010\rJ)\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u00072\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0013\u001a\u00020\u0012H&¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\u0014¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001d\u001a\u00020\u00078&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001f\u001a\u00020\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\rR\u000b\u0010!\u001a\u00020 8\u0002X\u0082\u0004¨\u0006\""}, m19802d2 = {"Lc8/C;", "S", "Lc8/e;", "LX7/A0;", "", "id", "prev", "", "pointers", "<init>", "(JLc8/C;I)V", "", "q", "()Z", "m", "index", "", "cause", "Lr6/g;", CoreConstants.CONTEXT_SCOPE_VALUE, "Lm6/E;", "o", "(ILjava/lang/Throwable;Lr6/g;)V", "p", "()V", "j", "J", "n", "()I", "numberOfSlots", "h", "isRemoved", "Lkotlinx/atomicfu/AtomicInt;", "cleanedAndPointers", "kotlinx-coroutines-core"}, m19803k = 1, m19804mv = {1, 8, 0})
public abstract class ConcurrentLinkedList<S extends ConcurrentLinkedList<S>> extends ConcurrentLinkedList4<S> implements CancellableContinuationImpl {

    /* JADX INFO: renamed from: k */
    public static final AtomicIntegerFieldUpdater f8558k = AtomicIntegerFieldUpdater.newUpdater(ConcurrentLinkedList.class, "cleanedAndPointers");
    private volatile int cleanedAndPointers;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final long id;

    public ConcurrentLinkedList(long j9, S s9, int i9) {
        super(s9);
        this.id = j9;
        this.cleanedAndPointers = i9 << 16;
    }

    @Override // p267c8.ConcurrentLinkedList4
    /* JADX INFO: renamed from: h */
    public boolean mo10310h() {
        return f8558k.get(this) == mo8635n() && !m10370i();
    }

    /* JADX INFO: renamed from: m */
    public final boolean m10311m() {
        return f8558k.addAndGet(this, SupportMenu.CATEGORY_MASK) == mo8635n() && !m10370i();
    }

    /* JADX INFO: renamed from: n */
    public abstract int mo8635n();

    /* JADX INFO: renamed from: o */
    public abstract void mo8636o(int index, Throwable cause, CoroutineContext4 context);

    /* JADX INFO: renamed from: p */
    public final void m10312p() {
        if (f8558k.incrementAndGet(this) == mo8635n()) {
            m10372k();
        }
    }

    /* JADX INFO: renamed from: q */
    public final boolean m10313q() {
        int i9;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f8558k;
        do {
            i9 = atomicIntegerFieldUpdater.get(this);
            if (i9 == mo8635n() && !m10370i()) {
                return false;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i9, 65536 + i9));
        return true;
    }
}
