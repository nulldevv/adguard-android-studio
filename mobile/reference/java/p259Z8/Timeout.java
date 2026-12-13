package p259Z8;

import java.io.InterruptedIOException;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: Z8.t, reason: use source file name */
/* JADX INFO: compiled from: Timeout.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\b\u0016\u0018\u0000 \r2\u00020\u0001:\u0001\nB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0003R\u0016\u0010\b\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\u0007R\u0016\u0010\f\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\u000e"}, m34209d2 = {"LZ8/t;", "", "<init>", "()V", "Le7/E;", "a", "", "Z", "hasDeadline", "", "b", "J", "deadlineNanoTime", "c", "okio"}, m34210k = 1, m34211mv = {1, 9, 0})
public class Timeout {

    /* JADX INFO: renamed from: d */
    public static final Timeout f12798d = new a();

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public boolean hasDeadline;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public long deadlineNanoTime;

    /* JADX INFO: renamed from: a */
    public void mo14221a() throws InterruptedIOException {
        if (Thread.currentThread().isInterrupted()) {
            throw new InterruptedIOException("interrupted");
        }
        if (this.hasDeadline && this.deadlineNanoTime - System.nanoTime() <= 0) {
            throw new InterruptedIOException("deadline reached");
        }
    }

    /* JADX INFO: renamed from: Z8.t$a */
    /* JADX INFO: compiled from: Timeout.kt */
    @Metadata(m34208d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Z8/t$a", "LZ8/t;", "Le7/E;", "a", "()V", "okio"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class a extends Timeout {
        @Override // p259Z8.Timeout
        /* JADX INFO: renamed from: a */
        public void mo14221a() {
        }
    }
}
