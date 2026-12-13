package p330f3;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.flm.protobuf.Configuration;
import com.adguard.flm.protobuf.FilterListType;
import com.adguard.flm.protobuf.FiltersCompilationPolicy;
import kotlinx.datetime.internal.dateCalculations;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: f3.e, reason: use source file name */
/* JADX INFO: compiled from: FlmConfigurationFactory.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0010\u0018\u0000 \"2\u00020\u0001:\u0001\u0016BO\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\u0006\u0010\t\u001a\u00020\u0004\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\n\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010B)\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\u000f\u0010\u0011B9\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\u0006\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\u000f\u0010\u0012J\r\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\u0013¢\u0006\u0004\b\u0016\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0018R\u0014\u0010\u0006\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0018R\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u0018R\u0014\u0010\b\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0018R\u0014\u0010\t\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u0018R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010\f\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u001eR\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!¨\u0006#"}, m34209d2 = {"Lf3/e;", "", "Lf3/f;", "env", "", "metadataUrl", "metadataLocalesUrl", "dnsMetadataUrl", "dnsMetadataLocalesUrl", "locale", "", "defaultExpiresPeriodSec", "requestTimeoutMs", "", "autoLiftUpDatabase", "<init>", "(Lf3/f;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IIZ)V", "(Lf3/f;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "(Lf3/f;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Lcom/adguard/flm/protobuf/Configuration;", "b", "()Lcom/adguard/flm/protobuf/Configuration;", "a", "Lf3/f;", "Ljava/lang/String;", "c", DateTokenConverter.CONVERTER_KEY, "e", "f", "g", "I", "h", IntegerTokenConverter.CONVERTER_KEY, "Z", "j", "adguard_release"}, m34210k = 1, m34211mv = {1, 9, 0})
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

    public FlmConfigurationFactory(FlmPlatformEnvironment env, String metadataUrl, String metadataLocalesUrl, String dnsMetadataUrl, String dnsMetadataLocalesUrl, String locale, int i10, int i11, boolean z9) {
        Intrinsics3.m34267g(env, "env");
        Intrinsics3.m34267g(metadataUrl, "metadataUrl");
        Intrinsics3.m34267g(metadataLocalesUrl, "metadataLocalesUrl");
        Intrinsics3.m34267g(dnsMetadataUrl, "dnsMetadataUrl");
        Intrinsics3.m34267g(dnsMetadataLocalesUrl, "dnsMetadataLocalesUrl");
        Intrinsics3.m34267g(locale, "locale");
        this.env = env;
        this.metadataUrl = metadataUrl;
        this.metadataLocalesUrl = metadataLocalesUrl;
        this.dnsMetadataUrl = dnsMetadataUrl;
        this.dnsMetadataLocalesUrl = dnsMetadataLocalesUrl;
        this.locale = locale;
        this.defaultExpiresPeriodSec = i10;
        this.requestTimeoutMs = i11;
        this.autoLiftUpDatabase = z9;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public final Configuration m28158a() {
        return new Configuration(FilterListType.DNS, this.env.getWorkingDirectory() + "/dns", this.locale, this.defaultExpiresPeriodSec, new FiltersCompilationPolicy(this.env.mo28151a(), null, 2, 0 == true ? 1 : 0), this.dnsMetadataUrl, this.dnsMetadataLocalesUrl, this.requestTimeoutMs, this.autoLiftUpDatabase, null, null, this.env.getAppName(), this.env.getAppVersion(), false, null, 0, 0, null, null, 517632, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: b */
    public final Configuration m28159b() {
        return new Configuration(FilterListType.STANDARD, this.env.getWorkingDirectory() + "/standard", this.locale, this.defaultExpiresPeriodSec, new FiltersCompilationPolicy(this.env.mo28151a(), null, 2, 0 == true ? 1 : 0), this.metadataUrl, this.metadataLocalesUrl, this.requestTimeoutMs, this.autoLiftUpDatabase, null, null, this.env.getAppName(), this.env.getAppVersion(), false, null, 0, 0, null, null, 517632, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FlmConfigurationFactory(FlmPlatformEnvironment env, String metadataUrl, String metadataLocalesUrl, String locale) {
        this(env, metadataUrl, metadataLocalesUrl, metadataUrl, metadataLocalesUrl, locale, dateCalculations.SECONDS_PER_DAY, 60000, true);
        Intrinsics3.m34267g(env, "env");
        Intrinsics3.m34267g(metadataUrl, "metadataUrl");
        Intrinsics3.m34267g(metadataLocalesUrl, "metadataLocalesUrl");
        Intrinsics3.m34267g(locale, "locale");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FlmConfigurationFactory(FlmPlatformEnvironment env, String metadataUrl, String metadataLocalesUrl, String dnsMetadataUrl, String dnsMetadataLocalesUrl, String locale) {
        this(env, metadataUrl, metadataLocalesUrl, dnsMetadataUrl, dnsMetadataLocalesUrl, locale, dateCalculations.SECONDS_PER_DAY, 60000, true);
        Intrinsics3.m34267g(env, "env");
        Intrinsics3.m34267g(metadataUrl, "metadataUrl");
        Intrinsics3.m34267g(metadataLocalesUrl, "metadataLocalesUrl");
        Intrinsics3.m34267g(dnsMetadataUrl, "dnsMetadataUrl");
        Intrinsics3.m34267g(dnsMetadataLocalesUrl, "dnsMetadataLocalesUrl");
        Intrinsics3.m34267g(locale, "locale");
    }
}
