package p352k2;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.flm.protobuf.Configuration;
import com.adguard.flm.protobuf.FilterListType;
import com.adguard.flm.protobuf.FiltersCompilationPolicy;
import kotlinx.datetime.internal.dateCalculations;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: k2.e, reason: use source file name */
/* JADX INFO: compiled from: FlmConfigurationFactory.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0010\u0018\u0000 \"2\u00020\u0001:\u0001\u0016BO\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\u0006\u0010\t\u001a\u00020\u0004\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\n\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010B)\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\u000f\u0010\u0011B9\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\u0006\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\u000f\u0010\u0012J\r\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\u0013¢\u0006\u0004\b\u0016\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0018R\u0014\u0010\u0006\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0018R\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u0018R\u0014\u0010\b\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0018R\u0014\u0010\t\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u0018R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010\f\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u001eR\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!¨\u0006#"}, m19802d2 = {"Lk2/e;", "", "Lk2/f;", "env", "", "metadataUrl", "metadataLocalesUrl", "dnsMetadataUrl", "dnsMetadataLocalesUrl", "locale", "", "defaultExpiresPeriodSec", "requestTimeoutMs", "", "autoLiftUpDatabase", "<init>", "(Lk2/f;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IIZ)V", "(Lk2/f;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "(Lk2/f;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Lcom/adguard/flm/protobuf/Configuration;", "b", "()Lcom/adguard/flm/protobuf/Configuration;", "a", "Lk2/f;", "Ljava/lang/String;", "c", DateTokenConverter.CONVERTER_KEY, "e", "f", "g", "I", "h", IntegerTokenConverter.CONVERTER_KEY, "Z", "j", "adguard_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class FlmConfigurationFactory {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final FlmPlatformEnvironment env;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final String metadataUrl;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final String metadataLocalesUrl;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final String dnsMetadataUrl;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final String dnsMetadataLocalesUrl;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final String locale;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final int defaultExpiresPeriodSec;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final int requestTimeoutMs;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final boolean autoLiftUpDatabase;

    public FlmConfigurationFactory(FlmPlatformEnvironment env, String metadataUrl, String metadataLocalesUrl, String dnsMetadataUrl, String dnsMetadataLocalesUrl, String locale, int i9, int i10, boolean z9) {
        Intrinsics.m19859f(env, "env");
        Intrinsics.m19859f(metadataUrl, "metadataUrl");
        Intrinsics.m19859f(metadataLocalesUrl, "metadataLocalesUrl");
        Intrinsics.m19859f(dnsMetadataUrl, "dnsMetadataUrl");
        Intrinsics.m19859f(dnsMetadataLocalesUrl, "dnsMetadataLocalesUrl");
        Intrinsics.m19859f(locale, "locale");
        this.env = env;
        this.metadataUrl = metadataUrl;
        this.metadataLocalesUrl = metadataLocalesUrl;
        this.dnsMetadataUrl = dnsMetadataUrl;
        this.dnsMetadataLocalesUrl = dnsMetadataLocalesUrl;
        this.locale = locale;
        this.defaultExpiresPeriodSec = i9;
        this.requestTimeoutMs = i10;
        this.autoLiftUpDatabase = z9;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public final Configuration m19225a() {
        return new Configuration(FilterListType.DNS, this.env.getWorkingDirectory() + "/dns", this.locale, this.defaultExpiresPeriodSec, new FiltersCompilationPolicy(this.env.mo19220e(), null, 2, 0 == true ? 1 : 0), this.dnsMetadataUrl, this.dnsMetadataLocalesUrl, this.requestTimeoutMs, this.autoLiftUpDatabase, null, null, this.env.getAppName(), this.env.getAppVersion(), false, null, 0, 0, null, null, 517632, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: b */
    public final Configuration m19226b() {
        return new Configuration(FilterListType.STANDARD, this.env.getWorkingDirectory() + "/standard", this.locale, this.defaultExpiresPeriodSec, new FiltersCompilationPolicy(this.env.mo19220e(), null, 2, 0 == true ? 1 : 0), this.metadataUrl, this.metadataLocalesUrl, this.requestTimeoutMs, this.autoLiftUpDatabase, null, null, this.env.getAppName(), this.env.getAppVersion(), false, null, 0, 0, null, null, 517632, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FlmConfigurationFactory(FlmPlatformEnvironment env, String metadataUrl, String metadataLocalesUrl, String locale) {
        this(env, metadataUrl, metadataLocalesUrl, metadataUrl, metadataLocalesUrl, locale, dateCalculations.SECONDS_PER_DAY, 60000, true);
        Intrinsics.m19859f(env, "env");
        Intrinsics.m19859f(metadataUrl, "metadataUrl");
        Intrinsics.m19859f(metadataLocalesUrl, "metadataLocalesUrl");
        Intrinsics.m19859f(locale, "locale");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FlmConfigurationFactory(FlmPlatformEnvironment env, String metadataUrl, String metadataLocalesUrl, String dnsMetadataUrl, String dnsMetadataLocalesUrl, String locale) {
        this(env, metadataUrl, metadataLocalesUrl, dnsMetadataUrl, dnsMetadataLocalesUrl, locale, dateCalculations.SECONDS_PER_DAY, 60000, true);
        Intrinsics.m19859f(env, "env");
        Intrinsics.m19859f(metadataUrl, "metadataUrl");
        Intrinsics.m19859f(metadataLocalesUrl, "metadataLocalesUrl");
        Intrinsics.m19859f(dnsMetadataUrl, "dnsMetadataUrl");
        Intrinsics.m19859f(dnsMetadataLocalesUrl, "dnsMetadataLocalesUrl");
        Intrinsics.m19859f(locale, "locale");
    }
}
