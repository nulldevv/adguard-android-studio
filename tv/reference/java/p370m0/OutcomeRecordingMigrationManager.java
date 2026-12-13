package p370m0;

import java.util.concurrent.atomic.AtomicBoolean;
import p376m6.NoWhenBranchMatchedException;
import p413q3.MigrationManager;
import p413q3.MigrationState;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: m0.k, reason: use source file name */
/* JADX INFO: compiled from: OutcomeRecordingMigrationManager.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0002\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0011R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0012R\u0014\u0010\u0015\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0014¨\u0006\u0016"}, m19802d2 = {"Lm0/k;", "Lq3/h;", "delegate", "Lm0/i;", "pendingOutcome", "<init>", "(Lq3/h;Lm0/i;)V", "Lq3/k;", "b", "()Lq3/k;", "Lq3/k$a;", "a", "()Lq3/k$a;", "finished", "Lm6/E;", "c", "(Lq3/k$a;)V", "Lq3/h;", "Lm0/i;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "recorded", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class OutcomeRecordingMigrationManager implements MigrationManager {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final MigrationManager delegate;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final MigrationOutcomeKeeper pendingOutcome;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final AtomicBoolean recorded;

    public OutcomeRecordingMigrationManager(MigrationManager delegate, MigrationOutcomeKeeper pendingOutcome) {
        Intrinsics.m19859f(delegate, "delegate");
        Intrinsics.m19859f(pendingOutcome, "pendingOutcome");
        this.delegate = delegate;
        this.pendingOutcome = pendingOutcome;
        this.recorded = new AtomicBoolean(false);
    }

    @Override // p413q3.MigrationManager
    /* JADX INFO: renamed from: a */
    public MigrationState.a mo21185a() {
        boolean z9 = this.delegate.mo21186b() instanceof MigrationState.c;
        MigrationState.a aVarMo21185a = this.delegate.mo21185a();
        if (z9 && this.recorded.compareAndSet(false, true)) {
            m21187c(aVarMo21185a);
        }
        return aVarMo21185a;
    }

    @Override // p413q3.MigrationManager
    /* JADX INFO: renamed from: b */
    public MigrationState mo21186b() {
        return this.delegate.mo21186b();
    }

    /* JADX INFO: renamed from: c */
    public final void m21187c(MigrationState.a finished) {
        if (finished instanceof MigrationState.a.c) {
            this.pendingOutcome.mo21184c(true);
            return;
        }
        if (Intrinsics.m19854a(finished, MigrationState.a.C7868a.f19709b) || Intrinsics.m19854a(finished, MigrationState.a.b.f19710b) || Intrinsics.m19854a(finished, MigrationState.a.e.f19713b)) {
            this.pendingOutcome.mo21184c(false);
        } else if (!Intrinsics.m19854a(finished, MigrationState.a.d.f19712b)) {
            throw new NoWhenBranchMatchedException();
        }
    }
}
