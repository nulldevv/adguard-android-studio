package p534y;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.storage.DnsFallbackUpstreamsType;
import java.util.List;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: y.g, reason: use source file name */
/* JADX INFO: compiled from: DnsSettingsFromLink.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R$\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR$\u0010\u000e\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\u0006\u001a\u0004\b\u0005\u0010\b\"\u0004\b\r\u0010\nR$\u0010\u0015\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R*\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0018\u001a\u0004\b\f\u0010\u0019\"\u0004\b\u001a\u0010\u001bR$\u0010$\u001a\u0004\u0018\u00010\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R$\u0010*\u001a\u0004\u0018\u00010%8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010&\u001a\u0004\b\u001e\u0010'\"\u0004\b(\u0010)¨\u0006+"}, m34209d2 = {"Ly/g;", "", "<init>", "()V", "", "a", "Ljava/lang/Boolean;", "c", "()Ljava/lang/Boolean;", IntegerTokenConverter.CONVERTER_KEY, "(Ljava/lang/Boolean;)V", "dnsModuleEnabled", "b", "g", "dnsFilteringEnabled", "", "Ljava/lang/String;", DateTokenConverter.CONVERTER_KEY, "()Ljava/lang/String;", "j", "(Ljava/lang/String;)V", "dnsServer", "", "Ly/b;", "Ljava/util/List;", "()Ljava/util/List;", "h", "(Ljava/util/List;)V", "dnsFilters", "Lcom/adguard/android/storage/DnsFallbackUpstreamsType;", "e", "Lcom/adguard/android/storage/DnsFallbackUpstreamsType;", "f", "()Lcom/adguard/android/storage/DnsFallbackUpstreamsType;", "l", "(Lcom/adguard/android/storage/DnsFallbackUpstreamsType;)V", "fallbackUpstreamsType", "", "Ljava/lang/Long;", "()Ljava/lang/Long;", "k", "(Ljava/lang/Long;)V", "dnsTimeout", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class DnsSettingsFromLink {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public Boolean dnsModuleEnabled;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public Boolean dnsFilteringEnabled;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public String dnsServer;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public List<DnsFilterInfo> dnsFilters;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public DnsFallbackUpstreamsType fallbackUpstreamsType;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public Long dnsTimeout;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Boolean getDnsFilteringEnabled() {
        return this.dnsFilteringEnabled;
    }

    /* JADX INFO: renamed from: b */
    public final List<DnsFilterInfo> m40262b() {
        return this.dnsFilters;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final Boolean getDnsModuleEnabled() {
        return this.dnsModuleEnabled;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getDnsServer() {
        return this.dnsServer;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final Long getDnsTimeout() {
        return this.dnsTimeout;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final DnsFallbackUpstreamsType getFallbackUpstreamsType() {
        return this.fallbackUpstreamsType;
    }

    /* JADX INFO: renamed from: g */
    public final void m40267g(Boolean bool) {
        this.dnsFilteringEnabled = bool;
    }

    /* JADX INFO: renamed from: h */
    public final void m40268h(List<DnsFilterInfo> list) {
        this.dnsFilters = list;
    }

    /* JADX INFO: renamed from: i */
    public final void m40269i(Boolean bool) {
        this.dnsModuleEnabled = bool;
    }

    /* JADX INFO: renamed from: j */
    public final void m40270j(String str) {
        this.dnsServer = str;
    }

    /* JADX INFO: renamed from: k */
    public final void m40271k(Long l10) {
        this.dnsTimeout = l10;
    }

    /* JADX INFO: renamed from: l */
    public final void m40272l(DnsFallbackUpstreamsType dnsFallbackUpstreamsType) {
        this.fallbackUpstreamsType = dnsFallbackUpstreamsType;
    }
}
