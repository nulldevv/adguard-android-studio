package p000A;

import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p197V7.Strings2;
import p197V7.StringsJVM;
import p238a3.JsonDeserializable;
import p238a3.JsonSerializable2;
import p303f3.DeserializedJsonView;
import p303f3.SerializedJsonView;
import p376m6.Unit;
import p386n6._Collections;
import p444t4.Urlizer;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.functions.Function2;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: A.c, reason: use source file name and from toString */
/* JADX INFO: compiled from: ExtensionMeta.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u001f\n\u0002\u0010%\n\u0002\b\t\b\u0086\b\u0018\u0000 F2\u00020\u0001:\u0001GB\u0087\u0001\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0006\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0006\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0013\u001a\u00020\r2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0002H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001d\u001a\u00020\u001cHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u001a\u0010!\u001a\u00020\r2\b\u0010 \u001a\u0004\u0018\u00010\u001fHÖ\u0003¢\u0006\u0004\b!\u0010\"R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010\u001bR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b&\u0010$\u001a\u0004\b'\u0010\u001bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b(\u0010$\u001a\u0004\b)\u0010\u001bR\u001f\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R\u001f\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b.\u0010+\u001a\u0004\b/\u0010-R\u001f\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b0\u0010+\u001a\u0004\b1\u0010-R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b2\u0010$\u001a\u0004\b3\u0010\u001bR\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b4\u0010$\u001a\u0004\b5\u0010\u001bR\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b6\u0010$\u001a\u0004\b7\u0010\u001bR$\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b8\u00109\u001a\u0004\b:\u0010;\"\u0004\b&\u0010<R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b=\u00109\u001a\u0004\b>\u0010;R \u0010B\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020?8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010AR \u0010D\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020?8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010AR\u0013\u0010E\u001a\u0004\u0018\u00010\u00028F¢\u0006\u0006\u001a\u0004\b#\u0010\u001b¨\u0006H"}, m19802d2 = {"LA/c;", "La3/b;", "", Action.NAME_ATTRIBUTE, "description", "version", "", "match", "include", "exclude", "downloadUrl", "updateUrl", "homepageUrl", "", "isStyle", "unsafeCspRequired", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;)V", "url", "h", "(Ljava/lang/String;)Z", "Lf3/b;", "view", "Lm6/E;", "serialize", "(Lf3/b;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "e", "Ljava/lang/String;", DateTokenConverter.CONVERTER_KEY, IntegerTokenConverter.CONVERTER_KEY, "getDescription", "j", "f", "k", "Ljava/util/List;", "getMatch", "()Ljava/util/List;", "l", "getInclude", "m", "getExclude", "n", "c", "o", "getUpdateUrl", "p", "getHomepageUrl", "q", "Ljava/lang/Boolean;", "g", "()Ljava/lang/Boolean;", "(Ljava/lang/Boolean;)V", "r", "getUnsafeCspRequired", "", "s", "Ljava/util/Map;", "nameTranslations", "t", "descriptionTranslations", "urlForUpdate", "u", "a", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final /* data */ class ExtensionMeta implements JsonSerializable2 {

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public final String name;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
    public final String description;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
    public final String version;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata and from toString */
    public final List<String> match;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata and from toString */
    public final List<String> include;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata and from toString */
    public final List<String> exclude;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata and from toString */
    public final String downloadUrl;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata and from toString */
    public final String updateUrl;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata and from toString */
    public final String homepageUrl;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata and from toString */
    public Boolean isStyle;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata and from toString */
    public final Boolean unsafeCspRequired;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public final Map<String, String> nameTranslations = new HashMap();

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    public final Map<String, String> descriptionTranslations = new HashMap();

    /* JADX INFO: renamed from: A.c$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: ExtensionMeta.kt */
    @Metadata(m19801d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\f"}, m19802d2 = {"LA/c$a;", "La3/a;", "LA/c;", "<init>", "()V", "Lf3/a;", "view", "b", "(Lf3/a;)LA/c;", "", "CONTENT_PROVIDER_PROTOCOL", "Ljava/lang/String;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class Companion implements JsonDeserializable<ExtensionMeta> {

        /* JADX INFO: renamed from: A.c$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ExtensionMeta.kt */
        @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lf3/a;", "arrayView", "", "a", "(Lf3/a;)Ljava/lang/String;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class C7650a extends Lambda implements Function1<DeserializedJsonView, String> {

            /* JADX INFO: renamed from: e */
            public static final C7650a f35e = new C7650a();

            public C7650a() {
                super(1);
            }

            @Override // p522kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final String invoke(DeserializedJsonView arrayView) {
                Intrinsics.m19859f(arrayView, "arrayView");
                return arrayView.mo10211e();
            }
        }

        /* JADX INFO: renamed from: A.c$a$b */
        /* JADX INFO: compiled from: ExtensionMeta.kt */
        @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lf3/a;", "arrayView", "", "a", "(Lf3/a;)Ljava/lang/String;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<DeserializedJsonView, String> {

            /* JADX INFO: renamed from: e */
            public static final b f36e = new b();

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

        /* JADX INFO: renamed from: A.c$a$c */
        /* JADX INFO: compiled from: ExtensionMeta.kt */
        @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lf3/a;", "arrayView", "", "a", "(Lf3/a;)Ljava/lang/String;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<DeserializedJsonView, String> {

            /* JADX INFO: renamed from: e */
            public static final c f37e = new c();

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

        public Companion() {
        }

        @Override // p238a3.JsonDeserializable
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public ExtensionMeta mo7a(DeserializedJsonView view) {
            String strMo10221o;
            Intrinsics.m19859f(view, "view");
            String strMo10221o2 = view.mo10221o(Action.NAME_ATTRIBUTE);
            String strMo10221o3 = view.mo10221o("description");
            String strMo10221o4 = view.mo10221o("version");
            List listMo10219m = view.mo10219m("match", c.f37e);
            List listM21920j0 = listMo10219m != null ? _Collections.m21920j0(listMo10219m) : null;
            List listMo10219m2 = view.mo10219m("include", b.f36e);
            List listM21920j1 = listMo10219m2 != null ? _Collections.m21920j0(listMo10219m2) : null;
            List listMo10219m3 = view.mo10219m("exclude", C7650a.f35e);
            List listM21920j2 = listMo10219m3 != null ? _Collections.m21920j0(listMo10219m3) : null;
            String strMo10221o5 = view.mo10221o("downloadURL");
            String strMo10221o6 = view.mo10221o("updateURL");
            String strMo10221o7 = view.mo10221o("homepageURL");
            Boolean boolMo10213g = view.mo10213g("is_style");
            Boolean boolMo10213g2 = view.mo10213g("unsafe_csp_required");
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            List<String> listMo10215i = view.mo10215i();
            if (listMo10215i != null) {
                Iterator it = listMo10215i.iterator();
                while (it.hasNext()) {
                    String str = (String) it.next();
                    Iterator it2 = it;
                    Boolean bool = boolMo10213g2;
                    Boolean bool2 = boolMo10213g;
                    String str2 = strMo10221o7;
                    if (StringsJVM.m7134K(str, "name:", false, 2, null)) {
                        String strMo10221o8 = view.mo10221o(str);
                        if (strMo10221o8 != null) {
                            List listM7148D0 = Strings2.m7148D0(str, new String[]{":"}, false, 0, 6, null);
                            if (listM7148D0.size() != 2) {
                                listM7148D0 = null;
                            }
                            if (listM7148D0 != null) {
                                linkedHashMap.put(listM7148D0.get(1), strMo10221o8);
                            }
                        }
                    } else if (StringsJVM.m7134K(str, "description:", false, 2, null) && (strMo10221o = view.mo10221o(str)) != null) {
                        List listM7148D1 = Strings2.m7148D0(str, new String[]{":"}, false, 0, 6, null);
                        if (listM7148D1.size() != 2) {
                            listM7148D1 = null;
                        }
                        if (listM7148D1 != null) {
                            linkedHashMap2.put(listM7148D1.get(1), strMo10221o);
                        }
                    }
                    it = it2;
                    boolMo10213g2 = bool;
                    boolMo10213g = bool2;
                    strMo10221o7 = str2;
                }
            }
            ExtensionMeta extensionMeta = new ExtensionMeta(strMo10221o2, strMo10221o3, strMo10221o4, listM21920j0, listM21920j1, listM21920j2, strMo10221o5, strMo10221o6, strMo10221o7, boolMo10213g, boolMo10213g2);
            extensionMeta.nameTranslations.putAll(linkedHashMap);
            extensionMeta.descriptionTranslations.putAll(linkedHashMap2);
            return extensionMeta;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: A.c$b */
    /* JADX INFO: compiled from: ExtensionMeta.kt */
    @Metadata(m19801d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m19802d2 = {"Lf3/b;", "arrayView", "", "url", "Lm6/E;", "a", "(Lf3/b;Ljava/lang/String;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class b extends Lambda implements Function2<SerializedJsonView, String, Unit> {

        /* JADX INFO: renamed from: e */
        public static final b f38e = new b();

        public b() {
            super(2);
        }

        /* JADX INFO: renamed from: a */
        public final void m30a(SerializedJsonView arrayView, String url) {
            Intrinsics.m19859f(arrayView, "arrayView");
            Intrinsics.m19859f(url, "url");
            arrayView.mo10238d(url);
        }

        @Override // p522kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo26418invoke(SerializedJsonView serializedJsonView, String str) {
            m30a(serializedJsonView, str);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: A.c$c */
    /* JADX INFO: compiled from: ExtensionMeta.kt */
    @Metadata(m19801d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m19802d2 = {"Lf3/b;", "arrayView", "", "url", "Lm6/E;", "a", "(Lf3/b;Ljava/lang/String;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class c extends Lambda implements Function2<SerializedJsonView, String, Unit> {

        /* JADX INFO: renamed from: e */
        public static final c f39e = new c();

        public c() {
            super(2);
        }

        /* JADX INFO: renamed from: a */
        public final void m31a(SerializedJsonView arrayView, String url) {
            Intrinsics.m19859f(arrayView, "arrayView");
            Intrinsics.m19859f(url, "url");
            arrayView.mo10238d(url);
        }

        @Override // p522kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo26418invoke(SerializedJsonView serializedJsonView, String str) {
            m31a(serializedJsonView, str);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: A.c$d */
    /* JADX INFO: compiled from: ExtensionMeta.kt */
    @Metadata(m19801d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m19802d2 = {"Lf3/b;", "arrayView", "", "url", "Lm6/E;", "a", "(Lf3/b;Ljava/lang/String;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class d extends Lambda implements Function2<SerializedJsonView, String, Unit> {

        /* JADX INFO: renamed from: e */
        public static final d f40e = new d();

        public d() {
            super(2);
        }

        /* JADX INFO: renamed from: a */
        public final void m32a(SerializedJsonView arrayView, String url) {
            Intrinsics.m19859f(arrayView, "arrayView");
            Intrinsics.m19859f(url, "url");
            arrayView.mo10238d(url);
        }

        @Override // p522kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo26418invoke(SerializedJsonView serializedJsonView, String str) {
            m32a(serializedJsonView, str);
            return Unit.f18551a;
        }
    }

    public ExtensionMeta(String str, String str2, String str3, List<String> list, List<String> list2, List<String> list3, String str4, String str5, String str6, Boolean bool, Boolean bool2) {
        this.name = str;
        this.description = str2;
        this.version = str3;
        this.match = list;
        this.include = list2;
        this.exclude = list3;
        this.downloadUrl = str4;
        this.updateUrl = str5;
        this.homepageUrl = str6;
        this.isStyle = bool;
        this.unsafeCspRequired = bool2;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getDownloadUrl() {
        return this.downloadUrl;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: e */
    public final String m21e() {
        if (m24h(this.updateUrl)) {
            return this.updateUrl;
        }
        if (m24h(this.downloadUrl)) {
            return this.downloadUrl;
        }
        return null;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExtensionMeta)) {
            return false;
        }
        ExtensionMeta extensionMeta = (ExtensionMeta) other;
        return Intrinsics.m19854a(this.name, extensionMeta.name) && Intrinsics.m19854a(this.description, extensionMeta.description) && Intrinsics.m19854a(this.version, extensionMeta.version) && Intrinsics.m19854a(this.match, extensionMeta.match) && Intrinsics.m19854a(this.include, extensionMeta.include) && Intrinsics.m19854a(this.exclude, extensionMeta.exclude) && Intrinsics.m19854a(this.downloadUrl, extensionMeta.downloadUrl) && Intrinsics.m19854a(this.updateUrl, extensionMeta.updateUrl) && Intrinsics.m19854a(this.homepageUrl, extensionMeta.homepageUrl) && Intrinsics.m19854a(this.isStyle, extensionMeta.isStyle) && Intrinsics.m19854a(this.unsafeCspRequired, extensionMeta.unsafeCspRequired);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getVersion() {
        return this.version;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final Boolean getIsStyle() {
        return this.isStyle;
    }

    /* JADX INFO: renamed from: h */
    public final boolean m24h(String url) {
        return (url == null || StringsJVM.m7143y(url) || Urlizer.f20800a.m24775h(url)) ? false : true;
    }

    public int hashCode() {
        String str = this.name;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.description;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.version;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        List<String> list = this.match;
        int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        List<String> list2 = this.include;
        int iHashCode5 = (iHashCode4 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<String> list3 = this.exclude;
        int iHashCode6 = (iHashCode5 + (list3 == null ? 0 : list3.hashCode())) * 31;
        String str4 = this.downloadUrl;
        int iHashCode7 = (iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.updateUrl;
        int iHashCode8 = (iHashCode7 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.homepageUrl;
        int iHashCode9 = (iHashCode8 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Boolean bool = this.isStyle;
        int iHashCode10 = (iHashCode9 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.unsafeCspRequired;
        return iHashCode10 + (bool2 != null ? bool2.hashCode() : 0);
    }

    /* JADX INFO: renamed from: i */
    public final void m25i(Boolean bool) {
        this.isStyle = bool;
    }

    @Override // p238a3.JsonSerializable2
    public void serialize(SerializedJsonView view) {
        Intrinsics.m19859f(view, "view");
        view.mo10236b(Action.NAME_ATTRIBUTE, this.name);
        view.mo10236b("description", this.description);
        view.mo10236b("version", this.version);
        String str = this.downloadUrl;
        if (str != null) {
            view.mo10236b("downloadURL", str);
        }
        String str2 = this.updateUrl;
        if (str2 != null) {
            view.mo10236b("updateURL", str2);
        }
        String str3 = this.homepageUrl;
        if (str3 != null) {
            view.mo10236b("homepageURL", str3);
        }
        Boolean bool = this.isStyle;
        if (bool != null) {
            view.mo10246l("is_style", bool);
        }
        Boolean bool2 = this.unsafeCspRequired;
        if (bool2 != null) {
            view.mo10246l("unsafe_csp_required", bool2);
        }
        List<String> list = this.match;
        if (list != null) {
            view.mo10239e("match", list, b.f38e);
        }
        List<String> list2 = this.include;
        if (list2 != null) {
            view.mo10239e("include", list2, c.f39e);
        }
        List<String> list3 = this.exclude;
        if (list3 != null) {
            view.mo10239e("exclude", list3, d.f40e);
        }
        for (Map.Entry<String, String> entry : this.nameTranslations.entrySet()) {
            String key = entry.getKey();
            view.mo10236b("name:" + key, entry.getValue());
        }
        for (Map.Entry<String, String> entry2 : this.descriptionTranslations.entrySet()) {
            String key2 = entry2.getKey();
            view.mo10236b("description:" + key2, entry2.getValue());
        }
    }

    public String toString() {
        return "ExtensionMeta(name=" + this.name + ", description=" + this.description + ", version=" + this.version + ", match=" + this.match + ", include=" + this.include + ", exclude=" + this.exclude + ", downloadUrl=" + this.downloadUrl + ", updateUrl=" + this.updateUrl + ", homepageUrl=" + this.homepageUrl + ", isStyle=" + this.isStyle + ", unsafeCspRequired=" + this.unsafeCspRequired + ")";
    }
}
