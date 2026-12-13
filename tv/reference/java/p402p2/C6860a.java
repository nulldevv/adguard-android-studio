package p402p2;

import java.util.concurrent.atomic.AtomicBoolean;
import p522kotlin.Metadata;

/* JADX INFO: renamed from: p2.a */
/* JADX INFO: compiled from: AtomicBoolean.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\t¨\u0006\u000b"}, m19802d2 = {"Lp2/a;", "", "", "value", "<init>", "(Z)V", "a", "()Z", "Ljava/util/concurrent/atomic/AtomicBoolean;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "atomic", "platform_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class C6860a {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final AtomicBoolean atomic;

    public C6860a(boolean z9) {
        this.atomic = new AtomicBoolean(z9);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m23011a() {
        return this.atomic.get();
    }
}
