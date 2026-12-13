package p159P8;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: P8.w, reason: use source file name */
/* JADX INFO: compiled from: CompletionState.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0010\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\r\u0010\tR\u000b\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¨\u0006\u0011"}, m34209d2 = {"LP8/w;", "", "", "cause", "", "handled", "<init>", "(Ljava/lang/Throwable;Z)V", "b", "()Z", "", "toString", "()Ljava/lang/String;", "a", "Ljava/lang/Throwable;", "Lkotlinx/atomicfu/AtomicBoolean;", "_handled", "kotlinx-coroutines-core"}, m34210k = 1, m34211mv = {1, 8, 0})
public class CompletionState3 {

    /* JADX INFO: renamed from: b */
    public static final AtomicIntegerFieldUpdater f8554b = AtomicIntegerFieldUpdater.newUpdater(CompletionState3.class, "_handled");
    private volatile int _handled;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Throwable cause;

    public CompletionState3(Throwable th, boolean z9) {
        this.cause = th;
        this._handled = z9 ? 1 : 0;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m10101a() {
        return f8554b.get(this) != 0;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m10102b() {
        return f8554b.compareAndSet(this, 0, 1);
    }

    public String toString() {
        return DebugStrings.m9852a(this) + '[' + this.cause + ']';
    }

    public /* synthetic */ CompletionState3(Throwable th, boolean z9, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(th, (i10 & 2) != 0 ? false : z9);
    }
}
