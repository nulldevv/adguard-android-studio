package p183S2;

import androidx.p562lifecycle.ViewModel;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.corelibs.proxy.ProxyUtils;
import p026C5.OptionalHolder;
import p081I0.OutboundProxy;
import p081I0.OutboundProxyManager;
import p235X4.ColorStrategy;
import p235X4.ViewColorStrategyExtensions;
import p323e7.NoWhenBranchMatchedException;
import p323e7.Unit;
import p343g5.RealTimeLiveData;
import p407m3.SerialWorkExecutor;
import p407m3.Threading;
import p407m3.WorkExecutor2;
import p411m7.EnumEntries;
import p411m7.EnumEntries2;
import p488t7.InterfaceC10177a;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: S2.f, reason: use source file name */
/* JADX INFO: compiled from: ProxyServerEditViewModel.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0002\u001f#B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\r\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000f\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\u000b¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\b¢\u0006\u0004\b\u0011\u0010\nJ\u0017\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u0014¢\u0006\u0004\b\u0018\u0010\u0019J\u001d\u0010\u001b\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u001a\u001a\u00020\u000b¢\u0006\u0004\b\u001b\u0010\u001cJ\u0015\u0010\u001d\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u001d\u0010'\u001a\b\u0012\u0004\u0012\u00020\"0!8\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R#\u0010+\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020)0(0!8\u0006¢\u0006\f\n\u0004\b\u0018\u0010$\u001a\u0004\b*\u0010&R\u001a\u0010-\u001a\b\u0012\u0004\u0012\u00020)0(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010,R\u0014\u00100\u001a\u00020.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010/¨\u00061"}, m34209d2 = {"LS2/f;", "Landroidx/lifecycle/ViewModel;", "LI0/d;", "outboundProxyManager", "Lm3/N;", "threading", "<init>", "(LI0/d;Lm3/N;)V", "Le7/E;", IntegerTokenConverter.CONVERTER_KEY, "()V", "", DateTokenConverter.CONVERTER_KEY, "()Z", "enabled", "l", "(Z)V", "h", "", "id", "LI0/c;", "g", "(I)LI0/c;", "outboundProxy", "c", "(LI0/c;)V", "select", "k", "(LI0/c;Z)V", "j", "(I)V", "a", "LI0/d;", "Lg5/l;", "LS2/f$b;", "b", "Lg5/l;", "e", "()Lg5/l;", "checkConnectionResultLiveData", "LC5/b;", "LS2/f$a;", "f", "configurationLiveData", "LC5/b;", "configurationHolder", "Lm3/L;", "Lm3/L;", "singleThread", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class ProxyServerEditViewModel extends ViewModel {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final OutboundProxyManager outboundProxyManager;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final RealTimeLiveData<b> checkConnectionResultLiveData;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final RealTimeLiveData<OptionalHolder<Configuration>> configurationLiveData;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final OptionalHolder<Configuration> configurationHolder;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final SerialWorkExecutor singleThread;

    /* JADX INFO: renamed from: S2.f$a, reason: from toString */
    /* JADX INFO: compiled from: ProxyServerEditViewModel.kt */
    @Metadata(m34208d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u000f\u001a\u00020\u00022\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0015\u001a\u0004\b\u0011\u0010\u0016¨\u0006\u0017"}, m34209d2 = {"LS2/f$a;", "", "", "outboundProxyEnabled", "LX4/a;", "colorStrategy", "<init>", "(ZLX4/a;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Z", "b", "()Z", "LX4/a;", "()LX4/a;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class Configuration {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final boolean outboundProxyEnabled;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final ColorStrategy colorStrategy;

        public Configuration(boolean z9, ColorStrategy colorStrategy) {
            Intrinsics3.m34267g(colorStrategy, "colorStrategy");
            this.outboundProxyEnabled = z9;
            this.colorStrategy = colorStrategy;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final ColorStrategy getColorStrategy() {
            return this.colorStrategy;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final boolean getOutboundProxyEnabled() {
            return this.outboundProxyEnabled;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Configuration)) {
                return false;
            }
            Configuration configuration = (Configuration) other;
            return this.outboundProxyEnabled == configuration.outboundProxyEnabled && this.colorStrategy == configuration.colorStrategy;
        }

        public int hashCode() {
            return (Boolean.hashCode(this.outboundProxyEnabled) * 31) + this.colorStrategy.hashCode();
        }

        public String toString() {
            return "Configuration(outboundProxyEnabled=" + this.outboundProxyEnabled + ", colorStrategy=" + this.colorStrategy + ")";
        }
    }

    /* JADX INFO: renamed from: S2.f$b */
    /* JADX INFO: compiled from: ProxyServerEditViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006"}, m34209d2 = {"LS2/f$b;", "", "a", "b", "LS2/f$b$a;", "LS2/f$b$b;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public interface b {

        /* JADX INFO: renamed from: S2.f$b$a */
        /* JADX INFO: compiled from: ProxyServerEditViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m34209d2 = {"LS2/f$b$a;", "LS2/f$b;", "<init>", "()V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class a implements b {

            /* JADX INFO: renamed from: a */
            public static final a f9105a = new a();
        }

        /* JADX INFO: renamed from: S2.f$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ProxyServerEditViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0006B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, m34209d2 = {"LS2/f$b$b;", "LS2/f$b;", "LS2/f$b$b$a;", "cause", "<init>", "(LS2/f$b$b$a;)V", "a", "LS2/f$b$b$a;", "()LS2/f$b$b$a;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class C10972b implements b {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            public final a cause;

            /* JADX INFO: renamed from: S2.f$b$b$a */
            /* JADX INFO: compiled from: ProxyServerEditViewModel.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m34209d2 = {"LS2/f$b$b$a;", "", "<init>", "(Ljava/lang/String;I)V", "TcpFailed", "UdpFailed", "SomethingWentWrong", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
            public enum a {
                TcpFailed,
                UdpFailed,
                SomethingWentWrong;

                private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m35125a(values());

                public static EnumEntries<a> getEntries() {
                    return $ENTRIES;
                }
            }

            public C10972b(a cause) {
                Intrinsics3.m34267g(cause, "cause");
                this.cause = cause;
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final a getCause() {
                return this.cause;
            }
        }
    }

    /* JADX INFO: renamed from: S2.f$c */
    /* JADX INFO: compiled from: ProxyServerEditViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class c extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ OutboundProxy f9108i;

        /* JADX INFO: renamed from: S2.f$c$a */
        /* JADX INFO: compiled from: ProxyServerEditViewModel.kt */
        @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public /* synthetic */ class a {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f9109a;

            static {
                int[] iArr = new int[ProxyUtils.TestProxyStatus.values().length];
                try {
                    iArr[ProxyUtils.TestProxyStatus.SUCCESS.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[ProxyUtils.TestProxyStatus.UDP_FAILED.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[ProxyUtils.TestProxyStatus.TCP_FAILED.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                f9109a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(OutboundProxy outboundProxy) {
            super(0);
            this.f9108i = outboundProxy;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            b c10972b;
            ProxyUtils.TestProxyStatus testProxyStatusMo4569P4 = ProxyServerEditViewModel.this.outboundProxyManager.mo4569P4(this.f9108i);
            int i10 = testProxyStatusMo4569P4 == null ? -1 : a.f9109a[testProxyStatusMo4569P4.ordinal()];
            if (i10 == -1) {
                c10972b = new b.C10972b(b.C10972b.a.SomethingWentWrong);
            } else if (i10 == 1) {
                c10972b = b.a.f9105a;
            } else if (i10 == 2) {
                c10972b = new b.C10972b(b.C10972b.a.UdpFailed);
            } else {
                if (i10 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                c10972b = new b.C10972b(b.C10972b.a.TcpFailed);
            }
            ProxyServerEditViewModel.this.m10659e().postValue(c10972b);
        }
    }

    /* JADX INFO: renamed from: S2.f$d */
    /* JADX INFO: compiled from: ProxyServerEditViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class d extends Lambda implements InterfaceC10177a<Boolean> {
        public d() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Boolean invoke() {
            return Boolean.valueOf(ProxyServerEditViewModel.this.outboundProxyManager.mo4580k());
        }
    }

    /* JADX INFO: renamed from: S2.f$e */
    /* JADX INFO: compiled from: ProxyServerEditViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LC5/b;", "LI0/c;", "a", "()LC5/b;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class e extends Lambda implements InterfaceC10177a<OptionalHolder<OutboundProxy>> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ int f9112i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(int i10) {
            super(0);
            this.f9112i = i10;
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final OptionalHolder<OutboundProxy> invoke() {
            return new OptionalHolder<>(ProxyServerEditViewModel.this.outboundProxyManager.mo4567N7(this.f9112i));
        }
    }

    /* JADX INFO: renamed from: S2.f$f */
    /* JADX INFO: compiled from: ProxyServerEditViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class f extends Lambda implements InterfaceC10177a<Unit> {
        public f() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ProxyServerEditViewModel.this.m10656i();
        }
    }

    /* JADX INFO: renamed from: S2.f$g */
    /* JADX INFO: compiled from: ProxyServerEditViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class g extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ int f9115i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(int i10) {
            super(0);
            this.f9115i = i10;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ProxyServerEditViewModel.this.outboundProxyManager.mo4582n9(this.f9115i);
        }
    }

    /* JADX INFO: renamed from: S2.f$h */
    /* JADX INFO: compiled from: ProxyServerEditViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class h extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ OutboundProxy f9117i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ boolean f9118j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(OutboundProxy outboundProxy, boolean z9) {
            super(0);
            this.f9117i = outboundProxy;
            this.f9118j = z9;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ProxyServerEditViewModel.this.outboundProxyManager.mo4562E7(this.f9117i, this.f9118j);
        }
    }

    /* JADX INFO: renamed from: S2.f$i */
    /* JADX INFO: compiled from: ProxyServerEditViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class i extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ boolean f9120i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(boolean z9) {
            super(0);
            this.f9120i = z9;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ProxyServerEditViewModel.this.outboundProxyManager.mo4584s8(this.f9120i);
            ProxyServerEditViewModel.this.m10656i();
        }
    }

    public ProxyServerEditViewModel(OutboundProxyManager outboundProxyManager, Threading threading) {
        Intrinsics3.m34267g(outboundProxyManager, "outboundProxyManager");
        Intrinsics3.m34267g(threading, "threading");
        this.outboundProxyManager = outboundProxyManager;
        this.checkConnectionResultLiveData = new RealTimeLiveData<>();
        this.configurationLiveData = new RealTimeLiveData<>();
        this.configurationHolder = new OptionalHolder<>(null, 1, null);
        this.singleThread = threading.mo34954b("proxy-server-vm");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public final void m10656i() {
        boolean zMo4575f0 = this.outboundProxyManager.mo4575f0();
        this.configurationHolder.m1367e(new Configuration(zMo4575f0, ViewColorStrategyExtensions.m13529j(zMo4575f0)));
        this.configurationLiveData.postValue(this.configurationHolder);
    }

    /* JADX INFO: renamed from: c */
    public final void m10657c(OutboundProxy outboundProxy) {
        Intrinsics3.m34267g(outboundProxy, "outboundProxy");
        this.singleThread.mo34931d(new c(outboundProxy));
    }

    /* JADX INFO: renamed from: d */
    public final boolean m10658d() {
        return ((Boolean) WorkExecutor2.m34992a(this.singleThread, new d()).m35048c()).booleanValue();
    }

    /* JADX INFO: renamed from: e */
    public final RealTimeLiveData<b> m10659e() {
        return this.checkConnectionResultLiveData;
    }

    /* JADX INFO: renamed from: f */
    public final RealTimeLiveData<OptionalHolder<Configuration>> m10660f() {
        return this.configurationLiveData;
    }

    /* JADX INFO: renamed from: g */
    public final OutboundProxy m10661g(int id) {
        return (OutboundProxy) ((OptionalHolder) this.singleThread.mo34949b(new e(id))).m1363a();
    }

    /* JADX INFO: renamed from: h */
    public final void m10662h() {
        this.singleThread.mo34931d(new f());
    }

    /* JADX INFO: renamed from: j */
    public final void m10663j(int id) {
        this.singleThread.mo34931d(new g(id));
    }

    /* JADX INFO: renamed from: k */
    public final void m10664k(OutboundProxy outboundProxy, boolean select) {
        Intrinsics3.m34267g(outboundProxy, "outboundProxy");
        WorkExecutor2.m34992a(this.singleThread, new h(outboundProxy, select)).m35048c();
    }

    /* JADX INFO: renamed from: l */
    public final void m10665l(boolean enabled) {
        this.singleThread.mo34931d(new i(enabled));
    }
}
