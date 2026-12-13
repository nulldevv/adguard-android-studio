package p459r0;

import java.util.concurrent.atomic.AtomicBoolean;
import p323e7.NoWhenBranchMatchedException;
import p419n4.MigrationManager;
import p419n4.MigrationState;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: r0.l, reason: use source file name */
/* JADX INFO: compiled from: OutcomeRecordingMigrationManager.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0002\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0011R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0012R\u0014\u0010\u0015\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0014¨\u0006\u0016"}, m34209d2 = {"Lr0/l;", "Ln4/h;", "delegate", "Lr0/i;", "pendingOutcome", "<init>", "(Ln4/h;Lr0/i;)V", "Ln4/k;", "b", "()Ln4/k;", "Ln4/k$a;", "a", "()Ln4/k$a;", "finished", "Le7/E;", "c", "(Ln4/k$a;)V", "Ln4/h;", "Lr0/i;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "recorded", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class OutcomeRecordingMigrationManager implements MigrationManager {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final MigrationManager delegate;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final MigrationOutcomeKeeper pendingOutcome;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final AtomicBoolean recorded;

    public OutcomeRecordingMigrationManager(MigrationManager delegate, MigrationOutcomeKeeper pendingOutcome) {
        Intrinsics3.m34267g(delegate, "delegate");
        Intrinsics3.m34267g(pendingOutcome, "pendingOutcome");
        this.delegate = delegate;
        this.pendingOutcome = pendingOutcome;
        this.recorded = new AtomicBoolean(false);
    }

    @Override // p419n4.MigrationManager
    /* JADX INFO: renamed from: a */
    public MigrationState.a mo35393a() {
        boolean z9 = this.delegate.mo35394b() instanceof MigrationState.c;
        MigrationState.a aVarMo35393a = this.delegate.mo35393a();
        if (z9 && this.recorded.compareAndSet(false, true)) {
            m37713c(aVarMo35393a);
        }
        return aVarMo35393a;
    }

    @Override // p419n4.MigrationManager
    /* JADX INFO: renamed from: b */
    public MigrationState mo35394b() {
        return this.delegate.mo35394b();
    }

    /* JADX INFO: renamed from: c */
    public final void m37713c(MigrationState.a finished) {
        if (finished instanceof MigrationState.a.c) {
            this.pendingOutcome.mo37712c(true);
            return;
        }
        if (Intrinsics3.m34262b(finished, MigrationState.a.C11616a.f37611b) || Intrinsics3.m34262b(finished, MigrationState.a.b.f37612b) || Intrinsics3.m34262b(finished, MigrationState.a.e.f37615b)) {
            this.pendingOutcome.mo37712c(false);
        } else if (!Intrinsics3.m34262b(finished, MigrationState.a.d.f37614b)) {
            throw new NoWhenBranchMatchedException();
        }
    }
}
