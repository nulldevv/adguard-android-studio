package p404m0;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p020C.ExtensionsSettingsFromLink;
import p030D.FilteringSettingsFromLink;
import p090J.HttpsFilteringSettingsFromLink;
import p241Y0.ProtectionSettingsFromLink;
import p534y.DnsSettingsFromLink;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: m0.a, reason: use source file name */
/* JADX INFO: compiled from: DataToImport.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\"\u0010\n\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0005\u0010\u0007\"\u0004\b\b\u0010\tR\"\u0010\u0012\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\"\u0010\u0018\u001a\u00020\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u0014\u001a\u0004\b\f\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\"\u0010 \u001a\u00020\u00198\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\"\u0010&\u001a\u00020!8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\"\u001a\u0004\b\u001a\u0010#\"\u0004\b$\u0010%¨\u0006'"}, m34209d2 = {"Lm0/a;", "", "<init>", "()V", "Ly/g;", "a", "Ly/g;", "()Ly/g;", "setDnsSettings", "(Ly/g;)V", "dnsSettings", "LD/h;", "b", "LD/h;", "c", "()LD/h;", "setFilteringSettings", "(LD/h;)V", "filteringSettings", "LC/i;", "LC/i;", "()LC/i;", "setExtensionsSettings", "(LC/i;)V", "extensionsSettings", "LY0/b;", DateTokenConverter.CONVERTER_KEY, "LY0/b;", "e", "()LY0/b;", "setProtectionSettings", "(LY0/b;)V", "protectionSettings", "LJ/k;", "LJ/k;", "()LJ/k;", "setHttpsFilteringSettingsFromLink", "(LJ/k;)V", "httpsFilteringSettingsFromLink", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class DataToImport {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public DnsSettingsFromLink dnsSettings = new DnsSettingsFromLink();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public FilteringSettingsFromLink filteringSettings = new FilteringSettingsFromLink();

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public ExtensionsSettingsFromLink extensionsSettings = new ExtensionsSettingsFromLink();

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public ProtectionSettingsFromLink protectionSettings = new ProtectionSettingsFromLink();

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public HttpsFilteringSettingsFromLink httpsFilteringSettingsFromLink = new HttpsFilteringSettingsFromLink();

    /* JADX INFO: renamed from: a, reason: from getter */
    public final DnsSettingsFromLink getDnsSettings() {
        return this.dnsSettings;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final ExtensionsSettingsFromLink getExtensionsSettings() {
        return this.extensionsSettings;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final FilteringSettingsFromLink getFilteringSettings() {
        return this.filteringSettings;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final HttpsFilteringSettingsFromLink getHttpsFilteringSettingsFromLink() {
        return this.httpsFilteringSettingsFromLink;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final ProtectionSettingsFromLink getProtectionSettings() {
        return this.protectionSettings;
    }
}
