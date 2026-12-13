package p320h0;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.management.filtering.FilteringManager;
import p000A.ExtensionsManager3;
import p037E0.PlusManager;
import p063H.HttpsFilteringManager;
import p163S0.ProtectionSettingsManager;
import p402p2.SerialWorkExecutor;
import p402p2.Threading;
import p431s1.Configurations;
import p459v.DistributionManager;
import p469w.DnsFilteringManager;
import p509F2.Logger2;
import p509F2.LoggerFactory;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: h0.b, reason: use source file name */
/* JADX INFO: compiled from: ImpExSettingsByLinkManagerImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 ,2\u00020\u0001:\u0001\u0016BO\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u0014\u0010+\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*¨\u0006-"}, m19802d2 = {"Lh0/b;", "Lh0/a;", "Lw/b;", "dnsFilteringManager", "Lcom/adguard/android/management/filtering/a;", "filteringManager", "LA/f;", "extensionManager", "LS0/a;", "protectionSettingsManager", "LH/g;", "httpsFilteringManager", "LE0/a;", "plusManager", "Ls1/a;", "configurations", "Lv/a;", "distributionManager", "Lp2/M;", "threading", "<init>", "(Lw/b;Lcom/adguard/android/management/filtering/a;LA/f;LS0/a;LH/g;LE0/a;Ls1/a;Lv/a;Lp2/M;)V", "a", "Lw/b;", "b", "Lcom/adguard/android/management/filtering/a;", "c", "LA/f;", DateTokenConverter.CONVERTER_KEY, "LS0/a;", "e", "LH/g;", "f", "LE0/a;", "g", "Ls1/a;", "h", "Lv/a;", IntegerTokenConverter.CONVERTER_KEY, "Lp2/M;", "Lp2/K;", "j", "Lp2/K;", "singleThread", "k", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class ImpExSettingsByLinkManagerImpl implements ImpExSettingsByLinkManager {

    /* JADX INFO: renamed from: l */
    public static final Logger2 f13697l = LoggerFactory.f1319a.m1582b(Reflection.m19809b(ImpExSettingsByLinkManager.class));

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final DnsFilteringManager dnsFilteringManager;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final FilteringManager filteringManager;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final ExtensionsManager3 extensionManager;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final ProtectionSettingsManager protectionSettingsManager;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final HttpsFilteringManager httpsFilteringManager;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final PlusManager plusManager;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final Configurations configurations;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final DistributionManager distributionManager;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final Threading threading;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final SerialWorkExecutor singleThread;

    public ImpExSettingsByLinkManagerImpl(DnsFilteringManager dnsFilteringManager, FilteringManager filteringManager, ExtensionsManager3 extensionManager, ProtectionSettingsManager protectionSettingsManager, HttpsFilteringManager httpsFilteringManager, PlusManager plusManager, Configurations configurations, DistributionManager distributionManager, Threading threading) {
        Intrinsics.m19859f(dnsFilteringManager, "dnsFilteringManager");
        Intrinsics.m19859f(filteringManager, "filteringManager");
        Intrinsics.m19859f(extensionManager, "extensionManager");
        Intrinsics.m19859f(protectionSettingsManager, "protectionSettingsManager");
        Intrinsics.m19859f(httpsFilteringManager, "httpsFilteringManager");
        Intrinsics.m19859f(plusManager, "plusManager");
        Intrinsics.m19859f(configurations, "configurations");
        Intrinsics.m19859f(distributionManager, "distributionManager");
        Intrinsics.m19859f(threading, "threading");
        this.dnsFilteringManager = dnsFilteringManager;
        this.filteringManager = filteringManager;
        this.extensionManager = extensionManager;
        this.protectionSettingsManager = protectionSettingsManager;
        this.httpsFilteringManager = httpsFilteringManager;
        this.plusManager = plusManager;
        this.configurations = configurations;
        this.distributionManager = distributionManager;
        this.threading = threading;
        this.singleThread = threading.mo22973b("imp-ex-settings-by-link");
    }
}
