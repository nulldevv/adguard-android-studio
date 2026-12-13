package p163Q2;

import p101K0.PlusManager;
import p121M0.PlusStateExtensions;
import p323e7.Unit;
import p343g5.RealTimeLiveData;
import p407m3.SerialWorkExecutor;
import p407m3.Threading;
import p488t7.InterfaceC10177a;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: Q2.a, reason: use source file name */
/* JADX INFO: compiled from: PlusStateProviderImpl.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\u0010\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR \u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\t\u0010\u0013\u001a\u0004\b\u000e\u0010\u0014¨\u0006\u0016"}, m34209d2 = {"LQ2/a;", "", "LK0/a;", "plusManager", "Lm3/N;", "threading", "<init>", "(LK0/a;Lm3/N;)V", "Le7/E;", "c", "()V", "a", "LK0/a;", "Lm3/L;", "b", "Lm3/L;", "singleThread", "Lg5/l;", "", "Lg5/l;", "()Lg5/l;", "fullFunctionalityAvailableLiveData", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class PlusStateProviderImpl {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final PlusManager plusManager;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final SerialWorkExecutor singleThread;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final RealTimeLiveData<Boolean> fullFunctionalityAvailableLiveData;

    /* JADX INFO: renamed from: Q2.a$a */
    /* JADX INFO: compiled from: PlusStateProviderImpl.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class a extends Lambda implements InterfaceC10177a<Unit> {
        public a() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            PlusStateProviderImpl.this.m10153b().postValue(Boolean.valueOf(PlusStateExtensions.m7806a(PlusManager.b.m7019a(PlusStateProviderImpl.this.plusManager, null, null, 3, null))));
        }
    }

    public PlusStateProviderImpl(PlusManager plusManager, Threading threading) {
        Intrinsics3.m34267g(plusManager, "plusManager");
        Intrinsics3.m34267g(threading, "threading");
        this.plusManager = plusManager;
        this.singleThread = threading.mo34954b("plus-state-provider-impl");
        this.fullFunctionalityAvailableLiveData = new RealTimeLiveData<>();
    }

    /* JADX INFO: renamed from: b */
    public RealTimeLiveData<Boolean> m10153b() {
        return this.fullFunctionalityAvailableLiveData;
    }

    /* JADX INFO: renamed from: c */
    public void m10154c() {
        this.singleThread.mo34931d(new a());
    }
}
