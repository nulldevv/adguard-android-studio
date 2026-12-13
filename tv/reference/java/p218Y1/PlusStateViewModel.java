package p218Y1;

import p037E0.PlusManager;
import p077I4.TelemetryViewModel;
import p111M2.EventsManager;
import p263c4.RealTimeLiveData;
import p402p2.Threading;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: Y1.b, reason: use source file name */
/* JADX INFO: compiled from: PlusStateViewModel.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0016\u0018\u00002\u00020\u00012\u00020\u0002B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u000e\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR \u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, m19802d2 = {"LY1/b;", "LI4/a;", "", "LE0/a;", "plusManager", "LM2/s;", "eventsManager", "Lp2/M;", "threading", "<init>", "(LE0/a;LM2/s;Lp2/M;)V", "LY1/a;", "b", "LY1/a;", "provider", "Lc4/h;", "", "c", "Lc4/h;", "getFullFunctionalityAvailableLiveData", "()Lc4/h;", "fullFunctionalityAvailableLiveData", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public class PlusStateViewModel extends TelemetryViewModel {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final PlusStateProviderImpl provider;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final RealTimeLiveData<Boolean> fullFunctionalityAvailableLiveData;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlusStateViewModel(PlusManager plusManager, EventsManager eventsManager, Threading threading) {
        super(eventsManager);
        Intrinsics.m19859f(plusManager, "plusManager");
        Intrinsics.m19859f(eventsManager, "eventsManager");
        Intrinsics.m19859f(threading, "threading");
        PlusStateProviderImpl plusStateProviderImpl = new PlusStateProviderImpl(plusManager, threading);
        this.provider = plusStateProviderImpl;
        this.fullFunctionalityAvailableLiveData = plusStateProviderImpl.m8103a();
    }
}
