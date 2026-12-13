package p240Y;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.management.https.HttpsFilteringMode;
import java.util.List;
import java.util.Map;
import p110L.DataKey;
import p234X3.JsonDeserializable;
import p234X3.JsonSerializable2;
import p280b4.PrimitiveValueMapDeserializer;
import p291c4.DeserializedJsonView;
import p291c4.SerializedJsonView;
import p323e7.Unit;
import p334f7._Collections;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.functions.Function2;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: Y.a, reason: use source file name and from toString */
/* JADX INFO: compiled from: HttpsFilteringSettingsImpExData.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b$\b\u0086\b\u0018\u0000 J2\u00020\u0001:\u0001 Bÿ\u0001\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t\u0012\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t\u0012\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t\u0012\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t\u0012\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t\u0012\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t\u0012\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t\u0012\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t\u0012\u000e\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0002\u0012\u0016\u0010\u0018\u001a\u0012\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0018\u00010\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ¬\u0002\u0010 \u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t2\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t2\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t2\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t2\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t2\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t2\u0010\b\u0002\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t2\u0010\b\u0002\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t2\u0010\b\u0002\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t2\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00022\u0018\b\u0002\u0010\u0018\u001a\u0012\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0018\u00010\u0017HÆ\u0001¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\"\u0010#J\u0010\u0010%\u001a\u00020$HÖ\u0001¢\u0006\u0004\b%\u0010&J\u001a\u0010)\u001a\u00020\u00022\b\u0010(\u001a\u0004\u0018\u00010'HÖ\u0003¢\u0006\u0004\b)\u0010*R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b/\u0010,\u001a\u0004\b0\u0010.R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b5\u0010,\u001a\u0004\b+\u0010.R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b6\u0010,\u001a\u0004\b7\u0010.R\u001f\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b:\u0010;R\u001f\u0010\f\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b<\u00109\u001a\u0004\b=\u0010;R\u001f\u0010\r\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b0\u00109\u001a\u0004\b>\u0010;R\u001f\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b?\u00109\u001a\u0004\b1\u0010;R\u001f\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b@\u00109\u001a\u0004\bA\u0010;R\u001f\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b-\u00109\u001a\u0004\b/\u0010;R\u001f\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b3\u00109\u001a\u0004\b5\u0010;R\u001f\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\bB\u00109\u001a\u0004\b8\u0010;R\u001f\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\bC\u00109\u001a\u0004\b<\u0010;R\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bD\u0010,\u001a\u0004\b6\u0010.R\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bE\u0010,\u001a\u0004\b@\u0010.R\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bF\u0010,\u001a\u0004\bB\u0010.R'\u0010\u0018\u001a\u0012\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0018\u00010\u00178\u0006¢\u0006\f\n\u0004\bG\u0010H\u001a\u0004\b?\u0010I¨\u0006K"}, m34209d2 = {"LY/a;", "LX3/b;", "", "httpsFilteringEnabled", "filterWithEvCertificate", "Lcom/adguard/android/management/https/HttpsFilteringMode;", "mode", "allowlistEnabled", "blocklistEnabled", "", "", "allowList", "blockList", "deletedAllowlistDefaultRules", "disabledAllowlistDefaultRules", "allowlistCustomRules", "disabledAllowlistCustomRules", "disabledBlocklistRules", "excludedSubdomainsAllowlistRules", "excludedSubdomainsBlocklistRules", "enableEch", "http3FilteringEnabled", "ocspCheckEnabled", "", "filteringPermissions", "<init>", "(Ljava/lang/Boolean;Ljava/lang/Boolean;Lcom/adguard/android/management/https/HttpsFilteringMode;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/util/Map;)V", "Lc4/b;", "view", "Le7/E;", "serialize", "(Lc4/b;)V", "a", "(Ljava/lang/Boolean;Ljava/lang/Boolean;Lcom/adguard/android/management/https/HttpsFilteringMode;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/util/Map;)LY/a;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "e", "Ljava/lang/Boolean;", "r", "()Ljava/lang/Boolean;", IntegerTokenConverter.CONVERTER_KEY, "o", "j", "Lcom/adguard/android/management/https/HttpsFilteringMode;", "s", "()Lcom/adguard/android/management/https/HttpsFilteringMode;", "k", "l", "g", "m", "Ljava/util/List;", "c", "()Ljava/util/List;", "n", "f", "h", "p", "q", DateTokenConverter.CONVERTER_KEY, "t", "u", "v", "w", "x", "y", "Ljava/util/Map;", "()Ljava/util/Map;", "z", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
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

    /* JADX INFO: renamed from: Y.a$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: HttpsFilteringSettingsImpExData.kt */
    @Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\r\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m34209d2 = {"LY/a$a;", "LX3/a;", "LY/a;", "<init>", "()V", "c", "()LY/a;", "Lc4/a;", "view", "b", "(Lc4/a;)LY/a;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class Companion implements JsonDeserializable<HttpsFilteringSettingsImpExData> {

        /* JADX INFO: renamed from: Y.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: HttpsFilteringSettingsImpExData.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "arrayView", "", "a", "(Lc4/a;)Ljava/lang/String;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C11012a extends Lambda implements Function1<DeserializedJsonView, String> {

            /* JADX INFO: renamed from: e */
            public static final C11012a f12287e = new C11012a();

            public C11012a() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final String invoke(DeserializedJsonView arrayView) {
                Intrinsics3.m34267g(arrayView, "arrayView");
                return arrayView.mo13967e();
            }
        }

        /* JADX INFO: renamed from: Y.a$a$b */
        /* JADX INFO: compiled from: HttpsFilteringSettingsImpExData.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "arrayView", "", "a", "(Lc4/a;)Ljava/lang/String;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<DeserializedJsonView, String> {

            /* JADX INFO: renamed from: e */
            public static final b f12288e = new b();

            public b() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final String invoke(DeserializedJsonView arrayView) {
                Intrinsics3.m34267g(arrayView, "arrayView");
                return arrayView.mo13967e();
            }
        }

        /* JADX INFO: renamed from: Y.a$a$c */
        /* JADX INFO: compiled from: HttpsFilteringSettingsImpExData.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "arrayView", "", "a", "(Lc4/a;)Ljava/lang/String;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<DeserializedJsonView, String> {

            /* JADX INFO: renamed from: e */
            public static final c f12289e = new c();

            public c() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final String invoke(DeserializedJsonView arrayView) {
                Intrinsics3.m34267g(arrayView, "arrayView");
                return arrayView.mo13967e();
            }
        }

        /* JADX INFO: renamed from: Y.a$a$d */
        /* JADX INFO: compiled from: HttpsFilteringSettingsImpExData.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "arrayView", "", "a", "(Lc4/a;)Ljava/lang/String;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class d extends Lambda implements Function1<DeserializedJsonView, String> {

            /* JADX INFO: renamed from: e */
            public static final d f12290e = new d();

            public d() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final String invoke(DeserializedJsonView arrayView) {
                Intrinsics3.m34267g(arrayView, "arrayView");
                return arrayView.mo13967e();
            }
        }

        /* JADX INFO: renamed from: Y.a$a$e */
        /* JADX INFO: compiled from: HttpsFilteringSettingsImpExData.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "arrayView", "", "a", "(Lc4/a;)Ljava/lang/String;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class e extends Lambda implements Function1<DeserializedJsonView, String> {

            /* JADX INFO: renamed from: e */
            public static final e f12291e = new e();

            public e() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final String invoke(DeserializedJsonView arrayView) {
                Intrinsics3.m34267g(arrayView, "arrayView");
                return arrayView.mo13967e();
            }
        }

        /* JADX INFO: renamed from: Y.a$a$f */
        /* JADX INFO: compiled from: HttpsFilteringSettingsImpExData.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "arrayView", "", "a", "(Lc4/a;)Ljava/lang/String;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class f extends Lambda implements Function1<DeserializedJsonView, String> {

            /* JADX INFO: renamed from: e */
            public static final f f12292e = new f();

            public f() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final String invoke(DeserializedJsonView arrayView) {
                Intrinsics3.m34267g(arrayView, "arrayView");
                return arrayView.mo13967e();
            }
        }

        /* JADX INFO: renamed from: Y.a$a$g */
        /* JADX INFO: compiled from: HttpsFilteringSettingsImpExData.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "arrayView", "", "a", "(Lc4/a;)Ljava/lang/String;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class g extends Lambda implements Function1<DeserializedJsonView, String> {

            /* JADX INFO: renamed from: e */
            public static final g f12293e = new g();

            public g() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final String invoke(DeserializedJsonView arrayView) {
                Intrinsics3.m34267g(arrayView, "arrayView");
                return arrayView.mo13967e();
            }
        }

        /* JADX INFO: renamed from: Y.a$a$h */
        /* JADX INFO: compiled from: HttpsFilteringSettingsImpExData.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "arrayView", "", "a", "(Lc4/a;)Ljava/lang/String;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class h extends Lambda implements Function1<DeserializedJsonView, String> {

            /* JADX INFO: renamed from: e */
            public static final h f12294e = new h();

            public h() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final String invoke(DeserializedJsonView arrayView) {
                Intrinsics3.m34267g(arrayView, "arrayView");
                return arrayView.mo13967e();
            }
        }

        /* JADX INFO: renamed from: Y.a$a$i */
        /* JADX INFO: compiled from: HttpsFilteringSettingsImpExData.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "arrayView", "", "a", "(Lc4/a;)Ljava/lang/String;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class i extends Lambda implements Function1<DeserializedJsonView, String> {

            /* JADX INFO: renamed from: e */
            public static final i f12295e = new i();

            public i() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final String invoke(DeserializedJsonView arrayView) {
                Intrinsics3.m34267g(arrayView, "arrayView");
                return arrayView.mo13967e();
            }
        }

        public Companion() {
        }

        @Override // p234X3.JsonDeserializable
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public HttpsFilteringSettingsImpExData mo0a(DeserializedJsonView view) {
            HttpsFilteringMode httpsFilteringMode;
            HttpsFilteringMode httpsFilteringMode2;
            Intrinsics3.m34267g(view, "view");
            Boolean boolMo13969g = view.mo13969g(DataKey.HttpsFilteringEnabled.getIdentifier());
            Boolean boolMo13969g2 = view.mo13969g(DataKey.HttpsFilterWithEvCertificate.getIdentifier());
            String strMo13978p = view.mo13978p(DataKey.HttpsMode.getIdentifier());
            if (strMo13978p != null) {
                HttpsFilteringMode[] httpsFilteringModeArrValues = HttpsFilteringMode.values();
                int length = httpsFilteringModeArrValues.length;
                int i10 = 0;
                while (true) {
                    if (i10 >= length) {
                        httpsFilteringMode2 = null;
                        break;
                    }
                    httpsFilteringMode2 = httpsFilteringModeArrValues[i10];
                    if (Intrinsics3.m34262b(httpsFilteringMode2.name(), strMo13978p)) {
                        break;
                    }
                    i10++;
                }
                httpsFilteringMode = httpsFilteringMode2;
            } else {
                httpsFilteringMode = null;
            }
            Boolean boolMo13969g3 = view.mo13969g(DataKey.HttpsAllowListEnabled.getIdentifier());
            Boolean boolMo13969g4 = view.mo13969g(DataKey.HttpsBlocklistEnabled.getIdentifier());
            List listMo13975m = view.mo13975m(DataKey.HttpsAllowList.getIdentifier(), C11012a.f12287e);
            List listM28211i0 = listMo13975m != null ? _Collections.m28211i0(listMo13975m) : null;
            List listMo13975m2 = view.mo13975m(DataKey.HttpsBlockList.getIdentifier(), b.f12288e);
            List listM28211i1 = listMo13975m2 != null ? _Collections.m28211i0(listMo13975m2) : null;
            List listMo13975m3 = view.mo13975m(DataKey.DeletedHttpsAllowlistDefaultRules.getIdentifier(), c.f12289e);
            List listM28211i2 = listMo13975m3 != null ? _Collections.m28211i0(listMo13975m3) : null;
            List listMo13975m4 = view.mo13975m(DataKey.DisabledHttpsAllowlistDefaultRules.getIdentifier(), d.f12290e);
            List listM28211i3 = listMo13975m4 != null ? _Collections.m28211i0(listMo13975m4) : null;
            List listMo13975m5 = view.mo13975m(DataKey.HttpsAllowlistCustomRules.getIdentifier(), e.f12291e);
            List listM28211i4 = listMo13975m5 != null ? _Collections.m28211i0(listMo13975m5) : null;
            List listMo13975m6 = view.mo13975m(DataKey.DisabledHttpsAllowlistCustomRules.getIdentifier(), f.f12292e);
            List listM28211i5 = listMo13975m6 != null ? _Collections.m28211i0(listMo13975m6) : null;
            List listMo13975m7 = view.mo13975m(DataKey.DisabledHttpsBlocklistRules.getIdentifier(), g.f12293e);
            List listM28211i6 = listMo13975m7 != null ? _Collections.m28211i0(listMo13975m7) : null;
            List listMo13975m8 = view.mo13975m(DataKey.ExcludedSubdomainsHttpsAllowlistRules.getIdentifier(), h.f12294e);
            List listM28211i7 = listMo13975m8 != null ? _Collections.m28211i0(listMo13975m8) : null;
            List listMo13975m9 = view.mo13975m(DataKey.ExcludedSubdomainsHttpsBlocklistRules.getIdentifier(), i.f12295e);
            return new HttpsFilteringSettingsImpExData(boolMo13969g, boolMo13969g2, httpsFilteringMode, boolMo13969g3, boolMo13969g4, listM28211i0, listM28211i1, listM28211i2, listM28211i3, listM28211i4, listM28211i5, listM28211i6, listM28211i7, listMo13975m9 != null ? _Collections.m28211i0(listMo13975m9) : null, view.mo13969g(DataKey.EnableEch.getIdentifier()), view.mo13969g(DataKey.Http3FilteringEnabled.getIdentifier()), view.mo13969g(DataKey.OcspCheckEnabled.getIdentifier()), (Map) view.mo13979q(DataKey.HttpsFilteringPermissionsList.getIdentifier(), PrimitiveValueMapDeserializer.INSTANCE.m15535a()));
        }

        /* JADX INFO: renamed from: c */
        public final HttpsFilteringSettingsImpExData m13654c() {
            return new HttpsFilteringSettingsImpExData(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null);
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: Y.a$b */
    /* JADX INFO: compiled from: HttpsFilteringSettingsImpExData.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"Lc4/b;", "arrayView", "", "item", "Le7/E;", "a", "(Lc4/b;Ljava/lang/String;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class b extends Lambda implements Function2<SerializedJsonView, String, Unit> {

        /* JADX INFO: renamed from: e */
        public static final b f12296e = new b();

        public b() {
            super(2);
        }

        /* JADX INFO: renamed from: a */
        public final void m13664a(SerializedJsonView arrayView, String item) {
            Intrinsics3.m34267g(arrayView, "arrayView");
            Intrinsics3.m34267g(item, "item");
            arrayView.mo13999g(item);
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo40893invoke(SerializedJsonView serializedJsonView, String str) {
            m13664a(serializedJsonView, str);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: Y.a$c */
    /* JADX INFO: compiled from: HttpsFilteringSettingsImpExData.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/b;", "nestedView", "Le7/E;", "a", "(Lc4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class c extends Lambda implements Function1<SerializedJsonView, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Map<String, Boolean> f12297e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Map<String, Boolean> map) {
            super(1);
            this.f12297e = map;
        }

        /* JADX INFO: renamed from: a */
        public final void m13665a(SerializedJsonView nestedView) {
            Intrinsics3.m34267g(nestedView, "nestedView");
            for (Map.Entry<String, Boolean> entry : this.f12297e.entrySet()) {
                nestedView.mo14007o(entry.getKey(), entry.getValue());
            }
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(SerializedJsonView serializedJsonView) {
            m13665a(serializedJsonView);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: Y.a$d */
    /* JADX INFO: compiled from: HttpsFilteringSettingsImpExData.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"Lc4/b;", "arrayView", "", "item", "Le7/E;", "a", "(Lc4/b;Ljava/lang/String;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class d extends Lambda implements Function2<SerializedJsonView, String, Unit> {

        /* JADX INFO: renamed from: e */
        public static final d f12298e = new d();

        public d() {
            super(2);
        }

        /* JADX INFO: renamed from: a */
        public final void m13666a(SerializedJsonView arrayView, String item) {
            Intrinsics3.m34267g(arrayView, "arrayView");
            Intrinsics3.m34267g(item, "item");
            arrayView.mo13999g(item);
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo40893invoke(SerializedJsonView serializedJsonView, String str) {
            m13666a(serializedJsonView, str);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: Y.a$e */
    /* JADX INFO: compiled from: HttpsFilteringSettingsImpExData.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"Lc4/b;", "arrayView", "", "item", "Le7/E;", "a", "(Lc4/b;Ljava/lang/String;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class e extends Lambda implements Function2<SerializedJsonView, String, Unit> {

        /* JADX INFO: renamed from: e */
        public static final e f12299e = new e();

        public e() {
            super(2);
        }

        /* JADX INFO: renamed from: a */
        public final void m13667a(SerializedJsonView arrayView, String item) {
            Intrinsics3.m34267g(arrayView, "arrayView");
            Intrinsics3.m34267g(item, "item");
            arrayView.mo13999g(item);
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo40893invoke(SerializedJsonView serializedJsonView, String str) {
            m13667a(serializedJsonView, str);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: Y.a$f */
    /* JADX INFO: compiled from: HttpsFilteringSettingsImpExData.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"Lc4/b;", "arrayView", "", "item", "Le7/E;", "a", "(Lc4/b;Ljava/lang/String;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class f extends Lambda implements Function2<SerializedJsonView, String, Unit> {

        /* JADX INFO: renamed from: e */
        public static final f f12300e = new f();

        public f() {
            super(2);
        }

        /* JADX INFO: renamed from: a */
        public final void m13668a(SerializedJsonView arrayView, String item) {
            Intrinsics3.m34267g(arrayView, "arrayView");
            Intrinsics3.m34267g(item, "item");
            arrayView.mo13999g(item);
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo40893invoke(SerializedJsonView serializedJsonView, String str) {
            m13668a(serializedJsonView, str);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: Y.a$g */
    /* JADX INFO: compiled from: HttpsFilteringSettingsImpExData.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"Lc4/b;", "arrayView", "", "item", "Le7/E;", "a", "(Lc4/b;Ljava/lang/String;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class g extends Lambda implements Function2<SerializedJsonView, String, Unit> {

        /* JADX INFO: renamed from: e */
        public static final g f12301e = new g();

        public g() {
            super(2);
        }

        /* JADX INFO: renamed from: a */
        public final void m13669a(SerializedJsonView arrayView, String item) {
            Intrinsics3.m34267g(arrayView, "arrayView");
            Intrinsics3.m34267g(item, "item");
            arrayView.mo13999g(item);
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo40893invoke(SerializedJsonView serializedJsonView, String str) {
            m13669a(serializedJsonView, str);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: Y.a$h */
    /* JADX INFO: compiled from: HttpsFilteringSettingsImpExData.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"Lc4/b;", "arrayView", "", "item", "Le7/E;", "a", "(Lc4/b;Ljava/lang/String;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class h extends Lambda implements Function2<SerializedJsonView, String, Unit> {

        /* JADX INFO: renamed from: e */
        public static final h f12302e = new h();

        public h() {
            super(2);
        }

        /* JADX INFO: renamed from: a */
        public final void m13670a(SerializedJsonView arrayView, String item) {
            Intrinsics3.m34267g(arrayView, "arrayView");
            Intrinsics3.m34267g(item, "item");
            arrayView.mo13999g(item);
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo40893invoke(SerializedJsonView serializedJsonView, String str) {
            m13670a(serializedJsonView, str);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: Y.a$i */
    /* JADX INFO: compiled from: HttpsFilteringSettingsImpExData.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"Lc4/b;", "arrayView", "", "item", "Le7/E;", "a", "(Lc4/b;Ljava/lang/String;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class i extends Lambda implements Function2<SerializedJsonView, String, Unit> {

        /* JADX INFO: renamed from: e */
        public static final i f12303e = new i();

        public i() {
            super(2);
        }

        /* JADX INFO: renamed from: a */
        public final void m13671a(SerializedJsonView arrayView, String item) {
            Intrinsics3.m34267g(arrayView, "arrayView");
            Intrinsics3.m34267g(item, "item");
            arrayView.mo13999g(item);
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo40893invoke(SerializedJsonView serializedJsonView, String str) {
            m13671a(serializedJsonView, str);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: Y.a$j */
    /* JADX INFO: compiled from: HttpsFilteringSettingsImpExData.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"Lc4/b;", "arrayView", "", "item", "Le7/E;", "a", "(Lc4/b;Ljava/lang/String;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class j extends Lambda implements Function2<SerializedJsonView, String, Unit> {

        /* JADX INFO: renamed from: e */
        public static final j f12304e = new j();

        public j() {
            super(2);
        }

        /* JADX INFO: renamed from: a */
        public final void m13672a(SerializedJsonView arrayView, String item) {
            Intrinsics3.m34267g(arrayView, "arrayView");
            Intrinsics3.m34267g(item, "item");
            arrayView.mo13999g(item);
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo40893invoke(SerializedJsonView serializedJsonView, String str) {
            m13672a(serializedJsonView, str);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: Y.a$k */
    /* JADX INFO: compiled from: HttpsFilteringSettingsImpExData.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"Lc4/b;", "arrayView", "", "item", "Le7/E;", "a", "(Lc4/b;Ljava/lang/String;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class k extends Lambda implements Function2<SerializedJsonView, String, Unit> {

        /* JADX INFO: renamed from: e */
        public static final k f12305e = new k();

        public k() {
            super(2);
        }

        /* JADX INFO: renamed from: a */
        public final void m13673a(SerializedJsonView arrayView, String item) {
            Intrinsics3.m34267g(arrayView, "arrayView");
            Intrinsics3.m34267g(item, "item");
            arrayView.mo13999g(item);
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo40893invoke(SerializedJsonView serializedJsonView, String str) {
            m13673a(serializedJsonView, str);
            return Unit.f31232a;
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
    public final HttpsFilteringSettingsImpExData m13634a(Boolean httpsFilteringEnabled, Boolean filterWithEvCertificate, HttpsFilteringMode mode, Boolean allowlistEnabled, Boolean blocklistEnabled, List<String> allowList, List<String> blockList, List<String> deletedAllowlistDefaultRules, List<String> disabledAllowlistDefaultRules, List<String> allowlistCustomRules, List<String> disabledAllowlistCustomRules, List<String> disabledBlocklistRules, List<String> excludedSubdomainsAllowlistRules, List<String> excludedSubdomainsBlocklistRules, Boolean enableEch, Boolean http3FilteringEnabled, Boolean ocspCheckEnabled, Map<String, Boolean> filteringPermissions) {
        return new HttpsFilteringSettingsImpExData(httpsFilteringEnabled, filterWithEvCertificate, mode, allowlistEnabled, blocklistEnabled, allowList, blockList, deletedAllowlistDefaultRules, disabledAllowlistDefaultRules, allowlistCustomRules, disabledAllowlistCustomRules, disabledBlocklistRules, excludedSubdomainsAllowlistRules, excludedSubdomainsBlocklistRules, enableEch, http3FilteringEnabled, ocspCheckEnabled, filteringPermissions);
    }

    /* JADX INFO: renamed from: c */
    public final List<String> m13635c() {
        return this.allowList;
    }

    /* JADX INFO: renamed from: d */
    public final List<String> m13636d() {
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
        return Intrinsics3.m34262b(this.httpsFilteringEnabled, httpsFilteringSettingsImpExData.httpsFilteringEnabled) && Intrinsics3.m34262b(this.filterWithEvCertificate, httpsFilteringSettingsImpExData.filterWithEvCertificate) && this.mode == httpsFilteringSettingsImpExData.mode && Intrinsics3.m34262b(this.allowlistEnabled, httpsFilteringSettingsImpExData.allowlistEnabled) && Intrinsics3.m34262b(this.blocklistEnabled, httpsFilteringSettingsImpExData.blocklistEnabled) && Intrinsics3.m34262b(this.allowList, httpsFilteringSettingsImpExData.allowList) && Intrinsics3.m34262b(this.blockList, httpsFilteringSettingsImpExData.blockList) && Intrinsics3.m34262b(this.deletedAllowlistDefaultRules, httpsFilteringSettingsImpExData.deletedAllowlistDefaultRules) && Intrinsics3.m34262b(this.disabledAllowlistDefaultRules, httpsFilteringSettingsImpExData.disabledAllowlistDefaultRules) && Intrinsics3.m34262b(this.allowlistCustomRules, httpsFilteringSettingsImpExData.allowlistCustomRules) && Intrinsics3.m34262b(this.disabledAllowlistCustomRules, httpsFilteringSettingsImpExData.disabledAllowlistCustomRules) && Intrinsics3.m34262b(this.disabledBlocklistRules, httpsFilteringSettingsImpExData.disabledBlocklistRules) && Intrinsics3.m34262b(this.excludedSubdomainsAllowlistRules, httpsFilteringSettingsImpExData.excludedSubdomainsAllowlistRules) && Intrinsics3.m34262b(this.excludedSubdomainsBlocklistRules, httpsFilteringSettingsImpExData.excludedSubdomainsBlocklistRules) && Intrinsics3.m34262b(this.enableEch, httpsFilteringSettingsImpExData.enableEch) && Intrinsics3.m34262b(this.http3FilteringEnabled, httpsFilteringSettingsImpExData.http3FilteringEnabled) && Intrinsics3.m34262b(this.ocspCheckEnabled, httpsFilteringSettingsImpExData.ocspCheckEnabled) && Intrinsics3.m34262b(this.filteringPermissions, httpsFilteringSettingsImpExData.filteringPermissions);
    }

    /* JADX INFO: renamed from: f */
    public final List<String> m13638f() {
        return this.blockList;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final Boolean getBlocklistEnabled() {
        return this.blocklistEnabled;
    }

    /* JADX INFO: renamed from: h */
    public final List<String> m13640h() {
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
    public final List<String> m13641i() {
        return this.disabledAllowlistCustomRules;
    }

    /* JADX INFO: renamed from: j */
    public final List<String> m13642j() {
        return this.disabledAllowlistDefaultRules;
    }

    /* JADX INFO: renamed from: k */
    public final List<String> m13643k() {
        return this.disabledBlocklistRules;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final Boolean getEnableEch() {
        return this.enableEch;
    }

    /* JADX INFO: renamed from: m */
    public final List<String> m13645m() {
        return this.excludedSubdomainsAllowlistRules;
    }

    /* JADX INFO: renamed from: n */
    public final List<String> m13646n() {
        return this.excludedSubdomainsBlocklistRules;
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final Boolean getFilterWithEvCertificate() {
        return this.filterWithEvCertificate;
    }

    /* JADX INFO: renamed from: p */
    public final Map<String, Boolean> m13648p() {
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

    @Override // p234X3.JsonSerializable2
    public void serialize(SerializedJsonView view) {
        Intrinsics3.m34267g(view, "view");
        view.mo14007o(DataKey.HttpsFilteringEnabled.getIdentifier(), this.httpsFilteringEnabled);
        view.mo14007o(DataKey.HttpsFilterWithEvCertificate.getIdentifier(), this.filterWithEvCertificate);
        view.mo14007o(DataKey.HttpsAllowListEnabled.getIdentifier(), this.allowlistEnabled);
        view.mo14007o(DataKey.HttpsBlocklistEnabled.getIdentifier(), this.blocklistEnabled);
        view.mo14007o(DataKey.EnableEch.getIdentifier(), this.enableEch);
        view.mo14007o(DataKey.Http3FilteringEnabled.getIdentifier(), this.http3FilteringEnabled);
        view.mo14007o(DataKey.OcspCheckEnabled.getIdentifier(), this.ocspCheckEnabled);
        List<String> list = this.allowList;
        if (list != null) {
            view.mo14000h(DataKey.HttpsAllowList.getIdentifier(), list, b.f12296e);
        }
        List<String> list2 = this.blockList;
        if (list2 != null) {
            view.mo14000h(DataKey.HttpsBlockList.getIdentifier(), list2, d.f12298e);
        }
        List<String> list3 = this.deletedAllowlistDefaultRules;
        if (list3 != null) {
            view.mo14000h(DataKey.DeletedHttpsAllowlistDefaultRules.getIdentifier(), list3, e.f12299e);
        }
        List<String> list4 = this.disabledAllowlistDefaultRules;
        if (list4 != null) {
            view.mo14000h(DataKey.DisabledHttpsAllowlistDefaultRules.getIdentifier(), list4, f.f12300e);
        }
        List<String> list5 = this.allowlistCustomRules;
        if (list5 != null) {
            view.mo14000h(DataKey.HttpsAllowlistCustomRules.getIdentifier(), list5, g.f12301e);
        }
        List<String> list6 = this.disabledAllowlistCustomRules;
        if (list6 != null) {
            view.mo14000h(DataKey.DisabledHttpsAllowlistCustomRules.getIdentifier(), list6, h.f12302e);
        }
        List<String> list7 = this.disabledBlocklistRules;
        if (list7 != null) {
            view.mo14000h(DataKey.DisabledHttpsBlocklistRules.getIdentifier(), list7, i.f12303e);
        }
        List<String> list8 = this.excludedSubdomainsAllowlistRules;
        if (list8 != null) {
            view.mo14000h(DataKey.ExcludedSubdomainsHttpsAllowlistRules.getIdentifier(), list8, j.f12304e);
        }
        List<String> list9 = this.excludedSubdomainsBlocklistRules;
        if (list9 != null) {
            view.mo14000h(DataKey.ExcludedSubdomainsHttpsBlocklistRules.getIdentifier(), list9, k.f12305e);
        }
        Map<String, Boolean> map = this.filteringPermissions;
        if (map != null) {
            view.mo13994b(DataKey.HttpsFilteringPermissionsList.getIdentifier(), new c(map));
        }
        HttpsFilteringMode httpsFilteringMode = this.mode;
        if (httpsFilteringMode != null) {
            view.mo13997e(DataKey.HttpsMode.getIdentifier(), httpsFilteringMode.name());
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
