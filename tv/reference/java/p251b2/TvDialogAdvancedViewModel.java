package p251b2;

import androidx.p516lifecycle.ViewModel;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p016B6.InterfaceC0107a;
import p263c4.RealTimeLiveData;
import p301f1.VpnSettingsManager;
import p376m6.Unit;
import p402p2.SerialWorkExecutor;
import p402p2.Threading;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: b2.i, reason: use source file name */
/* JADX INFO: compiled from: TvDialogAdvancedViewModel.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0001\u000fB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015R\u0014\u0010\u0019\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0018¨\u0006\u001a"}, m19802d2 = {"Lb2/i;", "Landroidx/lifecycle/ViewModel;", "Lf1/a;", "vpnSettingsManager", "Lp2/M;", "threading", "<init>", "(Lf1/a;Lp2/M;)V", "Lm6/E;", "c", "()V", "", "value", DateTokenConverter.CONVERTER_KEY, "(Z)V", "a", "Lf1/a;", "Lc4/h;", "Lb2/i$a;", "b", "Lc4/h;", "()Lc4/h;", "liveData", "Lp2/K;", "Lp2/K;", "singleThread", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class TvDialogAdvancedViewModel extends ViewModel {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final VpnSettingsManager vpnSettingsManager;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final RealTimeLiveData<Configuration> liveData;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final SerialWorkExecutor singleThread;

    /* JADX INFO: renamed from: b2.i$a, reason: from toString */
    /* JADX INFO: compiled from: TvDialogAdvancedViewModel.kt */
    @Metadata(m19801d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\r\u001a\u00020\u00022\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0011¨\u0006\u0012"}, m19802d2 = {"Lb2/i$a;", "", "", "includeGateway", "<init>", "(Z)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Z", "()Z", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final /* data */ class Configuration {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final boolean includeGateway;

        public Configuration(boolean z9) {
            this.includeGateway = z9;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final boolean getIncludeGateway() {
            return this.includeGateway;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Configuration) && this.includeGateway == ((Configuration) other).includeGateway;
        }

        public int hashCode() {
            return Boolean.hashCode(this.includeGateway);
        }

        public String toString() {
            return "Configuration(includeGateway=" + this.includeGateway + ")";
        }
    }

    /* JADX INFO: renamed from: b2.i$b */
    /* JADX INFO: compiled from: TvDialogAdvancedViewModel.kt */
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
            TvDialogAdvancedViewModel.this.m9800b().postValue(new Configuration(TvDialogAdvancedViewModel.this.vpnSettingsManager.mo14801n()));
        }
    }

    /* JADX INFO: renamed from: b2.i$c */
    /* JADX INFO: compiled from: TvDialogAdvancedViewModel.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class c extends Lambda implements InterfaceC0107a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ boolean f8035i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(boolean z9) {
            super(0);
            this.f8035i = z9;
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            TvDialogAdvancedViewModel.this.vpnSettingsManager.mo14798G1(this.f8035i);
        }
    }

    public TvDialogAdvancedViewModel(VpnSettingsManager vpnSettingsManager, Threading threading) {
        Intrinsics.m19859f(vpnSettingsManager, "vpnSettingsManager");
        Intrinsics.m19859f(threading, "threading");
        this.vpnSettingsManager = vpnSettingsManager;
        this.liveData = new RealTimeLiveData<>();
        this.singleThread = threading.mo22973b("tv-advanced-dialog-view-model");
    }

    /* JADX INFO: renamed from: b */
    public final RealTimeLiveData<Configuration> m9800b() {
        return this.liveData;
    }

    /* JADX INFO: renamed from: c */
    public final void m9801c() {
        this.singleThread.mo22949a(new b());
    }

    /* JADX INFO: renamed from: d */
    public final void m9802d(boolean value) {
        this.singleThread.mo22949a(new c(value));
    }
}
