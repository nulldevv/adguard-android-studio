package p404m0;

import android.net.Uri;
import android.os.Build;
import android.util.Patterns;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.management.filtering.FilteringManager;
import com.adguard.android.model.filter.FilterGroup;
import com.adguard.android.storage.DnsFallbackUpstreamsType;
import com.adguard.android.storage.FilteringQuality;
import com.adguard.android.storage.RoutingMode;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Logger2;
import kotlin.LoggerFactory;
import p020C.Extension;
import p020C.ExtensionMeta;
import p020C.ExtensionsManager;
import p030D.FilterInfo;
import p030D.FilteringSettingsFromLink;
import p032D1.Configurations;
import p084I3.DnsServer;
import p086I5.RootState;
import p086I5.Scp343;
import p090J.HttpsFilteringManager;
import p090J.HttpsFilteringSettingsFromLink;
import p090J.HttpsFilteringState;
import p101K0.PlusManager;
import p121M0.PlusStateExtensions;
import p139N8.Strings2;
import p139N8.StringsJVM;
import p241Y0.ProtectionSettingsFromLink;
import p241Y0.ProtectionSettingsManager;
import p323e7.Tuples;
import p323e7.Unit;
import p334f7.Iterables2;
import p334f7._Collections;
import p407m3.SerialWorkExecutor;
import p407m3.SerialWorkExecutor2;
import p407m3.Threading;
import p427o1.DnsFilterWithMeta;
import p438p1.FilterMeta;
import p438p1.FilterWithMeta;
import p488t7.InterfaceC10177a;
import p524x.DistributionManager;
import p528x3.CollectionExtensions;
import p534y.DnsFilterInfo;
import p534y.DnsFilteringManager;
import p534y.DnsSettingsFromLink;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: m0.c, reason: use source file name */
/* JADX INFO: compiled from: ImpExSettingsByLinkManagerImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 ,2\u00020\u0001:\u0001\u001dBO\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J+\u0010\u001d\u001a\u00020\u001b2\u0006\u0010\u0017\u001a\u00020\u00162\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u001b0\u001aH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ%\u0010\"\u001a\u0004\u0018\u00010!2\u0012\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00160\u001fH\u0016¢\u0006\u0004\b\"\u0010#J\u0017\u0010%\u001a\u00020\u001b2\u0006\u0010$\u001a\u00020!H\u0016¢\u0006\u0004\b%\u0010&J\u0017\u0010(\u001a\u00020\u00162\u0006\u0010'\u001a\u00020\u0016H\u0002¢\u0006\u0004\b(\u0010\u0019J'\u0010)\u001a\u00020\u001b*\u00020!2\u0012\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00160\u001fH\u0002¢\u0006\u0004\b)\u0010*J'\u0010+\u001a\u00020\u001b*\u00020!2\u0012\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00160\u001fH\u0002¢\u0006\u0004\b+\u0010*J'\u0010,\u001a\u00020\u001b*\u00020!2\u0012\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00160\u001fH\u0002¢\u0006\u0004\b,\u0010*J'\u0010-\u001a\u00020\u001b*\u00020!2\u0012\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00160\u001fH\u0002¢\u0006\u0004\b-\u0010*J'\u0010.\u001a\u00020\u001b*\u00020!2\u0012\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00160\u001fH\u0002¢\u0006\u0004\b.\u0010*J'\u0010/\u001a\u00020\u001b*\u00020!2\u0012\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00160\u001fH\u0002¢\u0006\u0004\b/\u0010*J'\u00100\u001a\u00020\u001b*\u00020!2\u0012\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00160\u001fH\u0002¢\u0006\u0004\b0\u0010*J\u001b\u00103\u001a\u000601j\u0002`2*\u000601j\u0002`2H\u0002¢\u0006\u0004\b3\u00104J\u001b\u00105\u001a\u000601j\u0002`2*\u000601j\u0002`2H\u0002¢\u0006\u0004\b5\u00104J\u001b\u00106\u001a\u000601j\u0002`2*\u000601j\u0002`2H\u0002¢\u0006\u0004\b6\u00104J\u001b\u00107\u001a\u000601j\u0002`2*\u000601j\u0002`2H\u0002¢\u0006\u0004\b7\u00104J\u001b\u00108\u001a\u000601j\u0002`2*\u000601j\u0002`2H\u0002¢\u0006\u0004\b8\u00104J\u001b\u00109\u001a\u000601j\u0002`2*\u000601j\u0002`2H\u0002¢\u0006\u0004\b9\u00104J\u001b\u0010:\u001a\u000601j\u0002`2*\u000601j\u0002`2H\u0002¢\u0006\u0004\b:\u00104J\u001b\u0010;\u001a\u000601j\u0002`2*\u000601j\u0002`2H\u0002¢\u0006\u0004\b;\u00104J\u001b\u0010<\u001a\u000601j\u0002`2*\u000601j\u0002`2H\u0002¢\u0006\u0004\b<\u00104J\u0013\u0010>\u001a\u00020=*\u00020\u0016H\u0002¢\u0006\u0004\b>\u0010?R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010@R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010AR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010BR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010CR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010ER\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u0010GR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010HR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u0010IR\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010JR\u0014\u0010M\u001a\u00020K8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u0010L¨\u0006N"}, m34209d2 = {"Lm0/c;", "Lm0/b;", "Ly/c;", "dnsFilteringManager", "Lcom/adguard/android/management/filtering/a;", "filteringManager", "LC/d;", "extensionManager", "LY0/c;", "protectionSettingsManager", "LJ/i;", "httpsFilteringManager", "LK0/a;", "plusManager", "LD1/a;", "configurations", "Lx/a;", "distributionManager", "Lm3/N;", "threading", "<init>", "(Ly/c;Lcom/adguard/android/management/filtering/a;LC/d;LY0/c;LJ/i;LK0/a;LD1/a;Lx/a;Lm3/N;)V", "", "baseLink", DateTokenConverter.CONVERTER_KEY, "(Ljava/lang/String;)Ljava/lang/String;", "Lkotlin/Function1;", "Le7/E;", "onLink", "a", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "", "params", "Lm0/a;", "b", "(Ljava/util/Map;)Lm0/a;", "dataToImport", "c", "(Lm0/a;)V", "text", "g", IntegerTokenConverter.CONVERTER_KEY, "(Lm0/a;Ljava/util/Map;)V", "t", "k", "m", "r", "o", "w", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "h", "(Ljava/lang/StringBuilder;)Ljava/lang/StringBuilder;", "p", "s", "j", "u", "q", "l", "n", "v", "", "x", "(Ljava/lang/String;)Z", "Ly/c;", "Lcom/adguard/android/management/filtering/a;", "LC/d;", "LY0/c;", "e", "LJ/i;", "f", "LK0/a;", "LD1/a;", "Lx/a;", "Lm3/N;", "Lm3/L;", "Lm3/L;", "singleThread", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class ImpExSettingsByLinkManagerImpl implements ImpExSettingsByLinkManager {

    /* JADX INFO: renamed from: l */
    public static final Logger2 f37191l = LoggerFactory.f756a.m1215b(Reflection.m34216b(ImpExSettingsByLinkManager.class));

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final DnsFilteringManager dnsFilteringManager;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final FilteringManager filteringManager;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final ExtensionsManager extensionManager;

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

    /* JADX INFO: renamed from: m0.c$b */
    /* JADX INFO: compiled from: ImpExSettingsByLinkManagerImpl.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f37202a;

        static {
            int[] iArr = new int[RoutingMode.values().length];
            try {
                iArr[RoutingMode.LocalVpn.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[RoutingMode.ManualProxy.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[RoutingMode.AutoProxy.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f37202a = iArr;
        }
    }

    /* JADX INFO: renamed from: m0.c$c */
    /* JADX INFO: compiled from: ImpExSettingsByLinkManagerImpl.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class c extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ String f37204i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ Function1<String, Unit> f37205j;

        /* JADX INFO: renamed from: m0.c$c$a */
        /* JADX INFO: compiled from: ImpExSettingsByLinkManagerImpl.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10177a<Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Function1<String, Unit> f37206e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ String f37207i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(Function1<? super String, Unit> function1, String str) {
                super(0);
                this.f37206e = function1;
                this.f37207i = str;
            }

            @Override // p488t7.InterfaceC10177a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                this.f37206e.invoke(this.f37207i);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(String str, Function1<? super String, Unit> function1) {
            super(0);
            this.f37204i = str;
            this.f37205j = function1;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            try {
                SerialWorkExecutor2.m34952a(ImpExSettingsByLinkManagerImpl.this.threading.mo34953a(), new a(this.f37205j, ImpExSettingsByLinkManagerImpl.this.mo34860d(this.f37204i)));
            } catch (Exception e10) {
                ImpExSettingsByLinkManagerImpl.f37191l.error("Failed to generate the settings export link", e10);
            }
        }
    }

    public ImpExSettingsByLinkManagerImpl(DnsFilteringManager dnsFilteringManager, FilteringManager filteringManager, ExtensionsManager extensionManager, ProtectionSettingsManager protectionSettingsManager, HttpsFilteringManager httpsFilteringManager, PlusManager plusManager, Configurations configurations, DistributionManager distributionManager, Threading threading) {
        Intrinsics3.m34267g(dnsFilteringManager, "dnsFilteringManager");
        Intrinsics3.m34267g(filteringManager, "filteringManager");
        Intrinsics3.m34267g(extensionManager, "extensionManager");
        Intrinsics3.m34267g(protectionSettingsManager, "protectionSettingsManager");
        Intrinsics3.m34267g(httpsFilteringManager, "httpsFilteringManager");
        Intrinsics3.m34267g(plusManager, "plusManager");
        Intrinsics3.m34267g(configurations, "configurations");
        Intrinsics3.m34267g(distributionManager, "distributionManager");
        Intrinsics3.m34267g(threading, "threading");
        this.dnsFilteringManager = dnsFilteringManager;
        this.filteringManager = filteringManager;
        this.extensionManager = extensionManager;
        this.protectionSettingsManager = protectionSettingsManager;
        this.httpsFilteringManager = httpsFilteringManager;
        this.plusManager = plusManager;
        this.configurations = configurations;
        this.distributionManager = distributionManager;
        this.threading = threading;
        this.singleThread = threading.mo34954b("imp-ex-settings-by-link");
    }

    @Override // p404m0.ImpExSettingsByLinkManager
    /* JADX INFO: renamed from: a */
    public void mo34857a(String baseLink, Function1<? super String, Unit> onLink) {
        Intrinsics3.m34267g(baseLink, "baseLink");
        Intrinsics3.m34267g(onLink, "onLink");
        this.singleThread.mo34931d(new c(baseLink, onLink));
    }

    @Override // p404m0.ImpExSettingsByLinkManager
    /* JADX INFO: renamed from: b */
    public DataToImport mo34858b(Map<String, String> params) {
        Intrinsics3.m34267g(params, "params");
        DataToImport dataToImport = new DataToImport();
        m34865i(dataToImport, params);
        m34869m(dataToImport, params);
        m34867k(dataToImport, params);
        m34874r(dataToImport, params);
        m34876t(dataToImport, params);
        m34879w(dataToImport, params);
        m34871o(dataToImport, params);
        if (this.distributionManager.mo39725a()) {
            dataToImport.getFilteringSettings().m1530D(null);
        }
        return dataToImport;
    }

    @Override // p404m0.ImpExSettingsByLinkManager
    /* JADX INFO: renamed from: c */
    public void mo34859c(DataToImport dataToImport) {
        Intrinsics3.m34267g(dataToImport, "dataToImport");
        this.dnsFilteringManager.mo40123oa(dataToImport.getDnsSettings());
        this.filteringManager.mo16476Fa(dataToImport.getFilteringSettings());
        this.extensionManager.mo1029Aa(dataToImport.getExtensionsSettings());
        this.protectionSettingsManager.mo13715ma(dataToImport.getProtectionSettings());
        this.httpsFilteringManager.mo6575b6(dataToImport.getHttpsFilteringSettingsFromLink());
    }

    @Override // p404m0.ImpExSettingsByLinkManager
    /* JADX INFO: renamed from: d */
    public String mo34860d(String baseLink) {
        Intrinsics3.m34267g(baseLink, "baseLink");
        StringBuilder sb = new StringBuilder();
        sb.append(baseLink);
        m34878v(m34872p(m34873q(m34870n(m34877u(m34868l(m34866j(m34875s(m34864h(sb)))))))));
        String string = sb.toString();
        Intrinsics3.m34266f(string, "toString(...)");
        return string;
    }

    /* JADX INFO: renamed from: g */
    public final String m34863g(String text) {
        String strEncode = Uri.encode(text);
        Intrinsics3.m34266f(strEncode, "encode(...)");
        return strEncode;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x005f  */
    /* JADX INFO: renamed from: h */
    public final StringBuilder m34864h(StringBuilder sb) {
        String strM28223u0;
        List<String> listM6263d;
        boolean zMo40089d2 = this.dnsFilteringManager.mo40089d2();
        sb.append("&dns.enabled=" + zMo40089d2);
        if (!zMo40089d2) {
            return sb;
        }
        DnsServer dnsServerMo40034D7 = this.dnsFilteringManager.mo40034D7();
        if (dnsServerMo40034D7 == null || (listM6263d = dnsServerMo40034D7.m6263d()) == null) {
            strM28223u0 = "System";
        } else {
            ArrayList arrayList = new ArrayList(Iterables2.m28635x(listM6263d, 10));
            Iterator<T> it = listM6263d.iterator();
            while (it.hasNext()) {
                arrayList.add(m34863g((String) it.next()));
            }
            strM28223u0 = _Collections.m28223u0(arrayList, ",", null, null, 0, null, null, 62, null);
            if (strM28223u0 == null) {
                strM28223u0 = "System";
            }
        }
        sb.append("&dns.servers=" + strM28223u0);
        boolean zMo40103i3 = this.dnsFilteringManager.mo40103i3();
        sb.append("&dns.filters_enabled=" + zMo40103i3);
        if (zMo40103i3) {
            List<DnsFilterWithMeta> listMo40073V5 = this.dnsFilteringManager.mo40073V5();
            ArrayList arrayList2 = new ArrayList();
            for (DnsFilterWithMeta dnsFilterWithMeta : listMo40073V5) {
                String subscriptionUrl = dnsFilterWithMeta.getFilter().getSubscriptionUrl();
                String strM34863g = null;
                if (subscriptionUrl != null) {
                    if (!dnsFilterWithMeta.getMeta().getEnabled()) {
                        subscriptionUrl = null;
                    }
                    if (subscriptionUrl != null) {
                        strM34863g = m34863g(subscriptionUrl);
                    }
                }
                if (strM34863g != null) {
                    arrayList2.add(strM34863g);
                }
            }
            List list = (List) CollectionExtensions.m39815b(arrayList2);
            if (list != null) {
                sb.append("&dns.filters=" + _Collections.m28223u0(list, ",", null, null, 0, null, null, 62, null));
            }
        }
        sb.append("&dns.timeout=" + this.dnsFilteringManager.mo40132t());
        sb.append("&dns.fallback_enabled=" + ((this.dnsFilteringManager.mo40043J0().isEmpty() ^ true) && this.dnsFilteringManager.mo40077X1() != DnsFallbackUpstreamsType.None));
        return sb;
    }

    /* JADX INFO: renamed from: i */
    public final void m34865i(DataToImport dataToImport, Map<String, String> map) {
        List listM9002D0;
        DnsSettingsFromLink dnsSettings = dataToImport.getDnsSettings();
        String str = map.get("dns.enabled");
        ArrayList arrayList = null;
        dnsSettings.m40269i(str != null ? Boolean.valueOf(Boolean.parseBoolean(str)) : null);
        dataToImport.getDnsSettings().m40270j(map.get("dns.servers"));
        DnsSettingsFromLink dnsSettings2 = dataToImport.getDnsSettings();
        String str2 = map.get("dns.filters_enabled");
        dnsSettings2.m40267g(str2 != null ? Boolean.valueOf(Boolean.parseBoolean(str2)) : null);
        DnsSettingsFromLink dnsSettings3 = dataToImport.getDnsSettings();
        String str3 = map.get("dns.timeout");
        dnsSettings3.m40271k(str3 != null ? Long.valueOf(Long.parseLong(str3)) : null);
        DnsSettingsFromLink dnsSettings4 = dataToImport.getDnsSettings();
        String str4 = map.get("dns.fallback_enabled");
        dnsSettings4.m40272l((str4 == null || !Boolean.parseBoolean(str4)) ? null : DnsFallbackUpstreamsType.Automatic);
        DnsSettingsFromLink dnsSettings5 = dataToImport.getDnsSettings();
        String str5 = map.get("dns.filters");
        if (str5 != null && (listM9002D0 = Strings2.m9002D0(str5, new String[]{","}, false, 0, 6, null)) != null) {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : listM9002D0) {
                if (m34880x((String) obj)) {
                    arrayList2.add(obj);
                }
            }
            arrayList = new ArrayList();
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                DnsFilterInfo dnsFilterInfoMo40105ib = this.dnsFilteringManager.mo40105ib((String) it.next());
                if (dnsFilterInfoMo40105ib != null) {
                    arrayList.add(dnsFilterInfoMo40105ib);
                }
            }
        }
        dnsSettings5.m40268h(arrayList);
    }

    /* JADX INFO: renamed from: j */
    public final StringBuilder m34866j(StringBuilder sb) {
        if (!this.extensionManager.mo1038V0()) {
            return sb;
        }
        List<Extension> listMo1037U8 = this.extensionManager.mo1037U8();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listMo1037U8) {
            if (((Extension) obj).getEnabled()) {
                arrayList.add(obj);
            }
        }
        ArrayList<ExtensionMeta> arrayList2 = new ArrayList(Iterables2.m28635x(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((Extension) it.next()).getMeta());
        }
        ArrayList arrayList3 = new ArrayList();
        for (ExtensionMeta extensionMeta : arrayList2) {
            String strM8982E = null;
            if (extensionMeta.m1017m() != null) {
                String strM1017m = extensionMeta.m1017m();
                if (strM1017m != null) {
                    strM8982E = m34863g(strM1017m);
                }
            } else if (extensionMeta.getName() != null && extensionMeta.getVersion() != null) {
                strM8982E = StringsJVM.m8982E(extensionMeta.getName() + "_v" + extensionMeta.getVersion() + "(local)", " ", "_", false, 4, null);
            }
            if (strM8982E != null) {
                arrayList3.add(strM8982E);
            }
        }
        List list = (List) CollectionExtensions.m39815b(arrayList3);
        if (list != null) {
            sb.append("&userscripts=" + _Collections.m28223u0(list, ",", null, null, 0, null, null, 62, null));
        }
        return sb;
    }

    /* JADX INFO: renamed from: k */
    public final void m34867k(DataToImport dataToImport, Map<String, String> map) {
        String str = map.get("userscripts");
        List listM9002D0 = str != null ? Strings2.m9002D0(str, new String[]{","}, false, 0, 6, null) : null;
        dataToImport.getExtensionsSettings().m1081d(listM9002D0 != null ? Boolean.valueOf(CollectionExtensions.m39814a(listM9002D0)) : null);
        ArrayList arrayList = new ArrayList();
        if (listM9002D0 != null) {
            Iterator it = listM9002D0.iterator();
            while (it.hasNext()) {
                ExtensionsManager.a aVarMo1045y9 = this.extensionManager.mo1045y9((String) it.next());
                if (aVarMo1045y9 instanceof ExtensionsManager.a.c) {
                    arrayList.add(((ExtensionsManager.a.c) aVarMo1045y9).getExtension());
                }
            }
        }
        dataToImport.getExtensionsSettings().m1080c(arrayList);
    }

    /* JADX INFO: renamed from: l */
    public final StringBuilder m34868l(StringBuilder sb) {
        sb.append("&android.method=" + this.filteringManager.mo16477G0());
        sb.append("&browsing_security.enabled=" + this.filteringManager.mo16549j3());
        Set<FilterWithMeta> setMo16587va = this.filteringManager.mo16587va(PlusStateExtensions.m7806a(this.plusManager.mo7015cb()));
        ArrayList arrayList = new ArrayList();
        for (Object obj : setMo16587va) {
            if (((FilterWithMeta) obj).getMeta().getEnabled()) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : arrayList) {
            if (((FilterWithMeta) obj2).getFilter().getGroup() != FilterGroup.Custom) {
                arrayList2.add(obj2);
            } else {
                arrayList3.add(obj2);
            }
        }
        Tuples tuples = new Tuples(arrayList2, arrayList3);
        List list = (List) tuples.m27664a();
        List list2 = (List) tuples.m27665b();
        ArrayList arrayList4 = new ArrayList(Iterables2.m28635x(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList4.add(Integer.valueOf(((FilterWithMeta) it.next()).m37226b()));
        }
        List list3 = (List) CollectionExtensions.m39815b(arrayList4);
        if (list3 != null) {
            sb.append("&filters=" + _Collections.m28223u0(list3, ".", null, null, 0, null, null, 62, null));
        }
        ArrayList arrayList5 = new ArrayList();
        Iterator it2 = list2.iterator();
        while (it2.hasNext()) {
            String subscriptionUrl = ((FilterWithMeta) it2.next()).getFilter().getSubscriptionUrl();
            if (subscriptionUrl != null) {
                arrayList5.add(subscriptionUrl);
            }
        }
        List list4 = (List) CollectionExtensions.m39815b(arrayList5);
        if (list4 != null) {
            ArrayList arrayList6 = new ArrayList(Iterables2.m28635x(list4, 10));
            Iterator it3 = list4.iterator();
            while (it3.hasNext()) {
                arrayList6.add(m34863g((String) it3.next()));
            }
            sb.append("&custom_filters=" + _Collections.m28223u0(arrayList6, ",", null, null, 0, null, null, 62, null));
        }
        return sb;
    }

    /* JADX INFO: renamed from: m */
    public final void m34869m(DataToImport dataToImport, Map<String, String> map) {
        ArrayList arrayList;
        List listM9002D0;
        List listM9002D1;
        FilteringSettingsFromLink filteringSettings = dataToImport.getFilteringSettings();
        String str = map.get("android.method");
        FilteringQuality filteringQuality = FilteringQuality.Full;
        ArrayList arrayList2 = null;
        if (!Intrinsics3.m34262b(str, filteringQuality.toString())) {
            filteringQuality = FilteringQuality.Simple;
            if (!Intrinsics3.m34262b(str, filteringQuality.toString())) {
                filteringQuality = null;
            }
        }
        filteringSettings.m1537K(filteringQuality);
        dataToImport.getFilteringSettings().m1530D(Boolean.valueOf(Boolean.parseBoolean(map.get("browsing_security.enabled"))));
        FilteringSettingsFromLink filteringSettings2 = dataToImport.getFilteringSettings();
        String str2 = map.get("filters");
        if (str2 == null || (listM9002D1 = Strings2.m9002D0(str2, new String[]{"."}, false, 0, 6, null)) == null) {
            arrayList = null;
        } else {
            arrayList = new ArrayList();
            Iterator it = listM9002D1.iterator();
            while (it.hasNext()) {
                FilterWithMeta filterWithMetaMo16488L3 = this.filteringManager.mo16488L3(Integer.parseInt((String) it.next()));
                if (filterWithMetaMo16488L3 != null) {
                    arrayList.add(filterWithMetaMo16488L3);
                }
            }
        }
        filteringSettings2.m1538L(arrayList);
        FilteringSettingsFromLink filteringSettings3 = dataToImport.getFilteringSettings();
        String str3 = map.get("custom_filters");
        if (str3 != null && (listM9002D0 = Strings2.m9002D0(str3, new String[]{","}, false, 0, 6, null)) != null) {
            arrayList2 = new ArrayList();
            Iterator it2 = listM9002D0.iterator();
            while (it2.hasNext()) {
                FilterInfo filterInfoMo16538g7 = this.filteringManager.mo16538g7((String) it2.next());
                if (filterInfoMo16538g7 != null) {
                    arrayList2.add(filterInfoMo16538g7);
                }
            }
        }
        filteringSettings3.m1531E(arrayList2);
    }

    /* JADX INFO: renamed from: n */
    public final StringBuilder m34870n(StringBuilder sb) {
        HttpsFilteringState httpsFilteringStateMo6546B4 = this.httpsFilteringManager.mo6546B4();
        sb.append("&https.filtering=" + (httpsFilteringStateMo6546B4.getHttpsFilteringEnabled() && httpsFilteringStateMo6546B4.m6684e()));
        return sb;
    }

    /* JADX INFO: renamed from: o */
    public final void m34871o(DataToImport dataToImport, Map<String, String> map) {
        HttpsFilteringSettingsFromLink httpsFilteringSettingsFromLink = dataToImport.getHttpsFilteringSettingsFromLink();
        String str = map.get("https.filtering");
        httpsFilteringSettingsFromLink.m6679b(str != null ? Boolean.valueOf(Boolean.parseBoolean(str)) : null);
    }

    /* JADX INFO: renamed from: p */
    public final StringBuilder m34872p(StringBuilder sb) {
        sb.append("&license_type=" + (PlusStateExtensions.m7808c(this.plusManager.mo7015cb()) ? "paid" : "free"));
        return sb;
    }

    /* JADX INFO: renamed from: q */
    public final StringBuilder m34873q(StringBuilder sb) {
        int i10 = b.f37202a[this.protectionSettingsManager.mo13726w3().ordinal()];
        if (i10 == 1) {
            sb.append("&android.mode=VPN");
        } else if (i10 == 2) {
            sb.append("&android.mode=proxy");
            sb.append("&android.proxy_mode=manual");
            sb.append("&android.proxy_port=" + this.protectionSettingsManager.mo13730y0());
        } else if (i10 == 3) {
            sb.append("&android.mode=proxy");
            sb.append("&android.proxy_mode=auto");
        }
        return sb;
    }

    /* JADX INFO: renamed from: r */
    public final void m34874r(DataToImport dataToImport, Map<String, String> map) {
        String str = map.get("android.mode");
        if (Intrinsics3.m34262b(str, "VPN")) {
            dataToImport.getProtectionSettings().m13677d(RoutingMode.LocalVpn);
            return;
        }
        if (Intrinsics3.m34262b(str, "proxy")) {
            if (Intrinsics3.m34262b(map.get("android.proxy_mode"), "manual")) {
                ProtectionSettingsFromLink protectionSettings = dataToImport.getProtectionSettings();
                String str2 = map.get("android.proxy_port");
                protectionSettings.m13676c(str2 != null ? Integer.valueOf(Integer.parseInt(str2)) : null);
            } else if (Intrinsics3.m34262b(map.get("android.proxy_mode"), "auto")) {
                dataToImport.getProtectionSettings().m13677d(RoutingMode.AutoProxy);
            }
        }
    }

    /* JADX INFO: renamed from: s */
    public final StringBuilder m34875s(StringBuilder sb) {
        FilterMeta meta;
        FilterMeta meta2;
        boolean zMo16485I2 = this.filteringManager.mo16485I2();
        sb.append("&stealth.enabled=" + zMo16485I2);
        if (!zMo16485I2) {
            return sb;
        }
        FilterWithMeta filterWithMetaMo16488L3 = this.filteringManager.mo16488L3(3);
        if (filterWithMetaMo16488L3 != null && (meta2 = filterWithMetaMo16488L3.getMeta()) != null) {
            sb.append("&stealth.block_trackers=" + meta2.getEnabled());
        }
        FilterWithMeta filterWithMetaMo16488L4 = this.filteringManager.mo16488L3(17);
        if (filterWithMetaMo16488L4 != null && (meta = filterWithMetaMo16488L4.getMeta()) != null) {
            sb.append("&stealth.strip_url=" + meta.getEnabled());
        }
        sb.append("&stealth.dpi=" + this.filteringManager.mo16536g1());
        sb.append("&stealth.hide_search_queries=" + this.filteringManager.mo16563o());
        sb.append("&stealth.DNT=" + this.filteringManager.mo16482H1());
        sb.append("&stealth.x_client=" + this.filteringManager.mo16464B2());
        sb.append("&stealth.block_third_party_auth=" + this.filteringManager.mo16543i0());
        sb.append("&stealth.first_party_cookies=" + this.filteringManager.mo16510X0());
        sb.append("&stealth.disable_third_party_cache=" + this.filteringManager.mo16478G3());
        sb.append("&stealth.third_party_cookies=" + this.filteringManager.mo16481H());
        sb.append("&stealth.webrtc=" + this.filteringManager.mo16460A());
        sb.append("&stealth.push=" + this.filteringManager.mo16560m2());
        sb.append("&stealth.location=" + this.filteringManager.mo16593y1());
        boolean zMo16461A3 = this.filteringManager.mo16461A3();
        sb.append("&stealth.ext_hide_referrer=" + zMo16461A3);
        if (zMo16461A3) {
            sb.append("&stealth.referrer=" + this.filteringManager.mo16553k0());
        }
        if (this.filteringManager.mo16507V2() && this.filteringManager.mo16581t3().length() > 0) {
            sb.append("&stealth.user_agent=" + this.filteringManager.mo16581t3());
        }
        if (this.filteringManager.mo16540h()) {
            sb.append("&stealth.ip=" + this.filteringManager.mo16580t2());
        }
        return sb;
    }

    /* JADX INFO: renamed from: t */
    public final void m34876t(DataToImport dataToImport, Map<String, String> map) {
        FilteringSettingsFromLink filteringSettings = dataToImport.getFilteringSettings();
        String str = map.get("stealth.enabled");
        filteringSettings.m1549W(str != null ? Boolean.valueOf(Boolean.parseBoolean(str)) : null);
        FilteringSettingsFromLink filteringSettings2 = dataToImport.getFilteringSettings();
        String str2 = map.get("stealth.block_trackers");
        filteringSettings2.m1528B(str2 != null ? Boolean.valueOf(Boolean.parseBoolean(str2)) : null);
        FilteringSettingsFromLink filteringSettings3 = dataToImport.getFilteringSettings();
        String str3 = map.get("stealth.strip_url");
        filteringSettings3.m1550X(str3 != null ? Boolean.valueOf(Boolean.parseBoolean(str3)) : null);
        FilteringSettingsFromLink filteringSettings4 = dataToImport.getFilteringSettings();
        String str4 = map.get("stealth.dpi");
        filteringSettings4.m1544R(str4 != null ? Boolean.valueOf(Boolean.parseBoolean(str4)) : null);
        FilteringSettingsFromLink filteringSettings5 = dataToImport.getFilteringSettings();
        String str5 = map.get("stealth.hide_search_queries");
        filteringSettings5.m1542P(str5 != null ? Boolean.valueOf(Boolean.parseBoolean(str5)) : null);
        FilteringSettingsFromLink filteringSettings6 = dataToImport.getFilteringSettings();
        String str6 = map.get("stealth.DNT");
        filteringSettings6.m1548V(str6 != null ? Boolean.valueOf(Boolean.parseBoolean(str6)) : null);
        FilteringSettingsFromLink filteringSettings7 = dataToImport.getFilteringSettings();
        String str7 = map.get("stealth.x_client");
        filteringSettings7.m1545S(str7 != null ? Boolean.valueOf(Boolean.parseBoolean(str7)) : null);
        FilteringSettingsFromLink filteringSettings8 = dataToImport.getFilteringSettings();
        String str8 = map.get("stealth.block_third_party_auth");
        filteringSettings8.m1536J(str8 != null ? Boolean.valueOf(Boolean.parseBoolean(str8)) : null);
        FilteringSettingsFromLink filteringSettings9 = dataToImport.getFilteringSettings();
        String str9 = map.get("stealth.first_party_cookies");
        filteringSettings9.m1539M(str9 != null ? Integer.valueOf(Integer.parseInt(str9)) : null);
        FilteringSettingsFromLink filteringSettings10 = dataToImport.getFilteringSettings();
        String str10 = map.get("stealth.disable_third_party_cache");
        filteringSettings10.m1535I(str10 != null ? Boolean.valueOf(Boolean.parseBoolean(str10)) : null);
        FilteringSettingsFromLink filteringSettings11 = dataToImport.getFilteringSettings();
        String str11 = map.get("stealth.third_party_cookies");
        filteringSettings11.m1551Y(str11 != null ? Integer.valueOf(Integer.parseInt(str11)) : null);
        FilteringSettingsFromLink filteringSettings12 = dataToImport.getFilteringSettings();
        String str12 = map.get("stealth.webrtc");
        filteringSettings12.m1529C(str12 != null ? Boolean.valueOf(Boolean.parseBoolean(str12)) : null);
        FilteringSettingsFromLink filteringSettings13 = dataToImport.getFilteringSettings();
        String str13 = map.get("stealth.push");
        filteringSettings13.m1527A(str13 != null ? Boolean.valueOf(Boolean.parseBoolean(str13)) : null);
        FilteringSettingsFromLink filteringSettings14 = dataToImport.getFilteringSettings();
        String str14 = map.get("stealth.location");
        filteringSettings14.m1577z(str14 != null ? Boolean.valueOf(Boolean.parseBoolean(str14)) : null);
        FilteringSettingsFromLink filteringSettings15 = dataToImport.getFilteringSettings();
        String str15 = map.get("stealth.ext_hide_referrer");
        filteringSettings15.m1541O(str15 != null ? Boolean.valueOf(Boolean.parseBoolean(str15)) : null);
        FilteringSettingsFromLink filteringSettings16 = dataToImport.getFilteringSettings();
        String str16 = map.get("stealth.referrer");
        if (str16 == null) {
            str16 = "";
        }
        filteringSettings16.m1533G(str16);
        FilteringSettingsFromLink filteringSettings17 = dataToImport.getFilteringSettings();
        String str17 = map.get("stealth.user_agent");
        filteringSettings17.m1543Q(str17 != null ? Boolean.valueOf(Boolean.parseBoolean(str17)) : null);
        FilteringSettingsFromLink filteringSettings18 = dataToImport.getFilteringSettings();
        String str18 = map.get("stealth.user_agent");
        if (str18 == null) {
            str18 = "";
        }
        filteringSettings18.m1534H(str18);
        FilteringSettingsFromLink filteringSettings19 = dataToImport.getFilteringSettings();
        String str19 = map.get("stealth.ip");
        filteringSettings19.m1540N(str19 != null ? Boolean.valueOf(Boolean.parseBoolean(str19)) : null);
        FilteringSettingsFromLink filteringSettings20 = dataToImport.getFilteringSettings();
        String str20 = map.get("stealth.ip");
        filteringSettings20.m1532F(str20 != null ? str20 : "");
    }

    /* JADX INFO: renamed from: u */
    public final StringBuilder m34877u(StringBuilder sb) {
        sb.append("&product_type=And");
        sb.append("&product_version=" + m34863g(this.configurations.getVersionTitle()));
        sb.append("&android.system_root=" + (Intrinsics3.m34262b(Scp343.f5406a.m6357f(), RootState.a.f5401a) ^ true));
        sb.append("&system_version=Android " + Build.VERSION.RELEASE);
        return sb;
    }

    /* JADX INFO: renamed from: v */
    public final StringBuilder m34878v(StringBuilder sb) {
        sb.append("&is_third_party_cookies=" + this.filteringManager.mo16467C());
        sb.append("&is_first_party_cookies=" + this.filteringManager.mo16492O0());
        return sb;
    }

    /* JADX INFO: renamed from: w */
    public final void m34879w(DataToImport dataToImport, Map<String, String> map) {
        dataToImport.getFilteringSettings().m1547U(Boolean.valueOf(Boolean.parseBoolean(map.get("is_third_party_cookies"))));
        dataToImport.getFilteringSettings().m1546T(Boolean.valueOf(Boolean.parseBoolean(map.get("is_first_party_cookies"))));
    }

    /* JADX INFO: renamed from: x */
    public final boolean m34880x(String str) {
        return Patterns.WEB_URL.matcher(str).matches();
    }
}
