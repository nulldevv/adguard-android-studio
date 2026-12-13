package p251b2;

import androidx.p516lifecycle.ViewModel;
import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p016B6.InterfaceC0107a;
import p037E0.PlusManager;
import p064H0.PlusState;
import p181U0.SettingsManager;
import p263c4.RealTimeLiveData;
import p376m6.Unit;
import p402p2.SerialWorkExecutor;
import p402p2.Threading;
import p431s1.Links;
import p494y4.OptionalHolder;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: b2.u, reason: use source file name */
/* JADX INFO: compiled from: TvDialogUpgradeLicenseViewModel.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0011\u001a\u00020\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0017R#\u0010\u001e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u00190\u00188\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\u000f0\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001fR\u0014\u0010#\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\"¨\u0006$"}, m19802d2 = {"Lb2/u;", "Landroidx/lifecycle/ViewModel;", "Ls1/h;", "links", "LU0/a;", "settingsManager", "LE0/a;", "plusManager", "Lp2/M;", "threading", "<init>", "(Ls1/h;LU0/a;LE0/a;Lp2/M;)V", "Lm6/E;", "f", "()V", "", Action.KEY_ATTRIBUTE, "c", "(Ljava/lang/String;)Ljava/lang/String;", "a", "Ls1/h;", "b", "LU0/a;", "LE0/a;", "Lc4/h;", "Ly4/b;", DateTokenConverter.CONVERTER_KEY, "Lc4/h;", "e", "()Lc4/h;", "upgradeLicenseLiveData", "Ly4/b;", "keyHolder", "Lp2/K;", "Lp2/K;", "singleThread", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class TvDialogUpgradeLicenseViewModel extends ViewModel {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Links links;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final SettingsManager settingsManager;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final PlusManager plusManager;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final RealTimeLiveData<OptionalHolder<String>> upgradeLicenseLiveData;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final OptionalHolder<String> keyHolder;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final SerialWorkExecutor singleThread;

    /* JADX INFO: renamed from: b2.u$a */
    /* JADX INFO: compiled from: TvDialogUpgradeLicenseViewModel.kt */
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
            PlusState plusStateM1113a = PlusManager.b.m1113a(TvDialogUpgradeLicenseViewModel.this.plusManager, null, null, 3, null);
            if (plusStateM1113a instanceof PlusState.CachedPaid) {
                TvDialogUpgradeLicenseViewModel.this.keyHolder.m26199d(((PlusState.CachedPaid) plusStateM1113a).getLicenseKey());
            } else if (plusStateM1113a instanceof PlusState.PaidLicense) {
                TvDialogUpgradeLicenseViewModel.this.keyHolder.m26199d(((PlusState.PaidLicense) plusStateM1113a).getLicenseKey());
            } else if (plusStateM1113a instanceof PlusState.PaidSubscription) {
                TvDialogUpgradeLicenseViewModel.this.keyHolder.m26199d(((PlusState.PaidSubscription) plusStateM1113a).getLicenseKey());
            } else if (plusStateM1113a instanceof PlusState.PastDueSubscription) {
                TvDialogUpgradeLicenseViewModel.this.keyHolder.m26199d(((PlusState.PastDueSubscription) plusStateM1113a).getLicenseKey());
            }
            TvDialogUpgradeLicenseViewModel.this.m9936e().postValue(TvDialogUpgradeLicenseViewModel.this.keyHolder);
        }
    }

    public TvDialogUpgradeLicenseViewModel(Links links, SettingsManager settingsManager, PlusManager plusManager, Threading threading) {
        Intrinsics.m19859f(links, "links");
        Intrinsics.m19859f(settingsManager, "settingsManager");
        Intrinsics.m19859f(plusManager, "plusManager");
        Intrinsics.m19859f(threading, "threading");
        this.links = links;
        this.settingsManager = settingsManager;
        this.plusManager = plusManager;
        this.upgradeLicenseLiveData = new RealTimeLiveData<>();
        this.keyHolder = new OptionalHolder<>(null, 1, null);
        this.singleThread = threading.mo22973b("upgrade-license-dialog");
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ String m9934d(TvDialogUpgradeLicenseViewModel tvDialogUpgradeLicenseViewModel, String str, int i9, Object obj) {
        if ((i9 & 1) != 0) {
            str = null;
        }
        return tvDialogUpgradeLicenseViewModel.m9935c(str);
    }

    /* JADX INFO: renamed from: c */
    public final String m9935c(String key) {
        String strMo15079t;
        return (key == null || (strMo15079t = this.links.mo15079t(key, "", this.settingsManager.mo6461v0())) == null) ? this.links.mo15079t("", this.settingsManager.mo6427A0(), this.settingsManager.mo6461v0()) : strMo15079t;
    }

    /* JADX INFO: renamed from: e */
    public final RealTimeLiveData<OptionalHolder<String>> m9936e() {
        return this.upgradeLicenseLiveData;
    }

    /* JADX INFO: renamed from: f */
    public final void m9937f() {
        this.singleThread.mo22949a(new a());
    }
}
