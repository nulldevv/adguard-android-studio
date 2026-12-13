package p339j;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import com.adguard.android.management.filtering.FilteringManager;
import p037E0.PlusManager;
import p238a3.JsonSerializer2;
import p459v.DistributionManager;
import p469w.DnsFilteringManager;
import p509F2.Logger2;
import p509F2.LoggerFactory;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: j.a, reason: use source file name */
/* JADX INFO: compiled from: ApplySettingsManager.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u0000 \u00182\u00020\u0001:\u0001\u000eB/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, m19802d2 = {"Lj/a;", "", "Lw/b;", "dnsFilteringManager", "Lcom/adguard/android/management/filtering/a;", "filteringManager", "LE0/a;", "plusManager", "Lv/a;", "distributionManager", "La3/c;", "jsonSerializer", "<init>", "(Lw/b;Lcom/adguard/android/management/filtering/a;LE0/a;Lv/a;La3/c;)V", "a", "Lw/b;", "b", "Lcom/adguard/android/management/filtering/a;", "c", "LE0/a;", DateTokenConverter.CONVERTER_KEY, "Lv/a;", "e", "La3/c;", "f", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class ApplySettingsManager {

    /* JADX INFO: renamed from: g */
    public static final Logger2 f16116g = LoggerFactory.f1319a.m1582b(Reflection.m19809b(ApplySettingsManager.class));

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final DnsFilteringManager dnsFilteringManager;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final FilteringManager filteringManager;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final PlusManager plusManager;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final DistributionManager distributionManager;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final JsonSerializer2 jsonSerializer;

    public ApplySettingsManager(DnsFilteringManager dnsFilteringManager, FilteringManager filteringManager, PlusManager plusManager, DistributionManager distributionManager, JsonSerializer2 jsonSerializer) {
        Intrinsics.m19859f(dnsFilteringManager, "dnsFilteringManager");
        Intrinsics.m19859f(filteringManager, "filteringManager");
        Intrinsics.m19859f(plusManager, "plusManager");
        Intrinsics.m19859f(distributionManager, "distributionManager");
        Intrinsics.m19859f(jsonSerializer, "jsonSerializer");
        this.dnsFilteringManager = dnsFilteringManager;
        this.filteringManager = filteringManager;
        this.plusManager = plusManager;
        this.distributionManager = distributionManager;
        this.jsonSerializer = jsonSerializer;
    }
}
