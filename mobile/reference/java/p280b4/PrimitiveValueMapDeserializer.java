package p280b4;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p139N8.StringNumberConversions;
import p234X3.JsonDeserializable;
import p291c4.DeserializedJsonView;
import p334f7.Maps2;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.functions.Function2;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.FunctionReferenceImpl;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: b4.d, reason: use source file name */
/* JADX INFO: compiled from: PrimitiveValueMapDeserializer.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\r\u0018\u0000 \u0014*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00040\u0003:\u0002\u0015\u000eB1\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005\u0012\u001a\u0010\n\u001a\u0016\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00018\u00010\u0007¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00042\u0006\u0010\r\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R(\u0010\n\u001a\u0016\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00018\u00010\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0016"}, m34209d2 = {"Lb4/d;", "K", "V", "LX3/a;", "", "Lb4/d$b;", "keyKind", "Lkotlin/Function2;", "Lc4/a;", "", "valueExtractor", "<init>", "(Lb4/d$b;Lkotlin/jvm/functions/Function2;)V", "view", "b", "(Lc4/a;)Ljava/util/Map;", "e", "Lb4/d$b;", IntegerTokenConverter.CONVERTER_KEY, "Lkotlin/jvm/functions/Function2;", "j", "a", "jsoner_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class PrimitiveValueMapDeserializer<K, V> implements JsonDeserializable<Map<K, ? extends V>> {

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final b<K> keyKind;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final Function2<DeserializedJsonView, String, V> valueExtractor;

    /* JADX INFO: renamed from: b4.d$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: PrimitiveValueMapDeserializer.kt */
    @Metadata(m34208d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\u0007\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\n\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\t0\u00050\u0004¢\u0006\u0004\b\n\u0010\bJ\u001f\u0010\u000b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\u00050\u0004¢\u0006\u0004\b\u000b\u0010\bJ\u001f\u0010\r\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\f0\u00050\u0004¢\u0006\u0004\b\r\u0010\b¨\u0006\u000e"}, m34209d2 = {"Lb4/d$a;", "", "<init>", "()V", "LX3/a;", "", "", "b", "()LX3/a;", "", "c", DateTokenConverter.CONVERTER_KEY, "", "a", "jsoner_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class Companion {

        /* JADX INFO: renamed from: b4.d$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: PrimitiveValueMapDeserializer.kt */
        @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public /* synthetic */ class C11085a extends FunctionReferenceImpl implements Function2<DeserializedJsonView, String, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final C11085a f14248e = new C11085a();

            public C11085a() {
                super(2, DeserializedJsonView.class, "getBool", "getBool(Ljava/lang/String;)Ljava/lang/Boolean;", 0);
            }

            @Override // p568kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean mo40893invoke(DeserializedJsonView p10, String p11) {
                Intrinsics3.m34267g(p10, "p0");
                Intrinsics3.m34267g(p11, "p1");
                return p10.mo13969g(p11);
            }
        }

        /* JADX INFO: renamed from: b4.d$a$b */
        /* JADX INFO: compiled from: PrimitiveValueMapDeserializer.kt */
        @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public /* synthetic */ class b extends FunctionReferenceImpl implements Function2<DeserializedJsonView, String, Integer> {

            /* JADX INFO: renamed from: e */
            public static final b f14249e = new b();

            public b() {
                super(2, DeserializedJsonView.class, "getInt", "getInt(Ljava/lang/String;)Ljava/lang/Integer;", 0);
            }

            @Override // p568kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Integer mo40893invoke(DeserializedJsonView p10, String p11) {
                Intrinsics3.m34267g(p10, "p0");
                Intrinsics3.m34267g(p11, "p1");
                return p10.mo13964b(p11);
            }
        }

        /* JADX INFO: renamed from: b4.d$a$c */
        /* JADX INFO: compiled from: PrimitiveValueMapDeserializer.kt */
        @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public /* synthetic */ class c extends FunctionReferenceImpl implements Function2<DeserializedJsonView, String, String> {

            /* JADX INFO: renamed from: e */
            public static final c f14250e = new c();

            public c() {
                super(2, DeserializedJsonView.class, "getString", "getString(Ljava/lang/String;)Ljava/lang/String;", 0);
            }

            @Override // p568kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final String mo40893invoke(DeserializedJsonView p10, String p11) {
                Intrinsics3.m34267g(p10, "p0");
                Intrinsics3.m34267g(p11, "p1");
                return p10.mo13978p(p11);
            }
        }

        /* JADX INFO: renamed from: b4.d$a$d */
        /* JADX INFO: compiled from: PrimitiveValueMapDeserializer.kt */
        @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public /* synthetic */ class d extends FunctionReferenceImpl implements Function2<DeserializedJsonView, String, String> {

            /* JADX INFO: renamed from: e */
            public static final d f14251e = new d();

            public d() {
                super(2, DeserializedJsonView.class, "getString", "getString(Ljava/lang/String;)Ljava/lang/String;", 0);
            }

            @Override // p568kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final String mo40893invoke(DeserializedJsonView p10, String p11) {
                Intrinsics3.m34267g(p10, "p0");
                Intrinsics3.m34267g(p11, "p1");
                return p10.mo13978p(p11);
            }
        }

        public Companion() {
        }

        /* JADX INFO: renamed from: a */
        public final JsonDeserializable<Map<String, Boolean>> m15535a() {
            return new PrimitiveValueMapDeserializer(b.C11087b.f14255b, C11085a.f14248e);
        }

        /* JADX INFO: renamed from: b */
        public final JsonDeserializable<Map<Integer, Integer>> m15536b() {
            return new PrimitiveValueMapDeserializer(b.a.f14253b, b.f14249e);
        }

        /* JADX INFO: renamed from: c */
        public final JsonDeserializable<Map<Integer, String>> m15537c() {
            return new PrimitiveValueMapDeserializer(b.a.f14253b, c.f14250e);
        }

        /* JADX INFO: renamed from: d */
        public final JsonDeserializable<Map<String, String>> m15538d() {
            return new PrimitiveValueMapDeserializer(b.C11087b.f14255b, d.f14251e);
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: b4.d$b */
    /* JADX INFO: compiled from: PrimitiveValueMapDeserializer.kt */
    @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000*\u0004\b\u0002\u0010\u00012\u00020\u0002:\u0002\b\u000bB\u001f\b\u0004\u0012\u0014\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00018\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007R%\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00018\u00020\u00038\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\b\u0010\n\u0082\u0001\u0002\f\r¨\u0006\u000e"}, m34209d2 = {"Lb4/d$b;", "K", "", "Lkotlin/Function1;", "", "parse", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "a", "Lkotlin/jvm/functions/Function1;", "()Lkotlin/jvm/functions/Function1;", "b", "Lb4/d$b$a;", "Lb4/d$b$b;", "jsoner_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static abstract class b<K> {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final Function1<String, K> parse;

        /* JADX INFO: renamed from: b4.d$b$a */
        /* JADX INFO: compiled from: PrimitiveValueMapDeserializer.kt */
        @Metadata(m34208d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m34209d2 = {"Lb4/d$b$a;", "Lb4/d$b;", "", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "jsoner_release"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final /* data */ class a extends b<Integer> {

            /* JADX INFO: renamed from: b */
            public static final a f14253b = new a();

            /* JADX INFO: renamed from: b4.d$b$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: PrimitiveValueMapDeserializer.kt */
            @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0000\"\u0004\b\u0002\u0010\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"K", "V", "", "it", "", "a", "(Ljava/lang/String;)Ljava/lang/Integer;"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11086a extends Lambda implements Function1<String, Integer> {

                /* JADX INFO: renamed from: e */
                public static final C11086a f14254e = new C11086a();

                public C11086a() {
                    super(1);
                }

                @Override // p568kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Integer invoke(String it) {
                    Intrinsics3.m34267g(it, "it");
                    return StringNumberConversions.m8974m(it);
                }
            }

            public a() {
                super(C11086a.f14254e, null);
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof a);
            }

            public int hashCode() {
                return 2065154896;
            }

            public String toString() {
                return "TypeInt";
            }
        }

        /* JADX INFO: renamed from: b4.d$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: PrimitiveValueMapDeserializer.kt */
        @Metadata(m34208d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m34209d2 = {"Lb4/d$b$b;", "Lb4/d$b;", "", "<init>", "()V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "jsoner_release"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final /* data */ class C11087b extends b<String> {

            /* JADX INFO: renamed from: b */
            public static final C11087b f14255b = new C11087b();

            /* JADX INFO: renamed from: b4.d$b$b$a */
            /* JADX INFO: compiled from: PrimitiveValueMapDeserializer.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0002\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0000\"\u0004\b\u0002\u0010\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"K", "V", "", "it", "a", "(Ljava/lang/String;)Ljava/lang/String;"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements Function1<String, String> {

                /* JADX INFO: renamed from: e */
                public static final a f14256e = new a();

                public a() {
                    super(1);
                }

                @Override // p568kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final String invoke(String it) {
                    Intrinsics3.m34267g(it, "it");
                    return it;
                }
            }

            public C11087b() {
                super(a.f14256e, null);
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof C11087b);
            }

            public int hashCode() {
                return -2085130992;
            }

            public String toString() {
                return "TypeString";
            }
        }

        public /* synthetic */ b(Function1 function1, DefaultConstructorMarker defaultConstructorMarker) {
            this(function1);
        }

        /* JADX INFO: renamed from: a */
        public final Function1<String, K> m15543a() {
            return this.parse;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public b(Function1<? super String, ? extends K> function1) {
            this.parse = function1;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PrimitiveValueMapDeserializer(b<K> keyKind, Function2<? super DeserializedJsonView, ? super String, ? extends V> valueExtractor) {
        Intrinsics3.m34267g(keyKind, "keyKind");
        Intrinsics3.m34267g(valueExtractor, "valueExtractor");
        this.keyKind = keyKind;
        this.valueExtractor = valueExtractor;
    }

    @Override // p234X3.JsonDeserializable
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Map<K, V> mo0a(DeserializedJsonView view) {
        V vMo40893invoke;
        Intrinsics3.m34267g(view, "view");
        List<String> listMo13971i = view.mo13971i();
        if (listMo13971i == null) {
            return Maps2.m28278h();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(listMo13971i.size());
        for (String str : listMo13971i) {
            K kInvoke = this.keyKind.m15543a().invoke(str);
            if (kInvoke != null && (vMo40893invoke = this.valueExtractor.mo40893invoke(view, str)) != null) {
                linkedHashMap.put(kInvoke, vMo40893invoke);
            }
        }
        return linkedHashMap;
    }
}
