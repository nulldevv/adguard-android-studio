package p251b2;

import androidx.p516lifecycle.ViewModel;
import p016B6.InterfaceC0107a;
import p037E0.PlusManager;
import p263c4.RealTimeLiveData;
import p376m6.Unit;
import p402p2.SerialWorkExecutor;
import p402p2.Threading;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: b2.D, reason: use source file name */
/* JADX INFO: compiled from: TvResetLicenseViewModel.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0001\u000bB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0011R\u0014\u0010\u0015\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0014¨\u0006\u0016"}, m19802d2 = {"Lb2/D;", "Landroidx/lifecycle/ViewModel;", "LE0/a;", "plusManager", "Lp2/M;", "threading", "<init>", "(LE0/a;Lp2/M;)V", "Lm6/E;", "c", "()V", "a", "LE0/a;", "Lc4/h;", "Lb2/D$a;", "b", "Lc4/h;", "()Lc4/h;", "configurationLiveData", "Lp2/K;", "Lp2/K;", "singleThread", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class TvResetLicenseViewModel extends ViewModel {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final PlusManager plusManager;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final RealTimeLiveData<Configuration> configurationLiveData;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final SerialWorkExecutor singleThread;

    /* JADX INFO: renamed from: b2.D$a, reason: from toString */
    /* JADX INFO: compiled from: TvResetLicenseViewModel.kt */
    @Metadata(m19801d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\r\u001a\u00020\u00022\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m19802d2 = {"Lb2/D$a;", "", "", "failedResetLicense", "<init>", "(Z)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Z", "getFailedResetLicense", "()Z", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final /* data */ class Configuration {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final boolean failedResetLicense;

        public Configuration(boolean z9) {
            this.failedResetLicense = z9;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Configuration) && this.failedResetLicense == ((Configuration) other).failedResetLicense;
        }

        public int hashCode() {
            return Boolean.hashCode(this.failedResetLicense);
        }

        public String toString() {
            return "Configuration(failedResetLicense=" + this.failedResetLicense + ")";
        }
    }

    /* JADX INFO: renamed from: b2.D$b */
    /* JADX INFO: compiled from: TvResetLicenseViewModel.kt */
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
            if (Intrinsics.m19854a(TvResetLicenseViewModel.this.plusManager.mo1107B0(), TvResetLicenseViewModel.this.plusManager.mo1109L1())) {
                TvResetLicenseViewModel.this.m9648b().postValue(new Configuration(true));
            }
        }
    }

    public TvResetLicenseViewModel(PlusManager plusManager, Threading threading) {
        Intrinsics.m19859f(plusManager, "plusManager");
        Intrinsics.m19859f(threading, "threading");
        this.plusManager = plusManager;
        this.configurationLiveData = new RealTimeLiveData<>();
        this.singleThread = threading.mo22973b("reset-license");
    }

    /* JADX INFO: renamed from: b */
    public final RealTimeLiveData<Configuration> m9648b() {
        return this.configurationLiveData;
    }

    /* JADX INFO: renamed from: c */
    public final void m9649c() {
        this.singleThread.mo22949a(new b());
    }
}
