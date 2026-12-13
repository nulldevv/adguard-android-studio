package p370j;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p030D.FilteringSettings;
import p101K0.PlusSettings;
import p524x.DistributionSettings;
import p534y.DnsSettings;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: j.b, reason: use source file name */
/* JADX INFO: compiled from: DataToApply.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\"\u0010\u000b\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\"\u0010\u0012\u001a\u00020\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\"\u0010\u0019\u001a\u00020\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\"\u0010\u001f\u001a\u00020\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u001b\u001a\u0004\b\u0005\u0010\u001c\"\u0004\b\u001d\u0010\u001e¨\u0006 "}, m34209d2 = {"Lj/b;", "", "<init>", "()V", "Ly/f;", "a", "Ly/f;", "b", "()Ly/f;", "setDnsSettings", "(Ly/f;)V", "dnsSettings", "LD/g;", "LD/g;", "c", "()LD/g;", "setFilteringSettings", "(LD/g;)V", "filteringSettings", "LK0/c;", "LK0/c;", DateTokenConverter.CONVERTER_KEY, "()LK0/c;", "setPlusSettings", "(LK0/c;)V", "plusSettings", "Lx/c;", "Lx/c;", "()Lx/c;", "setDistributionSettings", "(Lx/c;)V", "distributionSettings", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class DataToApply {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public DnsSettings dnsSettings = new DnsSettings();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public FilteringSettings filteringSettings = new FilteringSettings();

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public PlusSettings plusSettings = new PlusSettings();

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public DistributionSettings distributionSettings = new DistributionSettings();

    /* JADX INFO: renamed from: a, reason: from getter */
    public final DistributionSettings getDistributionSettings() {
        return this.distributionSettings;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final DnsSettings getDnsSettings() {
        return this.dnsSettings;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final FilteringSettings getFilteringSettings() {
        return this.filteringSettings;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final PlusSettings getPlusSettings() {
        return this.plusSettings;
    }
}
