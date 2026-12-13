package p534y;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.List;
import p026C5.OptionalHolder;
import p084I3.DnsServer;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: y.f, reason: use source file name */
/* JADX INFO: compiled from: DnsSettings.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R*\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR*\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010\u000f\u001a\u0004\b\u0006\u0010\u0010\"\u0004\b\u0011\u0010\u0012R$\u0010\u001a\u001a\u0004\u0018\u00010\u00148\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017\"\u0004\b\u0018\u0010\u0019R*\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u000f\u001a\u0004\b\u001d\u0010\u0010\"\u0004\b\u001e\u0010\u0012R$\u0010!\u001a\u0004\u0018\u00010\u00148\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u0016\u001a\u0004\b\u001c\u0010\u0017\"\u0004\b \u0010\u0019¨\u0006\""}, m34209d2 = {"Ly/f;", "", "<init>", "()V", "LC5/b;", "LI3/b;", "a", "LC5/b;", "b", "()LC5/b;", "g", "(LC5/b;)V", "dnsServer", "", "Ly/b;", "Ljava/util/List;", "()Ljava/util/List;", "f", "(Ljava/util/List;)V", "dnsFilters", "", "c", "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", "h", "(Ljava/lang/Boolean;)V", "overrideDnsFilters", "", DateTokenConverter.CONVERTER_KEY, "e", "j", "userRules", IntegerTokenConverter.CONVERTER_KEY, "overrideUserRules", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class DnsSettings {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public OptionalHolder<DnsServer> dnsServer;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public List<DnsFilterInfo> dnsFilters;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public Boolean overrideDnsFilters;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public List<String> userRules;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public Boolean overrideUserRules;

    /* JADX INFO: renamed from: a */
    public final List<DnsFilterInfo> m40251a() {
        return this.dnsFilters;
    }

    /* JADX INFO: renamed from: b */
    public final OptionalHolder<DnsServer> m40252b() {
        return this.dnsServer;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final Boolean getOverrideDnsFilters() {
        return this.overrideDnsFilters;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final Boolean getOverrideUserRules() {
        return this.overrideUserRules;
    }

    /* JADX INFO: renamed from: e */
    public final List<String> m40255e() {
        return this.userRules;
    }

    /* JADX INFO: renamed from: f */
    public final void m40256f(List<DnsFilterInfo> list) {
        this.dnsFilters = list;
    }

    /* JADX INFO: renamed from: g */
    public final void m40257g(OptionalHolder<DnsServer> optionalHolder) {
        this.dnsServer = optionalHolder;
    }

    /* JADX INFO: renamed from: h */
    public final void m40258h(Boolean bool) {
        this.overrideDnsFilters = bool;
    }

    /* JADX INFO: renamed from: i */
    public final void m40259i(Boolean bool) {
        this.overrideUserRules = bool;
    }

    /* JADX INFO: renamed from: j */
    public final void m40260j(List<String> list) {
        this.userRules = list;
    }
}
