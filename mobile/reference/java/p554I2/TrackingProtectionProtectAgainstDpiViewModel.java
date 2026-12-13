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

/* JADX INFO: renamed from: I2.a0, reason: use source file name */
/* JADX INFO: compiled from: TrackingProtectionProtectAgainstDpiViewModel.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \r2\u00020\u0001:\u0002\u001d\u001fB\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\n¢\u0006\u0004\b\r\u0010\fJ\u0015\u0010\u0010\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u000e¢\u0006\u0004\b\u0013\u0010\u0011J\u0015\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u000e¢\u0006\u0004\b\u0014\u0010\u0011J\u0015\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u000e¢\u0006\u0004\b\u0015\u0010\u0011J\u0017\u0010\u0017\u001a\u00020\n2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u0019\u001a\u00020\n¢\u0006\u0004\b\u0019\u0010\fJ\u0015\u0010\u001a\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u000e¢\u0006\u0004\b\u001a\u0010\u0011J\u0015\u0010\u001b\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u000e¢\u0006\u0004\b\u001b\u0010\u0011J\u0017\u0010\u001c\u001a\u00020\n2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u001c\u0010\u0018R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R#\u0010(\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020#0\"0!8\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u001a\u0010+\u001a\b\u0012\u0004\u0012\u00020#0\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0014\u0010.\u001a\u00020,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010-R\u0018\u00100\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010/¨\u00061"}, m34209d2 = {"LI2/a0;", "Landroidx/lifecycle/ViewModel;", "LK0/a;", "plusManager", "Lcom/adguard/android/management/filtering/a;", "filteringManager", "Lm3/N;", "threading", "<init>", "(LK0/a;Lcom/adguard/android/management/filtering/a;Lm3/N;)V", "Le7/E;", "h", "()V", "g", "", "stealthModeEnabled", "o", "(Z)V", "value", "m", IntegerTokenConverter.CONVERTER_KEY, "k", "", "p", "(Ljava/lang/Integer;)V", "e", "j", "l", "n", "a", "LK0/a;", "b", "Lcom/adguard/android/management/filtering/a;", "Lg5/l;", "LC5/b;", "LI2/a0$b;", "c", "Lg5/l;", "f", "()Lg5/l;", "configurationLiveData", DateTokenConverter.CONVERTER_KEY, "LC5/b;", "configurationHolder", "Lm3/L;", "Lm3/L;", "singleThread", "Ljava/lang/Integer;", "lastHttpSplitFragmentSizeByUser", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class TrackingProtectionProtectAgainstDpiViewModel extends ViewModel {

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
    public Integer lastHttpSplitFragmentSizeByUser;

    /* JADX INFO: renamed from: I2.a0$b */
    /* JADX INFO: compiled from: TrackingProtectionProtectAgainstDpiViewModel.kt */
    @Metadata(m34208d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001b\u0018\u00002\u00020\u0001Bu\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\u0002\u0012\u0006\u0010\f\u001a\u00020\u0007\u0012\u0006\u0010\r\u001a\u00020\u0007\u0012\u0006\u0010\u000e\u001a\u00020\u0002\u0012\u0006\u0010\u000f\u001a\u00020\u0002\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00070\u0012¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0017\u001a\u0004\b\u001b\u0010\u0019R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0017\u001a\u0004\b\u001d\u0010\u0019R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0017\u001a\u0004\b\u0016\u0010\u0019R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001a\u0010 R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b\u001c\u0010#R\u0017\u0010\u000b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b$\u0010\u0017\u001a\u0004\b!\u0010\u0019R\u0017\u0010\f\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b%\u0010\u001f\u001a\u0004\b$\u0010 R\u0017\u0010\r\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b&\u0010\u001f\u001a\u0004\b'\u0010 R\u0017\u0010\u000e\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0017\u001a\u0004\b\u001e\u0010\u0019R\u0017\u0010\u000f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b(\u0010\u0017\u001a\u0004\b%\u0010\u0019R\u0017\u0010\u0011\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b'\u0010)\u001a\u0004\b&\u0010*R\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00070\u00128\u0006¢\u0006\f\n\u0004\b\u001b\u0010+\u001a\u0004\b(\u0010,¨\u0006-"}, m34209d2 = {"LI2/a0$b;", "", "", "fullFunctionalityAvailable", "trackingProtectionEnabled", "protectFromDpi", "clientHelloSplitFragmentEnabled", "", "clientHelloSplitFragmentSize", "Lcom/adguard/android/management/filtering/ClientHelloSplitStrategy;", "clientHelloSplitStrategy", "httpSplitFragmentEnabled", "httpSplitFragmentSize", "splitDelayMs", "httpSpaceJuggling", "increaseFirstPacketSize", "LX4/a;", "protectDpiColorStrategy", "Landroid/util/Range;", "range", "<init>", "(ZZZZILcom/adguard/android/management/filtering/ClientHelloSplitStrategy;ZIIZZLX4/a;Landroid/util/Range;)V", "a", "Z", DateTokenConverter.CONVERTER_KEY, "()Z", "b", "m", "c", "j", "e", "I", "()I", "f", "Lcom/adguard/android/management/filtering/ClientHelloSplitStrategy;", "()Lcom/adguard/android/management/filtering/ClientHelloSplitStrategy;", "g", "h", IntegerTokenConverter.CONVERTER_KEY, "l", "k", "LX4/a;", "()LX4/a;", "Landroid/util/Range;", "()Landroid/util/Range;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class b {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final boolean fullFunctionalityAvailable;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final boolean trackingProtectionEnabled;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public final boolean protectFromDpi;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        public final boolean clientHelloSplitFragmentEnabled;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public final int clientHelloSplitFragmentSize;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        public final ClientHelloSplitStrategy clientHelloSplitStrategy;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final boolean httpSplitFragmentEnabled;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        public final int httpSplitFragmentSize;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        public final int splitDelayMs;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata */
        public final boolean httpSpaceJuggling;

        /* JADX INFO: renamed from: k, reason: from kotlin metadata */
        public final boolean increaseFirstPacketSize;

        /* JADX INFO: renamed from: l, reason: from kotlin metadata */
        public final ColorStrategy protectDpiColorStrategy;

        /* JADX INFO: renamed from: m, reason: from kotlin metadata */
        public final Range<Integer> range;

        public b(boolean z9, boolean z10, boolean z11, boolean z12, int i10, ClientHelloSplitStrategy clientHelloSplitStrategy, boolean z13, int i11, int i12, boolean z14, boolean z15, ColorStrategy protectDpiColorStrategy, Range<Integer> range) {
            Intrinsics3.m34267g(clientHelloSplitStrategy, "clientHelloSplitStrategy");
            Intrinsics3.m34267g(protectDpiColorStrategy, "protectDpiColorStrategy");
            Intrinsics3.m34267g(range, "range");
            this.fullFunctionalityAvailable = z9;
            this.trackingProtectionEnabled = z10;
            this.protectFromDpi = z11;
            this.clientHelloSplitFragmentEnabled = z12;
            this.clientHelloSplitFragmentSize = i10;
            this.clientHelloSplitStrategy = clientHelloSplitStrategy;
            this.httpSplitFragmentEnabled = z13;
            this.httpSplitFragmentSize = i11;
            this.splitDelayMs = i12;
            this.httpSpaceJuggling = z14;
            this.increaseFirstPacketSize = z15;
            this.protectDpiColorStrategy = protectDpiColorStrategy;
            this.range = range;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final boolean getClientHelloSplitFragmentEnabled() {
            return this.clientHelloSplitFragmentEnabled;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final int getClientHelloSplitFragmentSize() {
            return this.clientHelloSplitFragmentSize;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final ClientHelloSplitStrategy getClientHelloSplitStrategy() {
            return this.clientHelloSplitStrategy;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final boolean getFullFunctionalityAvailable() {
            return this.fullFunctionalityAvailable;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final boolean getHttpSpaceJuggling() {
            return this.httpSpaceJuggling;
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final boolean getHttpSplitFragmentEnabled() {
            return this.httpSplitFragmentEnabled;
        }

        /* JADX INFO: renamed from: g, reason: from getter */
        public final int getHttpSplitFragmentSize() {
            return this.httpSplitFragmentSize;
        }

        /* JADX INFO: renamed from: h, reason: from getter */
        public final boolean getIncreaseFirstPacketSize() {
            return this.increaseFirstPacketSize;
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final ColorStrategy getProtectDpiColorStrategy() {
            return this.protectDpiColorStrategy;
        }

        /* JADX INFO: renamed from: j, reason: from getter */
        public final boolean getProtectFromDpi() {
            return this.protectFromDpi;
        }

        /* JADX INFO: renamed from: k */
        public final Range<Integer> m5395k() {
            return this.range;
        }

        /* JADX INFO: renamed from: l, reason: from getter */
        public final int getSplitDelayMs() {
            return this.splitDelayMs;
        }

        /* JADX INFO: renamed from: m, reason: from getter */
        public final boolean getTrackingProtectionEnabled() {
            return this.trackingProtectionEnabled;
        }
    }

    /* JADX INFO: renamed from: I2.a0$c */
    /* JADX INFO: compiled from: TrackingProtectionProtectAgainstDpiViewModel.kt */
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
            Integer num = TrackingProtectionProtectAgainstDpiViewModel.this.lastHttpSplitFragmentSizeByUser;
            if (num != null) {
                int iIntValue = num.intValue();
                TrackingProtectionProtectAgainstDpiViewModel.this.lastHttpSplitFragmentSizeByUser = null;
                if (TrackingProtectionProtectAgainstDpiViewModel.this.filteringManager.mo16496Q0() == iIntValue) {
                    return;
                }
                TrackingProtectionProtectAgainstDpiViewModel.this.filteringManager.mo16571qa(num);
            }
        }
    }

    /* JADX INFO: renamed from: I2.a0$d */
    /* JADX INFO: compiled from: TrackingProtectionProtectAgainstDpiViewModel.kt */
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
            TrackingProtectionProtectAgainstDpiViewModel.this.m5373h();
        }
    }

    /* JADX INFO: renamed from: I2.a0$e */
    /* JADX INFO: compiled from: TrackingProtectionProtectAgainstDpiViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class e extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ boolean f4292i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(boolean z9) {
            super(0);
            this.f4292i = z9;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            if (TrackingProtectionProtectAgainstDpiViewModel.this.filteringManager.mo16519b0() == this.f4292i) {
                return;
            }
            TrackingProtectionProtectAgainstDpiViewModel.this.filteringManager.mo16578sa(this.f4292i);
            TrackingProtectionProtectAgainstDpiViewModel.this.m5373h();
        }
    }

    /* JADX INFO: renamed from: I2.a0$f */
    /* JADX INFO: compiled from: TrackingProtectionProtectAgainstDpiViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class f extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ boolean f4294i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(boolean z9) {
            super(0);
            this.f4294i = z9;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            TrackingProtectionProtectAgainstDpiViewModel.this.filteringManager.mo16542h6(this.f4294i);
        }
    }

    /* JADX INFO: renamed from: I2.a0$g */
    /* JADX INFO: compiled from: TrackingProtectionProtectAgainstDpiViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class g extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ boolean f4296i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(boolean z9) {
            super(0);
            this.f4296i = z9;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            if (TrackingProtectionProtectAgainstDpiViewModel.this.filteringManager.mo16504S0() == this.f4296i) {
                return;
            }
            TrackingProtectionProtectAgainstDpiViewModel.this.filteringManager.mo16499Q5(this.f4296i);
            TrackingProtectionProtectAgainstDpiViewModel.this.m5373h();
        }
    }

    /* JADX INFO: renamed from: I2.a0$h */
    /* JADX INFO: compiled from: TrackingProtectionProtectAgainstDpiViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class h extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ boolean f4298i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(boolean z9) {
            super(0);
            this.f4298i = z9;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            TrackingProtectionProtectAgainstDpiViewModel.this.filteringManager.mo16535f9(this.f4298i);
        }
    }

    /* JADX INFO: renamed from: I2.a0$i */
    /* JADX INFO: compiled from: TrackingProtectionProtectAgainstDpiViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class i extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ boolean f4300i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(boolean z9) {
            super(0);
            this.f4300i = z9;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            TrackingProtectionProtectAgainstDpiViewModel.this.filteringManager.mo16529c9(this.f4300i);
            TrackingProtectionProtectAgainstDpiViewModel.this.m5373h();
        }
    }

    /* JADX INFO: renamed from: I2.a0$j */
    /* JADX INFO: compiled from: TrackingProtectionProtectAgainstDpiViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class j extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Integer f4302i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(Integer num) {
            super(0);
            this.f4302i = num;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            int iMo16562n1 = TrackingProtectionProtectAgainstDpiViewModel.this.filteringManager.mo16562n1();
            Integer num = this.f4302i;
            if (num != null && iMo16562n1 == num.intValue()) {
                return;
            }
            TrackingProtectionProtectAgainstDpiViewModel.this.filteringManager.mo16501Qa(this.f4302i);
        }
    }

    /* JADX INFO: renamed from: I2.a0$k */
    /* JADX INFO: compiled from: TrackingProtectionProtectAgainstDpiViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class k extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ boolean f4304i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(boolean z9) {
            super(0);
            this.f4304i = z9;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            TrackingProtectionProtectAgainstDpiViewModel.this.filteringManager.mo16585ub(this.f4304i);
            TrackingProtectionProtectAgainstDpiViewModel.this.m5373h();
        }
    }

    /* JADX INFO: renamed from: I2.a0$l */
    /* JADX INFO: compiled from: TrackingProtectionProtectAgainstDpiViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class l extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Integer f4306i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(Integer num) {
            super(0);
            this.f4306i = num;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            if (Intrinsics3.m34262b(TrackingProtectionProtectAgainstDpiViewModel.this.lastHttpSplitFragmentSizeByUser, this.f4306i)) {
                return;
            }
            TrackingProtectionProtectAgainstDpiViewModel.this.lastHttpSplitFragmentSizeByUser = this.f4306i;
        }
    }

    public TrackingProtectionProtectAgainstDpiViewModel(PlusManager plusManager, FilteringManager filteringManager, Threading threading) {
        Intrinsics3.m34267g(plusManager, "plusManager");
        Intrinsics3.m34267g(filteringManager, "filteringManager");
        Intrinsics3.m34267g(threading, "threading");
        this.plusManager = plusManager;
        this.filteringManager = filteringManager;
        this.configurationLiveData = new RealTimeLiveData<>();
        this.configurationHolder = new OptionalHolder<>(null, 1, null);
        this.singleThread = threading.mo34954b("protect-against-dpi-view-model");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public final void m5373h() {
        boolean zM7806a = PlusStateExtensions.m7806a(PlusManager.b.m7019a(this.plusManager, PlusManager.a.C10938a.f5926a, null, 2, null));
        boolean zMo16485I2 = this.filteringManager.mo16485I2();
        boolean zMo16536g1 = this.filteringManager.mo16536g1();
        this.configurationHolder.m1367e(new b(zM7806a, zMo16485I2, zMo16536g1, this.filteringManager.mo16519b0(), this.filteringManager.mo16566p1(), this.filteringManager.mo16559m1(), this.filteringManager.mo16504S0(), this.filteringManager.mo16496Q0(), this.filteringManager.mo16562n1(), this.filteringManager.mo16590x0(), this.filteringManager.mo16483H2(), ViewColorStrategyExtensions.m13529j(zMo16485I2 && zMo16536g1), new Range(1, 1500)));
        this.configurationLiveData.postValue(this.configurationHolder);
    }

    /* JADX INFO: renamed from: e */
    public final void m5374e() {
        this.singleThread.mo34931d(new c());
    }

    /* JADX INFO: renamed from: f */
    public final RealTimeLiveData<OptionalHolder<b>> m5375f() {
        return this.configurationLiveData;
    }

    /* JADX INFO: renamed from: g */
    public final void m5376g() {
        this.singleThread.mo34931d(new d());
    }

    /* JADX INFO: renamed from: i */
    public final void m5377i(boolean value) {
        this.singleThread.mo34931d(new e(value));
    }

    /* JADX INFO: renamed from: j */
    public final void m5378j(boolean value) {
        this.singleThread.mo34931d(new f(value));
    }

    /* JADX INFO: renamed from: k */
    public final void m5379k(boolean value) {
        this.singleThread.mo34931d(new g(value));
    }

    /* JADX INFO: renamed from: l */
    public final void m5380l(boolean value) {
        this.singleThread.mo34931d(new h(value));
    }

    /* JADX INFO: renamed from: m */
    public final void m5381m(boolean value) {
        this.singleThread.mo34931d(new i(value));
    }

    /* JADX INFO: renamed from: n */
    public final void m5382n(Integer value) {
        this.singleThread.mo34931d(new j(value));
    }

    /* JADX INFO: renamed from: o */
    public final void m5383o(boolean stealthModeEnabled) {
        this.singleThread.mo34931d(new k(stealthModeEnabled));
    }

    /* JADX INFO: renamed from: p */
    public final void m5384p(Integer value) {
        this.singleThread.mo34931d(new l(value));
    }
}
