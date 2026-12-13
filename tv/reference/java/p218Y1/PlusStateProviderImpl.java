package p218Y1;

import p037E0.PlusManager;
import p263c4.RealTimeLiveData;
import p402p2.SerialWorkExecutor;
import p402p2.Threading;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: Y1.a, reason: use source file name */
/* JADX INFO: compiled from: PlusStateProviderImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\r\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR \u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\b\u0010\u0012¨\u0006\u0014"}, m19802d2 = {"LY1/a;", "", "LE0/a;", "plusManager", "Lp2/M;", "threading", "<init>", "(LE0/a;Lp2/M;)V", "a", "LE0/a;", "Lp2/K;", "b", "Lp2/K;", "singleThread", "Lc4/h;", "", "c", "Lc4/h;", "()Lc4/h;", "fullFunctionalityAvailableLiveData", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class PlusStateProviderImpl {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final PlusManager plusManager;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final SerialWorkExecutor singleThread;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final RealTimeLiveData<Boolean> fullFunctionalityAvailableLiveData;

    public PlusStateProviderImpl(PlusManager plusManager, Threading threading) {
        Intrinsics.m19859f(plusManager, "plusManager");
        Intrinsics.m19859f(threading, "threading");
        this.plusManager = plusManager;
        this.singleThread = threading.mo22973b("plus-state-provider-impl");
        this.fullFunctionalityAvailableLiveData = new RealTimeLiveData<>();
    }

    /* JADX INFO: renamed from: a */
    public RealTimeLiveData<Boolean> m8103a() {
        return this.fullFunctionalityAvailableLiveData;
    }
}
