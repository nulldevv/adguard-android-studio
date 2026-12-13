package p570o2;

import androidx.annotation.StringRes;
import java.util.Map;
import p315e.C7996l;
import p323e7.Tuples3;
import p334f7.Maps2;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: o2.N, reason: use source file name */
/* JADX INFO: compiled from: LowLevelSettingsCatalog.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0003\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0086\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\f\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\f\u0010\u000bR \u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00060\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u000e¨\u0006\u0010"}, m34209d2 = {"Lo2/N;", "", "<init>", "()V", "Lo2/K0;", "id", "Lo2/Z;", "b", "(Lo2/K0;)Lo2/Z;", "", "c", "(Lo2/K0;)I", "a", "", "Ljava/util/Map;", "texts", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class LowLevelSettingsCatalog {

    /* JADX INFO: renamed from: a */
    public static final LowLevelSettingsCatalog f37820a = new LowLevelSettingsCatalog();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final Map<StaticSettingId, LowLevelSettingsCatalog2> texts = Maps2.m28281k(Tuples3.m27680a(StaticSettingId.LowLevelDnsUseSystemDnsResolver, new LowLevelSettingsCatalog2(C7996l.f30308po, Integer.valueOf(C7996l.f30222no))), Tuples3.m27680a(StaticSettingId.LowLevelDnsFallbackUpstreams, new LowLevelSettingsCatalog2(C7996l.f29537Xn, Integer.valueOf(C7996l.f29369Tn))), Tuples3.m27680a(StaticSettingId.LowLevelDnsFallbackDomains, new LowLevelSettingsCatalog2(C7996l.f29453Vn, Integer.valueOf(C7996l.f29411Un))), Tuples3.m27680a(StaticSettingId.LowLevelDnsDetectSearchDomains, new LowLevelSettingsCatalog2(C7996l.f28991Kn, Integer.valueOf(C7996l.f28949Jn))), Tuples3.m27680a(StaticSettingId.LowLevelDnsBootstrapUpstreams, new LowLevelSettingsCatalog2(C7996l.f28823Gn, Integer.valueOf(C7996l.f28780Fn))), Tuples3.m27680a(StaticSettingId.LowLevelDnsAdBlockRulesBlockingMode, new LowLevelSettingsCatalog2(C7996l.f30436sn, Integer.valueOf(C7996l.f30393rn))), Tuples3.m27680a(StaticSettingId.LowLevelDnsHostsRulesBlockingMode, new LowLevelSettingsCatalog2(C7996l.f29879fo, Integer.valueOf(C7996l.f29836eo))), Tuples3.m27680a(StaticSettingId.LowLevelDnsRequestTimeout, new LowLevelSettingsCatalog2(C7996l.f30093ko, Integer.valueOf(C7996l.f30008io))), Tuples3.m27680a(StaticSettingId.LowLevelDnsBlockedResponseTtl, new LowLevelSettingsCatalog2(C7996l.f30608wn, Integer.valueOf(C7996l.f30565vn))), Tuples3.m27680a(StaticSettingId.LowLevelDnsCacheSize, new LowLevelSettingsCatalog2(C7996l.f28907In, Integer.valueOf(C7996l.f28865Hn))), Tuples3.m27680a(StaticSettingId.LowLevelDnsBlockEch, new LowLevelSettingsCatalog2(C7996l.f30522un, Integer.valueOf(C7996l.f30479tn))), Tuples3.m27680a(StaticSettingId.LowLevelDnsTryHttp3ForDoH, new LowLevelSettingsCatalog2(C7996l.f30179mo, Integer.valueOf(C7996l.f30136lo))), Tuples3.m27680a(StaticSettingId.LowLevelDnsServfailOnUpstreamsFailure, new LowLevelSettingsCatalog2(C7996l.f29159On, Integer.valueOf(C7996l.f29117Nn))), Tuples3.m27680a(StaticSettingId.LowLevelDnsFallbackForNonFallbackDomains, new LowLevelSettingsCatalog2(C7996l.f29075Mn, Integer.valueOf(C7996l.f29033Ln))), Tuples3.m27680a(StaticSettingId.LowLevelDnsUpstreamsValidation, new LowLevelSettingsCatalog2(C7996l.f29243Qn, Integer.valueOf(C7996l.f29201Pn))), Tuples3.m27680a(StaticSettingId.LowLevelDnsFilterSecureDns, new LowLevelSettingsCatalog2(C7996l.f29793do, Integer.valueOf(C7996l.f29665ao))), Tuples3.m27680a(StaticSettingId.LowLevelDnsPostQuantumCryptography, new LowLevelSettingsCatalog2(C7996l.f29203Pp, Integer.valueOf(C7996l.f29161Op))), Tuples3.m27680a(StaticSettingId.LowLevelFilteringHarCapture, new LowLevelSettingsCatalog2(C7996l.f30094kp, Integer.valueOf(C7996l.f30009ip))), Tuples3.m27680a(StaticSettingId.LowLevelHttpsEnableEch, new LowLevelSettingsCatalog2(C7996l.f30394ro, Integer.valueOf(C7996l.f30351qo))), Tuples3.m27680a(StaticSettingId.LowLevelHttpsOcspCheck, new LowLevelSettingsCatalog2(C7996l.f30480to, Integer.valueOf(C7996l.f30437so))), Tuples3.m27680a(StaticSettingId.LowLevelHttpsHttp3Filtering, new LowLevelSettingsCatalog2(C7996l.f29880fp, Integer.valueOf(C7996l.f29837ep))), Tuples3.m27680a(StaticSettingId.LowLevelProxyFilterDnsRequests, new LowLevelSettingsCatalog2(C7996l.f29621Zn, Integer.valueOf(C7996l.f29579Yn))), Tuples3.m27680a(StaticSettingId.LowLevelProtectionPortRanges, new LowLevelSettingsCatalog2(C7996l.f29329Sp, Integer.valueOf(C7996l.f29287Rp))), Tuples3.m27680a(StaticSettingId.LowLevelProtectionRemovedHtmlLog, new LowLevelSettingsCatalog2(C7996l.f29539Xp, Integer.valueOf(C7996l.f29497Wp))), Tuples3.m27680a(StaticSettingId.LowLevelProtectionScriptletsDebugging, new LowLevelSettingsCatalog2(C7996l.f28864Hm, Integer.valueOf(C7996l.f28822Gm))), Tuples3.m27680a(StaticSettingId.LowLevelProtectionExcludedApps, new LowLevelSettingsCatalog2(C7996l.f28950Jo, Integer.valueOf(C7996l.f28908Io))), Tuples3.m27680a(StaticSettingId.LowLevelProtectionBypassQuicPackages, new LowLevelSettingsCatalog2(C7996l.f29326Sm, Integer.valueOf(C7996l.f29284Rm))), Tuples3.m27680a(StaticSettingId.LowLevelProtectionReconfigureAutoProxy, new LowLevelSettingsCatalog2(C7996l.f29413Up, Integer.valueOf(C7996l.f29371Tp))), Tuples3.m27680a(StaticSettingId.LowLevelProtectionIpv6Filtering, new LowLevelSettingsCatalog2(C7996l.f30696yp, Integer.valueOf(C7996l.f30653xp))), Tuples3.m27680a(StaticSettingId.LowLevelProtectionExcludedIpv4Routes, new LowLevelSettingsCatalog2(C7996l.f30352qp, Integer.valueOf(C7996l.f30309pp))), Tuples3.m27680a(StaticSettingId.LowLevelProtectionExcludedIpv6Routes, new LowLevelSettingsCatalog2(C7996l.f28567Ap, Integer.valueOf(C7996l.f30739zp))), Tuples3.m27680a(StaticSettingId.LowLevelProtectionTcpKeepAlive, new LowLevelSettingsCatalog2(C7996l.f28739Ep, null)), Tuples3.m27680a(StaticSettingId.LowLevelVpnRevocationRecoveryDelay, new LowLevelSettingsCatalog2(C7996l.f30267oq, Integer.valueOf(C7996l.f30224nq))), Tuples3.m27680a(StaticSettingId.LowLevelVpnRevocationRecoveryRescheduleDelay, new LowLevelSettingsCatalog2(C7996l.f30353qq, Integer.valueOf(C7996l.f30310pq))), Tuples3.m27680a(StaticSettingId.LowLevelVpnMtu, new LowLevelSettingsCatalog2(C7996l.f30181mq, Integer.valueOf(C7996l.f30095kq))), Tuples3.m27680a(StaticSettingId.LowLevelVpnWritePcap, new LowLevelSettingsCatalog2(C7996l.f30439sq, Integer.valueOf(C7996l.f30396rq))), Tuples3.m27680a(StaticSettingId.LowLevelVpnIncludeGateway, new LowLevelSettingsCatalog2(C7996l.f30180mp, Integer.valueOf(C7996l.f30137lp))), Tuples3.m27680a(StaticSettingId.LowLevelVpnIpv4Address, new LowLevelSettingsCatalog2(C7996l.f30266op, Integer.valueOf(C7996l.f30223np))), Tuples3.m27680a(StaticSettingId.LowLevelVpnForceIpv4DefaultRoute, new LowLevelSettingsCatalog2(C7996l.f30524up, Integer.valueOf(C7996l.f30481tp))), Tuples3.m27680a(StaticSettingId.LowLevelVpnForceIpv4ComplexRoute, new LowLevelSettingsCatalog2(C7996l.f30438sp, Integer.valueOf(C7996l.f30395rp))), Tuples3.m27680a(StaticSettingId.LowLevelVpnIpv6Address, new LowLevelSettingsCatalog2(C7996l.f30610wp, Integer.valueOf(C7996l.f30567vp))), Tuples3.m27680a(StaticSettingId.LowLevelMiscDeveloperTools, new LowLevelSettingsCatalog2(C7996l.f30482tq, null)), Tuples3.m27680a(StaticSettingId.LowLevelMiscSimplifiedUiMode, new LowLevelSettingsCatalog2(C7996l.f29752cq, null)), Tuples3.m27680a(StaticSettingId.LowLevelMiscSamsungPayDetection, new LowLevelSettingsCatalog2(C7996l.f28781Fo, Integer.valueOf(C7996l.f30566vo))), Tuples3.m27680a(StaticSettingId.LowLevelMiscExportDatabase, new LowLevelSettingsCatalog2(C7996l.f29286Ro, Integer.valueOf(C7996l.f29244Qo))));

    @StringRes
    /* JADX INFO: renamed from: a */
    public final int m35604a(StaticSettingId id) {
        Intrinsics3.m34267g(id, "id");
        Integer description = m35605b(id).getDescription();
        if (description != null) {
            return description.intValue();
        }
        throw new IllegalArgumentException(("The row " + id + " has no description of its own").toString());
    }

    /* JADX INFO: renamed from: b */
    public final LowLevelSettingsCatalog2 m35605b(StaticSettingId id) {
        Intrinsics3.m34267g(id, "id");
        return (LowLevelSettingsCatalog2) Maps2.m28279i(texts, id);
    }

    @StringRes
    /* JADX INFO: renamed from: c */
    public final int m35606c(StaticSettingId id) {
        Intrinsics3.m34267g(id, "id");
        return m35605b(id).getTitle();
    }
}
