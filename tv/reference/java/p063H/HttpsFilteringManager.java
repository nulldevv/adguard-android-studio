package p063H;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.management.https.HttpsFilteringMode;
import java.util.List;
import p180U.HttpsFilteringSettingsImpexParamsProvider;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: H.g, reason: use source file name */
/* JADX INFO: compiled from: HttpsFilteringManager.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u00012\u00020\u0002:\u0003\f\r\u000eJ\u000f\u0010\u0004\u001a\u00020\u0003H&¢\u0006\u0004\b\u0004\u0010\u0005J\u0011\u0010\u0007\u001a\u0004\u0018\u00010\u0006H&¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b\n\u0010\u000b¨\u0006\u000f"}, m19802d2 = {"LH/g;", "", "LU/b;", "LH/g$b;", "I", "()LH/g$b;", "LH/g$c;", "e0", "()LH/g$c;", "LH/f;", "x0", "()LH/f;", "a", "b", "c", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public interface HttpsFilteringManager extends HttpsFilteringSettingsImpexParamsProvider {

    /* JADX INFO: renamed from: H.g$a */
    /* JADX INFO: compiled from: HttpsFilteringManager.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m19802d2 = {"LH/g$a;", "", "<init>", "()V", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class a {

        /* JADX INFO: renamed from: a */
        public static final a f1666a = new a();
    }

    /* JADX INFO: renamed from: H.g$b, reason: from toString */
    /* JADX INFO: compiled from: HttpsFilteringManager.kt */
    @Metadata(m19801d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m19802d2 = {"LH/g$b;", "", "LH/i;", "httpsFilteringState", "<init>", "(LH/i;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "LH/i;", "()LH/i;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final /* data */ class ParamsForNetworkEnvironment {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final HttpsFilteringState httpsFilteringState;

        public ParamsForNetworkEnvironment(HttpsFilteringState httpsFilteringState) {
            Intrinsics.m19859f(httpsFilteringState, "httpsFilteringState");
            this.httpsFilteringState = httpsFilteringState;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final HttpsFilteringState getHttpsFilteringState() {
            return this.httpsFilteringState;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ParamsForNetworkEnvironment) && Intrinsics.m19854a(this.httpsFilteringState, ((ParamsForNetworkEnvironment) other).httpsFilteringState);
        }

        public int hashCode() {
            return this.httpsFilteringState.hashCode();
        }

        public String toString() {
            return "ParamsForNetworkEnvironment(httpsFilteringState=" + this.httpsFilteringState + ")";
        }
    }

    /* JADX INFO: renamed from: H.g$c, reason: from toString */
    /* JADX INFO: compiled from: HttpsFilteringManager.kt */
    @Metadata(m19801d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0017\b\u0086\b\u0018\u00002\u00020\u0001BU\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\t\u0012\u0006\u0010\r\u001a\u00020\t\u0012\u0006\u0010\u000e\u001a\u00020\t\u0012\u0006\u0010\u000f\u001a\u00020\t¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0018\u001a\u00020\t2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b&\u0010(R\u0017\u0010\u000b\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b)\u0010'\u001a\u0004\b\u001a\u0010(R\u0017\u0010\f\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b$\u0010'\u001a\u0004\b*\u0010(R\u0017\u0010\r\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u001c\u0010'\u001a\u0004\b\u001e\u0010(R\u0017\u0010\u000e\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b \u0010'\u001a\u0004\b\"\u0010(R\u0017\u0010\u000f\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b*\u0010'\u001a\u0004\b)\u0010(¨\u0006+"}, m19802d2 = {"LH/g$c;", "", "Lcom/adguard/android/management/https/HttpsFilteringMode;", "httpsFilteringMode", "LH/i;", "httpsFilteringState", "", "", "httpsFilteringExceptionsList", "", "filterWithEvCertificate", "echEnabled", "ocspCheckEnabled", "enableTls13", "enforceCertificateTransparency", "http3FilteringEnabled", "<init>", "(Lcom/adguard/android/management/https/HttpsFilteringMode;LH/i;Ljava/util/List;ZZZZZZ)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Lcom/adguard/android/management/https/HttpsFilteringMode;", "g", "()Lcom/adguard/android/management/https/HttpsFilteringMode;", "b", "LH/i;", "h", "()LH/i;", "c", "Ljava/util/List;", "f", "()Ljava/util/List;", DateTokenConverter.CONVERTER_KEY, "Z", "()Z", "e", IntegerTokenConverter.CONVERTER_KEY, "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final /* data */ class ParamsForProtection {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final HttpsFilteringMode httpsFilteringMode;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final HttpsFilteringState httpsFilteringState;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public final List<String> httpsFilteringExceptionsList;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        public final boolean filterWithEvCertificate;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
        public final boolean echEnabled;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
        public final boolean ocspCheckEnabled;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
        public final boolean enableTls13;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
        public final boolean enforceCertificateTransparency;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
        public final boolean http3FilteringEnabled;

        public ParamsForProtection(HttpsFilteringMode httpsFilteringMode, HttpsFilteringState httpsFilteringState, List<String> httpsFilteringExceptionsList, boolean z9, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14) {
            Intrinsics.m19859f(httpsFilteringMode, "httpsFilteringMode");
            Intrinsics.m19859f(httpsFilteringState, "httpsFilteringState");
            Intrinsics.m19859f(httpsFilteringExceptionsList, "httpsFilteringExceptionsList");
            this.httpsFilteringMode = httpsFilteringMode;
            this.httpsFilteringState = httpsFilteringState;
            this.httpsFilteringExceptionsList = httpsFilteringExceptionsList;
            this.filterWithEvCertificate = z9;
            this.echEnabled = z10;
            this.ocspCheckEnabled = z11;
            this.enableTls13 = z12;
            this.enforceCertificateTransparency = z13;
            this.http3FilteringEnabled = z14;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final boolean getEchEnabled() {
            return this.echEnabled;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final boolean getEnableTls13() {
            return this.enableTls13;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final boolean getEnforceCertificateTransparency() {
            return this.enforceCertificateTransparency;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final boolean getFilterWithEvCertificate() {
            return this.filterWithEvCertificate;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final boolean getHttp3FilteringEnabled() {
            return this.http3FilteringEnabled;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ParamsForProtection)) {
                return false;
            }
            ParamsForProtection paramsForProtection = (ParamsForProtection) other;
            return this.httpsFilteringMode == paramsForProtection.httpsFilteringMode && Intrinsics.m19854a(this.httpsFilteringState, paramsForProtection.httpsFilteringState) && Intrinsics.m19854a(this.httpsFilteringExceptionsList, paramsForProtection.httpsFilteringExceptionsList) && this.filterWithEvCertificate == paramsForProtection.filterWithEvCertificate && this.echEnabled == paramsForProtection.echEnabled && this.ocspCheckEnabled == paramsForProtection.ocspCheckEnabled && this.enableTls13 == paramsForProtection.enableTls13 && this.enforceCertificateTransparency == paramsForProtection.enforceCertificateTransparency && this.http3FilteringEnabled == paramsForProtection.http3FilteringEnabled;
        }

        /* JADX INFO: renamed from: f */
        public final List<String> m1993f() {
            return this.httpsFilteringExceptionsList;
        }

        /* JADX INFO: renamed from: g, reason: from getter */
        public final HttpsFilteringMode getHttpsFilteringMode() {
            return this.httpsFilteringMode;
        }

        /* JADX INFO: renamed from: h, reason: from getter */
        public final HttpsFilteringState getHttpsFilteringState() {
            return this.httpsFilteringState;
        }

        public int hashCode() {
            return (((((((((((((((this.httpsFilteringMode.hashCode() * 31) + this.httpsFilteringState.hashCode()) * 31) + this.httpsFilteringExceptionsList.hashCode()) * 31) + Boolean.hashCode(this.filterWithEvCertificate)) * 31) + Boolean.hashCode(this.echEnabled)) * 31) + Boolean.hashCode(this.ocspCheckEnabled)) * 31) + Boolean.hashCode(this.enableTls13)) * 31) + Boolean.hashCode(this.enforceCertificateTransparency)) * 31) + Boolean.hashCode(this.http3FilteringEnabled);
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final boolean getOcspCheckEnabled() {
            return this.ocspCheckEnabled;
        }

        public String toString() {
            return "ParamsForProtection(httpsFilteringMode=" + this.httpsFilteringMode + ", httpsFilteringState=" + this.httpsFilteringState + ", httpsFilteringExceptionsList=" + this.httpsFilteringExceptionsList + ", filterWithEvCertificate=" + this.filterWithEvCertificate + ", echEnabled=" + this.echEnabled + ", ocspCheckEnabled=" + this.ocspCheckEnabled + ", enableTls13=" + this.enableTls13 + ", enforceCertificateTransparency=" + this.enforceCertificateTransparency + ", http3FilteringEnabled=" + this.http3FilteringEnabled + ")";
        }
    }

    /* JADX INFO: renamed from: I */
    ParamsForNetworkEnvironment mo1984I();

    /* JADX INFO: renamed from: e0 */
    ParamsForProtection mo1985e0();

    /* JADX INFO: renamed from: x0 */
    HttpsFilteringChecker mo1986x0();
}
