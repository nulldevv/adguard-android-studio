package p153P2;

import androidx.core.app.NotificationCompat;
import androidx.p562lifecycle.ViewModel;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.storage.DnsFallbackUpstreamsType;
import com.adguard.android.storage.RoutingMode;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import p026C5.OptionalHolder;
import p074H3.DnsValidator;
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

/* JADX INFO: renamed from: P2.c, reason: use source file name */
/* JADX INFO: compiled from: LowLevelPreferencesFallbackUpstreamsViewModel.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0002+-B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u001b\u0010\u0017\u001a\u00020\u00122\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0012H\u0014¢\u0006\u0004\b\u0019\u0010\u001aJ\r\u0010\u001b\u001a\u00020\u0012¢\u0006\u0004\b\u001b\u0010\u001aJ\u0015\u0010\u001e\u001a\u00020\u00122\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010\"\u001a\u00020\u00122\b\u0010!\u001a\u0004\u0018\u00010 ¢\u0006\u0004\b\"\u0010#J\u0017\u0010$\u001a\u00020\u00122\b\u0010!\u001a\u0004\u0018\u00010 ¢\u0006\u0004\b$\u0010#J\r\u0010%\u001a\u00020\u0012¢\u0006\u0004\b%\u0010\u001aJ\u0019\u0010'\u001a\b\u0012\u0004\u0012\u00020 0&*\u00020 H\u0002¢\u0006\u0004\b'\u0010(R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R#\u0010:\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020504038\u0006¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u00109R#\u0010=\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020;04038\u0006¢\u0006\f\n\u0004\b%\u00107\u001a\u0004\b<\u00109R\u001a\u0010?\u001a\b\u0012\u0004\u0012\u000205048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u0010>R\u001a\u0010@\u001a\b\u0012\u0004\u0012\u00020;048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010>R\u0014\u0010C\u001a\u00020A8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010BR$\u0010H\u001a\u0012\u0012\u0004\u0012\u00020E0Dj\b\u0012\u0004\u0012\u00020E`F8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010G¨\u0006I"}, m34209d2 = {"LP2/c;", "Landroidx/lifecycle/ViewModel;", "Ly/c;", "dnsFilteringManager", "Lw3/f;", "privateDnsConflictManager", "LY0/c;", "protectionSettingsManager", "Lm3/e;", "bus", "LH3/g;", "dnsValidator", "Lm3/N;", "threading", "<init>", "(Ly/c;Lw3/f;LY0/c;Lm3/e;LH3/g;Lm3/N;)V", "Lw3/e;", NotificationCompat.CATEGORY_EVENT, "Le7/E;", "j", "(Lw3/e;)V", "Lw3/c;", "privateDnsState", "m", "(Lw3/c;)V", "onCleared", "()V", "l", "Lcom/adguard/android/storage/DnsFallbackUpstreamsType;", "dnsFallbackUpstreamsType", "p", "(Lcom/adguard/android/storage/DnsFallbackUpstreamsType;)V", "", "rawUpstreams", "o", "(Ljava/lang/String;)V", "q", "g", "", "k", "(Ljava/lang/String;)Ljava/util/List;", "a", "Ly/c;", "b", "Lw3/f;", "c", "LY0/c;", DateTokenConverter.CONVERTER_KEY, "Lm3/e;", "e", "LH3/g;", "Lg5/l;", "LC5/b;", "LP2/c$b;", "f", "Lg5/l;", "h", "()Lg5/l;", "configurationLiveData", "LP2/c$c;", IntegerTokenConverter.CONVERTER_KEY, "validationLiveData", "LC5/b;", "configurationHolder", "validationHolder", "Lm3/L;", "Lm3/L;", "singleThread", "Ljava/util/ArrayList;", "Lp3/a;", "Lkotlin/collections/ArrayList;", "Ljava/util/ArrayList;", "subscriptions", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class LowLevelPreferencesFallbackUpstreamsViewModel extends ViewModel {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final DnsFilteringManager dnsFilteringManager;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final PrivateDnsConflictManager privateDnsConflictManager;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final ProtectionSettingsManager protectionSettingsManager;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final Bus bus;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final DnsValidator dnsValidator;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final RealTimeLiveData<OptionalHolder<Configuration>> configurationLiveData;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final RealTimeLiveData<OptionalHolder<ValidationResult>> validationLiveData;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final OptionalHolder<Configuration> configurationHolder;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final OptionalHolder<ValidationResult> validationHolder;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final SerialWorkExecutor singleThread;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final ArrayList<Subscription2> subscriptions;

    /* JADX INFO: renamed from: P2.c$a */
    /* JADX INFO: compiled from: LowLevelPreferencesFallbackUpstreamsViewModel.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class a extends FunctionReferenceImpl implements Function1<PrivateDnsConflict2, Unit> {
        public a(Object obj) {
            super(1, obj, LowLevelPreferencesFallbackUpstreamsViewModel.class, "onPrivateDnsConflict", "onPrivateDnsConflict(Lcom/adguard/mobile/multikit/common/dns/privatedns/PrivateDnsConflictEvent;)V", 0);
        }

        /* JADX INFO: renamed from: b */
        public final void m9496b(PrivateDnsConflict2 p10) {
            Intrinsics3.m34267g(p10, "p0");
            ((LowLevelPreferencesFallbackUpstreamsViewModel) this.receiver).m9485j(p10);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(PrivateDnsConflict2 privateDnsConflict2) {
            m9496b(privateDnsConflict2);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: P2.c$b, reason: from toString */
    /* JADX INFO: compiled from: LowLevelPreferencesFallbackUpstreamsViewModel.kt */
    @Metadata(m34208d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0014\b\u0086\b\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\u0007\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0015\u001a\u00020\u00072\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001e\u0010 R\u0017\u0010\t\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001f\u001a\u0004\b!\u0010 R\u0017\u0010\n\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b!\u0010\u001f\u001a\u0004\b\"\u0010 R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b\u0017\u0010$¨\u0006%"}, m34209d2 = {"LP2/c$b;", "", "Lcom/adguard/android/storage/DnsFallbackUpstreamsType;", "dnsFallbackUpstreamsType", "", "", "dnsUpstreams", "", "dnsProtectionEnabled", "manualProxyEnabled", "privateDnsEnabled", "LX4/a;", "colorStrategy", "<init>", "(Lcom/adguard/android/storage/DnsFallbackUpstreamsType;Ljava/util/List;ZZZLX4/a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Lcom/adguard/android/storage/DnsFallbackUpstreamsType;", "b", "()Lcom/adguard/android/storage/DnsFallbackUpstreamsType;", "Ljava/util/List;", DateTokenConverter.CONVERTER_KEY, "()Ljava/util/List;", "c", "Z", "()Z", "e", "f", "LX4/a;", "()LX4/a;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class Configuration {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final DnsFallbackUpstreamsType dnsFallbackUpstreamsType;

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

        public Configuration(DnsFallbackUpstreamsType dnsFallbackUpstreamsType, List<String> dnsUpstreams, boolean z9, boolean z10, boolean z11, ColorStrategy colorStrategy) {
            Intrinsics3.m34267g(dnsFallbackUpstreamsType, "dnsFallbackUpstreamsType");
            Intrinsics3.m34267g(dnsUpstreams, "dnsUpstreams");
            Intrinsics3.m34267g(colorStrategy, "colorStrategy");
            this.dnsFallbackUpstreamsType = dnsFallbackUpstreamsType;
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
        public final DnsFallbackUpstreamsType getDnsFallbackUpstreamsType() {
            return this.dnsFallbackUpstreamsType;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final boolean getDnsProtectionEnabled() {
            return this.dnsProtectionEnabled;
        }

        /* JADX INFO: renamed from: d */
        public final List<String> m9500d() {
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
            return this.dnsFallbackUpstreamsType == configuration.dnsFallbackUpstreamsType && Intrinsics3.m34262b(this.dnsUpstreams, configuration.dnsUpstreams) && this.dnsProtectionEnabled == configuration.dnsProtectionEnabled && this.manualProxyEnabled == configuration.manualProxyEnabled && this.privateDnsEnabled == configuration.privateDnsEnabled && this.colorStrategy == configuration.colorStrategy;
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final boolean getPrivateDnsEnabled() {
            return this.privateDnsEnabled;
        }

        public int hashCode() {
            return (((((((((this.dnsFallbackUpstreamsType.hashCode() * 31) + this.dnsUpstreams.hashCode()) * 31) + Boolean.hashCode(this.dnsProtectionEnabled)) * 31) + Boolean.hashCode(this.manualProxyEnabled)) * 31) + Boolean.hashCode(this.privateDnsEnabled)) * 31) + this.colorStrategy.hashCode();
        }

        public String toString() {
            return "Configuration(dnsFallbackUpstreamsType=" + this.dnsFallbackUpstreamsType + ", dnsUpstreams=" + this.dnsUpstreams + ", dnsProtectionEnabled=" + this.dnsProtectionEnabled + ", manualProxyEnabled=" + this.manualProxyEnabled + ", privateDnsEnabled=" + this.privateDnsEnabled + ", colorStrategy=" + this.colorStrategy + ")";
        }
    }

    /* JADX INFO: renamed from: P2.c$c, reason: from toString */
    /* JADX INFO: compiled from: LowLevelPreferencesFallbackUpstreamsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000e\u001a\u00020\u00042\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014¨\u0006\u0015"}, m34209d2 = {"LP2/c$c;", "", "", "rawUpstreams", "", "valid", "<init>", "(Ljava/lang/String;Z)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "b", "Z", "()Z", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class ValidationResult {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final String rawUpstreams;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final boolean valid;

        public ValidationResult(String rawUpstreams, boolean z9) {
            Intrinsics3.m34267g(rawUpstreams, "rawUpstreams");
            this.rawUpstreams = rawUpstreams;
            this.valid = z9;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getRawUpstreams() {
            return this.rawUpstreams;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final boolean getValid() {
            return this.valid;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ValidationResult)) {
                return false;
            }
            ValidationResult validationResult = (ValidationResult) other;
            return Intrinsics3.m34262b(this.rawUpstreams, validationResult.rawUpstreams) && this.valid == validationResult.valid;
        }

        public int hashCode() {
            return (this.rawUpstreams.hashCode() * 31) + Boolean.hashCode(this.valid);
        }

        public String toString() {
            return "ValidationResult(rawUpstreams=" + this.rawUpstreams + ", valid=" + this.valid + ")";
        }
    }

    /* JADX INFO: renamed from: P2.c$d */
    /* JADX INFO: compiled from: LowLevelPreferencesFallbackUpstreamsViewModel.kt */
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
            LowLevelPreferencesFallbackUpstreamsViewModel.this.dnsFilteringManager.mo40053L6(true);
            LowLevelPreferencesFallbackUpstreamsViewModel.m9487n(LowLevelPreferencesFallbackUpstreamsViewModel.this, null, 1, null);
        }
    }

    /* JADX INFO: renamed from: P2.c$e */
    /* JADX INFO: compiled from: LowLevelPreferencesFallbackUpstreamsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class e extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ PrivateDnsConflict2 f8232i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(PrivateDnsConflict2 privateDnsConflict2) {
            super(0);
            this.f8232i = privateDnsConflict2;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            LowLevelPreferencesFallbackUpstreamsViewModel.this.m9486m(this.f8232i.getConflict());
        }
    }

    /* JADX INFO: renamed from: P2.c$f */
    /* JADX INFO: compiled from: LowLevelPreferencesFallbackUpstreamsViewModel.kt */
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
            LowLevelPreferencesFallbackUpstreamsViewModel.m9487n(LowLevelPreferencesFallbackUpstreamsViewModel.this, null, 1, null);
        }
    }

    /* JADX INFO: renamed from: P2.c$g */
    /* JADX INFO: compiled from: LowLevelPreferencesFallbackUpstreamsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class g extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f8234e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ LowLevelPreferencesFallbackUpstreamsViewModel f8235i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(String str, LowLevelPreferencesFallbackUpstreamsViewModel lowLevelPreferencesFallbackUpstreamsViewModel) {
            super(0);
            this.f8234e = str;
            this.f8235i = lowLevelPreferencesFallbackUpstreamsViewModel;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            List<String> listM9491k;
            String str = this.f8234e;
            if (str == null || (listM9491k = this.f8235i.m9491k(str)) == null) {
                return;
            }
            boolean zIsEmpty = listM9491k.isEmpty();
            if (this.f8235i.dnsFilteringManager.mo40077X1() == DnsFallbackUpstreamsType.CustomDns && zIsEmpty) {
                this.f8235i.dnsFilteringManager.mo40038F3(DnsFallbackUpstreamsType.Automatic);
            }
            this.f8235i.dnsFilteringManager.mo40033D4(listM9491k);
        }
    }

    /* JADX INFO: renamed from: P2.c$h */
    /* JADX INFO: compiled from: LowLevelPreferencesFallbackUpstreamsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class h extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ DnsFallbackUpstreamsType f8237i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(DnsFallbackUpstreamsType dnsFallbackUpstreamsType) {
            super(0);
            this.f8237i = dnsFallbackUpstreamsType;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            LowLevelPreferencesFallbackUpstreamsViewModel.this.dnsFilteringManager.mo40038F3(this.f8237i);
            LowLevelPreferencesFallbackUpstreamsViewModel.m9487n(LowLevelPreferencesFallbackUpstreamsViewModel.this, null, 1, null);
        }
    }

    /* JADX INFO: renamed from: P2.c$i */
    /* JADX INFO: compiled from: LowLevelPreferencesFallbackUpstreamsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class i extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f8238e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ LowLevelPreferencesFallbackUpstreamsViewModel f8239i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(String str, LowLevelPreferencesFallbackUpstreamsViewModel lowLevelPreferencesFallbackUpstreamsViewModel) {
            super(0);
            this.f8238e = str;
            this.f8239i = lowLevelPreferencesFallbackUpstreamsViewModel;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            String str = this.f8238e;
            if (str == null) {
                return;
            }
            List listM9491k = this.f8239i.m9491k(str);
            DnsValidator dnsValidator = this.f8239i.dnsValidator;
            boolean z9 = true;
            if (!(listM9491k instanceof Collection) || !listM9491k.isEmpty()) {
                Iterator it = listM9491k.iterator();
                while (it.hasNext()) {
                    if (!dnsValidator.mo4404a((String) it.next())) {
                        z9 = false;
                        break;
                    }
                }
            }
            this.f8239i.validationHolder.m1367e(new ValidationResult(str, z9));
            this.f8239i.m9490i().postValue(this.f8239i.validationHolder);
        }
    }

    public LowLevelPreferencesFallbackUpstreamsViewModel(DnsFilteringManager dnsFilteringManager, PrivateDnsConflictManager privateDnsConflictManager, ProtectionSettingsManager protectionSettingsManager, Bus bus, DnsValidator dnsValidator, Threading threading) {
        Intrinsics3.m34267g(dnsFilteringManager, "dnsFilteringManager");
        Intrinsics3.m34267g(privateDnsConflictManager, "privateDnsConflictManager");
        Intrinsics3.m34267g(protectionSettingsManager, "protectionSettingsManager");
        Intrinsics3.m34267g(bus, "bus");
        Intrinsics3.m34267g(dnsValidator, "dnsValidator");
        Intrinsics3.m34267g(threading, "threading");
        this.dnsFilteringManager = dnsFilteringManager;
        this.privateDnsConflictManager = privateDnsConflictManager;
        this.protectionSettingsManager = protectionSettingsManager;
        this.bus = bus;
        this.dnsValidator = dnsValidator;
        this.configurationLiveData = new RealTimeLiveData<>();
        this.validationLiveData = new RealTimeLiveData<>();
        this.configurationHolder = new OptionalHolder<>(null, 1, null);
        this.validationHolder = new OptionalHolder<>(null, 1, null);
        this.singleThread = threading.mo34954b("low-level-settings-fallback-upstreams");
        ArrayList<Subscription2> arrayList = new ArrayList<>();
        this.subscriptions = arrayList;
        arrayList.add(bus.mo35002b(Reflection.m34216b(PrivateDnsConflict2.class), false, false, true, new a(this)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public final void m9485j(PrivateDnsConflict2 event) {
        this.singleThread.mo34931d(new e(event));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m */
    public final void m9486m(PrivateDnsConflict privateDnsState) {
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
        DnsFallbackUpstreamsType dnsFallbackUpstreamsTypeMo40077X1 = this.dnsFilteringManager.mo40077X1();
        List<String> listMo40043J0 = this.dnsFilteringManager.mo40043J0();
        if (zMo40089d2 && !z9 && !z11) {
            z10 = true;
        }
        this.configurationHolder.m1367e(new Configuration(dnsFallbackUpstreamsTypeMo40077X1, listMo40043J0, zMo40089d2, z11, z9, ViewColorStrategyExtensions.m13529j(z10)));
        this.configurationLiveData.postValue(this.configurationHolder);
    }

    /* JADX INFO: renamed from: n */
    public static /* synthetic */ void m9487n(LowLevelPreferencesFallbackUpstreamsViewModel lowLevelPreferencesFallbackUpstreamsViewModel, PrivateDnsConflict privateDnsConflict, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            privateDnsConflict = null;
        }
        lowLevelPreferencesFallbackUpstreamsViewModel.m9486m(privateDnsConflict);
    }

    /* JADX INFO: renamed from: g */
    public final void m9488g() {
        this.singleThread.mo34931d(new d());
    }

    /* JADX INFO: renamed from: h */
    public final RealTimeLiveData<OptionalHolder<Configuration>> m9489h() {
        return this.configurationLiveData;
    }

    /* JADX INFO: renamed from: i */
    public final RealTimeLiveData<OptionalHolder<ValidationResult>> m9490i() {
        return this.validationLiveData;
    }

    /* JADX INFO: renamed from: k */
    public final List<String> m9491k(String str) {
        List listM9002D0 = Strings2.m9002D0(str, new String[]{"\n"}, false, 0, 6, null);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listM9002D0) {
            if (!StringsJVM.m8997y((String) obj)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: l */
    public final void m9492l() {
        this.singleThread.mo34931d(new f());
    }

    /* JADX INFO: renamed from: o */
    public final void m9493o(String rawUpstreams) {
        this.singleThread.mo34931d(new g(rawUpstreams, this));
    }

    @Override // androidx.p562lifecycle.ViewModel
    public void onCleared() {
        super.onCleared();
        Bus.a.m35008c(this.bus, this.subscriptions, false, 2, null);
    }

    /* JADX INFO: renamed from: p */
    public final void m9494p(DnsFallbackUpstreamsType dnsFallbackUpstreamsType) {
        Intrinsics3.m34267g(dnsFallbackUpstreamsType, "dnsFallbackUpstreamsType");
        this.singleThread.mo34931d(new h(dnsFallbackUpstreamsType));
    }

    /* JADX INFO: renamed from: q */
    public final void m9495q(String rawUpstreams) {
        this.singleThread.mo34931d(new i(rawUpstreams, this));
    }
}
