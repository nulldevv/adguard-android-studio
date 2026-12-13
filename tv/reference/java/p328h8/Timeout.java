package p328h8;

import java.io.InterruptedIOException;
import p522kotlin.Metadata;

/* JADX INFO: renamed from: h8.t, reason: use source file name */
/* JADX INFO: compiled from: Timeout.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\b\u0016\u0018\u0000 \r2\u00020\u0001:\u0001\nB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0003R\u0016\u0010\b\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\u0007R\u0016\u0010\f\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\u000e"}, m19802d2 = {"Lh8/t;", "", "<init>", "()V", "Lm6/E;", "a", "", "Z", "hasDeadline", "", "b", "J", "deadlineNanoTime", "c", "okio"}, m19803k = 1, m19804mv = {1, 9, 0})
public class Timeout {

    /* JADX INFO: renamed from: d */
    public static final Timeout f13811d = new a();

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public boolean hasDeadline;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public long deadlineNanoTime;

    /* JADX INFO: renamed from: a */
    public void mo15501a() throws InterruptedIOException {
        if (Thread.currentThread().isInterrupted()) {
            throw new InterruptedIOException("interrupted");
        }
        if (this.hasDeadline && this.deadlineNanoTime - System.nanoTime() <= 0) {
            throw new InterruptedIOException("deadline reached");
        }
    }

    /* JADX INFO: renamed from: h8.t$a */
    /* JADX INFO: compiled from: Timeout.kt */
    @Metadata(m19801d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m19802d2 = {"h8/t$a", "Lh8/t;", "Lm6/E;", "a", "()V", "okio"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class a extends Timeout {
        @Override // p328h8.Timeout
        /* JADX INFO: renamed from: a */
        public void mo15501a() {
        }
    }
}
