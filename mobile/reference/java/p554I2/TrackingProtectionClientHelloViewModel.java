package p554I2;

import android.util.Range;
import androidx.p562lifecycle.ViewModel;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.management.filtering.ClientHelloSplitStrategy;
import com.adguard.android.management.filtering.FilteringManager;
import p026C5.OptionalHolder;
import p101K0.PlusManager;
import p121M0.PlusStateExtensions;
import p235X4.ColorStrategy;
import p235X4.ViewColorStrategyExtensions;
import p323e7.Unit;
import p343g5.RealTimeLiveData;
import p407m3.SerialWorkExecutor;
import p407m3.Threading;
import p488t7.InterfaceC10177a;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: I2.Z, reason: use source file name */
/* JADX INFO: compiled from: TrackingProtectionClientHelloViewModel.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u000b2\u00020\u0001:\u0002\u001c\u001eB\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\r¢\u0006\u0004\b\u0012\u0010\u0010J\r\u0010\u0013\u001a\u00020\n¢\u0006\u0004\b\u0013\u0010\fJ\u0017\u0010\u0015\u001a\u00020\n2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\r¢\u0006\u0004\b\u0017\u0010\u0010J\u0017\u0010\u0019\u001a\u00020\n2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0018¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR#\u0010'\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\"0!0 8\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u001a\u0010*\u001a\b\u0012\u0004\u0012\u00020\"0!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0014\u0010-\u001a\u00020+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010,R\u0018\u0010/\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010.¨\u00060"}, m34209d2 = {"LI2/Z;", "Landroidx/lifecycle/ViewModel;", "LK0/a;", "plusManager", "Lcom/adguard/android/management/filtering/a;", "filteringManager", "Lm3/N;", "threading", "<init>", "(LK0/a;Lcom/adguard/android/management/filtering/a;Lm3/N;)V", "Le7/E;", "g", "()V", "", "stealthModeEnabled", "l", "(Z)V", "value", IntegerTokenConverter.CONVERTER_KEY, "e", "", "m", "(Ljava/lang/Integer;)V", "k", "Lcom/adguard/android/management/filtering/ClientHelloSplitStrategy;", "j", "(Lcom/adguard/android/management/filtering/ClientHelloSplitStrategy;)V", "h", "a", "LK0/a;", "b", "Lcom/adguard/android/management/filtering/a;", "Lg5/l;", "LC5/b;", "LI2/Z$b;", "c", "Lg5/l;", "f", "()Lg5/l;", "configurationLiveData", DateTokenConverter.CONVERTER_KEY, "LC5/b;", "configurationHolder", "Lm3/L;", "Lm3/L;", "singleThread", "Ljava/lang/Integer;", "lastClientHelloSplitFragmentSizeByUser", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class TrackingProtectionClientHelloViewModel extends ViewModel {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final PlusManager plusManager;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final FilteringManager filteringManager;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final RealTimeLiveData<OptionalHolder<b>> configurationLiveData;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final OptionalHolder<b> configurationHolder;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final SerialWorkExecutor singleThread;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public Integer lastClientHelloSplitFragmentSizeByUser;

    /* JADX INFO: renamed from: I2.Z$b */
    /* JADX INFO: compiled from: TrackingProtectionClientHelloViewModel.kt */
    @Metadata(m34208d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\u0018\u00002\u00020\u0001BM\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00070\r¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0012\u001a\u0004\b\u0016\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0012\u001a\u0004\b\u0018\u0010\u0014R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0012\u001a\u0004\b\u0015\u0010\u0014R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u001a\u001a\u0004\b\u0017\u0010\u001bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u001c\u001a\u0004\b\u0019\u0010\u001dR\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u0011\u0010 R\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00070\r8\u0006¢\u0006\f\n\u0004\b\u0016\u0010!\u001a\u0004\b\u001e\u0010\"¨\u0006#"}, m34209d2 = {"LI2/Z$b;", "", "", "fullFunctionalityAvailable", "trackingProtectionEnabled", "protectFromDpiEnabled", "clientHelloSplitFragmentEnabled", "", "clientHelloSplitFragmentSize", "Lcom/adguard/android/management/filtering/ClientHelloSplitStrategy;", "clientHelloSplitStrategy", "LX4/a;", "clientHelloSplitColorStrategy", "Landroid/util/Range;", "range", "<init>", "(ZZZZILcom/adguard/android/management/filtering/ClientHelloSplitStrategy;LX4/a;Landroid/util/Range;)V", "a", "Z", "e", "()Z", "b", "h", "c", "f", DateTokenConverter.CONVERTER_KEY, "I", "()I", "Lcom/adguard/android/management/filtering/ClientHelloSplitStrategy;", "()Lcom/adguard/android/management/filtering/ClientHelloSplitStrategy;", "g", "LX4/a;", "()LX4/a;", "Landroid/util/Range;", "()Landroid/util/Range;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class b {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final boolean fullFunctionalityAvailable;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final boolean trackingProtectionEnabled;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public final boolean protectFromDpiEnabled;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        public final boolean clientHelloSplitFragmentEnabled;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public final int clientHelloSplitFragmentSize;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        public final ClientHelloSplitStrategy clientHelloSplitStrategy;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final ColorStrategy clientHelloSplitColorStrategy;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        public final Range<Integer> range;

        public b(boolean z9, boolean z10, boolean z11, boolean z12, int i10, ClientHelloSplitStrategy clientHelloSplitStrategy, ColorStrategy clientHelloSplitColorStrategy, Range<Integer> range) {
            Intrinsics3.m34267g(clientHelloSplitStrategy, "clientHelloSplitStrategy");
            Intrinsics3.m34267g(clientHelloSplitColorStrategy, "clientHelloSplitColorStrategy");
            Intrinsics3.m34267g(range, "range");
            this.fullFunctionalityAvailable = z9;
            this.trackingProtectionEnabled = z10;
            this.protectFromDpiEnabled = z11;
            this.clientHelloSplitFragmentEnabled = z12;
            this.clientHelloSplitFragmentSize = i10;
            this.clientHelloSplitStrategy = clientHelloSplitStrategy;
            this.clientHelloSplitColorStrategy = clientHelloSplitColorStrategy;
            this.range = range;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final ColorStrategy getClientHelloSplitColorStrategy() {
            return this.clientHelloSplitColorStrategy;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final boolean getClientHelloSplitFragmentEnabled() {
            return this.clientHelloSplitFragmentEnabled;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final int getClientHelloSplitFragmentSize() {
            return this.clientHelloSplitFragmentSize;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final ClientHelloSplitStrategy getClientHelloSplitStrategy() {
            return this.clientHelloSplitStrategy;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final boolean getFullFunctionalityAvailable() {
            return this.fullFunctionalityAvailable;
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final boolean getProtectFromDpiEnabled() {
            return this.protectFromDpiEnabled;
        }

        /* JADX INFO: renamed from: g */
        public final Range<Integer> m5363g() {
            return this.range;
        }

        /* JADX INFO: renamed from: h, reason: from getter */
        public final boolean getTrackingProtectionEnabled() {
            return this.trackingProtectionEnabled;
        }
    }

    /* JADX INFO: renamed from: I2.Z$c */
    /* JADX INFO: compiled from: TrackingProtectionClientHelloViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class c extends Lambda implements InterfaceC10177a<Unit> {
        public c() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            Integer num = TrackingProtectionClientHelloViewModel.this.lastClientHelloSplitFragmentSizeByUser;
            if (num != null) {
                if (TrackingProtectionClientHelloViewModel.this.filteringManager.mo16566p1() == num.intValue()) {
                    return;
                }
                TrackingProtectionClientHelloViewModel.this.filteringManager.mo16545i8(num);
            }
        }
    }

    /* JADX INFO: renamed from: I2.Z$d */
    /* JADX INFO: compiled from: TrackingProtectionClientHelloViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class d extends Lambda implements InterfaceC10177a<Unit> {
        public d() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            TrackingProtectionClientHelloViewModel.this.m5351h();
        }
    }

    /* JADX INFO: renamed from: I2.Z$e */
    /* JADX INFO: compiled from: TrackingProtectionClientHelloViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class e extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ boolean f4254i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(boolean z9) {
            super(0);
            this.f4254i = z9;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            if (TrackingProtectionClientHelloViewModel.this.filteringManager.mo16519b0() == this.f4254i) {
                return;
            }
            TrackingProtectionClientHelloViewModel.this.filteringManager.mo16578sa(this.f4254i);
            TrackingProtectionClientHelloViewModel.this.m5351h();
        }
    }

    /* JADX INFO: renamed from: I2.Z$f */
    /* JADX INFO: compiled from: TrackingProtectionClientHelloViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class f extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ ClientHelloSplitStrategy f4256i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(ClientHelloSplitStrategy clientHelloSplitStrategy) {
            super(0);
            this.f4256i = clientHelloSplitStrategy;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            if (TrackingProtectionClientHelloViewModel.this.filteringManager.mo16559m1() == this.f4256i) {
                return;
            }
            TrackingProtectionClientHelloViewModel.this.filteringManager.mo16472Da(this.f4256i);
            TrackingProtectionClientHelloViewModel.this.m5351h();
        }
    }

    /* JADX INFO: renamed from: I2.Z$g */
    /* JADX INFO: compiled from: TrackingProtectionClientHelloViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class g extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ boolean f4258i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(boolean z9) {
            super(0);
            this.f4258i = z9;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            TrackingProtectionClientHelloViewModel.this.filteringManager.mo16529c9(this.f4258i);
            TrackingProtectionClientHelloViewModel.this.m5351h();
        }
    }

    /* JADX INFO: renamed from: I2.Z$h */
    /* JADX INFO: compiled from: TrackingProtectionClientHelloViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class h extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ boolean f4260i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(boolean z9) {
            super(0);
            this.f4260i = z9;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            TrackingProtectionClientHelloViewModel.this.filteringManager.mo16585ub(this.f4260i);
            TrackingProtectionClientHelloViewModel.this.m5351h();
        }
    }

    /* JADX INFO: renamed from: I2.Z$i */
    /* JADX INFO: compiled from: TrackingProtectionClientHelloViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class i extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Integer f4262i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(Integer num) {
            super(0);
            this.f4262i = num;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            if (Intrinsics3.m34262b(TrackingProtectionClientHelloViewModel.this.lastClientHelloSplitFragmentSizeByUser, this.f4262i)) {
                return;
            }
            TrackingProtectionClientHelloViewModel.this.lastClientHelloSplitFragmentSizeByUser = this.f4262i;
        }
    }

    public TrackingProtectionClientHelloViewModel(PlusManager plusManager, FilteringManager filteringManager, Threading threading) {
        Intrinsics3.m34267g(plusManager, "plusManager");
        Intrinsics3.m34267g(filteringManager, "filteringManager");
        Intrinsics3.m34267g(threading, "threading");
        this.plusManager = plusManager;
        this.filteringManager = filteringManager;
        this.configurationLiveData = new RealTimeLiveData<>();
        this.configurationHolder = new OptionalHolder<>(null, 1, null);
        this.singleThread = threading.mo34954b("client-hello-view-model");
    }

    /* JADX INFO: renamed from: e */
    public final void m5348e() {
        this.singleThread.mo34931d(new c());
    }

    /* JADX INFO: renamed from: f */
    public final RealTimeLiveData<OptionalHolder<b>> m5349f() {
        return this.configurationLiveData;
    }

    /* JADX INFO: renamed from: g */
    public final void m5350g() {
        this.singleThread.mo34931d(new d());
    }

    /* JADX INFO: renamed from: h */
    public final void m5351h() {
        boolean zM7806a = PlusStateExtensions.m7806a(PlusManager.b.m7019a(this.plusManager, PlusManager.a.C10938a.f5926a, null, 2, null));
        boolean zMo16485I2 = this.filteringManager.mo16485I2();
        boolean zMo16536g1 = this.filteringManager.mo16536g1();
        boolean zMo16519b0 = this.filteringManager.mo16519b0();
        this.configurationHolder.m1367e(new b(zM7806a, zMo16485I2, zMo16536g1, zMo16519b0, this.filteringManager.mo16566p1(), this.filteringManager.mo16559m1(), ViewColorStrategyExtensions.m13529j(zMo16485I2 && zMo16536g1 && zMo16519b0), new Range(1, 1500)));
        this.configurationLiveData.postValue(this.configurationHolder);
    }

    /* JADX INFO: renamed from: i */
    public final void m5352i(boolean value) {
        this.singleThread.mo34931d(new e(value));
    }

    /* JADX INFO: renamed from: j */
    public final void m5353j(ClientHelloSplitStrategy value) {
        this.singleThread.mo34931d(new f(value));
    }

    /* JADX INFO: renamed from: k */
    public final void m5354k(boolean value) {
        this.singleThread.mo34931d(new g(value));
    }

    /* JADX INFO: renamed from: l */
    public final void m5355l(boolean stealthModeEnabled) {
        this.singleThread.mo34931d(new h(stealthModeEnabled));
    }

    /* JADX INFO: renamed from: m */
    public final void m5356m(Integer value) {
        this.singleThread.mo34931d(new i(value));
    }
}
