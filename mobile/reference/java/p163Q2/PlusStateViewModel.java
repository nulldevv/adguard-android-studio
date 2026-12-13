package p163Q2;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p094J3.EventsManager;
import p101K0.PlusManager;
import p126M5.TelemetryViewModel;
import p343g5.RealTimeLiveData;
import p407m3.Threading;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: Q2.b, reason: use source file name */
/* JADX INFO: compiled from: PlusStateViewModel.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0016\u0018\u00002\u00020\u00012\u00020\u0002B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0011\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R \u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00130\u00128\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016¨\u0006\u0018"}, m34209d2 = {"LQ2/b;", "LM5/a;", "", "LK0/a;", "plusManager", "LJ3/t;", "eventsManager", "Lm3/N;", "threading", "<init>", "(LK0/a;LJ3/t;Lm3/N;)V", "Le7/E;", DateTokenConverter.CONVERTER_KEY, "()V", "LQ2/a;", "b", "LQ2/a;", "provider", "Lg5/l;", "", "c", "Lg5/l;", "()Lg5/l;", "fullFunctionalityAvailableLiveData", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public class PlusStateViewModel extends TelemetryViewModel {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final PlusStateProviderImpl provider;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final RealTimeLiveData<Boolean> fullFunctionalityAvailableLiveData;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlusStateViewModel(PlusManager plusManager, EventsManager eventsManager, Threading threading) {
        super(eventsManager);
        Intrinsics3.m34267g(plusManager, "plusManager");
        Intrinsics3.m34267g(eventsManager, "eventsManager");
        Intrinsics3.m34267g(threading, "threading");
        PlusStateProviderImpl plusStateProviderImpl = new PlusStateProviderImpl(plusManager, threading);
        this.provider = plusStateProviderImpl;
        this.fullFunctionalityAvailableLiveData = plusStateProviderImpl.m10153b();
    }

    /* JADX INFO: renamed from: c */
    public RealTimeLiveData<Boolean> m10155c() {
        return this.fullFunctionalityAvailableLiveData;
    }

    /* JADX INFO: renamed from: d */
    public void m10156d() {
        this.provider.m10154c();
    }
}
