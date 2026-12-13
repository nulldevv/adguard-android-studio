package p441t1;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.management.https.HttpsFilteringMode;
import java.util.List;
import p238a3.JsonSerializer2;
import p303f3.DeserializedJsonView;
import p386n6._Collections;
import p391o1.StorageKey2;
import p423r3.PreferencesAdapter;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: t1.C, reason: use source file name */
/* JADX INFO: compiled from: HttpsFilteringSettingsStorageImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010 \n\u0002\b$\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 T2\u00020\u0001:\u0001\tB\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\nR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR.\u0010\u0016\u001a\u0004\u0018\u00010\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R.\u0010\u001d\u001a\u0004\u0018\u00010\u00172\b\u0010\u000f\u001a\u0004\u0018\u00010\u00178V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u0010\u0010\u001cR.\u0010\u001f\u001a\u0004\u0018\u00010\u00172\b\u0010\u000f\u001a\u0004\u0018\u00010\u00178V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u0019\u001a\u0004\b\t\u0010\u001b\"\u0004\b\u001e\u0010\u001cR.\u0010\"\u001a\u0004\u0018\u00010\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b \u0010\u0011\u001a\u0004\b\f\u0010\u0013\"\u0004\b!\u0010\u0015R.\u0010&\u001a\u0004\u0018\u00010\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b#\u0010\u0011\u001a\u0004\b$\u0010\u0013\"\u0004\b%\u0010\u0015R.\u0010)\u001a\u0004\u0018\u00010\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u0011\u001a\u0004\b'\u0010\u0013\"\u0004\b(\u0010\u0015R:\u00101\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010*2\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010*8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R:\u00104\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010*2\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010*8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b$\u0010,\u001a\u0004\b2\u0010.\"\u0004\b3\u00100R:\u00107\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010*2\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010*8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b'\u0010,\u001a\u0004\b5\u0010.\"\u0004\b6\u00100R:\u0010:\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010*2\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010*8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b8\u0010,\u001a\u0004\b#\u0010.\"\u0004\b9\u00100R:\u0010<\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010*2\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010*8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010,\u001a\u0004\b\u000b\u0010.\"\u0004\b;\u00100R:\u0010?\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010*2\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010*8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b=\u0010,\u001a\u0004\b \u0010.\"\u0004\b>\u00100R:\u0010A\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010*2\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010*8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b-\u0010,\u001a\u0004\b=\u0010.\"\u0004\b@\u00100R:\u0010D\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010*2\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010*8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\bB\u0010,\u001a\u0004\b\u0018\u0010.\"\u0004\bC\u00100R:\u0010G\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010*2\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010*8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b2\u0010,\u001a\u0004\bE\u0010.\"\u0004\bF\u00100R.\u0010J\u001a\u0004\u0018\u00010\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b5\u0010\u0011\u001a\u0004\bH\u0010\u0013\"\u0004\bI\u0010\u0015R.\u0010L\u001a\u0004\u0018\u00010\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\bE\u0010\u0011\u001a\u0004\b8\u0010\u0013\"\u0004\bK\u0010\u0015R.\u0010N\u001a\u0004\u0018\u00010\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\bH\u0010\u0011\u001a\u0004\bB\u0010\u0013\"\u0004\bM\u0010\u0015R(\u0010S\u001a\u0004\u0018\u00010O2\b\u0010\u000f\u001a\u0004\u0018\u00010O8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b+\u0010P\"\u0004\bQ\u0010R¨\u0006U"}, m19802d2 = {"Lt1/C;", "Lt1/B;", "Lr3/b;", "prefsAdapter", "secretsAdapter", "La3/c;", "jsonSerializer", "<init>", "(Lr3/b;Lr3/b;La3/c;)V", "a", "Lr3/b;", "b", "c", "La3/c;", "", "value", DateTokenConverter.CONVERTER_KEY, "Ljava/lang/Boolean;", "n", "()Ljava/lang/Boolean;", "setHttpsFilteringEnabled", "(Ljava/lang/Boolean;)V", "httpsFilteringEnabled", "", "e", "Ljava/lang/String;", "f", "()Ljava/lang/String;", "(Ljava/lang/String;)V", "certKeyPairInPem", IntegerTokenConverter.CONVERTER_KEY, "intermediateCertKeyPairInPem", "g", "setFilterWithEvCertificate", "filterWithEvCertificate", "h", "k", "setAllowlistEnabled", "allowlistEnabled", "l", "setBlocklistEnabled", "blocklistEnabled", "", "j", "Ljava/util/List;", "p", "()Ljava/util/List;", "setAllowList", "(Ljava/util/List;)V", "allowList", "r", "setBlockList", "blockList", "s", "setDeletedAllowlistDefaultRules", "deletedAllowlistDefaultRules", "m", "setDisabledAllowlistDefaultRules", "disabledAllowlistDefaultRules", "setAllowlistCustomRules", "allowlistCustomRules", "o", "setDisabledAllowlistCustomRules", "disabledAllowlistCustomRules", "setDisabledBlocklistRules", "disabledBlocklistRules", "q", "setExcludedSubdomainsAllowlistRules", "excludedSubdomainsAllowlistRules", "t", "setExcludedSubdomainsBlocklistRules", "excludedSubdomainsBlocklistRules", "u", "setOcspCheckEnabled", "ocspCheckEnabled", "setEnableEch", "enableEch", "setHttp3FilteringEnabled", "http3FilteringEnabled", "Lcom/adguard/android/management/https/HttpsFilteringMode;", "()Lcom/adguard/android/management/https/HttpsFilteringMode;", "setMode", "(Lcom/adguard/android/management/https/HttpsFilteringMode;)V", "mode", "v", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class HttpsFilteringSettingsStorageImpl implements HttpsFilteringSettingsStorage {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final PreferencesAdapter prefsAdapter;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final PreferencesAdapter secretsAdapter;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final JsonSerializer2 jsonSerializer;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public Boolean httpsFilteringEnabled;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public String certKeyPairInPem;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public String intermediateCertKeyPairInPem;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public Boolean filterWithEvCertificate;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public Boolean allowlistEnabled;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public Boolean blocklistEnabled;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public List<String> allowList;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public List<String> blockList;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public List<String> deletedAllowlistDefaultRules;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public List<String> disabledAllowlistDefaultRules;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public List<String> allowlistCustomRules;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public List<String> disabledAllowlistCustomRules;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public List<String> disabledBlocklistRules;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public List<String> excludedSubdomainsAllowlistRules;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public List<String> excludedSubdomainsBlocklistRules;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public Boolean ocspCheckEnabled;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    public Boolean enableEch;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    public Boolean http3FilteringEnabled;

    /* JADX INFO: renamed from: t1.C$b */
    /* JADX INFO: compiled from: HttpsFilteringSettingsStorageImpl.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"", "it", "", "a", "(Ljava/lang/String;)Ljava/util/List;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class b extends Lambda implements Function1<String, List<? extends String>> {

        /* JADX INFO: renamed from: t1.C$b$a */
        /* JADX INFO: compiled from: HttpsFilteringSettingsStorageImpl.kt */
        @Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"Lf3/a;", "jsonView", "", "", "a", "(Lf3/a;)Ljava/util/List;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<DeserializedJsonView, List<? extends String>> {

            /* JADX INFO: renamed from: e */
            public static final a f20424e = new a();

            /* JADX INFO: renamed from: t1.C$b$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: HttpsFilteringSettingsStorageImpl.kt */
            @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lf3/a;", "arrayView", "", "a", "(Lf3/a;)Ljava/lang/String;"}, m19803k = 3, m19804mv = {1, 9, 0})
            public static final class C7880a extends Lambda implements Function1<DeserializedJsonView, String> {

                /* JADX INFO: renamed from: e */
                public static final C7880a f20425e = new C7880a();

                public C7880a() {
                    super(1);
                }

                @Override // p522kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final String invoke(DeserializedJsonView arrayView) {
                    Intrinsics.m19859f(arrayView, "arrayView");
                    return arrayView.mo10211e();
                }
            }

            public a() {
                super(1);
            }

            @Override // p522kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final List<String> invoke(DeserializedJsonView jsonView) {
                Intrinsics.m19859f(jsonView, "jsonView");
                List listMo10214h = jsonView.mo10214h(C7880a.f20425e);
                if (listMo10214h != null) {
                    return _Collections.m21920j0(listMo10214h);
                }
                return null;
            }
        }

        public b() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List<String> invoke(String it) {
            Intrinsics.m19859f(it, "it");
            return (List) HttpsFilteringSettingsStorageImpl.this.jsonSerializer.mo8707b(it, a.f20424e);
        }
    }

    /* JADX INFO: renamed from: t1.C$c */
    /* JADX INFO: compiled from: HttpsFilteringSettingsStorageImpl.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"", "it", "", "a", "(Ljava/lang/String;)Ljava/util/List;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class c extends Lambda implements Function1<String, List<? extends String>> {

        /* JADX INFO: renamed from: t1.C$c$a */
        /* JADX INFO: compiled from: HttpsFilteringSettingsStorageImpl.kt */
        @Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"Lf3/a;", "jsonView", "", "", "a", "(Lf3/a;)Ljava/util/List;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<DeserializedJsonView, List<? extends String>> {

            /* JADX INFO: renamed from: e */
            public static final a f20427e = new a();

            /* JADX INFO: renamed from: t1.C$c$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: HttpsFilteringSettingsStorageImpl.kt */
            @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lf3/a;", "arrayView", "", "a", "(Lf3/a;)Ljava/lang/String;"}, m19803k = 3, m19804mv = {1, 9, 0})
            public static final class C7881a extends Lambda implements Function1<DeserializedJsonView, String> {

                /* JADX INFO: renamed from: e */
                public static final C7881a f20428e = new C7881a();

                public C7881a() {
                    super(1);
                }

                @Override // p522kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final String invoke(DeserializedJsonView arrayView) {
                    Intrinsics.m19859f(arrayView, "arrayView");
                    return arrayView.mo10211e();
                }
            }

            public a() {
                super(1);
            }

            @Override // p522kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final List<String> invoke(DeserializedJsonView jsonView) {
                Intrinsics.m19859f(jsonView, "jsonView");
                List listMo10214h = jsonView.mo10214h(C7881a.f20428e);
                if (listMo10214h != null) {
                    return _Collections.m21920j0(listMo10214h);
                }
                return null;
            }
        }

        public c() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List<String> invoke(String it) {
            Intrinsics.m19859f(it, "it");
            return (List) HttpsFilteringSettingsStorageImpl.this.jsonSerializer.mo8707b(it, a.f20427e);
        }
    }

    /* JADX INFO: renamed from: t1.C$d */
    /* JADX INFO: compiled from: HttpsFilteringSettingsStorageImpl.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"", "it", "", "a", "(Ljava/lang/String;)Ljava/util/List;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class d extends Lambda implements Function1<String, List<? extends String>> {

        /* JADX INFO: renamed from: t1.C$d$a */
        /* JADX INFO: compiled from: HttpsFilteringSettingsStorageImpl.kt */
        @Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"Lf3/a;", "jsonView", "", "", "a", "(Lf3/a;)Ljava/util/List;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<DeserializedJsonView, List<? extends String>> {

            /* JADX INFO: renamed from: e */
            public static final a f20430e = new a();

            /* JADX INFO: renamed from: t1.C$d$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: HttpsFilteringSettingsStorageImpl.kt */
            @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lf3/a;", "arrayView", "", "a", "(Lf3/a;)Ljava/lang/String;"}, m19803k = 3, m19804mv = {1, 9, 0})
            public static final class C7882a extends Lambda implements Function1<DeserializedJsonView, String> {

                /* JADX INFO: renamed from: e */
                public static final C7882a f20431e = new C7882a();

                public C7882a() {
                    super(1);
                }

                @Override // p522kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final String invoke(DeserializedJsonView arrayView) {
                    Intrinsics.m19859f(arrayView, "arrayView");
                    return arrayView.mo10211e();
                }
            }

            public a() {
                super(1);
            }

            @Override // p522kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final List<String> invoke(DeserializedJsonView jsonView) {
                Intrinsics.m19859f(jsonView, "jsonView");
                List listMo10214h = jsonView.mo10214h(C7882a.f20431e);
                if (listMo10214h != null) {
                    return _Collections.m21920j0(listMo10214h);
                }
                return null;
            }
        }

        public d() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List<String> invoke(String it) {
            Intrinsics.m19859f(it, "it");
            return (List) HttpsFilteringSettingsStorageImpl.this.jsonSerializer.mo8707b(it, a.f20430e);
        }
    }

    /* JADX INFO: renamed from: t1.C$e */
    /* JADX INFO: compiled from: HttpsFilteringSettingsStorageImpl.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"", "it", "", "a", "(Ljava/lang/String;)Ljava/util/List;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class e extends Lambda implements Function1<String, List<? extends String>> {

        /* JADX INFO: renamed from: t1.C$e$a */
        /* JADX INFO: compiled from: HttpsFilteringSettingsStorageImpl.kt */
        @Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"Lf3/a;", "jsonView", "", "", "a", "(Lf3/a;)Ljava/util/List;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<DeserializedJsonView, List<? extends String>> {

            /* JADX INFO: renamed from: e */
            public static final a f20433e = new a();

            /* JADX INFO: renamed from: t1.C$e$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: HttpsFilteringSettingsStorageImpl.kt */
            @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lf3/a;", "arrayView", "", "a", "(Lf3/a;)Ljava/lang/String;"}, m19803k = 3, m19804mv = {1, 9, 0})
            public static final class C7883a extends Lambda implements Function1<DeserializedJsonView, String> {

                /* JADX INFO: renamed from: e */
                public static final C7883a f20434e = new C7883a();

                public C7883a() {
                    super(1);
                }

                @Override // p522kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final String invoke(DeserializedJsonView arrayView) {
                    Intrinsics.m19859f(arrayView, "arrayView");
                    return arrayView.mo10211e();
                }
            }

            public a() {
                super(1);
            }

            @Override // p522kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final List<String> invoke(DeserializedJsonView jsonView) {
                Intrinsics.m19859f(jsonView, "jsonView");
                List listMo10214h = jsonView.mo10214h(C7883a.f20434e);
                if (listMo10214h != null) {
                    return _Collections.m21920j0(listMo10214h);
                }
                return null;
            }
        }

        public e() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List<String> invoke(String it) {
            Intrinsics.m19859f(it, "it");
            return (List) HttpsFilteringSettingsStorageImpl.this.jsonSerializer.mo8707b(it, a.f20433e);
        }
    }

    /* JADX INFO: renamed from: t1.C$f */
    /* JADX INFO: compiled from: HttpsFilteringSettingsStorageImpl.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"", "it", "", "a", "(Ljava/lang/String;)Ljava/util/List;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class f extends Lambda implements Function1<String, List<? extends String>> {

        /* JADX INFO: renamed from: t1.C$f$a */
        /* JADX INFO: compiled from: HttpsFilteringSettingsStorageImpl.kt */
        @Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"Lf3/a;", "jsonView", "", "", "a", "(Lf3/a;)Ljava/util/List;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<DeserializedJsonView, List<? extends String>> {

            /* JADX INFO: renamed from: e */
            public static final a f20436e = new a();

            /* JADX INFO: renamed from: t1.C$f$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: HttpsFilteringSettingsStorageImpl.kt */
            @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lf3/a;", "arrayView", "", "a", "(Lf3/a;)Ljava/lang/String;"}, m19803k = 3, m19804mv = {1, 9, 0})
            public static final class C7884a extends Lambda implements Function1<DeserializedJsonView, String> {

                /* JADX INFO: renamed from: e */
                public static final C7884a f20437e = new C7884a();

                public C7884a() {
                    super(1);
                }

                @Override // p522kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final String invoke(DeserializedJsonView arrayView) {
                    Intrinsics.m19859f(arrayView, "arrayView");
                    return arrayView.mo10211e();
                }
            }

            public a() {
                super(1);
            }

            @Override // p522kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final List<String> invoke(DeserializedJsonView jsonView) {
                Intrinsics.m19859f(jsonView, "jsonView");
                List listMo10214h = jsonView.mo10214h(C7884a.f20437e);
                if (listMo10214h != null) {
                    return _Collections.m21920j0(listMo10214h);
                }
                return null;
            }
        }

        public f() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List<String> invoke(String it) {
            Intrinsics.m19859f(it, "it");
            return (List) HttpsFilteringSettingsStorageImpl.this.jsonSerializer.mo8707b(it, a.f20436e);
        }
    }

    /* JADX INFO: renamed from: t1.C$g */
    /* JADX INFO: compiled from: HttpsFilteringSettingsStorageImpl.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"", "it", "", "a", "(Ljava/lang/String;)Ljava/util/List;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class g extends Lambda implements Function1<String, List<? extends String>> {

        /* JADX INFO: renamed from: t1.C$g$a */
        /* JADX INFO: compiled from: HttpsFilteringSettingsStorageImpl.kt */
        @Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"Lf3/a;", "jsonView", "", "", "a", "(Lf3/a;)Ljava/util/List;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<DeserializedJsonView, List<? extends String>> {

            /* JADX INFO: renamed from: e */
            public static final a f20439e = new a();

            /* JADX INFO: renamed from: t1.C$g$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: HttpsFilteringSettingsStorageImpl.kt */
            @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lf3/a;", "arrayView", "", "a", "(Lf3/a;)Ljava/lang/String;"}, m19803k = 3, m19804mv = {1, 9, 0})
            public static final class C7885a extends Lambda implements Function1<DeserializedJsonView, String> {

                /* JADX INFO: renamed from: e */
                public static final C7885a f20440e = new C7885a();

                public C7885a() {
                    super(1);
                }

                @Override // p522kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final String invoke(DeserializedJsonView arrayView) {
                    Intrinsics.m19859f(arrayView, "arrayView");
                    return arrayView.mo10211e();
                }
            }

            public a() {
                super(1);
            }

            @Override // p522kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final List<String> invoke(DeserializedJsonView jsonView) {
                Intrinsics.m19859f(jsonView, "jsonView");
                List listMo10214h = jsonView.mo10214h(C7885a.f20440e);
                if (listMo10214h != null) {
                    return _Collections.m21920j0(listMo10214h);
                }
                return null;
            }
        }

        public g() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List<String> invoke(String it) {
            Intrinsics.m19859f(it, "it");
            return (List) HttpsFilteringSettingsStorageImpl.this.jsonSerializer.mo8707b(it, a.f20439e);
        }
    }

    /* JADX INFO: renamed from: t1.C$h */
    /* JADX INFO: compiled from: HttpsFilteringSettingsStorageImpl.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"", "it", "", "a", "(Ljava/lang/String;)Ljava/util/List;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class h extends Lambda implements Function1<String, List<? extends String>> {

        /* JADX INFO: renamed from: t1.C$h$a */
        /* JADX INFO: compiled from: HttpsFilteringSettingsStorageImpl.kt */
        @Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"Lf3/a;", "jsonView", "", "", "a", "(Lf3/a;)Ljava/util/List;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<DeserializedJsonView, List<? extends String>> {

            /* JADX INFO: renamed from: e */
            public static final a f20442e = new a();

            /* JADX INFO: renamed from: t1.C$h$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: HttpsFilteringSettingsStorageImpl.kt */
            @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lf3/a;", "arrayView", "", "a", "(Lf3/a;)Ljava/lang/String;"}, m19803k = 3, m19804mv = {1, 9, 0})
            public static final class C7886a extends Lambda implements Function1<DeserializedJsonView, String> {

                /* JADX INFO: renamed from: e */
                public static final C7886a f20443e = new C7886a();

                public C7886a() {
                    super(1);
                }

                @Override // p522kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final String invoke(DeserializedJsonView arrayView) {
                    Intrinsics.m19859f(arrayView, "arrayView");
                    return arrayView.mo10211e();
                }
            }

            public a() {
                super(1);
            }

            @Override // p522kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final List<String> invoke(DeserializedJsonView jsonView) {
                Intrinsics.m19859f(jsonView, "jsonView");
                List listMo10214h = jsonView.mo10214h(C7886a.f20443e);
                if (listMo10214h != null) {
                    return _Collections.m21920j0(listMo10214h);
                }
                return null;
            }
        }

        public h() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List<String> invoke(String it) {
            Intrinsics.m19859f(it, "it");
            return (List) HttpsFilteringSettingsStorageImpl.this.jsonSerializer.mo8707b(it, a.f20442e);
        }
    }

    /* JADX INFO: renamed from: t1.C$i */
    /* JADX INFO: compiled from: HttpsFilteringSettingsStorageImpl.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"", "it", "", "a", "(Ljava/lang/String;)Ljava/util/List;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class i extends Lambda implements Function1<String, List<? extends String>> {

        /* JADX INFO: renamed from: t1.C$i$a */
        /* JADX INFO: compiled from: HttpsFilteringSettingsStorageImpl.kt */
        @Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"Lf3/a;", "jsonView", "", "", "a", "(Lf3/a;)Ljava/util/List;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<DeserializedJsonView, List<? extends String>> {

            /* JADX INFO: renamed from: e */
            public static final a f20445e = new a();

            /* JADX INFO: renamed from: t1.C$i$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: HttpsFilteringSettingsStorageImpl.kt */
            @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lf3/a;", "arrayView", "", "a", "(Lf3/a;)Ljava/lang/String;"}, m19803k = 3, m19804mv = {1, 9, 0})
            public static final class C7887a extends Lambda implements Function1<DeserializedJsonView, String> {

                /* JADX INFO: renamed from: e */
                public static final C7887a f20446e = new C7887a();

                public C7887a() {
                    super(1);
                }

                @Override // p522kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final String invoke(DeserializedJsonView arrayView) {
                    Intrinsics.m19859f(arrayView, "arrayView");
                    return arrayView.mo10211e();
                }
            }

            public a() {
                super(1);
            }

            @Override // p522kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final List<String> invoke(DeserializedJsonView jsonView) {
                Intrinsics.m19859f(jsonView, "jsonView");
                List listMo10214h = jsonView.mo10214h(C7887a.f20446e);
                if (listMo10214h != null) {
                    return _Collections.m21920j0(listMo10214h);
                }
                return null;
            }
        }

        public i() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List<String> invoke(String it) {
            Intrinsics.m19859f(it, "it");
            return (List) HttpsFilteringSettingsStorageImpl.this.jsonSerializer.mo8707b(it, a.f20445e);
        }
    }

    /* JADX INFO: renamed from: t1.C$j */
    /* JADX INFO: compiled from: HttpsFilteringSettingsStorageImpl.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"", "it", "", "a", "(Ljava/lang/String;)Ljava/util/List;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class j extends Lambda implements Function1<String, List<? extends String>> {

        /* JADX INFO: renamed from: t1.C$j$a */
        /* JADX INFO: compiled from: HttpsFilteringSettingsStorageImpl.kt */
        @Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"Lf3/a;", "jsonView", "", "", "a", "(Lf3/a;)Ljava/util/List;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<DeserializedJsonView, List<? extends String>> {

            /* JADX INFO: renamed from: e */
            public static final a f20448e = new a();

            /* JADX INFO: renamed from: t1.C$j$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: HttpsFilteringSettingsStorageImpl.kt */
            @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lf3/a;", "arrayView", "", "a", "(Lf3/a;)Ljava/lang/String;"}, m19803k = 3, m19804mv = {1, 9, 0})
            public static final class C7888a extends Lambda implements Function1<DeserializedJsonView, String> {

                /* JADX INFO: renamed from: e */
                public static final C7888a f20449e = new C7888a();

                public C7888a() {
                    super(1);
                }

                @Override // p522kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final String invoke(DeserializedJsonView arrayView) {
                    Intrinsics.m19859f(arrayView, "arrayView");
                    return arrayView.mo10211e();
                }
            }

            public a() {
                super(1);
            }

            @Override // p522kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final List<String> invoke(DeserializedJsonView jsonView) {
                Intrinsics.m19859f(jsonView, "jsonView");
                List listMo10214h = jsonView.mo10214h(C7888a.f20449e);
                if (listMo10214h != null) {
                    return _Collections.m21920j0(listMo10214h);
                }
                return null;
            }
        }

        public j() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List<String> invoke(String it) {
            Intrinsics.m19859f(it, "it");
            return (List) HttpsFilteringSettingsStorageImpl.this.jsonSerializer.mo8707b(it, a.f20448e);
        }
    }

    public HttpsFilteringSettingsStorageImpl(PreferencesAdapter prefsAdapter, PreferencesAdapter secretsAdapter, JsonSerializer2 jsonSerializer) {
        Intrinsics.m19859f(prefsAdapter, "prefsAdapter");
        Intrinsics.m19859f(secretsAdapter, "secretsAdapter");
        Intrinsics.m19859f(jsonSerializer, "jsonSerializer");
        this.prefsAdapter = prefsAdapter;
        this.secretsAdapter = secretsAdapter;
        this.jsonSerializer = jsonSerializer;
    }

    @Override // p441t1.HttpsFilteringSettingsStorage
    /* JADX INFO: renamed from: a */
    public String mo24272a() {
        return this.secretsAdapter.mo18782c(StorageKey2.SecondaryCertKeyPairInPem, this.intermediateCertKeyPairInPem);
    }

    @Override // p441t1.HttpsFilteringSettingsStorage
    /* JADX INFO: renamed from: b */
    public List<String> mo24273b() {
        return (List) this.prefsAdapter.mo18794o(StorageKey2.HttpsAllowlistCustomRules, this.allowlistCustomRules, new c());
    }

    @Override // p441t1.HttpsFilteringSettingsStorage
    /* JADX INFO: renamed from: c */
    public Boolean mo24274c() {
        return this.prefsAdapter.mo18780a(StorageKey2.FilterWithEvCertificate, this.filterWithEvCertificate);
    }

    @Override // p441t1.HttpsFilteringSettingsStorage
    /* JADX INFO: renamed from: d */
    public void mo24275d(String str) {
        this.secretsAdapter.mo18797r(StorageKey2.CertKeyPairInPem, str);
    }

    @Override // p441t1.HttpsFilteringSettingsStorage
    /* JADX INFO: renamed from: e */
    public List<String> mo24276e() {
        return (List) this.prefsAdapter.mo18794o(StorageKey2.ExcludedSubdomainsHttpsAllowlistRules, this.excludedSubdomainsAllowlistRules, new i());
    }

    @Override // p441t1.HttpsFilteringSettingsStorage
    /* JADX INFO: renamed from: f */
    public String mo24277f() {
        return this.secretsAdapter.mo18782c(StorageKey2.CertKeyPairInPem, this.certKeyPairInPem);
    }

    @Override // p441t1.HttpsFilteringSettingsStorage
    /* JADX INFO: renamed from: g */
    public List<String> mo24278g() {
        return (List) this.prefsAdapter.mo18794o(StorageKey2.DisabledHttpsAllowlistCustomRules, this.disabledAllowlistCustomRules, new f());
    }

    @Override // p441t1.HttpsFilteringSettingsStorage
    /* JADX INFO: renamed from: h */
    public List<String> mo24279h() {
        return (List) this.prefsAdapter.mo18794o(StorageKey2.DisabledHttpsAllowlistDefaultRules, this.disabledAllowlistDefaultRules, new g());
    }

    @Override // p441t1.HttpsFilteringSettingsStorage
    /* JADX INFO: renamed from: i */
    public void mo24280i(String str) {
        this.secretsAdapter.mo18797r(StorageKey2.SecondaryCertKeyPairInPem, str);
    }

    @Override // p441t1.HttpsFilteringSettingsStorage
    /* JADX INFO: renamed from: j */
    public HttpsFilteringMode mo24281j() {
        return (HttpsFilteringMode) this.prefsAdapter.mo18789j(StorageKey2.HttpsFilteringMode, HttpsFilteringMode.INSTANCE);
    }

    @Override // p441t1.HttpsFilteringSettingsStorage
    /* JADX INFO: renamed from: k */
    public Boolean mo24282k() {
        return this.prefsAdapter.mo18780a(StorageKey2.HttpsAllowlistEnabled, this.allowlistEnabled);
    }

    @Override // p441t1.HttpsFilteringSettingsStorage
    /* JADX INFO: renamed from: l */
    public Boolean mo24283l() {
        return this.prefsAdapter.mo18780a(StorageKey2.HttpsBlocklistEnabled, this.blocklistEnabled);
    }

    @Override // p441t1.HttpsFilteringSettingsStorage
    /* JADX INFO: renamed from: m */
    public Boolean mo24284m() {
        return this.prefsAdapter.mo18780a(StorageKey2.EnableECH, this.enableEch);
    }

    @Override // p441t1.HttpsFilteringSettingsStorage
    /* JADX INFO: renamed from: n */
    public Boolean mo24285n() {
        return this.prefsAdapter.mo18780a(StorageKey2.HttpsFilteringEnabled, this.httpsFilteringEnabled);
    }

    @Override // p441t1.HttpsFilteringSettingsStorage
    /* JADX INFO: renamed from: o */
    public List<String> mo24286o() {
        return (List) this.prefsAdapter.mo18794o(StorageKey2.DisabledHttpsBlocklistRules, this.disabledBlocklistRules, new h());
    }

    @Override // p441t1.HttpsFilteringSettingsStorage
    /* JADX INFO: renamed from: p */
    public List<String> mo24287p() {
        return (List) this.prefsAdapter.mo18794o(StorageKey2.HttpsAllowList, this.allowList, new b());
    }

    @Override // p441t1.HttpsFilteringSettingsStorage
    /* JADX INFO: renamed from: q */
    public Boolean mo24288q() {
        return this.prefsAdapter.mo18780a(StorageKey2.Http3FilteringEnabled, this.http3FilteringEnabled);
    }

    @Override // p441t1.HttpsFilteringSettingsStorage
    /* JADX INFO: renamed from: r */
    public List<String> mo24289r() {
        return (List) this.prefsAdapter.mo18794o(StorageKey2.HttpsBlockList, this.blockList, new d());
    }

    @Override // p441t1.HttpsFilteringSettingsStorage
    /* JADX INFO: renamed from: s */
    public List<String> mo24290s() {
        return (List) this.prefsAdapter.mo18794o(StorageKey2.DeletedHttpsAllowlistDefaultRules, this.deletedAllowlistDefaultRules, new e());
    }

    @Override // p441t1.HttpsFilteringSettingsStorage
    /* JADX INFO: renamed from: t */
    public List<String> mo24291t() {
        return (List) this.prefsAdapter.mo18794o(StorageKey2.ExcludedSubdomainsHttpsBlocklistRules, this.excludedSubdomainsBlocklistRules, new j());
    }

    @Override // p441t1.HttpsFilteringSettingsStorage
    /* JADX INFO: renamed from: u */
    public Boolean mo24292u() {
        return this.prefsAdapter.mo18780a(StorageKey2.EnableOSCP, this.ocspCheckEnabled);
    }
}
