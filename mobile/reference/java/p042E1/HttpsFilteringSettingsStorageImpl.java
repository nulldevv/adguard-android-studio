package p042E1;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.management.https.HttpsFilteringMode;
import java.util.Iterator;
import java.util.List;
import p234X3.JsonSerializer2;
import p291c4.DeserializedJsonView;
import p291c4.SerializedJsonView;
import p323e7.Unit;
import p334f7._Collections;
import p430o4.PreferencesAdapter;
import p528x3.CollectionExtensions;
import p546z1.StorageKey2;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: E1.C, reason: use source file name */
/* JADX INFO: compiled from: HttpsFilteringSettingsStorageImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0017\n\u0002\u0010 \n\u0002\b3\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 i2\u00020\u0001:\u0001\tB\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\nR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR.\u0010\u0016\u001a\u0004\u0018\u00010\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R.\u0010\u001e\u001a\u0004\u0018\u00010\u00172\b\u0010\u000f\u001a\u0004\u0018\u00010\u00178V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR.\u0010\"\u001a\u0004\u0018\u00010\u00172\b\u0010\u000f\u001a\u0004\u0018\u00010\u00178V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010\u0019\u001a\u0004\b \u0010\u001b\"\u0004\b!\u0010\u001dR.\u0010&\u001a\u0004\u0018\u00010\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b#\u0010\u0011\u001a\u0004\b$\u0010\u0013\"\u0004\b%\u0010\u0015R.\u0010*\u001a\u0004\u0018\u00010\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b'\u0010\u0011\u001a\u0004\b(\u0010\u0013\"\u0004\b)\u0010\u0015R.\u0010.\u001a\u0004\u0018\u00010\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b+\u0010\u0011\u001a\u0004\b,\u0010\u0013\"\u0004\b-\u0010\u0015R:\u00106\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010/2\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010/8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b0\u00101\u001a\u0004\b2\u00103\"\u0004\b4\u00105R:\u0010:\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010/2\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010/8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b7\u00101\u001a\u0004\b8\u00103\"\u0004\b9\u00105R:\u0010>\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010/2\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010/8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b;\u00101\u001a\u0004\b<\u00103\"\u0004\b=\u00105R:\u0010B\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010/2\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010/8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b?\u00101\u001a\u0004\b@\u00103\"\u0004\bA\u00105R:\u0010F\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010/2\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010/8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\bC\u00101\u001a\u0004\bD\u00103\"\u0004\bE\u00105R:\u0010J\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010/2\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010/8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\bG\u00101\u001a\u0004\bH\u00103\"\u0004\bI\u00105R:\u0010N\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010/2\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010/8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\bK\u00101\u001a\u0004\bL\u00103\"\u0004\bM\u00105R:\u0010R\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010/2\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010/8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\bO\u00101\u001a\u0004\bP\u00103\"\u0004\bQ\u00105R:\u0010V\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010/2\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010/8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\bS\u00101\u001a\u0004\bT\u00103\"\u0004\bU\u00105R.\u0010Z\u001a\u0004\u0018\u00010\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\bW\u0010\u0011\u001a\u0004\bX\u0010\u0013\"\u0004\bY\u0010\u0015R.\u0010^\u001a\u0004\u0018\u00010\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b[\u0010\u0011\u001a\u0004\b\\\u0010\u0013\"\u0004\b]\u0010\u0015R.\u0010b\u001a\u0004\u0018\u00010\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b_\u0010\u0011\u001a\u0004\b`\u0010\u0013\"\u0004\ba\u0010\u0015R(\u0010h\u001a\u0004\u0018\u00010c2\b\u0010\u000f\u001a\u0004\u0018\u00010c8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bd\u0010e\"\u0004\bf\u0010g¨\u0006j"}, m34209d2 = {"LE1/C;", "LE1/B;", "Lo4/b;", "prefsAdapter", "secretsAdapter", "LX3/c;", "jsonSerializer", "<init>", "(Lo4/b;Lo4/b;LX3/c;)V", "a", "Lo4/b;", "b", "c", "LX3/c;", "", "value", DateTokenConverter.CONVERTER_KEY, "Ljava/lang/Boolean;", "W3", "()Ljava/lang/Boolean;", "Z3", "(Ljava/lang/Boolean;)V", "httpsFilteringEnabled", "", "e", "Ljava/lang/String;", "M3", "()Ljava/lang/String;", "H3", "(Ljava/lang/String;)V", "certKeyPairInPem", "f", "E3", "R3", "intermediateCertKeyPairInPem", "g", "F", "G3", "filterWithEvCertificate", "h", "T3", "K3", "allowlistEnabled", IntegerTokenConverter.CONVERTER_KEY, "V3", "S3", "blocklistEnabled", "", "j", "Ljava/util/List;", "Y3", "()Ljava/util/List;", "c4", "(Ljava/util/List;)V", "allowList", "k", "b4", "U3", "blockList", "l", "w2", "I3", "deletedAllowlistDefaultRules", "m", "Q3", "e4", "disabledAllowlistDefaultRules", "n", "E", "a4", "allowlistCustomRules", "o", "N3", "h4", "disabledAllowlistCustomRules", "p", "X3", "P3", "disabledBlocklistRules", "q", "L3", "J3", "excludedSubdomainsAllowlistRules", "r", "f4", "O3", "excludedSubdomainsBlocklistRules", "s", "D3", "d4", "ocspCheckEnabled", "t", "M1", "F3", "enableEch", "u", "o2", "g4", "http3FilteringEnabled", "Lcom/adguard/android/management/https/HttpsFilteringMode;", "v1", "()Lcom/adguard/android/management/https/HttpsFilteringMode;", "A1", "(Lcom/adguard/android/management/https/HttpsFilteringMode;)V", "mode", "v", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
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

    /* JADX INFO: renamed from: E1.C$b */
    /* JADX INFO: compiled from: HttpsFilteringSettingsStorageImpl.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "", "a", "(Ljava/lang/String;)Ljava/util/List;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class b extends Lambda implements Function1<String, List<? extends String>> {

        /* JADX INFO: renamed from: E1.C$b$a */
        /* JADX INFO: compiled from: HttpsFilteringSettingsStorageImpl.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lc4/a;", "jsonView", "", "", "a", "(Lc4/a;)Ljava/util/List;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<DeserializedJsonView, List<? extends String>> {

            /* JADX INFO: renamed from: e */
            public static final a f1414e = new a();

            /* JADX INFO: renamed from: E1.C$b$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: HttpsFilteringSettingsStorageImpl.kt */
            @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "arrayView", "", "a", "(Lc4/a;)Ljava/lang/String;"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C10856a extends Lambda implements Function1<DeserializedJsonView, String> {

                /* JADX INFO: renamed from: e */
                public static final C10856a f1415e = new C10856a();

                public C10856a() {
                    super(1);
                }

                @Override // p568kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final String invoke(DeserializedJsonView arrayView) {
                    Intrinsics3.m34267g(arrayView, "arrayView");
                    return arrayView.mo13967e();
                }
            }

            public a() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final List<String> invoke(DeserializedJsonView jsonView) {
                Intrinsics3.m34267g(jsonView, "jsonView");
                List listMo13970h = jsonView.mo13970h(C10856a.f1415e);
                if (listMo13970h != null) {
                    return _Collections.m28211i0(listMo13970h);
                }
                return null;
            }
        }

        public b() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List<String> invoke(String it) {
            Intrinsics3.m34267g(it, "it");
            return (List) HttpsFilteringSettingsStorageImpl.this.jsonSerializer.mo13516a(it, a.f1414e);
        }
    }

    /* JADX INFO: renamed from: E1.C$c */
    /* JADX INFO: compiled from: HttpsFilteringSettingsStorageImpl.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "", "it", "a", "(Ljava/util/List;)Ljava/lang/String;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class c extends Lambda implements Function1<List<? extends String>, String> {

        /* JADX INFO: renamed from: E1.C$c$a */
        /* JADX INFO: compiled from: HttpsFilteringSettingsStorageImpl.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/b;", "jsonView", "Le7/E;", "a", "(Lc4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<SerializedJsonView, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ List<String> f1417e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(List<String> list) {
                super(1);
                this.f1417e = list;
            }

            /* JADX INFO: renamed from: a */
            public final void m2238a(SerializedJsonView jsonView) {
                Intrinsics3.m34267g(jsonView, "jsonView");
                Iterator<T> it = this.f1417e.iterator();
                while (it.hasNext()) {
                    jsonView.mo13999g((String) it.next());
                }
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(SerializedJsonView serializedJsonView) {
                m2238a(serializedJsonView);
                return Unit.f31232a;
            }
        }

        public c() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(List<String> it) {
            Intrinsics3.m34267g(it, "it");
            return HttpsFilteringSettingsStorageImpl.this.jsonSerializer.mo13519d(new a(it));
        }
    }

    /* JADX INFO: renamed from: E1.C$d */
    /* JADX INFO: compiled from: HttpsFilteringSettingsStorageImpl.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "", "a", "(Ljava/lang/String;)Ljava/util/List;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class d extends Lambda implements Function1<String, List<? extends String>> {

        /* JADX INFO: renamed from: E1.C$d$a */
        /* JADX INFO: compiled from: HttpsFilteringSettingsStorageImpl.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lc4/a;", "jsonView", "", "", "a", "(Lc4/a;)Ljava/util/List;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<DeserializedJsonView, List<? extends String>> {

            /* JADX INFO: renamed from: e */
            public static final a f1419e = new a();

            /* JADX INFO: renamed from: E1.C$d$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: HttpsFilteringSettingsStorageImpl.kt */
            @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "arrayView", "", "a", "(Lc4/a;)Ljava/lang/String;"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C10857a extends Lambda implements Function1<DeserializedJsonView, String> {

                /* JADX INFO: renamed from: e */
                public static final C10857a f1420e = new C10857a();

                public C10857a() {
                    super(1);
                }

                @Override // p568kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final String invoke(DeserializedJsonView arrayView) {
                    Intrinsics3.m34267g(arrayView, "arrayView");
                    return arrayView.mo13967e();
                }
            }

            public a() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final List<String> invoke(DeserializedJsonView jsonView) {
                Intrinsics3.m34267g(jsonView, "jsonView");
                List listMo13970h = jsonView.mo13970h(C10857a.f1420e);
                if (listMo13970h != null) {
                    return _Collections.m28211i0(listMo13970h);
                }
                return null;
            }
        }

        public d() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List<String> invoke(String it) {
            Intrinsics3.m34267g(it, "it");
            return (List) HttpsFilteringSettingsStorageImpl.this.jsonSerializer.mo13516a(it, a.f1419e);
        }
    }

    /* JADX INFO: renamed from: E1.C$e */
    /* JADX INFO: compiled from: HttpsFilteringSettingsStorageImpl.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "", "it", "a", "(Ljava/util/List;)Ljava/lang/String;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class e extends Lambda implements Function1<List<? extends String>, String> {

        /* JADX INFO: renamed from: E1.C$e$a */
        /* JADX INFO: compiled from: HttpsFilteringSettingsStorageImpl.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/b;", "jsonView", "Le7/E;", "a", "(Lc4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<SerializedJsonView, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ List<String> f1422e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(List<String> list) {
                super(1);
                this.f1422e = list;
            }

            /* JADX INFO: renamed from: a */
            public final void m2243a(SerializedJsonView jsonView) {
                Intrinsics3.m34267g(jsonView, "jsonView");
                Iterator<T> it = this.f1422e.iterator();
                while (it.hasNext()) {
                    jsonView.mo13999g((String) it.next());
                }
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(SerializedJsonView serializedJsonView) {
                m2243a(serializedJsonView);
                return Unit.f31232a;
            }
        }

        public e() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(List<String> it) {
            Intrinsics3.m34267g(it, "it");
            return HttpsFilteringSettingsStorageImpl.this.jsonSerializer.mo13519d(new a(it));
        }
    }

    /* JADX INFO: renamed from: E1.C$f */
    /* JADX INFO: compiled from: HttpsFilteringSettingsStorageImpl.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "", "a", "(Ljava/lang/String;)Ljava/util/List;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class f extends Lambda implements Function1<String, List<? extends String>> {

        /* JADX INFO: renamed from: E1.C$f$a */
        /* JADX INFO: compiled from: HttpsFilteringSettingsStorageImpl.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lc4/a;", "jsonView", "", "", "a", "(Lc4/a;)Ljava/util/List;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<DeserializedJsonView, List<? extends String>> {

            /* JADX INFO: renamed from: e */
            public static final a f1424e = new a();

            /* JADX INFO: renamed from: E1.C$f$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: HttpsFilteringSettingsStorageImpl.kt */
            @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "arrayView", "", "a", "(Lc4/a;)Ljava/lang/String;"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C10858a extends Lambda implements Function1<DeserializedJsonView, String> {

                /* JADX INFO: renamed from: e */
                public static final C10858a f1425e = new C10858a();

                public C10858a() {
                    super(1);
                }

                @Override // p568kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final String invoke(DeserializedJsonView arrayView) {
                    Intrinsics3.m34267g(arrayView, "arrayView");
                    return arrayView.mo13967e();
                }
            }

            public a() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final List<String> invoke(DeserializedJsonView jsonView) {
                Intrinsics3.m34267g(jsonView, "jsonView");
                List listMo13970h = jsonView.mo13970h(C10858a.f1425e);
                if (listMo13970h != null) {
                    return _Collections.m28211i0(listMo13970h);
                }
                return null;
            }
        }

        public f() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List<String> invoke(String it) {
            Intrinsics3.m34267g(it, "it");
            return (List) HttpsFilteringSettingsStorageImpl.this.jsonSerializer.mo13516a(it, a.f1424e);
        }
    }

    /* JADX INFO: renamed from: E1.C$g */
    /* JADX INFO: compiled from: HttpsFilteringSettingsStorageImpl.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "", "it", "a", "(Ljava/util/List;)Ljava/lang/String;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class g extends Lambda implements Function1<List<? extends String>, String> {

        /* JADX INFO: renamed from: E1.C$g$a */
        /* JADX INFO: compiled from: HttpsFilteringSettingsStorageImpl.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/b;", "jsonView", "Le7/E;", "a", "(Lc4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<SerializedJsonView, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ List<String> f1427e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(List<String> list) {
                super(1);
                this.f1427e = list;
            }

            /* JADX INFO: renamed from: a */
            public final void m2248a(SerializedJsonView jsonView) {
                Intrinsics3.m34267g(jsonView, "jsonView");
                Iterator<T> it = this.f1427e.iterator();
                while (it.hasNext()) {
                    jsonView.mo13999g((String) it.next());
                }
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(SerializedJsonView serializedJsonView) {
                m2248a(serializedJsonView);
                return Unit.f31232a;
            }
        }

        public g() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(List<String> it) {
            Intrinsics3.m34267g(it, "it");
            return HttpsFilteringSettingsStorageImpl.this.jsonSerializer.mo13519d(new a(it));
        }
    }

    /* JADX INFO: renamed from: E1.C$h */
    /* JADX INFO: compiled from: HttpsFilteringSettingsStorageImpl.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "", "a", "(Ljava/lang/String;)Ljava/util/List;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class h extends Lambda implements Function1<String, List<? extends String>> {

        /* JADX INFO: renamed from: E1.C$h$a */
        /* JADX INFO: compiled from: HttpsFilteringSettingsStorageImpl.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lc4/a;", "jsonView", "", "", "a", "(Lc4/a;)Ljava/util/List;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<DeserializedJsonView, List<? extends String>> {

            /* JADX INFO: renamed from: e */
            public static final a f1429e = new a();

            /* JADX INFO: renamed from: E1.C$h$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: HttpsFilteringSettingsStorageImpl.kt */
            @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "arrayView", "", "a", "(Lc4/a;)Ljava/lang/String;"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C10859a extends Lambda implements Function1<DeserializedJsonView, String> {

                /* JADX INFO: renamed from: e */
                public static final C10859a f1430e = new C10859a();

                public C10859a() {
                    super(1);
                }

                @Override // p568kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final String invoke(DeserializedJsonView arrayView) {
                    Intrinsics3.m34267g(arrayView, "arrayView");
                    return arrayView.mo13967e();
                }
            }

            public a() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final List<String> invoke(DeserializedJsonView jsonView) {
                Intrinsics3.m34267g(jsonView, "jsonView");
                List listMo13970h = jsonView.mo13970h(C10859a.f1430e);
                if (listMo13970h != null) {
                    return _Collections.m28211i0(listMo13970h);
                }
                return null;
            }
        }

        public h() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List<String> invoke(String it) {
            Intrinsics3.m34267g(it, "it");
            return (List) HttpsFilteringSettingsStorageImpl.this.jsonSerializer.mo13516a(it, a.f1429e);
        }
    }

    /* JADX INFO: renamed from: E1.C$i */
    /* JADX INFO: compiled from: HttpsFilteringSettingsStorageImpl.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "", "it", "a", "(Ljava/util/List;)Ljava/lang/String;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class i extends Lambda implements Function1<List<? extends String>, String> {

        /* JADX INFO: renamed from: E1.C$i$a */
        /* JADX INFO: compiled from: HttpsFilteringSettingsStorageImpl.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/b;", "jsonView", "Le7/E;", "a", "(Lc4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<SerializedJsonView, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ List<String> f1432e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(List<String> list) {
                super(1);
                this.f1432e = list;
            }

            /* JADX INFO: renamed from: a */
            public final void m2253a(SerializedJsonView jsonView) {
                Intrinsics3.m34267g(jsonView, "jsonView");
                Iterator<T> it = this.f1432e.iterator();
                while (it.hasNext()) {
                    jsonView.mo13999g((String) it.next());
                }
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(SerializedJsonView serializedJsonView) {
                m2253a(serializedJsonView);
                return Unit.f31232a;
            }
        }

        public i() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(List<String> it) {
            Intrinsics3.m34267g(it, "it");
            return HttpsFilteringSettingsStorageImpl.this.jsonSerializer.mo13519d(new a(it));
        }
    }

    /* JADX INFO: renamed from: E1.C$j */
    /* JADX INFO: compiled from: HttpsFilteringSettingsStorageImpl.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "", "a", "(Ljava/lang/String;)Ljava/util/List;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class j extends Lambda implements Function1<String, List<? extends String>> {

        /* JADX INFO: renamed from: E1.C$j$a */
        /* JADX INFO: compiled from: HttpsFilteringSettingsStorageImpl.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lc4/a;", "jsonView", "", "", "a", "(Lc4/a;)Ljava/util/List;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<DeserializedJsonView, List<? extends String>> {

            /* JADX INFO: renamed from: e */
            public static final a f1434e = new a();

            /* JADX INFO: renamed from: E1.C$j$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: HttpsFilteringSettingsStorageImpl.kt */
            @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "arrayView", "", "a", "(Lc4/a;)Ljava/lang/String;"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C10860a extends Lambda implements Function1<DeserializedJsonView, String> {

                /* JADX INFO: renamed from: e */
                public static final C10860a f1435e = new C10860a();

                public C10860a() {
                    super(1);
                }

                @Override // p568kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final String invoke(DeserializedJsonView arrayView) {
                    Intrinsics3.m34267g(arrayView, "arrayView");
                    return arrayView.mo13967e();
                }
            }

            public a() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final List<String> invoke(DeserializedJsonView jsonView) {
                Intrinsics3.m34267g(jsonView, "jsonView");
                List listMo13970h = jsonView.mo13970h(C10860a.f1435e);
                if (listMo13970h != null) {
                    return _Collections.m28211i0(listMo13970h);
                }
                return null;
            }
        }

        public j() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List<String> invoke(String it) {
            Intrinsics3.m34267g(it, "it");
            return (List) HttpsFilteringSettingsStorageImpl.this.jsonSerializer.mo13516a(it, a.f1434e);
        }
    }

    /* JADX INFO: renamed from: E1.C$k */
    /* JADX INFO: compiled from: HttpsFilteringSettingsStorageImpl.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "", "it", "a", "(Ljava/util/List;)Ljava/lang/String;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class k extends Lambda implements Function1<List<? extends String>, String> {

        /* JADX INFO: renamed from: E1.C$k$a */
        /* JADX INFO: compiled from: HttpsFilteringSettingsStorageImpl.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/b;", "jsonView", "Le7/E;", "a", "(Lc4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<SerializedJsonView, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ List<String> f1437e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(List<String> list) {
                super(1);
                this.f1437e = list;
            }

            /* JADX INFO: renamed from: a */
            public final void m2258a(SerializedJsonView jsonView) {
                Intrinsics3.m34267g(jsonView, "jsonView");
                Iterator<T> it = this.f1437e.iterator();
                while (it.hasNext()) {
                    jsonView.mo13999g((String) it.next());
                }
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(SerializedJsonView serializedJsonView) {
                m2258a(serializedJsonView);
                return Unit.f31232a;
            }
        }

        public k() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(List<String> it) {
            Intrinsics3.m34267g(it, "it");
            return HttpsFilteringSettingsStorageImpl.this.jsonSerializer.mo13519d(new a(it));
        }
    }

    /* JADX INFO: renamed from: E1.C$l */
    /* JADX INFO: compiled from: HttpsFilteringSettingsStorageImpl.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "", "a", "(Ljava/lang/String;)Ljava/util/List;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class l extends Lambda implements Function1<String, List<? extends String>> {

        /* JADX INFO: renamed from: E1.C$l$a */
        /* JADX INFO: compiled from: HttpsFilteringSettingsStorageImpl.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lc4/a;", "jsonView", "", "", "a", "(Lc4/a;)Ljava/util/List;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<DeserializedJsonView, List<? extends String>> {

            /* JADX INFO: renamed from: e */
            public static final a f1439e = new a();

            /* JADX INFO: renamed from: E1.C$l$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: HttpsFilteringSettingsStorageImpl.kt */
            @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "arrayView", "", "a", "(Lc4/a;)Ljava/lang/String;"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C10861a extends Lambda implements Function1<DeserializedJsonView, String> {

                /* JADX INFO: renamed from: e */
                public static final C10861a f1440e = new C10861a();

                public C10861a() {
                    super(1);
                }

                @Override // p568kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final String invoke(DeserializedJsonView arrayView) {
                    Intrinsics3.m34267g(arrayView, "arrayView");
                    return arrayView.mo13967e();
                }
            }

            public a() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final List<String> invoke(DeserializedJsonView jsonView) {
                Intrinsics3.m34267g(jsonView, "jsonView");
                List listMo13970h = jsonView.mo13970h(C10861a.f1440e);
                if (listMo13970h != null) {
                    return _Collections.m28211i0(listMo13970h);
                }
                return null;
            }
        }

        public l() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List<String> invoke(String it) {
            Intrinsics3.m34267g(it, "it");
            return (List) HttpsFilteringSettingsStorageImpl.this.jsonSerializer.mo13516a(it, a.f1439e);
        }
    }

    /* JADX INFO: renamed from: E1.C$m */
    /* JADX INFO: compiled from: HttpsFilteringSettingsStorageImpl.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "", "it", "a", "(Ljava/util/List;)Ljava/lang/String;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class m extends Lambda implements Function1<List<? extends String>, String> {

        /* JADX INFO: renamed from: E1.C$m$a */
        /* JADX INFO: compiled from: HttpsFilteringSettingsStorageImpl.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/b;", "jsonView", "Le7/E;", "a", "(Lc4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<SerializedJsonView, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ List<String> f1442e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(List<String> list) {
                super(1);
                this.f1442e = list;
            }

            /* JADX INFO: renamed from: a */
            public final void m2263a(SerializedJsonView jsonView) {
                Intrinsics3.m34267g(jsonView, "jsonView");
                Iterator<T> it = this.f1442e.iterator();
                while (it.hasNext()) {
                    jsonView.mo13999g((String) it.next());
                }
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(SerializedJsonView serializedJsonView) {
                m2263a(serializedJsonView);
                return Unit.f31232a;
            }
        }

        public m() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(List<String> it) {
            Intrinsics3.m34267g(it, "it");
            return HttpsFilteringSettingsStorageImpl.this.jsonSerializer.mo13519d(new a(it));
        }
    }

    /* JADX INFO: renamed from: E1.C$n */
    /* JADX INFO: compiled from: HttpsFilteringSettingsStorageImpl.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "", "a", "(Ljava/lang/String;)Ljava/util/List;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class n extends Lambda implements Function1<String, List<? extends String>> {

        /* JADX INFO: renamed from: E1.C$n$a */
        /* JADX INFO: compiled from: HttpsFilteringSettingsStorageImpl.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lc4/a;", "jsonView", "", "", "a", "(Lc4/a;)Ljava/util/List;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<DeserializedJsonView, List<? extends String>> {

            /* JADX INFO: renamed from: e */
            public static final a f1444e = new a();

            /* JADX INFO: renamed from: E1.C$n$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: HttpsFilteringSettingsStorageImpl.kt */
            @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "arrayView", "", "a", "(Lc4/a;)Ljava/lang/String;"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C10862a extends Lambda implements Function1<DeserializedJsonView, String> {

                /* JADX INFO: renamed from: e */
                public static final C10862a f1445e = new C10862a();

                public C10862a() {
                    super(1);
                }

                @Override // p568kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final String invoke(DeserializedJsonView arrayView) {
                    Intrinsics3.m34267g(arrayView, "arrayView");
                    return arrayView.mo13967e();
                }
            }

            public a() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final List<String> invoke(DeserializedJsonView jsonView) {
                Intrinsics3.m34267g(jsonView, "jsonView");
                List listMo13970h = jsonView.mo13970h(C10862a.f1445e);
                if (listMo13970h != null) {
                    return _Collections.m28211i0(listMo13970h);
                }
                return null;
            }
        }

        public n() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List<String> invoke(String it) {
            Intrinsics3.m34267g(it, "it");
            return (List) HttpsFilteringSettingsStorageImpl.this.jsonSerializer.mo13516a(it, a.f1444e);
        }
    }

    /* JADX INFO: renamed from: E1.C$o */
    /* JADX INFO: compiled from: HttpsFilteringSettingsStorageImpl.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "", "it", "a", "(Ljava/util/List;)Ljava/lang/String;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class o extends Lambda implements Function1<List<? extends String>, String> {

        /* JADX INFO: renamed from: E1.C$o$a */
        /* JADX INFO: compiled from: HttpsFilteringSettingsStorageImpl.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/b;", "jsonView", "Le7/E;", "a", "(Lc4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<SerializedJsonView, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ List<String> f1447e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(List<String> list) {
                super(1);
                this.f1447e = list;
            }

            /* JADX INFO: renamed from: a */
            public final void m2268a(SerializedJsonView jsonView) {
                Intrinsics3.m34267g(jsonView, "jsonView");
                Iterator<T> it = this.f1447e.iterator();
                while (it.hasNext()) {
                    jsonView.mo13999g((String) it.next());
                }
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(SerializedJsonView serializedJsonView) {
                m2268a(serializedJsonView);
                return Unit.f31232a;
            }
        }

        public o() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(List<String> it) {
            Intrinsics3.m34267g(it, "it");
            return HttpsFilteringSettingsStorageImpl.this.jsonSerializer.mo13519d(new a(it));
        }
    }

    /* JADX INFO: renamed from: E1.C$p */
    /* JADX INFO: compiled from: HttpsFilteringSettingsStorageImpl.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "", "a", "(Ljava/lang/String;)Ljava/util/List;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class p extends Lambda implements Function1<String, List<? extends String>> {

        /* JADX INFO: renamed from: E1.C$p$a */
        /* JADX INFO: compiled from: HttpsFilteringSettingsStorageImpl.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lc4/a;", "jsonView", "", "", "a", "(Lc4/a;)Ljava/util/List;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<DeserializedJsonView, List<? extends String>> {

            /* JADX INFO: renamed from: e */
            public static final a f1449e = new a();

            /* JADX INFO: renamed from: E1.C$p$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: HttpsFilteringSettingsStorageImpl.kt */
            @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "arrayView", "", "a", "(Lc4/a;)Ljava/lang/String;"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C10863a extends Lambda implements Function1<DeserializedJsonView, String> {

                /* JADX INFO: renamed from: e */
                public static final C10863a f1450e = new C10863a();

                public C10863a() {
                    super(1);
                }

                @Override // p568kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final String invoke(DeserializedJsonView arrayView) {
                    Intrinsics3.m34267g(arrayView, "arrayView");
                    return arrayView.mo13967e();
                }
            }

            public a() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final List<String> invoke(DeserializedJsonView jsonView) {
                Intrinsics3.m34267g(jsonView, "jsonView");
                List listMo13970h = jsonView.mo13970h(C10863a.f1450e);
                if (listMo13970h != null) {
                    return _Collections.m28211i0(listMo13970h);
                }
                return null;
            }
        }

        public p() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List<String> invoke(String it) {
            Intrinsics3.m34267g(it, "it");
            return (List) HttpsFilteringSettingsStorageImpl.this.jsonSerializer.mo13516a(it, a.f1449e);
        }
    }

    /* JADX INFO: renamed from: E1.C$q */
    /* JADX INFO: compiled from: HttpsFilteringSettingsStorageImpl.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "", "it", "a", "(Ljava/util/List;)Ljava/lang/String;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class q extends Lambda implements Function1<List<? extends String>, String> {

        /* JADX INFO: renamed from: E1.C$q$a */
        /* JADX INFO: compiled from: HttpsFilteringSettingsStorageImpl.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/b;", "jsonView", "Le7/E;", "a", "(Lc4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<SerializedJsonView, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ List<String> f1452e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(List<String> list) {
                super(1);
                this.f1452e = list;
            }

            /* JADX INFO: renamed from: a */
            public final void m2273a(SerializedJsonView jsonView) {
                Intrinsics3.m34267g(jsonView, "jsonView");
                Iterator<T> it = this.f1452e.iterator();
                while (it.hasNext()) {
                    jsonView.mo13999g((String) it.next());
                }
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(SerializedJsonView serializedJsonView) {
                m2273a(serializedJsonView);
                return Unit.f31232a;
            }
        }

        public q() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(List<String> it) {
            Intrinsics3.m34267g(it, "it");
            return HttpsFilteringSettingsStorageImpl.this.jsonSerializer.mo13519d(new a(it));
        }
    }

    /* JADX INFO: renamed from: E1.C$r */
    /* JADX INFO: compiled from: HttpsFilteringSettingsStorageImpl.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "", "a", "(Ljava/lang/String;)Ljava/util/List;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class r extends Lambda implements Function1<String, List<? extends String>> {

        /* JADX INFO: renamed from: E1.C$r$a */
        /* JADX INFO: compiled from: HttpsFilteringSettingsStorageImpl.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lc4/a;", "jsonView", "", "", "a", "(Lc4/a;)Ljava/util/List;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<DeserializedJsonView, List<? extends String>> {

            /* JADX INFO: renamed from: e */
            public static final a f1454e = new a();

            /* JADX INFO: renamed from: E1.C$r$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: HttpsFilteringSettingsStorageImpl.kt */
            @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "arrayView", "", "a", "(Lc4/a;)Ljava/lang/String;"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C10864a extends Lambda implements Function1<DeserializedJsonView, String> {

                /* JADX INFO: renamed from: e */
                public static final C10864a f1455e = new C10864a();

                public C10864a() {
                    super(1);
                }

                @Override // p568kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final String invoke(DeserializedJsonView arrayView) {
                    Intrinsics3.m34267g(arrayView, "arrayView");
                    return arrayView.mo13967e();
                }
            }

            public a() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final List<String> invoke(DeserializedJsonView jsonView) {
                Intrinsics3.m34267g(jsonView, "jsonView");
                List listMo13970h = jsonView.mo13970h(C10864a.f1455e);
                if (listMo13970h != null) {
                    return _Collections.m28211i0(listMo13970h);
                }
                return null;
            }
        }

        public r() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List<String> invoke(String it) {
            Intrinsics3.m34267g(it, "it");
            return (List) HttpsFilteringSettingsStorageImpl.this.jsonSerializer.mo13516a(it, a.f1454e);
        }
    }

    /* JADX INFO: renamed from: E1.C$s */
    /* JADX INFO: compiled from: HttpsFilteringSettingsStorageImpl.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "", "it", "a", "(Ljava/util/List;)Ljava/lang/String;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class s extends Lambda implements Function1<List<? extends String>, String> {

        /* JADX INFO: renamed from: E1.C$s$a */
        /* JADX INFO: compiled from: HttpsFilteringSettingsStorageImpl.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/b;", "jsonView", "Le7/E;", "a", "(Lc4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<SerializedJsonView, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ List<String> f1457e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(List<String> list) {
                super(1);
                this.f1457e = list;
            }

            /* JADX INFO: renamed from: a */
            public final void m2278a(SerializedJsonView jsonView) {
                Intrinsics3.m34267g(jsonView, "jsonView");
                Iterator<T> it = this.f1457e.iterator();
                while (it.hasNext()) {
                    jsonView.mo13999g((String) it.next());
                }
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(SerializedJsonView serializedJsonView) {
                m2278a(serializedJsonView);
                return Unit.f31232a;
            }
        }

        public s() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(List<String> it) {
            Intrinsics3.m34267g(it, "it");
            return HttpsFilteringSettingsStorageImpl.this.jsonSerializer.mo13519d(new a(it));
        }
    }

    public HttpsFilteringSettingsStorageImpl(PreferencesAdapter prefsAdapter, PreferencesAdapter secretsAdapter, JsonSerializer2 jsonSerializer) {
        Intrinsics3.m34267g(prefsAdapter, "prefsAdapter");
        Intrinsics3.m34267g(secretsAdapter, "secretsAdapter");
        Intrinsics3.m34267g(jsonSerializer, "jsonSerializer");
        this.prefsAdapter = prefsAdapter;
        this.secretsAdapter = secretsAdapter;
        this.jsonSerializer = jsonSerializer;
    }

    @Override // p042E1.HttpsFilteringSettingsStorage
    /* JADX INFO: renamed from: A1 */
    public void mo2195A1(HttpsFilteringMode httpsFilteringMode) {
        this.prefsAdapter.mo9382d(StorageKey2.HttpsFilteringMode, httpsFilteringMode);
    }

    @Override // p042E1.HttpsFilteringSettingsStorage
    /* JADX INFO: renamed from: D3 */
    public Boolean mo2196D3() {
        return this.prefsAdapter.mo9397s(StorageKey2.EnableOSCP, this.ocspCheckEnabled);
    }

    @Override // p042E1.HttpsFilteringSettingsStorage
    /* JADX INFO: renamed from: E */
    public List<String> mo2197E() {
        return (List) this.prefsAdapter.mo9381c(StorageKey2.HttpsAllowlistCustomRules, this.allowlistCustomRules, new d());
    }

    @Override // p042E1.HttpsFilteringSettingsStorage
    /* JADX INFO: renamed from: E3 */
    public String mo2198E3() {
        return this.secretsAdapter.mo9392n(StorageKey2.SecondaryCertKeyPairInPem, this.intermediateCertKeyPairInPem);
    }

    @Override // p042E1.HttpsFilteringSettingsStorage
    /* JADX INFO: renamed from: F */
    public Boolean mo2199F() {
        return this.prefsAdapter.mo9397s(StorageKey2.FilterWithEvCertificate, this.filterWithEvCertificate);
    }

    @Override // p042E1.HttpsFilteringSettingsStorage
    /* JADX INFO: renamed from: F3 */
    public void mo2200F3(Boolean bool) {
        this.prefsAdapter.mo9391m(StorageKey2.EnableECH, bool);
    }

    @Override // p042E1.HttpsFilteringSettingsStorage
    /* JADX INFO: renamed from: G3 */
    public void mo2201G3(Boolean bool) {
        this.prefsAdapter.mo9391m(StorageKey2.FilterWithEvCertificate, bool);
    }

    @Override // p042E1.HttpsFilteringSettingsStorage
    /* JADX INFO: renamed from: H3 */
    public void mo2202H3(String str) {
        this.secretsAdapter.mo9388j(StorageKey2.CertKeyPairInPem, str);
    }

    @Override // p042E1.HttpsFilteringSettingsStorage
    /* JADX INFO: renamed from: I3 */
    public void mo2203I3(List<String> list) {
        this.prefsAdapter.mo9387i(StorageKey2.DeletedHttpsAllowlistDefaultRules, CollectionExtensions.m39815b(list), new i());
    }

    @Override // p042E1.HttpsFilteringSettingsStorage
    /* JADX INFO: renamed from: J3 */
    public void mo2204J3(List<String> list) {
        this.prefsAdapter.mo9387i(StorageKey2.ExcludedSubdomainsHttpsAllowlistRules, CollectionExtensions.m39815b(list), new q());
    }

    @Override // p042E1.HttpsFilteringSettingsStorage
    /* JADX INFO: renamed from: K3 */
    public void mo2205K3(Boolean bool) {
        this.prefsAdapter.mo9391m(StorageKey2.HttpsAllowlistEnabled, bool);
    }

    @Override // p042E1.HttpsFilteringSettingsStorage
    /* JADX INFO: renamed from: L3 */
    public List<String> mo2206L3() {
        return (List) this.prefsAdapter.mo9381c(StorageKey2.ExcludedSubdomainsHttpsAllowlistRules, this.excludedSubdomainsAllowlistRules, new p());
    }

    @Override // p042E1.HttpsFilteringSettingsStorage
    /* JADX INFO: renamed from: M1 */
    public Boolean mo2207M1() {
        return this.prefsAdapter.mo9397s(StorageKey2.EnableECH, this.enableEch);
    }

    @Override // p042E1.HttpsFilteringSettingsStorage
    /* JADX INFO: renamed from: M3 */
    public String mo2208M3() {
        return this.secretsAdapter.mo9392n(StorageKey2.CertKeyPairInPem, this.certKeyPairInPem);
    }

    @Override // p042E1.HttpsFilteringSettingsStorage
    /* JADX INFO: renamed from: N3 */
    public List<String> mo2209N3() {
        return (List) this.prefsAdapter.mo9381c(StorageKey2.DisabledHttpsAllowlistCustomRules, this.disabledAllowlistCustomRules, new j());
    }

    @Override // p042E1.HttpsFilteringSettingsStorage
    /* JADX INFO: renamed from: O3 */
    public void mo2210O3(List<String> list) {
        this.prefsAdapter.mo9387i(StorageKey2.ExcludedSubdomainsHttpsBlocklistRules, CollectionExtensions.m39815b(list), new s());
    }

    @Override // p042E1.HttpsFilteringSettingsStorage
    /* JADX INFO: renamed from: P3 */
    public void mo2211P3(List<String> list) {
        this.prefsAdapter.mo9387i(StorageKey2.DisabledHttpsBlocklistRules, CollectionExtensions.m39815b(list), new o());
    }

    @Override // p042E1.HttpsFilteringSettingsStorage
    /* JADX INFO: renamed from: Q3 */
    public List<String> mo2212Q3() {
        return (List) this.prefsAdapter.mo9381c(StorageKey2.DisabledHttpsAllowlistDefaultRules, this.disabledAllowlistDefaultRules, new l());
    }

    @Override // p042E1.HttpsFilteringSettingsStorage
    /* JADX INFO: renamed from: R3 */
    public void mo2213R3(String str) {
        this.secretsAdapter.mo9388j(StorageKey2.SecondaryCertKeyPairInPem, str);
    }

    @Override // p042E1.HttpsFilteringSettingsStorage
    /* JADX INFO: renamed from: S3 */
    public void mo2214S3(Boolean bool) {
        this.prefsAdapter.mo9391m(StorageKey2.HttpsBlocklistEnabled, bool);
    }

    @Override // p042E1.HttpsFilteringSettingsStorage
    /* JADX INFO: renamed from: T3 */
    public Boolean mo2215T3() {
        return this.prefsAdapter.mo9397s(StorageKey2.HttpsAllowlistEnabled, this.allowlistEnabled);
    }

    @Override // p042E1.HttpsFilteringSettingsStorage
    /* JADX INFO: renamed from: U3 */
    public void mo2216U3(List<String> list) {
        this.prefsAdapter.mo9387i(StorageKey2.HttpsBlockList, CollectionExtensions.m39815b(list), new g());
    }

    @Override // p042E1.HttpsFilteringSettingsStorage
    /* JADX INFO: renamed from: V3 */
    public Boolean mo2217V3() {
        return this.prefsAdapter.mo9397s(StorageKey2.HttpsBlocklistEnabled, this.blocklistEnabled);
    }

    @Override // p042E1.HttpsFilteringSettingsStorage
    /* JADX INFO: renamed from: W3 */
    public Boolean mo2218W3() {
        return this.prefsAdapter.mo9397s(StorageKey2.HttpsFilteringEnabled, this.httpsFilteringEnabled);
    }

    @Override // p042E1.HttpsFilteringSettingsStorage
    /* JADX INFO: renamed from: X3 */
    public List<String> mo2219X3() {
        return (List) this.prefsAdapter.mo9381c(StorageKey2.DisabledHttpsBlocklistRules, this.disabledBlocklistRules, new n());
    }

    @Override // p042E1.HttpsFilteringSettingsStorage
    /* JADX INFO: renamed from: Y3 */
    public List<String> mo2220Y3() {
        return (List) this.prefsAdapter.mo9381c(StorageKey2.HttpsAllowList, this.allowList, new b());
    }

    @Override // p042E1.HttpsFilteringSettingsStorage
    /* JADX INFO: renamed from: Z3 */
    public void mo2221Z3(Boolean bool) {
        this.prefsAdapter.mo9391m(StorageKey2.HttpsFilteringEnabled, bool);
    }

    @Override // p042E1.HttpsFilteringSettingsStorage
    /* JADX INFO: renamed from: a4 */
    public void mo2222a4(List<String> list) {
        this.prefsAdapter.mo9387i(StorageKey2.HttpsAllowlistCustomRules, CollectionExtensions.m39815b(list), new e());
    }

    @Override // p042E1.HttpsFilteringSettingsStorage
    /* JADX INFO: renamed from: b4 */
    public List<String> mo2223b4() {
        return (List) this.prefsAdapter.mo9381c(StorageKey2.HttpsBlockList, this.blockList, new f());
    }

    @Override // p042E1.HttpsFilteringSettingsStorage
    /* JADX INFO: renamed from: c4 */
    public void mo2224c4(List<String> list) {
        this.prefsAdapter.mo9387i(StorageKey2.HttpsAllowList, CollectionExtensions.m39815b(list), new c());
    }

    @Override // p042E1.HttpsFilteringSettingsStorage
    /* JADX INFO: renamed from: d4 */
    public void mo2225d4(Boolean bool) {
        this.prefsAdapter.mo9391m(StorageKey2.EnableOSCP, bool);
    }

    @Override // p042E1.HttpsFilteringSettingsStorage
    /* JADX INFO: renamed from: e4 */
    public void mo2226e4(List<String> list) {
        this.prefsAdapter.mo9387i(StorageKey2.DisabledHttpsAllowlistDefaultRules, CollectionExtensions.m39815b(list), new m());
    }

    @Override // p042E1.HttpsFilteringSettingsStorage
    /* JADX INFO: renamed from: f4 */
    public List<String> mo2227f4() {
        return (List) this.prefsAdapter.mo9381c(StorageKey2.ExcludedSubdomainsHttpsBlocklistRules, this.excludedSubdomainsBlocklistRules, new r());
    }

    @Override // p042E1.HttpsFilteringSettingsStorage
    /* JADX INFO: renamed from: g4 */
    public void mo2228g4(Boolean bool) {
        this.prefsAdapter.mo9391m(StorageKey2.Http3FilteringEnabled, bool);
    }

    @Override // p042E1.HttpsFilteringSettingsStorage
    /* JADX INFO: renamed from: h4 */
    public void mo2229h4(List<String> list) {
        this.prefsAdapter.mo9387i(StorageKey2.DisabledHttpsAllowlistCustomRules, CollectionExtensions.m39815b(list), new k());
    }

    @Override // p042E1.HttpsFilteringSettingsStorage
    /* JADX INFO: renamed from: o2 */
    public Boolean mo2230o2() {
        return this.prefsAdapter.mo9397s(StorageKey2.Http3FilteringEnabled, this.http3FilteringEnabled);
    }

    @Override // p042E1.HttpsFilteringSettingsStorage
    /* JADX INFO: renamed from: v1 */
    public HttpsFilteringMode mo2231v1() {
        return (HttpsFilteringMode) this.prefsAdapter.mo9394p(StorageKey2.HttpsFilteringMode, HttpsFilteringMode.INSTANCE);
    }

    @Override // p042E1.HttpsFilteringSettingsStorage
    /* JADX INFO: renamed from: w2 */
    public List<String> mo2232w2() {
        return (List) this.prefsAdapter.mo9381c(StorageKey2.DeletedHttpsAllowlistDefaultRules, this.deletedAllowlistDefaultRules, new h());
    }
}
