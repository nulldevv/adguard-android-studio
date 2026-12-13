package p020C;

import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p056F5.Localization;
import p139N8.Strings2;
import p139N8.StringsJVM;
import p234X3.JsonDeserializable;
import p234X3.JsonSerializable2;
import p291c4.DeserializedJsonView;
import p291c4.SerializedJsonView;
import p323e7.Unit;
import p334f7._Collections;
import p530x5.Urlizer;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.functions.Function2;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: C.c, reason: use source file name and from toString */
/* JADX INFO: compiled from: ExtensionMeta.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0017\n\u0002\u0010%\n\u0002\b\t\b\u0086\b\u0018\u0000 H2\u00020\u0001:\u0001IB\u0087\u0001\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0006\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0006\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0013\u001a\u00020\r2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0002H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J7\u0010\u001a\u001a\u0004\u0018\u00010\u00022\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u00152\b\u0010\u0017\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001c\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001e\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001e\u0010\u001dJ\u0017\u0010\"\u001a\u00020!2\u0006\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b\"\u0010#J\u0010\u0010$\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b$\u0010%J\u0010\u0010'\u001a\u00020&HÖ\u0001¢\u0006\u0004\b'\u0010(J\u001a\u0010+\u001a\u00020\r2\b\u0010*\u001a\u0004\u0018\u00010)HÖ\u0003¢\u0006\u0004\b+\u0010,R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u0010%R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b0\u0010.\u001a\u0004\b1\u0010%R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b/\u0010.\u001a\u0004\b2\u0010%R\u001f\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b0\u00105R\u001f\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b6\u00104\u001a\u0004\b-\u00105R\u001f\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b7\u00104\u001a\u0004\b8\u00105R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b2\u0010.\u001a\u0004\b9\u0010%R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b:\u0010.\u001a\u0004\b6\u0010%R\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010.\u001a\u0004\b;\u0010%R$\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b<\u0010=\u001a\u0004\b:\u0010>\"\u0004\b<\u0010?R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b@\u0010=\u001a\u0004\b3\u0010>R \u0010D\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020A8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010CR \u0010F\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020A8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010CR\u0013\u0010G\u001a\u0004\u0018\u00010\u00028F¢\u0006\u0006\u001a\u0004\b7\u0010%¨\u0006J"}, m34209d2 = {"LC/c;", "LX3/b;", "", Action.NAME_ATTRIBUTE, "description", "version", "", "match", "include", "exclude", "downloadUrl", "updateUrl", "homepageUrl", "", "isStyle", "unsafeCspRequired", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;)V", "url", "p", "(Ljava/lang/String;)Z", "", "map", "defaultValue", "LF5/f;", "localization", "h", "(Ljava/util/Map;Ljava/lang/String;LF5/f;)Ljava/lang/String;", "g", "(LF5/f;)Ljava/lang/String;", "f", "Lc4/b;", "view", "Le7/E;", "serialize", "(Lc4/b;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "e", "Ljava/lang/String;", "j", IntegerTokenConverter.CONVERTER_KEY, "getDescription", "n", "k", "Ljava/util/List;", "()Ljava/util/List;", "l", "m", "getExclude", "c", "o", DateTokenConverter.CONVERTER_KEY, "q", "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", "(Ljava/lang/Boolean;)V", "r", "", "s", "Ljava/util/Map;", "nameTranslations", "t", "descriptionTranslations", "urlForUpdate", "u", "a", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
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

    /* JADX INFO: renamed from: C.c$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: ExtensionMeta.kt */
    @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\f"}, m34209d2 = {"LC/c$a;", "LX3/a;", "LC/c;", "<init>", "()V", "Lc4/a;", "view", "b", "(Lc4/a;)LC/c;", "", "CONTENT_PROVIDER_PROTOCOL", "Ljava/lang/String;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class Companion implements JsonDeserializable<ExtensionMeta> {

        /* JADX INFO: renamed from: C.c$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ExtensionMeta.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "arrayView", "", "a", "(Lc4/a;)Ljava/lang/String;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C10841a extends Lambda implements Function1<DeserializedJsonView, String> {

            /* JADX INFO: renamed from: e */
            public static final C10841a f631e = new C10841a();

            public C10841a() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final String invoke(DeserializedJsonView arrayView) {
                Intrinsics3.m34267g(arrayView, "arrayView");
                return arrayView.mo13967e();
            }
        }

        /* JADX INFO: renamed from: C.c$a$b */
        /* JADX INFO: compiled from: ExtensionMeta.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "arrayView", "", "a", "(Lc4/a;)Ljava/lang/String;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<DeserializedJsonView, String> {

            /* JADX INFO: renamed from: e */
            public static final b f632e = new b();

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

        /* JADX INFO: renamed from: C.c$a$c */
        /* JADX INFO: compiled from: ExtensionMeta.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "arrayView", "", "a", "(Lc4/a;)Ljava/lang/String;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<DeserializedJsonView, String> {

            /* JADX INFO: renamed from: e */
            public static final c f633e = new c();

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

        public Companion() {
        }

        @Override // p234X3.JsonDeserializable
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public ExtensionMeta mo0a(DeserializedJsonView view) {
            String strMo13978p;
            Intrinsics3.m34267g(view, "view");
            String strMo13978p2 = view.mo13978p(Action.NAME_ATTRIBUTE);
            String strMo13978p3 = view.mo13978p("description");
            String strMo13978p4 = view.mo13978p("version");
            List listMo13975m = view.mo13975m("match", c.f633e);
            List listM28211i0 = listMo13975m != null ? _Collections.m28211i0(listMo13975m) : null;
            List listMo13975m2 = view.mo13975m("include", b.f632e);
            List listM28211i1 = listMo13975m2 != null ? _Collections.m28211i0(listMo13975m2) : null;
            List listMo13975m3 = view.mo13975m("exclude", C10841a.f631e);
            List listM28211i2 = listMo13975m3 != null ? _Collections.m28211i0(listMo13975m3) : null;
            String strMo13978p5 = view.mo13978p("downloadURL");
            String strMo13978p6 = view.mo13978p("updateURL");
            String strMo13978p7 = view.mo13978p("homepageURL");
            Boolean boolMo13969g = view.mo13969g("is_style");
            Boolean boolMo13969g2 = view.mo13969g("unsafe_csp_required");
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            List<String> listMo13971i = view.mo13971i();
            if (listMo13971i != null) {
                Iterator it = listMo13971i.iterator();
                while (it.hasNext()) {
                    String str = (String) it.next();
                    Iterator it2 = it;
                    Boolean bool = boolMo13969g2;
                    Boolean bool2 = boolMo13969g;
                    String str2 = strMo13978p7;
                    if (StringsJVM.m8988K(str, "name:", false, 2, null)) {
                        String strMo13978p8 = view.mo13978p(str);
                        if (strMo13978p8 != null) {
                            List listM9002D0 = Strings2.m9002D0(str, new String[]{":"}, false, 0, 6, null);
                            if (listM9002D0.size() != 2) {
                                listM9002D0 = null;
                            }
                            if (listM9002D0 != null) {
                                linkedHashMap.put(listM9002D0.get(1), strMo13978p8);
                            }
                        }
                    } else if (StringsJVM.m8988K(str, "description:", false, 2, null) && (strMo13978p = view.mo13978p(str)) != null) {
                        List listM9002D1 = Strings2.m9002D0(str, new String[]{":"}, false, 0, 6, null);
                        if (listM9002D1.size() != 2) {
                            listM9002D1 = null;
                        }
                        if (listM9002D1 != null) {
                            linkedHashMap2.put(listM9002D1.get(1), strMo13978p);
                        }
                    }
                    it = it2;
                    boolMo13969g2 = bool;
                    boolMo13969g = bool2;
                    strMo13978p7 = str2;
                }
            }
            ExtensionMeta extensionMeta = new ExtensionMeta(strMo13978p2, strMo13978p3, strMo13978p4, listM28211i0, listM28211i1, listM28211i2, strMo13978p5, strMo13978p6, strMo13978p7, boolMo13969g, boolMo13969g2);
            extensionMeta.nameTranslations.putAll(linkedHashMap);
            extensionMeta.descriptionTranslations.putAll(linkedHashMap2);
            return extensionMeta;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: C.c$b */
    /* JADX INFO: compiled from: ExtensionMeta.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"Lc4/b;", "arrayView", "", "url", "Le7/E;", "a", "(Lc4/b;Ljava/lang/String;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class b extends Lambda implements Function2<SerializedJsonView, String, Unit> {

        /* JADX INFO: renamed from: e */
        public static final b f634e = new b();

        public b() {
            super(2);
        }

        /* JADX INFO: renamed from: a */
        public final void m1026a(SerializedJsonView arrayView, String url) {
            Intrinsics3.m34267g(arrayView, "arrayView");
            Intrinsics3.m34267g(url, "url");
            arrayView.mo13999g(url);
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo40893invoke(SerializedJsonView serializedJsonView, String str) {
            m1026a(serializedJsonView, str);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: C.c$c */
    /* JADX INFO: compiled from: ExtensionMeta.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"Lc4/b;", "arrayView", "", "url", "Le7/E;", "a", "(Lc4/b;Ljava/lang/String;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class c extends Lambda implements Function2<SerializedJsonView, String, Unit> {

        /* JADX INFO: renamed from: e */
        public static final c f635e = new c();

        public c() {
            super(2);
        }

        /* JADX INFO: renamed from: a */
        public final void m1027a(SerializedJsonView arrayView, String url) {
            Intrinsics3.m34267g(arrayView, "arrayView");
            Intrinsics3.m34267g(url, "url");
            arrayView.mo13999g(url);
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo40893invoke(SerializedJsonView serializedJsonView, String str) {
            m1027a(serializedJsonView, str);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: C.c$d */
    /* JADX INFO: compiled from: ExtensionMeta.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"Lc4/b;", "arrayView", "", "url", "Le7/E;", "a", "(Lc4/b;Ljava/lang/String;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class d extends Lambda implements Function2<SerializedJsonView, String, Unit> {

        /* JADX INFO: renamed from: e */
        public static final d f636e = new d();

        public d() {
            super(2);
        }

        /* JADX INFO: renamed from: a */
        public final void m1028a(SerializedJsonView arrayView, String url) {
            Intrinsics3.m34267g(arrayView, "arrayView");
            Intrinsics3.m34267g(url, "url");
            arrayView.mo13999g(url);
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo40893invoke(SerializedJsonView serializedJsonView, String str) {
            m1028a(serializedJsonView, str);
            return Unit.f31232a;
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
    public final String getHomepageUrl() {
        return this.homepageUrl;
    }

    /* JADX INFO: renamed from: e */
    public final List<String> m1009e() {
        return this.include;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExtensionMeta)) {
            return false;
        }
        ExtensionMeta extensionMeta = (ExtensionMeta) other;
        return Intrinsics3.m34262b(this.name, extensionMeta.name) && Intrinsics3.m34262b(this.description, extensionMeta.description) && Intrinsics3.m34262b(this.version, extensionMeta.version) && Intrinsics3.m34262b(this.match, extensionMeta.match) && Intrinsics3.m34262b(this.include, extensionMeta.include) && Intrinsics3.m34262b(this.exclude, extensionMeta.exclude) && Intrinsics3.m34262b(this.downloadUrl, extensionMeta.downloadUrl) && Intrinsics3.m34262b(this.updateUrl, extensionMeta.updateUrl) && Intrinsics3.m34262b(this.homepageUrl, extensionMeta.homepageUrl) && Intrinsics3.m34262b(this.isStyle, extensionMeta.isStyle) && Intrinsics3.m34262b(this.unsafeCspRequired, extensionMeta.unsafeCspRequired);
    }

    /* JADX INFO: renamed from: f */
    public final String m1010f(Localization localization) {
        Intrinsics3.m34267g(localization, "localization");
        return m1012h(this.descriptionTranslations, this.description, localization);
    }

    /* JADX INFO: renamed from: g */
    public final String m1011g(Localization localization) {
        Intrinsics3.m34267g(localization, "localization");
        return m1012h(this.nameTranslations, this.name, localization);
    }

    /* JADX INFO: renamed from: h */
    public final String m1012h(Map<String, String> map, String defaultValue, Localization localization) {
        if (map.isEmpty()) {
            return defaultValue;
        }
        String strM3185c = localization.m3187a().m3185c();
        String language = localization.m3187a().getLanguage();
        String str = null;
        for (Map.Entry<String, String> entry : map.entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
            if (Intrinsics3.m34262b(key, strM3185c)) {
                return value;
            }
            if (Intrinsics3.m34262b(key, language)) {
                str = value;
            }
        }
        return str == null ? defaultValue : str;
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
    public final List<String> m1013i() {
        return this.match;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final Boolean getUnsafeCspRequired() {
        return this.unsafeCspRequired;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final String getUpdateUrl() {
        return this.updateUrl;
    }

    /* JADX INFO: renamed from: m */
    public final String m1017m() {
        if (m1020p(this.updateUrl)) {
            return this.updateUrl;
        }
        if (m1020p(this.downloadUrl)) {
            return this.downloadUrl;
        }
        return null;
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public final String getVersion() {
        return this.version;
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final Boolean getIsStyle() {
        return this.isStyle;
    }

    /* JADX INFO: renamed from: p */
    public final boolean m1020p(String url) {
        return (url == null || StringsJVM.m8997y(url) || Urlizer.f41809a.m39970h(url)) ? false : true;
    }

    /* JADX INFO: renamed from: q */
    public final void m1021q(Boolean bool) {
        this.isStyle = bool;
    }

    @Override // p234X3.JsonSerializable2
    public void serialize(SerializedJsonView view) {
        Intrinsics3.m34267g(view, "view");
        view.mo13997e(Action.NAME_ATTRIBUTE, this.name);
        view.mo13997e("description", this.description);
        view.mo13997e("version", this.version);
        String str = this.downloadUrl;
        if (str != null) {
            view.mo13997e("downloadURL", str);
        }
        String str2 = this.updateUrl;
        if (str2 != null) {
            view.mo13997e("updateURL", str2);
        }
        String str3 = this.homepageUrl;
        if (str3 != null) {
            view.mo13997e("homepageURL", str3);
        }
        Boolean bool = this.isStyle;
        if (bool != null) {
            view.mo14007o("is_style", bool);
        }
        Boolean bool2 = this.unsafeCspRequired;
        if (bool2 != null) {
            view.mo14007o("unsafe_csp_required", bool2);
        }
        List<String> list = this.match;
        if (list != null) {
            view.mo14000h("match", list, b.f634e);
        }
        List<String> list2 = this.include;
        if (list2 != null) {
            view.mo14000h("include", list2, c.f635e);
        }
        List<String> list3 = this.exclude;
        if (list3 != null) {
            view.mo14000h("exclude", list3, d.f636e);
        }
        for (Map.Entry<String, String> entry : this.nameTranslations.entrySet()) {
            String key = entry.getKey();
            view.mo13997e("name:" + key, entry.getValue());
        }
        for (Map.Entry<String, String> entry2 : this.descriptionTranslations.entrySet()) {
            String key2 = entry2.getKey();
            view.mo13997e("description:" + key2, entry2.getValue());
        }
    }

    public String toString() {
        return "ExtensionMeta(name=" + this.name + ", description=" + this.description + ", version=" + this.version + ", match=" + this.match + ", include=" + this.include + ", exclude=" + this.exclude + ", downloadUrl=" + this.downloadUrl + ", updateUrl=" + this.updateUrl + ", homepageUrl=" + this.homepageUrl + ", isStyle=" + this.isStyle + ", unsafeCspRequired=" + this.unsafeCspRequired + ")";
    }
}
