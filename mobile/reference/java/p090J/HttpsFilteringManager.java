package p090J;

import android.content.Intent;
import android.net.Uri;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.management.https.HttpsFilteringMode;
import java.util.List;
import java.util.Map;
import p032D1.FilteringExclusion;
import p050F.FilteringPermissionsBundle;
import p240Y.HttpsFilteringSettingsImpexParamsApplier;
import p240Y.HttpsFilteringSettingsImpexParamsProvider;
import p407m3.Future;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: J.i, reason: use source file name */
/* JADX INFO: compiled from: HttpsFilteringManager.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000¤\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b/\bf\u0018\u00002\u00020\u00012\u00020\u0002:\b\u0080\u0001\u0081\u0001\u0082\u0001\u0083\u0001J)\u0010\n\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\fH&¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\tH&¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\tH&¢\u0006\u0004\b\u0012\u0010\u0011J\u000f\u0010\u0014\u001a\u00020\u0013H&¢\u0006\u0004\b\u0014\u0010\u0015J\u0011\u0010\u0017\u001a\u0004\u0018\u00010\u0016H&¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H&¢\u0006\u0004\b\u001a\u0010\u001bJ\u0019\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\u001d\u001a\u00020\u001cH&¢\u0006\u0004\b\u001f\u0010 J/\u0010%\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010!\u001a\u00020\u00052\u0006\u0010\"\u001a\u00020\u00052\u0006\u0010$\u001a\u00020#H&¢\u0006\u0004\b%\u0010&J!\u0010)\u001a\u00020\t2\b\u0010(\u001a\u0004\u0018\u00010'2\u0006\u0010\u001d\u001a\u00020\u001cH&¢\u0006\u0004\b)\u0010*J\u0017\u0010+\u001a\u00020\u00052\u0006\u0010\u001d\u001a\u00020\u001cH&¢\u0006\u0004\b+\u0010,J\u0019\u0010/\u001a\u0004\u0018\u00010.2\u0006\u0010-\u001a\u00020\u0005H&¢\u0006\u0004\b/\u00100J\u0017\u00101\u001a\u00020#2\u0006\u0010-\u001a\u00020\u0005H&¢\u0006\u0004\b1\u00102J\u001f\u00103\u001a\u00020#2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b3\u00104J\u001f\u00105\u001a\u00020#2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b5\u00104J\u001f\u00106\u001a\u00020#2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b6\u00104J\u000f\u00108\u001a\u000207H&¢\u0006\u0004\b8\u00109J\u000f\u0010;\u001a\u00020:H&¢\u0006\u0004\b;\u0010<J\u001b\u0010?\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020>0=H&¢\u0006\u0004\b?\u0010@J\u0017\u0010B\u001a\u00020A2\u0006\u0010\u001d\u001a\u00020\u001cH&¢\u0006\u0004\bB\u0010CJ\u001f\u0010D\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\bD\u0010EJ\u000f\u0010F\u001a\u00020\tH&¢\u0006\u0004\bF\u0010\u0011J\u0017\u0010G\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\u0003H&¢\u0006\u0004\bG\u0010HJ\u001b\u0010K\u001a\u0006\u0012\u0002\b\u00030J2\u0006\u0010I\u001a\u00020\u0007H&¢\u0006\u0004\bK\u0010LJ\u000f\u0010M\u001a\u00020\tH&¢\u0006\u0004\bM\u0010\u0011J\u000f\u0010N\u001a\u00020\tH&¢\u0006\u0004\bN\u0010\u0011J\u000f\u0010O\u001a\u00020\tH&¢\u0006\u0004\bO\u0010\u0011J\u000f\u0010P\u001a\u00020\tH&¢\u0006\u0004\bP\u0010\u0011J\u0013\u0010Q\u001a\u0006\u0012\u0002\b\u00030JH&¢\u0006\u0004\bQ\u0010RJ\u000f\u0010S\u001a\u00020\tH&¢\u0006\u0004\bS\u0010\u0011J7\u0010W\u001a\u0006\u0012\u0002\b\u00030J2\u0006\u0010I\u001a\u00020\u00072\u001a\u0010V\u001a\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050U\u0012\u0006\u0012\u0004\u0018\u00010#0TH&¢\u0006\u0004\bW\u0010XJ=\u0010Z\u001a\u0006\u0012\u0002\b\u00030J2\f\u0010Y\u001a\b\u0012\u0004\u0012\u00020\u00070U2\u001a\u0010V\u001a\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050U\u0012\u0006\u0012\u0004\u0018\u00010#0TH&¢\u0006\u0004\bZ\u0010[J\u0017\u0010]\u001a\u00020\t2\u0006\u0010\\\u001a\u00020#H&¢\u0006\u0004\b]\u0010^J'\u0010`\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010_\u001a\u00020#H&¢\u0006\u0004\b`\u0010aJ'\u0010b\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010$\u001a\u00020#H&¢\u0006\u0004\bb\u0010aR\u001a\u0010e\u001a\b\u0012\u0004\u0012\u00020\u00050U8&X¦\u0004¢\u0006\u0006\u001a\u0004\bc\u0010dR\u001a\u0010g\u001a\b\u0012\u0004\u0012\u00020\u00050U8&X¦\u0004¢\u0006\u0006\u001a\u0004\bf\u0010dR\u001a\u0010i\u001a\b\u0012\u0004\u0012\u00020\u00050U8&X¦\u0004¢\u0006\u0006\u001a\u0004\bh\u0010dR\u001a\u0010k\u001a\b\u0012\u0004\u0012\u00020\u00050U8&X¦\u0004¢\u0006\u0006\u001a\u0004\bj\u0010dR\u001a\u0010m\u001a\b\u0012\u0004\u0012\u00020\u00050U8&X¦\u0004¢\u0006\u0006\u001a\u0004\bl\u0010dR\u001a\u0010o\u001a\b\u0012\u0004\u0012\u00020\u00050U8&X¦\u0004¢\u0006\u0006\u001a\u0004\bn\u0010dR\u001c\u0010s\u001a\u00020#8&@&X¦\u000e¢\u0006\f\u001a\u0004\bp\u0010q\"\u0004\br\u0010^R\u001c\u0010v\u001a\u00020#8&@&X¦\u000e¢\u0006\f\u001a\u0004\bt\u0010q\"\u0004\bu\u0010^R\u001c\u0010y\u001a\u00020#8&@&X¦\u000e¢\u0006\f\u001a\u0004\bw\u0010q\"\u0004\bx\u0010^R\u001c\u0010\u0004\u001a\u00020\u00038&@&X¦\u000e¢\u0006\f\u001a\u0004\bz\u0010{\"\u0004\b|\u0010HR\u001c\u0010\u007f\u001a\u00020#8&@&X¦\u000e¢\u0006\f\u001a\u0004\b}\u0010q\"\u0004\b~\u0010^¨\u0006\u0084\u0001"}, m34209d2 = {"LJ/i;", "LY/b;", "LY/c;", "Lcom/adguard/android/management/https/HttpsFilteringMode;", "mode", "", "rule", "", "index", "Le7/E;", "J7", "(Lcom/adguard/android/management/https/HttpsFilteringMode;Ljava/lang/String;I)V", "LJ/k;", "httpsFilteringSettingsFromLink", "b6", "(LJ/k;)V", "s7", "()V", "ta", "LJ/i$d;", "G1", "()LJ/i$d;", "LJ/i$e;", "R2", "()LJ/i$e;", "LJ/f;", "J4", "()LJ/f;", "LJ/q;", "certificateType", "Landroid/content/Intent;", "V7", "(LJ/q;)Landroid/content/Intent;", "oldRule", "newRule", "", "excludeSubdomains", "w4", "(Lcom/adguard/android/management/https/HttpsFilteringMode;Ljava/lang/String;Ljava/lang/String;Z)V", "Landroid/net/Uri;", "uri", "E8", "(Landroid/net/Uri;LJ/q;)V", "K5", "(LJ/q;)Ljava/lang/String;", "packageName", "LD1/g;", "B8", "(Ljava/lang/String;)LD1/g;", "y7", "(Ljava/lang/String;)Z", "H4", "(Lcom/adguard/android/management/https/HttpsFilteringMode;Ljava/lang/String;)Z", "Ua", "aa", "LJ/h;", "m4", "()LJ/h;", "LJ/l;", "B4", "()LJ/l;", "", "LF/a;", "C1", "()Ljava/util/Map;", "LJ/g;", "k9", "(LJ/q;)LJ/g;", "c8", "(Lcom/adguard/android/management/https/HttpsFilteringMode;Ljava/lang/String;)I", "Xa", "u7", "(Lcom/adguard/android/management/https/HttpsFilteringMode;)V", "uid", "Lm3/s;", "p8", "(I)Lm3/s;", "T4", "p9", "Y6", "j8", "i7", "()Lm3/s;", "u4", "Lkotlin/Function1;", "", "getFilterHttpsTraffic", "T6", "(ILkotlin/jvm/functions/Function1;)Lm3/s;", "uids", "B6", "(Ljava/util/List;Lkotlin/jvm/functions/Function1;)Lm3/s;", "state", "R7", "(Z)V", "enabled", "W7", "(Lcom/adguard/android/management/https/HttpsFilteringMode;Ljava/lang/String;Z)V", "t4", "S8", "()Ljava/util/List;", "filterHttpsTrafficDefaultExclusions", "a4", "filterHttpsTrafficDefaultInclusions", "eb", "allowlist", "E", "allowlistCustomRules", "a8", "blocklist", "w2", "deletedAllowlistDefaultRules", "M1", "()Z", "Na", "enableEch", "F", "K4", "filterWithEvCertificate", "o2", "x6", "http3FilteringEnabled", "v1", "()Lcom/adguard/android/management/https/HttpsFilteringMode;", "A1", "D3", "t9", "ocspCheckEnabled", "a", "c", DateTokenConverter.CONVERTER_KEY, "e", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public interface HttpsFilteringManager extends HttpsFilteringSettingsImpexParamsApplier, HttpsFilteringSettingsImpexParamsProvider {

    /* JADX INFO: renamed from: J.i$a */
    /* JADX INFO: compiled from: HttpsFilteringManager.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m34209d2 = {"LJ/i$a;", "", "<init>", "()V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class a {

        /* JADX INFO: renamed from: a */
        public static final a f5568a = new a();
    }

    /* JADX INFO: renamed from: J.i$b */
    /* JADX INFO: compiled from: HttpsFilteringManager.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class b {
        /* JADX INFO: renamed from: a */
        public static /* synthetic */ void m6596a(HttpsFilteringManager httpsFilteringManager, HttpsFilteringMode httpsFilteringMode, String str, int i10, int i11, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addRule");
            }
            if ((i11 & 4) != 0) {
                i10 = -1;
            }
            httpsFilteringManager.mo6557J7(httpsFilteringMode, str, i10);
        }
    }

    /* JADX INFO: renamed from: J.i$c */
    /* JADX INFO: compiled from: HttpsFilteringManager.kt */
    @Metadata(m34208d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006"}, m34209d2 = {"LJ/i$c;", "", "a", "b", "LJ/i$c$a;", "LJ/i$c$b;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public interface c {

        /* JADX INFO: renamed from: J.i$c$a */
        /* JADX INFO: compiled from: HttpsFilteringManager.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m34209d2 = {"LJ/i$c$a;", "LJ/i$c;", "<init>", "()V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class a implements c {

            /* JADX INFO: renamed from: a */
            public static final a f5569a = new a();
        }

        /* JADX INFO: renamed from: J.i$c$b */
        /* JADX INFO: compiled from: HttpsFilteringManager.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, m34209d2 = {"LJ/i$c$b;", "LJ/i$c;", "", "fileName", "<init>", "(Ljava/lang/String;)V", "a", "Ljava/lang/String;", "()Ljava/lang/String;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class b implements c {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            public final String fileName;

            public b(String str) {
                this.fileName = str;
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final String getFileName() {
                return this.fileName;
            }
        }
    }

    /* JADX INFO: renamed from: J.i$d, reason: from toString */
    /* JADX INFO: compiled from: HttpsFilteringManager.kt */
    @Metadata(m34208d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m34209d2 = {"LJ/i$d;", "", "LJ/l;", "httpsFilteringState", "<init>", "(LJ/l;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "LJ/l;", "()LJ/l;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class ParamsForNetworkEnvironment {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final HttpsFilteringState httpsFilteringState;

        public ParamsForNetworkEnvironment(HttpsFilteringState httpsFilteringState) {
            Intrinsics3.m34267g(httpsFilteringState, "httpsFilteringState");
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
            return (other instanceof ParamsForNetworkEnvironment) && Intrinsics3.m34262b(this.httpsFilteringState, ((ParamsForNetworkEnvironment) other).httpsFilteringState);
        }

        public int hashCode() {
            return this.httpsFilteringState.hashCode();
        }

        public String toString() {
            return "ParamsForNetworkEnvironment(httpsFilteringState=" + this.httpsFilteringState + ")";
        }
    }

    /* JADX INFO: renamed from: J.i$e, reason: from toString */
    /* JADX INFO: compiled from: HttpsFilteringManager.kt */
    @Metadata(m34208d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0017\b\u0086\b\u0018\u00002\u00020\u0001BU\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\t\u0012\u0006\u0010\r\u001a\u00020\t\u0012\u0006\u0010\u000e\u001a\u00020\t\u0012\u0006\u0010\u000f\u001a\u00020\t¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0018\u001a\u00020\t2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b&\u0010(R\u0017\u0010\u000b\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b)\u0010'\u001a\u0004\b\u001a\u0010(R\u0017\u0010\f\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b$\u0010'\u001a\u0004\b*\u0010(R\u0017\u0010\r\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u001c\u0010'\u001a\u0004\b\u001e\u0010(R\u0017\u0010\u000e\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b \u0010'\u001a\u0004\b\"\u0010(R\u0017\u0010\u000f\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b*\u0010'\u001a\u0004\b)\u0010(¨\u0006+"}, m34209d2 = {"LJ/i$e;", "", "Lcom/adguard/android/management/https/HttpsFilteringMode;", "httpsFilteringMode", "LJ/l;", "httpsFilteringState", "", "", "httpsFilteringExceptionsList", "", "filterWithEvCertificate", "echEnabled", "ocspCheckEnabled", "enableTls13", "enforceCertificateTransparency", "http3FilteringEnabled", "<init>", "(Lcom/adguard/android/management/https/HttpsFilteringMode;LJ/l;Ljava/util/List;ZZZZZZ)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Lcom/adguard/android/management/https/HttpsFilteringMode;", "g", "()Lcom/adguard/android/management/https/HttpsFilteringMode;", "b", "LJ/l;", "h", "()LJ/l;", "c", "Ljava/util/List;", "f", "()Ljava/util/List;", DateTokenConverter.CONVERTER_KEY, "Z", "()Z", "e", IntegerTokenConverter.CONVERTER_KEY, "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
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
            Intrinsics3.m34267g(httpsFilteringMode, "httpsFilteringMode");
            Intrinsics3.m34267g(httpsFilteringState, "httpsFilteringState");
            Intrinsics3.m34267g(httpsFilteringExceptionsList, "httpsFilteringExceptionsList");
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
            return this.httpsFilteringMode == paramsForProtection.httpsFilteringMode && Intrinsics3.m34262b(this.httpsFilteringState, paramsForProtection.httpsFilteringState) && Intrinsics3.m34262b(this.httpsFilteringExceptionsList, paramsForProtection.httpsFilteringExceptionsList) && this.filterWithEvCertificate == paramsForProtection.filterWithEvCertificate && this.echEnabled == paramsForProtection.echEnabled && this.ocspCheckEnabled == paramsForProtection.ocspCheckEnabled && this.enableTls13 == paramsForProtection.enableTls13 && this.enforceCertificateTransparency == paramsForProtection.enforceCertificateTransparency && this.http3FilteringEnabled == paramsForProtection.http3FilteringEnabled;
        }

        /* JADX INFO: renamed from: f */
        public final List<String> m6604f() {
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

    /* JADX INFO: renamed from: A1 */
    void mo6545A1(HttpsFilteringMode httpsFilteringMode);

    /* JADX INFO: renamed from: B4 */
    HttpsFilteringState mo6546B4();

    /* JADX INFO: renamed from: B6 */
    Future<?> mo6547B6(List<Integer> uids, Function1<? super List<String>, Boolean> getFilterHttpsTraffic);

    /* JADX INFO: renamed from: B8 */
    FilteringExclusion mo6548B8(String packageName);

    /* JADX INFO: renamed from: C1 */
    Map<Integer, FilteringPermissionsBundle> mo6549C1();

    /* JADX INFO: renamed from: D3 */
    boolean mo6550D3();

    /* JADX INFO: renamed from: E */
    List<String> mo6551E();

    /* JADX INFO: renamed from: E8 */
    void mo6552E8(Uri uri, SecurityCertificateType certificateType);

    /* JADX INFO: renamed from: F */
    boolean mo6553F();

    /* JADX INFO: renamed from: G1 */
    ParamsForNetworkEnvironment mo6554G1();

    /* JADX INFO: renamed from: H4 */
    boolean mo6555H4(HttpsFilteringMode mode, String rule);

    /* JADX INFO: renamed from: J4 */
    HttpsCertificateMoveResult mo6556J4();

    /* JADX INFO: renamed from: J7 */
    void mo6557J7(HttpsFilteringMode mode, String rule, int index);

    /* JADX INFO: renamed from: K4 */
    void mo6558K4(boolean z9);

    /* JADX INFO: renamed from: K5 */
    String mo6559K5(SecurityCertificateType certificateType);

    /* JADX INFO: renamed from: M1 */
    boolean mo6560M1();

    /* JADX INFO: renamed from: Na */
    void mo6561Na(boolean z9);

    /* JADX INFO: renamed from: R2 */
    ParamsForProtection mo6562R2();

    /* JADX INFO: renamed from: R7 */
    void mo6563R7(boolean state);

    /* JADX INFO: renamed from: S8 */
    List<String> mo6564S8();

    /* JADX INFO: renamed from: T4 */
    void mo6565T4();

    /* JADX INFO: renamed from: T6 */
    Future<?> mo6566T6(int uid, Function1<? super List<String>, Boolean> getFilterHttpsTraffic);

    /* JADX INFO: renamed from: Ua */
    boolean mo6567Ua(HttpsFilteringMode mode, String rule);

    /* JADX INFO: renamed from: V7 */
    Intent mo6568V7(SecurityCertificateType certificateType);

    /* JADX INFO: renamed from: W7 */
    void mo6569W7(HttpsFilteringMode mode, String rule, boolean enabled);

    /* JADX INFO: renamed from: Xa */
    void mo6570Xa();

    /* JADX INFO: renamed from: Y6 */
    void mo6571Y6();

    /* JADX INFO: renamed from: a4 */
    List<String> mo6572a4();

    /* JADX INFO: renamed from: a8 */
    List<String> mo6573a8();

    /* JADX INFO: renamed from: aa */
    boolean mo6574aa(HttpsFilteringMode mode, String rule);

    /* JADX INFO: renamed from: b6 */
    void mo6575b6(HttpsFilteringSettingsFromLink httpsFilteringSettingsFromLink);

    /* JADX INFO: renamed from: c8 */
    int mo6576c8(HttpsFilteringMode mode, String rule);

    /* JADX INFO: renamed from: eb */
    List<String> mo6577eb();

    /* JADX INFO: renamed from: i7 */
    Future<?> mo6578i7();

    /* JADX INFO: renamed from: j8 */
    void mo6579j8();

    /* JADX INFO: renamed from: k9 */
    HttpsCertificateRemoveResult mo6580k9(SecurityCertificateType certificateType);

    /* JADX INFO: renamed from: m4 */
    HttpsFilteringChecker mo6581m4();

    /* JADX INFO: renamed from: o2 */
    boolean mo6582o2();

    /* JADX INFO: renamed from: p8 */
    Future<?> mo6583p8(int uid);

    /* JADX INFO: renamed from: p9 */
    void mo6584p9();

    /* JADX INFO: renamed from: s7 */
    void mo6585s7();

    /* JADX INFO: renamed from: t4 */
    void mo6586t4(HttpsFilteringMode mode, String rule, boolean excludeSubdomains);

    /* JADX INFO: renamed from: t9 */
    void mo6587t9(boolean z9);

    /* JADX INFO: renamed from: ta */
    void mo6588ta();

    /* JADX INFO: renamed from: u4 */
    void mo6589u4();

    /* JADX INFO: renamed from: u7 */
    void mo6590u7(HttpsFilteringMode mode);

    /* JADX INFO: renamed from: v1 */
    HttpsFilteringMode mo6591v1();

    /* JADX INFO: renamed from: w2 */
    List<String> mo6592w2();

    /* JADX INFO: renamed from: w4 */
    void mo6593w4(HttpsFilteringMode mode, String oldRule, String newRule, boolean excludeSubdomains);

    /* JADX INFO: renamed from: x6 */
    void mo6594x6(boolean z9);

    /* JADX INFO: renamed from: y7 */
    boolean mo6595y7(String packageName);
}
