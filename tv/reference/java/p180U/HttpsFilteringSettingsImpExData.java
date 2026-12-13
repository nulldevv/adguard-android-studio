package p180U;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.management.https.HttpsFilteringMode;
import java.util.List;
import java.util.Map;
import p081J.DataKey;
import p238a3.JsonDeserializable;
import p238a3.JsonSerializable2;
import p293e3.PrimitiveValueMapDeserializer;
import p303f3.DeserializedJsonView;
import p303f3.SerializedJsonView;
import p376m6.Unit;
import p386n6._Collections;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.functions.Function2;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: U.a, reason: use source file name and from toString */
/* JADX INFO: compiled from: HttpsFilteringSettingsImpExData.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b$\b\u0086\b\u0018\u0000 J2\u00020\u0001:\u0001 Bÿ\u0001\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t\u0012\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t\u0012\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t\u0012\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t\u0012\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t\u0012\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t\u0012\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t\u0012\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t\u0012\u000e\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0002\u0012\u0016\u0010\u0018\u001a\u0012\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0018\u00010\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ¬\u0002\u0010 \u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t2\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t2\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t2\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t2\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t2\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t2\u0010\b\u0002\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t2\u0010\b\u0002\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t2\u0010\b\u0002\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t2\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00022\u0018\b\u0002\u0010\u0018\u001a\u0012\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0018\u00010\u0017HÆ\u0001¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\"\u0010#J\u0010\u0010%\u001a\u00020$HÖ\u0001¢\u0006\u0004\b%\u0010&J\u001a\u0010)\u001a\u00020\u00022\b\u0010(\u001a\u0004\u0018\u00010'HÖ\u0003¢\u0006\u0004\b)\u0010*R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b/\u0010,\u001a\u0004\b0\u0010.R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b5\u0010,\u001a\u0004\b+\u0010.R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b6\u0010,\u001a\u0004\b7\u0010.R\u001f\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b:\u0010;R\u001f\u0010\f\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b<\u00109\u001a\u0004\b=\u0010;R\u001f\u0010\r\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b0\u00109\u001a\u0004\b>\u0010;R\u001f\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b?\u00109\u001a\u0004\b1\u0010;R\u001f\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b@\u00109\u001a\u0004\bA\u0010;R\u001f\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b-\u00109\u001a\u0004\b/\u0010;R\u001f\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b3\u00109\u001a\u0004\b5\u0010;R\u001f\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\bB\u00109\u001a\u0004\b8\u0010;R\u001f\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\bC\u00109\u001a\u0004\b<\u0010;R\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bD\u0010,\u001a\u0004\b6\u0010.R\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bE\u0010,\u001a\u0004\b@\u0010.R\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bF\u0010,\u001a\u0004\bB\u0010.R'\u0010\u0018\u001a\u0012\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0018\u00010\u00178\u0006¢\u0006\f\n\u0004\bG\u0010H\u001a\u0004\b?\u0010I¨\u0006K"}, m19802d2 = {"LU/a;", "La3/b;", "", "httpsFilteringEnabled", "filterWithEvCertificate", "Lcom/adguard/android/management/https/HttpsFilteringMode;", "mode", "allowlistEnabled", "blocklistEnabled", "", "", "allowList", "blockList", "deletedAllowlistDefaultRules", "disabledAllowlistDefaultRules", "allowlistCustomRules", "disabledAllowlistCustomRules", "disabledBlocklistRules", "excludedSubdomainsAllowlistRules", "excludedSubdomainsBlocklistRules", "enableEch", "http3FilteringEnabled", "ocspCheckEnabled", "", "filteringPermissions", "<init>", "(Ljava/lang/Boolean;Ljava/lang/Boolean;Lcom/adguard/android/management/https/HttpsFilteringMode;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/util/Map;)V", "Lf3/b;", "view", "Lm6/E;", "serialize", "(Lf3/b;)V", "a", "(Ljava/lang/Boolean;Ljava/lang/Boolean;Lcom/adguard/android/management/https/HttpsFilteringMode;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/util/Map;)LU/a;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "e", "Ljava/lang/Boolean;", "r", "()Ljava/lang/Boolean;", IntegerTokenConverter.CONVERTER_KEY, "o", "j", "Lcom/adguard/android/management/https/HttpsFilteringMode;", "s", "()Lcom/adguard/android/management/https/HttpsFilteringMode;", "k", "l", "g", "m", "Ljava/util/List;", "c", "()Ljava/util/List;", "n", "f", "h", "p", "q", DateTokenConverter.CONVERTER_KEY, "t", "u", "v", "w", "x", "y", "Ljava/util/Map;", "()Ljava/util/Map;", "z", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final /* data */ class HttpsFilteringSettingsImpExData implements JsonSerializable2 {

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public final Boolean httpsFilteringEnabled;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
    public final Boolean filterWithEvCertificate;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
    public final HttpsFilteringMode mode;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata and from toString */
    public final Boolean allowlistEnabled;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata and from toString */
    public final Boolean blocklistEnabled;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata and from toString */
    public final List<String> allowList;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata and from toString */
    public final List<String> blockList;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata and from toString */
    public final List<String> deletedAllowlistDefaultRules;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata and from toString */
    public final List<String> disabledAllowlistDefaultRules;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata and from toString */
    public final List<String> allowlistCustomRules;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata and from toString */
    public final List<String> disabledAllowlistCustomRules;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata and from toString */
    public final List<String> disabledBlocklistRules;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata and from toString */
    public final List<String> excludedSubdomainsAllowlistRules;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata and from toString */
    public final List<String> excludedSubdomainsBlocklistRules;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata and from toString */
    public final Boolean enableEch;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata and from toString */
    public final Boolean http3FilteringEnabled;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata and from toString */
    public final Boolean ocspCheckEnabled;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata and from toString */
    public final Map<String, Boolean> filteringPermissions;

    /* JADX INFO: renamed from: U.a$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: HttpsFilteringSettingsImpExData.kt */
    @Metadata(m19801d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\r\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m19802d2 = {"LU/a$a;", "La3/a;", "LU/a;", "<init>", "()V", "c", "()LU/a;", "Lf3/a;", "view", "b", "(Lf3/a;)LU/a;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class Companion implements JsonDeserializable<HttpsFilteringSettingsImpExData> {

        /* JADX INFO: renamed from: U.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: HttpsFilteringSettingsImpExData.kt */
        @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lf3/a;", "arrayView", "", "a", "(Lf3/a;)Ljava/lang/String;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class C7722a extends Lambda implements Function1<DeserializedJsonView, String> {

            /* JADX INFO: renamed from: e */
            public static final C7722a f5534e = new C7722a();

            public C7722a() {
                super(1);
            }

            @Override // p522kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final String invoke(DeserializedJsonView arrayView) {
                Intrinsics.m19859f(arrayView, "arrayView");
                return arrayView.mo10211e();
            }
        }

        /* JADX INFO: renamed from: U.a$a$b */
        /* JADX INFO: compiled from: HttpsFilteringSettingsImpExData.kt */
        @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lf3/a;", "arrayView", "", "a", "(Lf3/a;)Ljava/lang/String;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<DeserializedJsonView, String> {

            /* JADX INFO: renamed from: e */
            public static final b f5535e = new b();

            public b() {
                super(1);
            }

            @Override // p522kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final String invoke(DeserializedJsonView arrayView) {
                Intrinsics.m19859f(arrayView, "arrayView");
                return arrayView.mo10211e();
            }
        }

        /* JADX INFO: renamed from: U.a$a$c */
        /* JADX INFO: compiled from: HttpsFilteringSettingsImpExData.kt */
        @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lf3/a;", "arrayView", "", "a", "(Lf3/a;)Ljava/lang/String;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<DeserializedJsonView, String> {

            /* JADX INFO: renamed from: e */
            public static final c f5536e = new c();

            public c() {
                super(1);
            }

            @Override // p522kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final String invoke(DeserializedJsonView arrayView) {
                Intrinsics.m19859f(arrayView, "arrayView");
                return arrayView.mo10211e();
            }
        }

        /* JADX INFO: renamed from: U.a$a$d */
        /* JADX INFO: compiled from: HttpsFilteringSettingsImpExData.kt */
        @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lf3/a;", "arrayView", "", "a", "(Lf3/a;)Ljava/lang/String;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class d extends Lambda implements Function1<DeserializedJsonView, String> {

            /* JADX INFO: renamed from: e */
            public static final d f5537e = new d();

            public d() {
                super(1);
            }

            @Override // p522kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final String invoke(DeserializedJsonView arrayView) {
                Intrinsics.m19859f(arrayView, "arrayView");
                return arrayView.mo10211e();
            }
        }

        /* JADX INFO: renamed from: U.a$a$e */
        /* JADX INFO: compiled from: HttpsFilteringSettingsImpExData.kt */
        @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lf3/a;", "arrayView", "", "a", "(Lf3/a;)Ljava/lang/String;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class e extends Lambda implements Function1<DeserializedJsonView, String> {

            /* JADX INFO: renamed from: e */
            public static final e f5538e = new e();

            public e() {
                super(1);
            }

            @Override // p522kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final String invoke(DeserializedJsonView arrayView) {
                Intrinsics.m19859f(arrayView, "arrayView");
                return arrayView.mo10211e();
            }
        }

        /* JADX INFO: renamed from: U.a$a$f */
        /* JADX INFO: compiled from: HttpsFilteringSettingsImpExData.kt */
        @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lf3/a;", "arrayView", "", "a", "(Lf3/a;)Ljava/lang/String;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class f extends Lambda implements Function1<DeserializedJsonView, String> {

            /* JADX INFO: renamed from: e */
            public static final f f5539e = new f();

            public f() {
                super(1);
            }

            @Override // p522kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final String invoke(DeserializedJsonView arrayView) {
                Intrinsics.m19859f(arrayView, "arrayView");
                return arrayView.mo10211e();
            }
        }

        /* JADX INFO: renamed from: U.a$a$g */
        /* JADX INFO: compiled from: HttpsFilteringSettingsImpExData.kt */
        @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lf3/a;", "arrayView", "", "a", "(Lf3/a;)Ljava/lang/String;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class g extends Lambda implements Function1<DeserializedJsonView, String> {

            /* JADX INFO: renamed from: e */
            public static final g f5540e = new g();

            public g() {
                super(1);
            }

            @Override // p522kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final String invoke(DeserializedJsonView arrayView) {
                Intrinsics.m19859f(arrayView, "arrayView");
                return arrayView.mo10211e();
            }
        }

        /* JADX INFO: renamed from: U.a$a$h */
        /* JADX INFO: compiled from: HttpsFilteringSettingsImpExData.kt */
        @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lf3/a;", "arrayView", "", "a", "(Lf3/a;)Ljava/lang/String;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class h extends Lambda implements Function1<DeserializedJsonView, String> {

            /* JADX INFO: renamed from: e */
            public static final h f5541e = new h();

            public h() {
                super(1);
            }

            @Override // p522kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final String invoke(DeserializedJsonView arrayView) {
                Intrinsics.m19859f(arrayView, "arrayView");
                return arrayView.mo10211e();
            }
        }

        /* JADX INFO: renamed from: U.a$a$i */
        /* JADX INFO: compiled from: HttpsFilteringSettingsImpExData.kt */
        @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lf3/a;", "arrayView", "", "a", "(Lf3/a;)Ljava/lang/String;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class i extends Lambda implements Function1<DeserializedJsonView, String> {

            /* JADX INFO: renamed from: e */
            public static final i f5542e = new i();

            public i() {
                super(1);
            }

            @Override // p522kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final String invoke(DeserializedJsonView arrayView) {
                Intrinsics.m19859f(arrayView, "arrayView");
                return arrayView.mo10211e();
            }
        }

        public Companion() {
        }

        @Override // p238a3.JsonDeserializable
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public HttpsFilteringSettingsImpExData mo7a(DeserializedJsonView view) {
            HttpsFilteringMode httpsFilteringMode;
            HttpsFilteringMode httpsFilteringMode2;
            Intrinsics.m19859f(view, "view");
            Boolean boolMo10213g = view.mo10213g(DataKey.HttpsFilteringEnabled.getIdentifier());
            Boolean boolMo10213g2 = view.mo10213g(DataKey.HttpsFilterWithEvCertificate.getIdentifier());
            String strMo10221o = view.mo10221o(DataKey.HttpsMode.getIdentifier());
            if (strMo10221o != null) {
                HttpsFilteringMode[] httpsFilteringModeArrValues = HttpsFilteringMode.values();
                int length = httpsFilteringModeArrValues.length;
                int i9 = 0;
                while (true) {
                    if (i9 >= length) {
                        httpsFilteringMode2 = null;
                        break;
                    }
                    httpsFilteringMode2 = httpsFilteringModeArrValues[i9];
                    if (Intrinsics.m19854a(httpsFilteringMode2.name(), strMo10221o)) {
                        break;
                    }
                    i9++;
                }
                httpsFilteringMode = httpsFilteringMode2;
            } else {
                httpsFilteringMode = null;
            }
            Boolean boolMo10213g3 = view.mo10213g(DataKey.HttpsAllowListEnabled.getIdentifier());
            Boolean boolMo10213g4 = view.mo10213g(DataKey.HttpsBlocklistEnabled.getIdentifier());
            List listMo10219m = view.mo10219m(DataKey.HttpsAllowList.getIdentifier(), C7722a.f5534e);
            List listM21920j0 = listMo10219m != null ? _Collections.m21920j0(listMo10219m) : null;
            List listMo10219m2 = view.mo10219m(DataKey.HttpsBlockList.getIdentifier(), b.f5535e);
            List listM21920j1 = listMo10219m2 != null ? _Collections.m21920j0(listMo10219m2) : null;
            List listMo10219m3 = view.mo10219m(DataKey.DeletedHttpsAllowlistDefaultRules.getIdentifier(), c.f5536e);
            List listM21920j2 = listMo10219m3 != null ? _Collections.m21920j0(listMo10219m3) : null;
            List listMo10219m4 = view.mo10219m(DataKey.DisabledHttpsAllowlistDefaultRules.getIdentifier(), d.f5537e);
            List listM21920j3 = listMo10219m4 != null ? _Collections.m21920j0(listMo10219m4) : null;
            List listMo10219m5 = view.mo10219m(DataKey.HttpsAllowlistCustomRules.getIdentifier(), e.f5538e);
            List listM21920j4 = listMo10219m5 != null ? _Collections.m21920j0(listMo10219m5) : null;
            List listMo10219m6 = view.mo10219m(DataKey.DisabledHttpsAllowlistCustomRules.getIdentifier(), f.f5539e);
            List listM21920j5 = listMo10219m6 != null ? _Collections.m21920j0(listMo10219m6) : null;
            List listMo10219m7 = view.mo10219m(DataKey.DisabledHttpsBlocklistRules.getIdentifier(), g.f5540e);
            List listM21920j6 = listMo10219m7 != null ? _Collections.m21920j0(listMo10219m7) : null;
            List listMo10219m8 = view.mo10219m(DataKey.ExcludedSubdomainsHttpsAllowlistRules.getIdentifier(), h.f5541e);
            List listM21920j7 = listMo10219m8 != null ? _Collections.m21920j0(listMo10219m8) : null;
            List listMo10219m9 = view.mo10219m(DataKey.ExcludedSubdomainsHttpsBlocklistRules.getIdentifier(), i.f5542e);
            return new HttpsFilteringSettingsImpExData(boolMo10213g, boolMo10213g2, httpsFilteringMode, boolMo10213g3, boolMo10213g4, listM21920j0, listM21920j1, listM21920j2, listM21920j3, listM21920j4, listM21920j5, listM21920j6, listM21920j7, listMo10219m9 != null ? _Collections.m21920j0(listMo10219m9) : null, view.mo10213g(DataKey.EnableEch.getIdentifier()), view.mo10213g(DataKey.Http3FilteringEnabled.getIdentifier()), view.mo10213g(DataKey.OcspCheckEnabled.getIdentifier()), (Map) view.mo10222p(DataKey.HttpsFilteringPermissionsList.getIdentifier(), PrimitiveValueMapDeserializer.INSTANCE.m14489a()));
        }

        /* JADX INFO: renamed from: c */
        public final HttpsFilteringSettingsImpExData m6407c() {
            return new HttpsFilteringSettingsImpExData(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null);
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: U.a$b */
    /* JADX INFO: compiled from: HttpsFilteringSettingsImpExData.kt */
    @Metadata(m19801d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m19802d2 = {"Lf3/b;", "arrayView", "", "item", "Lm6/E;", "a", "(Lf3/b;Ljava/lang/String;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class b extends Lambda implements Function2<SerializedJsonView, String, Unit> {

        /* JADX INFO: renamed from: e */
        public static final b f5543e = new b();

        public b() {
            super(2);
        }

        /* JADX INFO: renamed from: a */
        public final void m6417a(SerializedJsonView arrayView, String item) {
            Intrinsics.m19859f(arrayView, "arrayView");
            Intrinsics.m19859f(item, "item");
            arrayView.mo10238d(item);
        }

        @Override // p522kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo26418invoke(SerializedJsonView serializedJsonView, String str) {
            m6417a(serializedJsonView, str);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: U.a$c */
    /* JADX INFO: compiled from: HttpsFilteringSettingsImpExData.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lf3/b;", "nestedView", "Lm6/E;", "a", "(Lf3/b;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class c extends Lambda implements Function1<SerializedJsonView, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Map<String, Boolean> f5544e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Map<String, Boolean> map) {
            super(1);
            this.f5544e = map;
        }

        /* JADX INFO: renamed from: a */
        public final void m6418a(SerializedJsonView nestedView) {
            Intrinsics.m19859f(nestedView, "nestedView");
            for (Map.Entry<String, Boolean> entry : this.f5544e.entrySet()) {
                nestedView.mo10246l(entry.getKey(), entry.getValue());
            }
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(SerializedJsonView serializedJsonView) {
            m6418a(serializedJsonView);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: U.a$d */
    /* JADX INFO: compiled from: HttpsFilteringSettingsImpExData.kt */
    @Metadata(m19801d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m19802d2 = {"Lf3/b;", "arrayView", "", "item", "Lm6/E;", "a", "(Lf3/b;Ljava/lang/String;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class d extends Lambda implements Function2<SerializedJsonView, String, Unit> {

        /* JADX INFO: renamed from: e */
        public static final d f5545e = new d();

        public d() {
            super(2);
        }

        /* JADX INFO: renamed from: a */
        public final void m6419a(SerializedJsonView arrayView, String item) {
            Intrinsics.m19859f(arrayView, "arrayView");
            Intrinsics.m19859f(item, "item");
            arrayView.mo10238d(item);
        }

        @Override // p522kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo26418invoke(SerializedJsonView serializedJsonView, String str) {
            m6419a(serializedJsonView, str);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: U.a$e */
    /* JADX INFO: compiled from: HttpsFilteringSettingsImpExData.kt */
    @Metadata(m19801d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m19802d2 = {"Lf3/b;", "arrayView", "", "item", "Lm6/E;", "a", "(Lf3/b;Ljava/lang/String;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class e extends Lambda implements Function2<SerializedJsonView, String, Unit> {

        /* JADX INFO: renamed from: e */
        public static final e f5546e = new e();

        public e() {
            super(2);
        }

        /* JADX INFO: renamed from: a */
        public final void m6420a(SerializedJsonView arrayView, String item) {
            Intrinsics.m19859f(arrayView, "arrayView");
            Intrinsics.m19859f(item, "item");
            arrayView.mo10238d(item);
        }

        @Override // p522kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo26418invoke(SerializedJsonView serializedJsonView, String str) {
            m6420a(serializedJsonView, str);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: U.a$f */
    /* JADX INFO: compiled from: HttpsFilteringSettingsImpExData.kt */
    @Metadata(m19801d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m19802d2 = {"Lf3/b;", "arrayView", "", "item", "Lm6/E;", "a", "(Lf3/b;Ljava/lang/String;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class f extends Lambda implements Function2<SerializedJsonView, String, Unit> {

        /* JADX INFO: renamed from: e */
        public static final f f5547e = new f();

        public f() {
            super(2);
        }

        /* JADX INFO: renamed from: a */
        public final void m6421a(SerializedJsonView arrayView, String item) {
            Intrinsics.m19859f(arrayView, "arrayView");
            Intrinsics.m19859f(item, "item");
            arrayView.mo10238d(item);
        }

        @Override // p522kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo26418invoke(SerializedJsonView serializedJsonView, String str) {
            m6421a(serializedJsonView, str);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: U.a$g */
    /* JADX INFO: compiled from: HttpsFilteringSettingsImpExData.kt */
    @Metadata(m19801d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m19802d2 = {"Lf3/b;", "arrayView", "", "item", "Lm6/E;", "a", "(Lf3/b;Ljava/lang/String;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class g extends Lambda implements Function2<SerializedJsonView, String, Unit> {

        /* JADX INFO: renamed from: e */
        public static final g f5548e = new g();

        public g() {
            super(2);
        }

        /* JADX INFO: renamed from: a */
        public final void m6422a(SerializedJsonView arrayView, String item) {
            Intrinsics.m19859f(arrayView, "arrayView");
            Intrinsics.m19859f(item, "item");
            arrayView.mo10238d(item);
        }

        @Override // p522kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo26418invoke(SerializedJsonView serializedJsonView, String str) {
            m6422a(serializedJsonView, str);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: U.a$h */
    /* JADX INFO: compiled from: HttpsFilteringSettingsImpExData.kt */
    @Metadata(m19801d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m19802d2 = {"Lf3/b;", "arrayView", "", "item", "Lm6/E;", "a", "(Lf3/b;Ljava/lang/String;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class h extends Lambda implements Function2<SerializedJsonView, String, Unit> {

        /* JADX INFO: renamed from: e */
        public static final h f5549e = new h();

        public h() {
            super(2);
        }

        /* JADX INFO: renamed from: a */
        public final void m6423a(SerializedJsonView arrayView, String item) {
            Intrinsics.m19859f(arrayView, "arrayView");
            Intrinsics.m19859f(item, "item");
            arrayView.mo10238d(item);
        }

        @Override // p522kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo26418invoke(SerializedJsonView serializedJsonView, String str) {
            m6423a(serializedJsonView, str);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: U.a$i */
    /* JADX INFO: compiled from: HttpsFilteringSettingsImpExData.kt */
    @Metadata(m19801d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m19802d2 = {"Lf3/b;", "arrayView", "", "item", "Lm6/E;", "a", "(Lf3/b;Ljava/lang/String;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class i extends Lambda implements Function2<SerializedJsonView, String, Unit> {

        /* JADX INFO: renamed from: e */
        public static final i f5550e = new i();

        public i() {
            super(2);
        }

        /* JADX INFO: renamed from: a */
        public final void m6424a(SerializedJsonView arrayView, String item) {
            Intrinsics.m19859f(arrayView, "arrayView");
            Intrinsics.m19859f(item, "item");
            arrayView.mo10238d(item);
        }

        @Override // p522kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo26418invoke(SerializedJsonView serializedJsonView, String str) {
            m6424a(serializedJsonView, str);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: U.a$j */
    /* JADX INFO: compiled from: HttpsFilteringSettingsImpExData.kt */
    @Metadata(m19801d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m19802d2 = {"Lf3/b;", "arrayView", "", "item", "Lm6/E;", "a", "(Lf3/b;Ljava/lang/String;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class j extends Lambda implements Function2<SerializedJsonView, String, Unit> {

        /* JADX INFO: renamed from: e */
        public static final j f5551e = new j();

        public j() {
            super(2);
        }

        /* JADX INFO: renamed from: a */
        public final void m6425a(SerializedJsonView arrayView, String item) {
            Intrinsics.m19859f(arrayView, "arrayView");
            Intrinsics.m19859f(item, "item");
            arrayView.mo10238d(item);
        }

        @Override // p522kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo26418invoke(SerializedJsonView serializedJsonView, String str) {
            m6425a(serializedJsonView, str);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: U.a$k */
    /* JADX INFO: compiled from: HttpsFilteringSettingsImpExData.kt */
    @Metadata(m19801d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m19802d2 = {"Lf3/b;", "arrayView", "", "item", "Lm6/E;", "a", "(Lf3/b;Ljava/lang/String;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class k extends Lambda implements Function2<SerializedJsonView, String, Unit> {

        /* JADX INFO: renamed from: e */
        public static final k f5552e = new k();

        public k() {
            super(2);
        }

        /* JADX INFO: renamed from: a */
        public final void m6426a(SerializedJsonView arrayView, String item) {
            Intrinsics.m19859f(arrayView, "arrayView");
            Intrinsics.m19859f(item, "item");
            arrayView.mo10238d(item);
        }

        @Override // p522kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo26418invoke(SerializedJsonView serializedJsonView, String str) {
            m6426a(serializedJsonView, str);
            return Unit.f18551a;
        }
    }

    public HttpsFilteringSettingsImpExData(Boolean bool, Boolean bool2, HttpsFilteringMode httpsFilteringMode, Boolean bool3, Boolean bool4, List<String> list, List<String> list2, List<String> list3, List<String> list4, List<String> list5, List<String> list6, List<String> list7, List<String> list8, List<String> list9, Boolean bool5, Boolean bool6, Boolean bool7, Map<String, Boolean> map) {
        this.httpsFilteringEnabled = bool;
        this.filterWithEvCertificate = bool2;
        this.mode = httpsFilteringMode;
        this.allowlistEnabled = bool3;
        this.blocklistEnabled = bool4;
        this.allowList = list;
        this.blockList = list2;
        this.deletedAllowlistDefaultRules = list3;
        this.disabledAllowlistDefaultRules = list4;
        this.allowlistCustomRules = list5;
        this.disabledAllowlistCustomRules = list6;
        this.disabledBlocklistRules = list7;
        this.excludedSubdomainsAllowlistRules = list8;
        this.excludedSubdomainsBlocklistRules = list9;
        this.enableEch = bool5;
        this.http3FilteringEnabled = bool6;
        this.ocspCheckEnabled = bool7;
        this.filteringPermissions = map;
    }

    /* JADX INFO: renamed from: a */
    public final HttpsFilteringSettingsImpExData m6387a(Boolean httpsFilteringEnabled, Boolean filterWithEvCertificate, HttpsFilteringMode mode, Boolean allowlistEnabled, Boolean blocklistEnabled, List<String> allowList, List<String> blockList, List<String> deletedAllowlistDefaultRules, List<String> disabledAllowlistDefaultRules, List<String> allowlistCustomRules, List<String> disabledAllowlistCustomRules, List<String> disabledBlocklistRules, List<String> excludedSubdomainsAllowlistRules, List<String> excludedSubdomainsBlocklistRules, Boolean enableEch, Boolean http3FilteringEnabled, Boolean ocspCheckEnabled, Map<String, Boolean> filteringPermissions) {
        return new HttpsFilteringSettingsImpExData(httpsFilteringEnabled, filterWithEvCertificate, mode, allowlistEnabled, blocklistEnabled, allowList, blockList, deletedAllowlistDefaultRules, disabledAllowlistDefaultRules, allowlistCustomRules, disabledAllowlistCustomRules, disabledBlocklistRules, excludedSubdomainsAllowlistRules, excludedSubdomainsBlocklistRules, enableEch, http3FilteringEnabled, ocspCheckEnabled, filteringPermissions);
    }

    /* JADX INFO: renamed from: c */
    public final List<String> m6388c() {
        return this.allowList;
    }

    /* JADX INFO: renamed from: d */
    public final List<String> m6389d() {
        return this.allowlistCustomRules;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final Boolean getAllowlistEnabled() {
        return this.allowlistEnabled;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HttpsFilteringSettingsImpExData)) {
            return false;
        }
        HttpsFilteringSettingsImpExData httpsFilteringSettingsImpExData = (HttpsFilteringSettingsImpExData) other;
        return Intrinsics.m19854a(this.httpsFilteringEnabled, httpsFilteringSettingsImpExData.httpsFilteringEnabled) && Intrinsics.m19854a(this.filterWithEvCertificate, httpsFilteringSettingsImpExData.filterWithEvCertificate) && this.mode == httpsFilteringSettingsImpExData.mode && Intrinsics.m19854a(this.allowlistEnabled, httpsFilteringSettingsImpExData.allowlistEnabled) && Intrinsics.m19854a(this.blocklistEnabled, httpsFilteringSettingsImpExData.blocklistEnabled) && Intrinsics.m19854a(this.allowList, httpsFilteringSettingsImpExData.allowList) && Intrinsics.m19854a(this.blockList, httpsFilteringSettingsImpExData.blockList) && Intrinsics.m19854a(this.deletedAllowlistDefaultRules, httpsFilteringSettingsImpExData.deletedAllowlistDefaultRules) && Intrinsics.m19854a(this.disabledAllowlistDefaultRules, httpsFilteringSettingsImpExData.disabledAllowlistDefaultRules) && Intrinsics.m19854a(this.allowlistCustomRules, httpsFilteringSettingsImpExData.allowlistCustomRules) && Intrinsics.m19854a(this.disabledAllowlistCustomRules, httpsFilteringSettingsImpExData.disabledAllowlistCustomRules) && Intrinsics.m19854a(this.disabledBlocklistRules, httpsFilteringSettingsImpExData.disabledBlocklistRules) && Intrinsics.m19854a(this.excludedSubdomainsAllowlistRules, httpsFilteringSettingsImpExData.excludedSubdomainsAllowlistRules) && Intrinsics.m19854a(this.excludedSubdomainsBlocklistRules, httpsFilteringSettingsImpExData.excludedSubdomainsBlocklistRules) && Intrinsics.m19854a(this.enableEch, httpsFilteringSettingsImpExData.enableEch) && Intrinsics.m19854a(this.http3FilteringEnabled, httpsFilteringSettingsImpExData.http3FilteringEnabled) && Intrinsics.m19854a(this.ocspCheckEnabled, httpsFilteringSettingsImpExData.ocspCheckEnabled) && Intrinsics.m19854a(this.filteringPermissions, httpsFilteringSettingsImpExData.filteringPermissions);
    }

    /* JADX INFO: renamed from: f */
    public final List<String> m6391f() {
        return this.blockList;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final Boolean getBlocklistEnabled() {
        return this.blocklistEnabled;
    }

    /* JADX INFO: renamed from: h */
    public final List<String> m6393h() {
        return this.deletedAllowlistDefaultRules;
    }

    public int hashCode() {
        Boolean bool = this.httpsFilteringEnabled;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Boolean bool2 = this.filterWithEvCertificate;
        int iHashCode2 = (iHashCode + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        HttpsFilteringMode httpsFilteringMode = this.mode;
        int iHashCode3 = (iHashCode2 + (httpsFilteringMode == null ? 0 : httpsFilteringMode.hashCode())) * 31;
        Boolean bool3 = this.allowlistEnabled;
        int iHashCode4 = (iHashCode3 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        Boolean bool4 = this.blocklistEnabled;
        int iHashCode5 = (iHashCode4 + (bool4 == null ? 0 : bool4.hashCode())) * 31;
        List<String> list = this.allowList;
        int iHashCode6 = (iHashCode5 + (list == null ? 0 : list.hashCode())) * 31;
        List<String> list2 = this.blockList;
        int iHashCode7 = (iHashCode6 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<String> list3 = this.deletedAllowlistDefaultRules;
        int iHashCode8 = (iHashCode7 + (list3 == null ? 0 : list3.hashCode())) * 31;
        List<String> list4 = this.disabledAllowlistDefaultRules;
        int iHashCode9 = (iHashCode8 + (list4 == null ? 0 : list4.hashCode())) * 31;
        List<String> list5 = this.allowlistCustomRules;
        int iHashCode10 = (iHashCode9 + (list5 == null ? 0 : list5.hashCode())) * 31;
        List<String> list6 = this.disabledAllowlistCustomRules;
        int iHashCode11 = (iHashCode10 + (list6 == null ? 0 : list6.hashCode())) * 31;
        List<String> list7 = this.disabledBlocklistRules;
        int iHashCode12 = (iHashCode11 + (list7 == null ? 0 : list7.hashCode())) * 31;
        List<String> list8 = this.excludedSubdomainsAllowlistRules;
        int iHashCode13 = (iHashCode12 + (list8 == null ? 0 : list8.hashCode())) * 31;
        List<String> list9 = this.excludedSubdomainsBlocklistRules;
        int iHashCode14 = (iHashCode13 + (list9 == null ? 0 : list9.hashCode())) * 31;
        Boolean bool5 = this.enableEch;
        int iHashCode15 = (iHashCode14 + (bool5 == null ? 0 : bool5.hashCode())) * 31;
        Boolean bool6 = this.http3FilteringEnabled;
        int iHashCode16 = (iHashCode15 + (bool6 == null ? 0 : bool6.hashCode())) * 31;
        Boolean bool7 = this.ocspCheckEnabled;
        int iHashCode17 = (iHashCode16 + (bool7 == null ? 0 : bool7.hashCode())) * 31;
        Map<String, Boolean> map = this.filteringPermissions;
        return iHashCode17 + (map != null ? map.hashCode() : 0);
    }

    /* JADX INFO: renamed from: i */
    public final List<String> m6394i() {
        return this.disabledAllowlistCustomRules;
    }

    /* JADX INFO: renamed from: j */
    public final List<String> m6395j() {
        return this.disabledAllowlistDefaultRules;
    }

    /* JADX INFO: renamed from: k */
    public final List<String> m6396k() {
        return this.disabledBlocklistRules;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final Boolean getEnableEch() {
        return this.enableEch;
    }

    /* JADX INFO: renamed from: m */
    public final List<String> m6398m() {
        return this.excludedSubdomainsAllowlistRules;
    }

    /* JADX INFO: renamed from: n */
    public final List<String> m6399n() {
        return this.excludedSubdomainsBlocklistRules;
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final Boolean getFilterWithEvCertificate() {
        return this.filterWithEvCertificate;
    }

    /* JADX INFO: renamed from: p */
    public final Map<String, Boolean> m6401p() {
        return this.filteringPermissions;
    }

    /* JADX INFO: renamed from: q, reason: from getter */
    public final Boolean getHttp3FilteringEnabled() {
        return this.http3FilteringEnabled;
    }

    /* JADX INFO: renamed from: r, reason: from getter */
    public final Boolean getHttpsFilteringEnabled() {
        return this.httpsFilteringEnabled;
    }

    /* JADX INFO: renamed from: s, reason: from getter */
    public final HttpsFilteringMode getMode() {
        return this.mode;
    }

    @Override // p238a3.JsonSerializable2
    public void serialize(SerializedJsonView view) {
        Intrinsics.m19859f(view, "view");
        view.mo10246l(DataKey.HttpsFilteringEnabled.getIdentifier(), this.httpsFilteringEnabled);
        view.mo10246l(DataKey.HttpsFilterWithEvCertificate.getIdentifier(), this.filterWithEvCertificate);
        view.mo10246l(DataKey.HttpsAllowListEnabled.getIdentifier(), this.allowlistEnabled);
        view.mo10246l(DataKey.HttpsBlocklistEnabled.getIdentifier(), this.blocklistEnabled);
        view.mo10246l(DataKey.EnableEch.getIdentifier(), this.enableEch);
        view.mo10246l(DataKey.Http3FilteringEnabled.getIdentifier(), this.http3FilteringEnabled);
        view.mo10246l(DataKey.OcspCheckEnabled.getIdentifier(), this.ocspCheckEnabled);
        List<String> list = this.allowList;
        if (list != null) {
            view.mo10239e(DataKey.HttpsAllowList.getIdentifier(), list, b.f5543e);
        }
        List<String> list2 = this.blockList;
        if (list2 != null) {
            view.mo10239e(DataKey.HttpsBlockList.getIdentifier(), list2, d.f5545e);
        }
        List<String> list3 = this.deletedAllowlistDefaultRules;
        if (list3 != null) {
            view.mo10239e(DataKey.DeletedHttpsAllowlistDefaultRules.getIdentifier(), list3, e.f5546e);
        }
        List<String> list4 = this.disabledAllowlistDefaultRules;
        if (list4 != null) {
            view.mo10239e(DataKey.DisabledHttpsAllowlistDefaultRules.getIdentifier(), list4, f.f5547e);
        }
        List<String> list5 = this.allowlistCustomRules;
        if (list5 != null) {
            view.mo10239e(DataKey.HttpsAllowlistCustomRules.getIdentifier(), list5, g.f5548e);
        }
        List<String> list6 = this.disabledAllowlistCustomRules;
        if (list6 != null) {
            view.mo10239e(DataKey.DisabledHttpsAllowlistCustomRules.getIdentifier(), list6, h.f5549e);
        }
        List<String> list7 = this.disabledBlocklistRules;
        if (list7 != null) {
            view.mo10239e(DataKey.DisabledHttpsBlocklistRules.getIdentifier(), list7, i.f5550e);
        }
        List<String> list8 = this.excludedSubdomainsAllowlistRules;
        if (list8 != null) {
            view.mo10239e(DataKey.ExcludedSubdomainsHttpsAllowlistRules.getIdentifier(), list8, j.f5551e);
        }
        List<String> list9 = this.excludedSubdomainsBlocklistRules;
        if (list9 != null) {
            view.mo10239e(DataKey.ExcludedSubdomainsHttpsBlocklistRules.getIdentifier(), list9, k.f5552e);
        }
        Map<String, Boolean> map = this.filteringPermissions;
        if (map != null) {
            view.mo10235a(DataKey.HttpsFilteringPermissionsList.getIdentifier(), new c(map));
        }
        HttpsFilteringMode httpsFilteringMode = this.mode;
        if (httpsFilteringMode != null) {
            view.mo10236b(DataKey.HttpsMode.getIdentifier(), httpsFilteringMode.name());
        }
    }

    /* JADX INFO: renamed from: t, reason: from getter */
    public final Boolean getOcspCheckEnabled() {
        return this.ocspCheckEnabled;
    }

    public String toString() {
        return "HttpsFilteringSettingsImpExData(httpsFilteringEnabled=" + this.httpsFilteringEnabled + ", filterWithEvCertificate=" + this.filterWithEvCertificate + ", mode=" + this.mode + ", allowlistEnabled=" + this.allowlistEnabled + ", blocklistEnabled=" + this.blocklistEnabled + ", allowList=" + this.allowList + ", blockList=" + this.blockList + ", deletedAllowlistDefaultRules=" + this.deletedAllowlistDefaultRules + ", disabledAllowlistDefaultRules=" + this.disabledAllowlistDefaultRules + ", allowlistCustomRules=" + this.allowlistCustomRules + ", disabledAllowlistCustomRules=" + this.disabledAllowlistCustomRules + ", disabledBlocklistRules=" + this.disabledBlocklistRules + ", excludedSubdomainsAllowlistRules=" + this.excludedSubdomainsAllowlistRules + ", excludedSubdomainsBlocklistRules=" + this.excludedSubdomainsBlocklistRules + ", enableEch=" + this.enableEch + ", http3FilteringEnabled=" + this.http3FilteringEnabled + ", ocspCheckEnabled=" + this.ocspCheckEnabled + ", filteringPermissions=" + this.filteringPermissions + ")";
    }
}
