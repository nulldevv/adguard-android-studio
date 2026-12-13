package p153P2;

import androidx.core.app.NotificationCompat;
import androidx.p562lifecycle.ViewModel;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import com.adguard.android.storage.DnsBootstrapUpstreamsType;
import com.adguard.android.storage.RoutingMode;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p026C5.OptionalHolder;
import p139N8.Strings2;
import p139N8.StringsJVM;
import p235X4.ColorStrategy;
import p235X4.ViewColorStrategyExtensions;
import p241Y0.ProtectionSettingsManager;
import p323e7.NoWhenBranchMatchedException;
import p323e7.Unit;
import p343g5.RealTimeLiveData;
import p407m3.Bus;
import p407m3.SerialWorkExecutor;
import p407m3.Threading;
import p440p3.Subscription2;
import p488t7.InterfaceC10177a;
import p517w3.PrivateDnsConflict;
import p517w3.PrivateDnsConflict2;
import p517w3.PrivateDnsConflictManager;
import p534y.DnsFilteringManager;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.FunctionReferenceImpl;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: P2.b, reason: use source file name */
/* JADX INFO: compiled from: LowLevelPreferencesBootstrapUpstreamsViewModel.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0001)B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0010H\u0014¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\u0010¢\u0006\u0004\b\u0015\u0010\u0014J\u0015\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u001b\u0010\u001d\u001a\u00020\u00102\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010 \u001a\u00020\u00102\b\u0010\u001f\u001a\u0004\u0018\u00010\u001b¢\u0006\u0004\b \u0010!J\r\u0010\"\u001a\u00020\u0010¢\u0006\u0004\b\"\u0010\u0014J\u001b\u0010%\u001a\u00020\u00102\n\b\u0002\u0010$\u001a\u0004\u0018\u00010#H\u0002¢\u0006\u0004\b%\u0010&R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010-R#\u00104\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002000/0.8\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b1\u00103R\u001a\u00106\u001a\b\u0012\u0004\u0012\u0002000/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u00105R\u0014\u00109\u001a\u0002078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u00108R$\u0010>\u001a\u0012\u0012\u0004\u0012\u00020;0:j\b\u0012\u0004\u0012\u00020;`<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010=¨\u0006?"}, m34209d2 = {"LP2/b;", "Landroidx/lifecycle/ViewModel;", "Ly/c;", "dnsFilteringManager", "Lw3/f;", "privateDnsConflictManager", "LY0/c;", "protectionSettingsManager", "Lm3/e;", "bus", "Lm3/N;", "threading", "<init>", "(Ly/c;Lw3/f;LY0/c;Lm3/e;Lm3/N;)V", "Lw3/e;", NotificationCompat.CATEGORY_EVENT, "Le7/E;", "f", "(Lw3/e;)V", "onCleared", "()V", "g", "Lcom/adguard/android/storage/DnsBootstrapUpstreamsType;", "dnsBootstrapUpstreamsType", "l", "(Lcom/adguard/android/storage/DnsBootstrapUpstreamsType;)V", "", "", "upstreams", "k", "(Ljava/util/List;)V", "rawUpstreams", "j", "(Ljava/lang/String;)V", DateTokenConverter.CONVERTER_KEY, "Lw3/c;", "privateDnsState", "h", "(Lw3/c;)V", "a", "Ly/c;", "b", "Lw3/f;", "c", "LY0/c;", "Lm3/e;", "Lg5/l;", "LC5/b;", "LP2/b$b;", "e", "Lg5/l;", "()Lg5/l;", "configurationLiveData", "LC5/b;", "configurationHolder", "Lm3/L;", "Lm3/L;", "singleThread", "Ljava/util/ArrayList;", "Lp3/a;", "Lkotlin/collections/ArrayList;", "Ljava/util/ArrayList;", "subscriptions", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class LowLevelPreferencesBootstrapUpstreamsViewModel extends ViewModel {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final DnsFilteringManager dnsFilteringManager;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final PrivateDnsConflictManager privateDnsConflictManager;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final ProtectionSettingsManager protectionSettingsManager;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final Bus bus;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final RealTimeLiveData<OptionalHolder<Configuration>> configurationLiveData;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final OptionalHolder<Configuration> configurationHolder;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final SerialWorkExecutor singleThread;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final ArrayList<Subscription2> subscriptions;

    /* JADX INFO: renamed from: P2.b$a */
    /* JADX INFO: compiled from: LowLevelPreferencesBootstrapUpstreamsViewModel.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class a extends FunctionReferenceImpl implements Function1<PrivateDnsConflict2, Unit> {
        public a(Object obj) {
            super(1, obj, LowLevelPreferencesBootstrapUpstreamsViewModel.class, "onPrivateDnsConflict", "onPrivateDnsConflict(Lcom/adguard/mobile/multikit/common/dns/privatedns/PrivateDnsConflictEvent;)V", 0);
        }

        /* JADX INFO: renamed from: b */
        public final void m9472b(PrivateDnsConflict2 p10) {
            Intrinsics3.m34267g(p10, "p0");
            ((LowLevelPreferencesBootstrapUpstreamsViewModel) this.receiver).m9463f(p10);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(PrivateDnsConflict2 privateDnsConflict2) {
            m9472b(privateDnsConflict2);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: P2.b$b, reason: from toString */
    /* JADX INFO: compiled from: LowLevelPreferencesBootstrapUpstreamsViewModel.kt */
    @Metadata(m34208d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0014\b\u0086\b\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\u0007\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0015\u001a\u00020\u00072\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001e\u0010 R\u0017\u0010\t\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001f\u001a\u0004\b!\u0010 R\u0017\u0010\n\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b!\u0010\u001f\u001a\u0004\b\"\u0010 R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b\u0017\u0010$¨\u0006%"}, m34209d2 = {"LP2/b$b;", "", "Lcom/adguard/android/storage/DnsBootstrapUpstreamsType;", "dnsBootstrapUpstreamsType", "", "", "dnsUpstreams", "", "dnsProtectionEnabled", "manualProxyEnabled", "privateDnsEnabled", "LX4/a;", "colorStrategy", "<init>", "(Lcom/adguard/android/storage/DnsBootstrapUpstreamsType;Ljava/util/List;ZZZLX4/a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Lcom/adguard/android/storage/DnsBootstrapUpstreamsType;", "b", "()Lcom/adguard/android/storage/DnsBootstrapUpstreamsType;", "Ljava/util/List;", DateTokenConverter.CONVERTER_KEY, "()Ljava/util/List;", "c", "Z", "()Z", "e", "f", "LX4/a;", "()LX4/a;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class Configuration {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final DnsBootstrapUpstreamsType dnsBootstrapUpstreamsType;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final List<String> dnsUpstreams;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public final boolean dnsProtectionEnabled;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        public final boolean manualProxyEnabled;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
        public final boolean privateDnsEnabled;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
        public final ColorStrategy colorStrategy;

        public Configuration(DnsBootstrapUpstreamsType dnsBootstrapUpstreamsType, List<String> dnsUpstreams, boolean z9, boolean z10, boolean z11, ColorStrategy colorStrategy) {
            Intrinsics3.m34267g(dnsBootstrapUpstreamsType, "dnsBootstrapUpstreamsType");
            Intrinsics3.m34267g(dnsUpstreams, "dnsUpstreams");
            Intrinsics3.m34267g(colorStrategy, "colorStrategy");
            this.dnsBootstrapUpstreamsType = dnsBootstrapUpstreamsType;
            this.dnsUpstreams = dnsUpstreams;
            this.dnsProtectionEnabled = z9;
            this.manualProxyEnabled = z10;
            this.privateDnsEnabled = z11;
            this.colorStrategy = colorStrategy;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final ColorStrategy getColorStrategy() {
            return this.colorStrategy;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final DnsBootstrapUpstreamsType getDnsBootstrapUpstreamsType() {
            return this.dnsBootstrapUpstreamsType;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final boolean getDnsProtectionEnabled() {
            return this.dnsProtectionEnabled;
        }

        /* JADX INFO: renamed from: d */
        public final List<String> m9476d() {
            return this.dnsUpstreams;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final boolean getManualProxyEnabled() {
            return this.manualProxyEnabled;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Configuration)) {
                return false;
            }
            Configuration configuration = (Configuration) other;
            return this.dnsBootstrapUpstreamsType == configuration.dnsBootstrapUpstreamsType && Intrinsics3.m34262b(this.dnsUpstreams, configuration.dnsUpstreams) && this.dnsProtectionEnabled == configuration.dnsProtectionEnabled && this.manualProxyEnabled == configuration.manualProxyEnabled && this.privateDnsEnabled == configuration.privateDnsEnabled && this.colorStrategy == configuration.colorStrategy;
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final boolean getPrivateDnsEnabled() {
            return this.privateDnsEnabled;
        }

        public int hashCode() {
            return (((((((((this.dnsBootstrapUpstreamsType.hashCode() * 31) + this.dnsUpstreams.hashCode()) * 31) + Boolean.hashCode(this.dnsProtectionEnabled)) * 31) + Boolean.hashCode(this.manualProxyEnabled)) * 31) + Boolean.hashCode(this.privateDnsEnabled)) * 31) + this.colorStrategy.hashCode();
        }

        public String toString() {
            return "Configuration(dnsBootstrapUpstreamsType=" + this.dnsBootstrapUpstreamsType + ", dnsUpstreams=" + this.dnsUpstreams + ", dnsProtectionEnabled=" + this.dnsProtectionEnabled + ", manualProxyEnabled=" + this.manualProxyEnabled + ", privateDnsEnabled=" + this.privateDnsEnabled + ", colorStrategy=" + this.colorStrategy + ")";
        }
    }

    /* JADX INFO: renamed from: P2.b$c */
    /* JADX INFO: compiled from: LowLevelPreferencesBootstrapUpstreamsViewModel.kt */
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
            LowLevelPreferencesBootstrapUpstreamsViewModel.this.dnsFilteringManager.mo40053L6(true);
            LowLevelPreferencesBootstrapUpstreamsViewModel.m9464i(LowLevelPreferencesBootstrapUpstreamsViewModel.this, null, 1, null);
        }
    }

    /* JADX INFO: renamed from: P2.b$d */
    /* JADX INFO: compiled from: LowLevelPreferencesBootstrapUpstreamsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class d extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ PrivateDnsConflict2 f8203i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(PrivateDnsConflict2 privateDnsConflict2) {
            super(0);
            this.f8203i = privateDnsConflict2;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            LowLevelPreferencesBootstrapUpstreamsViewModel.this.m9468h(this.f8203i.getConflict());
        }
    }

    /* JADX INFO: renamed from: P2.b$e */
    /* JADX INFO: compiled from: LowLevelPreferencesBootstrapUpstreamsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class e extends Lambda implements InterfaceC10177a<Unit> {
        public e() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            LowLevelPreferencesBootstrapUpstreamsViewModel.m9464i(LowLevelPreferencesBootstrapUpstreamsViewModel.this, null, 1, null);
        }
    }

    /* JADX INFO: renamed from: P2.b$f */
    /* JADX INFO: compiled from: LowLevelPreferencesBootstrapUpstreamsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class f extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f8205e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ LowLevelPreferencesBootstrapUpstreamsViewModel f8206i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(String str, LowLevelPreferencesBootstrapUpstreamsViewModel lowLevelPreferencesBootstrapUpstreamsViewModel) {
            super(0);
            this.f8205e = str;
            this.f8206i = lowLevelPreferencesBootstrapUpstreamsViewModel;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            List<String> listM9002D0;
            boolean z9;
            String str = this.f8205e;
            if (str == null || (listM9002D0 = Strings2.m9002D0(str, new String[]{"\n"}, false, 0, 6, null)) == null) {
                return;
            }
            if (!listM9002D0.isEmpty() && !listM9002D0.isEmpty()) {
                Iterator<T> it = listM9002D0.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        z9 = true;
                        break;
                    } else if (!StringsJVM.m8997y((String) it.next())) {
                        z9 = false;
                        break;
                    }
                }
            } else {
                z9 = true;
                break;
            }
            if (this.f8206i.dnsFilteringManager.mo40023A0() == DnsBootstrapUpstreamsType.CustomDns && z9) {
                this.f8206i.dnsFilteringManager.mo40101i1(DnsBootstrapUpstreamsType.Automatic);
            }
            this.f8206i.dnsFilteringManager.mo40130r9(listM9002D0);
        }
    }

    /* JADX INFO: renamed from: P2.b$g */
    /* JADX INFO: compiled from: LowLevelPreferencesBootstrapUpstreamsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class g extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ List<String> f8208i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(List<String> list) {
            super(0);
            this.f8208i = list;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            LowLevelPreferencesBootstrapUpstreamsViewModel.this.dnsFilteringManager.mo40130r9(this.f8208i);
        }
    }

    /* JADX INFO: renamed from: P2.b$h */
    /* JADX INFO: compiled from: LowLevelPreferencesBootstrapUpstreamsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class h extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ DnsBootstrapUpstreamsType f8210i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(DnsBootstrapUpstreamsType dnsBootstrapUpstreamsType) {
            super(0);
            this.f8210i = dnsBootstrapUpstreamsType;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            LowLevelPreferencesBootstrapUpstreamsViewModel.this.dnsFilteringManager.mo40101i1(this.f8210i);
            LowLevelPreferencesBootstrapUpstreamsViewModel.m9464i(LowLevelPreferencesBootstrapUpstreamsViewModel.this, null, 1, null);
        }
    }

    public LowLevelPreferencesBootstrapUpstreamsViewModel(DnsFilteringManager dnsFilteringManager, PrivateDnsConflictManager privateDnsConflictManager, ProtectionSettingsManager protectionSettingsManager, Bus bus, Threading threading) {
        Intrinsics3.m34267g(dnsFilteringManager, "dnsFilteringManager");
        Intrinsics3.m34267g(privateDnsConflictManager, "privateDnsConflictManager");
        Intrinsics3.m34267g(protectionSettingsManager, "protectionSettingsManager");
        Intrinsics3.m34267g(bus, "bus");
        Intrinsics3.m34267g(threading, "threading");
        this.dnsFilteringManager = dnsFilteringManager;
        this.privateDnsConflictManager = privateDnsConflictManager;
        this.protectionSettingsManager = protectionSettingsManager;
        this.bus = bus;
        this.configurationLiveData = new RealTimeLiveData<>();
        this.configurationHolder = new OptionalHolder<>(null, 1, null);
        this.singleThread = threading.mo34954b("low-level-settings-bootstrap-upstreams");
        ArrayList<Subscription2> arrayList = new ArrayList<>();
        this.subscriptions = arrayList;
        arrayList.add(bus.mo35002b(Reflection.m34216b(PrivateDnsConflict2.class), false, false, true, new a(this)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public final void m9463f(PrivateDnsConflict2 event) {
        this.singleThread.mo34931d(new d(event));
    }

    /* JADX INFO: renamed from: i */
    public static /* synthetic */ void m9464i(LowLevelPreferencesBootstrapUpstreamsViewModel lowLevelPreferencesBootstrapUpstreamsViewModel, PrivateDnsConflict privateDnsConflict, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            privateDnsConflict = null;
        }
        lowLevelPreferencesBootstrapUpstreamsViewModel.m9468h(privateDnsConflict);
    }

    /* JADX INFO: renamed from: d */
    public final void m9465d() {
        this.singleThread.mo34931d(new c());
    }

    /* JADX INFO: renamed from: e */
    public final RealTimeLiveData<OptionalHolder<Configuration>> m9466e() {
        return this.configurationLiveData;
    }

    /* JADX INFO: renamed from: g */
    public final void m9467g() {
        this.singleThread.mo34931d(new e());
    }

    /* JADX INFO: renamed from: h */
    public final void m9468h(PrivateDnsConflict privateDnsState) {
        boolean z9;
        boolean z10 = false;
        boolean z11 = this.protectionSettingsManager.mo13726w3() == RoutingMode.ManualProxy;
        boolean zMo40089d2 = this.dnsFilteringManager.mo40089d2();
        if (privateDnsState == null) {
            privateDnsState = PrivateDnsConflictManager.a.m39504a(this.privateDnsConflictManager, false, 1, null);
        }
        if (privateDnsState instanceof PrivateDnsConflict.None) {
            z9 = false;
        } else {
            if (!(privateDnsState instanceof PrivateDnsConflict.Detected)) {
                throw new NoWhenBranchMatchedException();
            }
            z9 = true;
        }
        DnsBootstrapUpstreamsType dnsBootstrapUpstreamsTypeMo40023A0 = this.dnsFilteringManager.mo40023A0();
        List<String> listMo40049L = this.dnsFilteringManager.mo40049L();
        if (zMo40089d2 && !z9 && !z11) {
            z10 = true;
        }
        this.configurationHolder.m1367e(new Configuration(dnsBootstrapUpstreamsTypeMo40023A0, listMo40049L, zMo40089d2, z11, z9, ViewColorStrategyExtensions.m13529j(z10)));
        this.configurationLiveData.postValue(this.configurationHolder);
    }

    /* JADX INFO: renamed from: j */
    public final void m9469j(String rawUpstreams) {
        this.singleThread.mo34931d(new f(rawUpstreams, this));
    }

    /* JADX INFO: renamed from: k */
    public final void m9470k(List<String> upstreams) {
        Intrinsics3.m34267g(upstreams, "upstreams");
        this.singleThread.mo34931d(new g(upstreams));
    }

    /* JADX INFO: renamed from: l */
    public final void m9471l(DnsBootstrapUpstreamsType dnsBootstrapUpstreamsType) {
        Intrinsics3.m34267g(dnsBootstrapUpstreamsType, "dnsBootstrapUpstreamsType");
        this.singleThread.mo34931d(new h(dnsBootstrapUpstreamsType));
    }

    @Override // androidx.p562lifecycle.ViewModel
    public void onCleared() {
        super.onCleared();
        Bus.a.m35008c(this.bus, this.subscriptions, false, 2, null);
    }
}
