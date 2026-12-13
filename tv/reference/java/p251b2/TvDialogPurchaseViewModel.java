package p251b2;

import androidx.p516lifecycle.ViewModel;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import p016B6.InterfaceC0107a;
import p037E0.PlusManager;
import p064H0.PlusState;
import p181U0.SettingsManager;
import p263c4.RealTimeLiveData;
import p309g.PlusStateExtensions2;
import p376m6.Unit;
import p402p2.ScheduledWork;
import p402p2.SerialWorkExecutor;
import p402p2.Threading;
import p431s1.Links;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: b2.p, reason: use source file name */
/* JADX INFO: compiled from: TvDialogPurchaseViewModel.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0001\u0017B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0014¢\u0006\u0004\b\u000f\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0010\u0010\u000eJ\u0017\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u001d\u0010#\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d8\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0014\u0010&\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010%R\u0018\u0010)\u001a\u0004\u0018\u00010'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010(¨\u0006*"}, m19802d2 = {"Lb2/p;", "Landroidx/lifecycle/ViewModel;", "Ls1/h;", "links", "LE0/a;", "plusManager", "LU0/a;", "settingsManager", "Lp2/M;", "threading", "<init>", "(Ls1/h;LE0/a;LU0/a;Lp2/M;)V", "Lm6/E;", "f", "()V", "onCleared", IntegerTokenConverter.CONVERTER_KEY, "LH0/i;", "state", "h", "(LH0/i;)V", "a", "Ls1/h;", "b", "LE0/a;", "c", "LU0/a;", DateTokenConverter.CONVERTER_KEY, "Lp2/M;", "Lc4/h;", "Lb2/p$b;", "e", "Lc4/h;", "g", "()Lc4/h;", "configurationLiveData", "Lp2/K;", "Lp2/K;", "singleThread", "Lp2/G;", "Lp2/G;", "checkLicenseActivationTaskId", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class TvDialogPurchaseViewModel extends ViewModel {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Links links;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final PlusManager plusManager;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final SettingsManager settingsManager;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final Threading threading;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final RealTimeLiveData<b> configurationLiveData;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final SerialWorkExecutor singleThread;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public ScheduledWork checkLicenseActivationTaskId;

    /* JADX INFO: renamed from: b2.p$a */
    /* JADX INFO: compiled from: TvDialogPurchaseViewModel.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class a extends Lambda implements InterfaceC0107a<Unit> {
        public a() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            TvDialogPurchaseViewModel tvDialogPurchaseViewModel = TvDialogPurchaseViewModel.this;
            tvDialogPurchaseViewModel.m9868h(PlusManager.b.m1113a(tvDialogPurchaseViewModel.plusManager, null, null, 3, null));
            TvDialogPurchaseViewModel.this.m9869i();
        }
    }

    /* JADX INFO: renamed from: b2.p$b */
    /* JADX INFO: compiled from: TvDialogPurchaseViewModel.kt */
    @Metadata(m19801d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0004\u0002\u0003\u0004\u0005\u0082\u0001\u0004\u0006\u0007\b\t¨\u0006\n"}, m19802d2 = {"Lb2/p$b;", "", "a", "b", "c", DateTokenConverter.CONVERTER_KEY, "Lb2/p$b$a;", "Lb2/p$b$b;", "Lb2/p$b$c;", "Lb2/p$b$d;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public interface b {

        /* JADX INFO: renamed from: b2.p$b$a */
        /* JADX INFO: compiled from: TvDialogPurchaseViewModel.kt */
        @Metadata(m19801d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m19802d2 = {"Lb2/p$b$a;", "Lb2/p$b;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
        public static final /* data */ class a implements b {

            /* JADX INFO: renamed from: a */
            public static final a f8102a = new a();

            public boolean equals(Object other) {
                return this == other || (other instanceof a);
            }

            public int hashCode() {
                return -11713798;
            }

            public String toString() {
                return "CheckingPurchaseStatus";
            }
        }

        /* JADX INFO: renamed from: b2.p$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: TvDialogPurchaseViewModel.kt */
        @Metadata(m19801d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m19802d2 = {"Lb2/p$b$b;", "Lb2/p$b;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
        public static final /* data */ class C7760b implements b {

            /* JADX INFO: renamed from: a */
            public static final C7760b f8103a = new C7760b();

            public boolean equals(Object other) {
                return this == other || (other instanceof C7760b);
            }

            public int hashCode() {
                return 646960187;
            }

            public String toString() {
                return "Error";
            }
        }

        /* JADX INFO: renamed from: b2.p$b$c, reason: from toString */
        /* JADX INFO: compiled from: TvDialogPurchaseViewModel.kt */
        @Metadata(m19801d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0007¨\u0006\u0012"}, m19802d2 = {"Lb2/p$b$c;", "Lb2/p$b;", "", "purchaseUrl", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
        public static final /* data */ class PurchaseAllowed implements b {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
            public final String purchaseUrl;

            public PurchaseAllowed(String purchaseUrl) {
                Intrinsics.m19859f(purchaseUrl, "purchaseUrl");
                this.purchaseUrl = purchaseUrl;
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final String getPurchaseUrl() {
                return this.purchaseUrl;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof PurchaseAllowed) && Intrinsics.m19854a(this.purchaseUrl, ((PurchaseAllowed) other).purchaseUrl);
            }

            public int hashCode() {
                return this.purchaseUrl.hashCode();
            }

            public String toString() {
                return "PurchaseAllowed(purchaseUrl=" + this.purchaseUrl + ")";
            }
        }

        /* JADX INFO: renamed from: b2.p$b$d */
        /* JADX INFO: compiled from: TvDialogPurchaseViewModel.kt */
        @Metadata(m19801d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m19802d2 = {"Lb2/p$b$d;", "Lb2/p$b;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
        public static final /* data */ class d implements b {

            /* JADX INFO: renamed from: a */
            public static final d f8105a = new d();

            public boolean equals(Object other) {
                return this == other || (other instanceof d);
            }

            public int hashCode() {
                return -1429700234;
            }

            public String toString() {
                return "Success";
            }
        }
    }

    /* JADX INFO: renamed from: b2.p$c */
    /* JADX INFO: compiled from: TvDialogPurchaseViewModel.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class c extends Lambda implements InterfaceC0107a<Unit> {
        public c() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            TvDialogPurchaseViewModel tvDialogPurchaseViewModel = TvDialogPurchaseViewModel.this;
            tvDialogPurchaseViewModel.m9868h(PlusManager.b.m1113a(tvDialogPurchaseViewModel.plusManager, PlusManager.a.b.C7664b.f924a, null, 2, null));
            TvDialogPurchaseViewModel.this.m9869i();
        }
    }

    /* JADX INFO: renamed from: b2.p$d */
    /* JADX INFO: compiled from: TvDialogPurchaseViewModel.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class d extends Lambda implements InterfaceC0107a<Unit> {

        /* JADX INFO: renamed from: b2.p$d$a */
        /* JADX INFO: compiled from: TvDialogPurchaseViewModel.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC0107a<Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ TvDialogPurchaseViewModel f8108e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(TvDialogPurchaseViewModel tvDialogPurchaseViewModel) {
                super(0);
                this.f8108e = tvDialogPurchaseViewModel;
            }

            @Override // p016B6.InterfaceC0107a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f18551a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                TvDialogPurchaseViewModel tvDialogPurchaseViewModel = this.f8108e;
                tvDialogPurchaseViewModel.m9868h(PlusManager.b.m1113a(tvDialogPurchaseViewModel.plusManager, PlusManager.a.b.C7664b.f924a, null, 2, null));
                if (this.f8108e.checkLicenseActivationTaskId == null) {
                    return;
                }
                this.f8108e.m9869i();
            }
        }

        public d() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            if (TvDialogPurchaseViewModel.this.checkLicenseActivationTaskId == null) {
                return;
            }
            TvDialogPurchaseViewModel.this.m9867g().postValue(b.a.f8102a);
            TvDialogPurchaseViewModel.this.singleThread.mo22949a(new a(TvDialogPurchaseViewModel.this));
        }
    }

    public TvDialogPurchaseViewModel(Links links, PlusManager plusManager, SettingsManager settingsManager, Threading threading) {
        Intrinsics.m19859f(links, "links");
        Intrinsics.m19859f(plusManager, "plusManager");
        Intrinsics.m19859f(settingsManager, "settingsManager");
        Intrinsics.m19859f(threading, "threading");
        this.links = links;
        this.plusManager = plusManager;
        this.settingsManager = settingsManager;
        this.threading = threading;
        this.configurationLiveData = new RealTimeLiveData<>();
        SerialWorkExecutor serialWorkExecutorMo22973b = threading.mo22973b("tv-dialog-purchase-vm");
        this.singleThread = serialWorkExecutorMo22973b;
        serialWorkExecutorMo22973b.mo22949a(new a());
    }

    /* JADX INFO: renamed from: f */
    public final void m9866f() {
        this.configurationLiveData.postValue(b.a.f8102a);
        ScheduledWork scheduledWork = this.checkLicenseActivationTaskId;
        if (scheduledWork != null) {
            scheduledWork.cancel();
        }
        this.singleThread.mo22949a(new c());
    }

    /* JADX INFO: renamed from: g */
    public final RealTimeLiveData<b> m9867g() {
        return this.configurationLiveData;
    }

    /* JADX INFO: renamed from: h */
    public final void m9868h(PlusState state) {
        if ((state instanceof PlusState.a) || (state instanceof PlusState.BlockedLicense) || (state instanceof PlusState.BlockedTrial) || (state instanceof PlusState.d) || (state instanceof PlusState.CachedPaid) || (state instanceof PlusState.CachedTrial) || (state instanceof PlusState.ExpiredLicense) || (state instanceof PlusState.ExpiredTrial) || (state instanceof PlusState.Free) || (state instanceof PlusState.Trial)) {
            this.configurationLiveData.postValue(new b.PurchaseAllowed(this.links.mo15079t(PlusStateExtensions2.m14999a(state), this.settingsManager.mo6427A0(), this.settingsManager.mo6461v0())));
        } else if ((state instanceof PlusState.PaidLicense) || (state instanceof PlusState.PaidSubscription) || (state instanceof PlusState.PastDueSubscription)) {
            PlusManager.b.m1113a(this.plusManager, null, null, 3, null);
            this.configurationLiveData.postValue(b.d.f8105a);
        } else if (state instanceof PlusState.t) {
            this.configurationLiveData.postValue(b.C7760b.f8103a);
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m9869i() {
        ScheduledWork scheduledWork = this.checkLicenseActivationTaskId;
        if (scheduledWork != null) {
            scheduledWork.cancel();
        }
        this.checkLicenseActivationTaskId = this.threading.getBackground().mo22950d(10000L, new d());
    }

    @Override // androidx.p516lifecycle.ViewModel
    public void onCleared() {
        super.onCleared();
        ScheduledWork scheduledWork = this.checkLicenseActivationTaskId;
        if (scheduledWork != null) {
            scheduledWork.cancel();
        }
    }
}
