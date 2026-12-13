package p251b2;

import androidx.p516lifecycle.ViewModel;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import p016B6.InterfaceC0107a;
import p037E0.PlusManager;
import p064H0.PlusState;
import p263c4.RealTimeLiveData;
import p309g.PlusStateExtensions2;
import p376m6.Unit;
import p402p2.ScheduledWork;
import p402p2.SerialWorkExecutor;
import p402p2.Threading;
import p431s1.Links;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.FunctionReferenceImpl;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: b2.s, reason: use source file name */
/* JADX INFO: compiled from: TvDialogRenewViewModel.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0015B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\n¢\u0006\u0004\b\u0011\u0010\fJ\r\u0010\u0012\u001a\u00020\n¢\u0006\u0004\b\u0012\u0010\fJ\u000f\u0010\u0013\u001a\u00020\nH\u0014¢\u0006\u0004\b\u0013\u0010\fJ\u000f\u0010\u0014\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0014\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u001d\u0010!\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0018\u0010%\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u0014\u0010)\u001a\u00020&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(¨\u0006*"}, m19802d2 = {"Lb2/s;", "Landroidx/lifecycle/ViewModel;", "Ls1/h;", "links", "LE0/a;", "plusManager", "Lp2/M;", "threading", "<init>", "(Ls1/h;LE0/a;Lp2/M;)V", "Lm6/E;", "l", "()V", "LH0/i;", "state", IntegerTokenConverter.CONVERTER_KEY, "(LH0/i;)V", "k", "g", "onCleared", "j", "a", "Ls1/h;", "b", "LE0/a;", "c", "Lp2/M;", "Lc4/h;", "Lb2/s$a;", DateTokenConverter.CONVERTER_KEY, "Lc4/h;", "h", "()Lc4/h;", "configurationLiveData", "Lp2/G;", "e", "Lp2/G;", "checkLicenseActivationTaskId", "Lp2/K;", "f", "Lp2/K;", "singleThread", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class TvDialogRenewViewModel extends ViewModel {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Links links;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final PlusManager plusManager;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final Threading threading;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final RealTimeLiveData<a> configurationLiveData;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public ScheduledWork checkLicenseActivationTaskId;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final SerialWorkExecutor singleThread;

    /* JADX INFO: renamed from: b2.s$a */
    /* JADX INFO: compiled from: TvDialogRenewViewModel.kt */
    @Metadata(m19801d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0004\u0002\u0003\u0004\u0005\u0082\u0001\u0004\u0006\u0007\b\t¨\u0006\n"}, m19802d2 = {"Lb2/s$a;", "", "a", "b", "c", DateTokenConverter.CONVERTER_KEY, "Lb2/s$a$a;", "Lb2/s$a$b;", "Lb2/s$a$c;", "Lb2/s$a$d;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public interface a {

        /* JADX INFO: renamed from: b2.s$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: TvDialogRenewViewModel.kt */
        @Metadata(m19801d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m19802d2 = {"Lb2/s$a$a;", "Lb2/s$a;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
        public static final /* data */ class C7762a implements a {

            /* JADX INFO: renamed from: a */
            public static final C7762a f8145a = new C7762a();

            public boolean equals(Object other) {
                return this == other || (other instanceof C7762a);
            }

            public int hashCode() {
                return -1756667232;
            }

            public String toString() {
                return "CheckingRenewStatus";
            }
        }

        /* JADX INFO: renamed from: b2.s$a$b */
        /* JADX INFO: compiled from: TvDialogRenewViewModel.kt */
        @Metadata(m19801d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m19802d2 = {"Lb2/s$a$b;", "Lb2/s$a;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
        public static final /* data */ class b implements a {

            /* JADX INFO: renamed from: a */
            public static final b f8146a = new b();

            public boolean equals(Object other) {
                return this == other || (other instanceof b);
            }

            public int hashCode() {
                return -1556551357;
            }

            public String toString() {
                return "Error";
            }
        }

        /* JADX INFO: renamed from: b2.s$a$c, reason: from toString */
        /* JADX INFO: compiled from: TvDialogRenewViewModel.kt */
        @Metadata(m19801d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0007¨\u0006\u0012"}, m19802d2 = {"Lb2/s$a$c;", "Lb2/s$a;", "", "renewUrl", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
        public static final /* data */ class Idle implements a {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
            public final String renewUrl;

            public Idle(String renewUrl) {
                Intrinsics.m19859f(renewUrl, "renewUrl");
                this.renewUrl = renewUrl;
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final String getRenewUrl() {
                return this.renewUrl;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Idle) && Intrinsics.m19854a(this.renewUrl, ((Idle) other).renewUrl);
            }

            public int hashCode() {
                return this.renewUrl.hashCode();
            }

            public String toString() {
                return "Idle(renewUrl=" + this.renewUrl + ")";
            }
        }

        /* JADX INFO: renamed from: b2.s$a$d */
        /* JADX INFO: compiled from: TvDialogRenewViewModel.kt */
        @Metadata(m19801d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m19802d2 = {"Lb2/s$a$d;", "Lb2/s$a;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
        public static final /* data */ class d implements a {

            /* JADX INFO: renamed from: a */
            public static final d f8148a = new d();

            public boolean equals(Object other) {
                return this == other || (other instanceof d);
            }

            public int hashCode() {
                return -1585417090;
            }

            public String toString() {
                return "Success";
            }
        }
    }

    /* JADX INFO: renamed from: b2.s$b */
    /* JADX INFO: compiled from: TvDialogRenewViewModel.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class b extends Lambda implements InterfaceC0107a<Unit> {
        public b() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            TvDialogRenewViewModel tvDialogRenewViewModel = TvDialogRenewViewModel.this;
            tvDialogRenewViewModel.m9898i(PlusManager.b.m1113a(tvDialogRenewViewModel.plusManager, PlusManager.a.b.C7664b.f924a, null, 2, null));
            TvDialogRenewViewModel.this.m9899l();
        }
    }

    /* JADX INFO: renamed from: b2.s$c */
    /* JADX INFO: compiled from: TvDialogRenewViewModel.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class c extends FunctionReferenceImpl implements InterfaceC0107a<Unit> {
        public c(Object obj) {
            super(0, obj, TvDialogRenewViewModel.class, "postIdleState", "postIdleState()V", 0);
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ((TvDialogRenewViewModel) this.receiver).m9902j();
        }
    }

    /* JADX INFO: renamed from: b2.s$d */
    /* JADX INFO: compiled from: TvDialogRenewViewModel.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class d extends Lambda implements InterfaceC0107a<Unit> {

        /* JADX INFO: renamed from: b2.s$d$a */
        /* JADX INFO: compiled from: TvDialogRenewViewModel.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC0107a<Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ TvDialogRenewViewModel f8151e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(TvDialogRenewViewModel tvDialogRenewViewModel) {
                super(0);
                this.f8151e = tvDialogRenewViewModel;
            }

            @Override // p016B6.InterfaceC0107a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f18551a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                TvDialogRenewViewModel tvDialogRenewViewModel = this.f8151e;
                tvDialogRenewViewModel.m9898i(PlusManager.b.m1113a(tvDialogRenewViewModel.plusManager, PlusManager.a.b.C7664b.f924a, null, 2, null));
                if (this.f8151e.checkLicenseActivationTaskId == null) {
                    return;
                }
                this.f8151e.m9899l();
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
            if (TvDialogRenewViewModel.this.checkLicenseActivationTaskId == null) {
                return;
            }
            TvDialogRenewViewModel.this.m9901h().postValue(a.C7762a.f8145a);
            TvDialogRenewViewModel.this.singleThread.mo22949a(new a(TvDialogRenewViewModel.this));
        }
    }

    public TvDialogRenewViewModel(Links links, PlusManager plusManager, Threading threading) {
        Intrinsics.m19859f(links, "links");
        Intrinsics.m19859f(plusManager, "plusManager");
        Intrinsics.m19859f(threading, "threading");
        this.links = links;
        this.plusManager = plusManager;
        this.threading = threading;
        this.configurationLiveData = new RealTimeLiveData<>();
        this.singleThread = threading.mo22973b("tv-dialog-renew-vm");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public final void m9898i(PlusState state) {
        if ((state instanceof PlusState.a) || (state instanceof PlusState.BlockedLicense) || (state instanceof PlusState.BlockedTrial) || (state instanceof PlusState.d) || (state instanceof PlusState.CachedPaid) || (state instanceof PlusState.CachedTrial) || (state instanceof PlusState.ExpiredLicense) || (state instanceof PlusState.ExpiredTrial) || (state instanceof PlusState.Free) || (state instanceof PlusState.Trial) || (state instanceof PlusState.PastDueSubscription)) {
            m9902j();
            return;
        }
        if ((state instanceof PlusState.PaidLicense) || (state instanceof PlusState.PaidSubscription)) {
            this.configurationLiveData.postValue(a.d.f8148a);
        } else if (state instanceof PlusState.t) {
            this.configurationLiveData.postValue(a.b.f8146a);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l */
    public final void m9899l() {
        ScheduledWork scheduledWork = this.checkLicenseActivationTaskId;
        if (scheduledWork != null) {
            scheduledWork.cancel();
        }
        this.checkLicenseActivationTaskId = this.threading.getBackground().mo22950d(10000L, new d());
    }

    /* JADX INFO: renamed from: g */
    public final void m9900g() {
        this.configurationLiveData.postValue(a.C7762a.f8145a);
        ScheduledWork scheduledWork = this.checkLicenseActivationTaskId;
        if (scheduledWork != null) {
            scheduledWork.cancel();
        }
        this.singleThread.mo22949a(new b());
    }

    /* JADX INFO: renamed from: h */
    public final RealTimeLiveData<a> m9901h() {
        return this.configurationLiveData;
    }

    /* JADX INFO: renamed from: j */
    public final void m9902j() {
        this.configurationLiveData.postValue(new a.Idle(this.links.mo15056D(PlusStateExtensions2.m14999a(PlusManager.b.m1113a(this.plusManager, null, null, 3, null)))));
    }

    /* JADX INFO: renamed from: k */
    public final void m9903k() {
        this.singleThread.mo22949a(new c(this));
        m9899l();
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
