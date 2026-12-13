package p215X7;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: X7.w, reason: use source file name */
/* JADX INFO: compiled from: CompletionState.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0010\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\r\u0010\tR\u000b\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¨\u0006\u0011"}, m19802d2 = {"LX7/w;", "", "", "cause", "", "handled", "<init>", "(Ljava/lang/Throwable;Z)V", "b", "()Z", "", "toString", "()Ljava/lang/String;", "a", "Ljava/lang/Throwable;", "Lkotlinx/atomicfu/AtomicBoolean;", "_handled", "kotlinx-coroutines-core"}, m19803k = 1, m19804mv = {1, 8, 0})
public class CompletionState3 {

    /* JADX INFO: renamed from: b */
    public static final AtomicIntegerFieldUpdater f6501b = AtomicIntegerFieldUpdater.newUpdater(CompletionState3.class, "_handled");
    private volatile int _handled;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Throwable cause;

    public CompletionState3(Throwable th, boolean z9) {
        this.cause = th;
        this._handled = z9 ? 1 : 0;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m8090a() {
        return f6501b.get(this) != 0;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m8091b() {
        return f6501b.compareAndSet(this, 0, 1);
    }

    public String toString() {
        return DebugStrings.m7841a(this) + '[' + this.cause + ']';
    }

    public /* synthetic */ CompletionState3(Throwable th, boolean z9, int i9, DefaultConstructorMarker defaultConstructorMarker) {
        this(th, (i9 & 2) != 0 ? false : z9);
    }
}
