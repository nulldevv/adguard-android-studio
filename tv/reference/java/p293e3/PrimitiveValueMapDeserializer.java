package p293e3;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p197V7.StringNumberConversions;
import p238a3.JsonDeserializable;
import p303f3.DeserializedJsonView;
import p386n6.Maps2;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.functions.Function2;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.FunctionReferenceImpl;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: e3.d, reason: use source file name */
/* JADX INFO: compiled from: PrimitiveValueMapDeserializer.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\r\u0018\u0000 \u0014*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00040\u0003:\u0002\u0015\u000eB1\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005\u0012\u001a\u0010\n\u001a\u0016\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00018\u00010\u0007¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00042\u0006\u0010\r\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R(\u0010\n\u001a\u0016\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00018\u00010\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0016"}, m19802d2 = {"Le3/d;", "K", "V", "La3/a;", "", "Le3/d$b;", "keyKind", "Lkotlin/Function2;", "Lf3/a;", "", "valueExtractor", "<init>", "(Le3/d$b;Lkotlin/jvm/functions/Function2;)V", "view", "b", "(Lf3/a;)Ljava/util/Map;", "e", "Le3/d$b;", IntegerTokenConverter.CONVERTER_KEY, "Lkotlin/jvm/functions/Function2;", "j", "a", "jsoner_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class PrimitiveValueMapDeserializer<K, V> implements JsonDeserializable<Map<K, ? extends V>> {

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final b<K> keyKind;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final Function2<DeserializedJsonView, String, V> valueExtractor;

    /* JADX INFO: renamed from: e3.d$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: PrimitiveValueMapDeserializer.kt */
    @Metadata(m19801d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\u0007\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\n\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\t0\u00050\u0004¢\u0006\u0004\b\n\u0010\bJ\u001f\u0010\u000b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\u00050\u0004¢\u0006\u0004\b\u000b\u0010\bJ\u001f\u0010\r\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\f0\u00050\u0004¢\u0006\u0004\b\r\u0010\b¨\u0006\u000e"}, m19802d2 = {"Le3/d$a;", "", "<init>", "()V", "La3/a;", "", "", "b", "()La3/a;", "", "c", DateTokenConverter.CONVERTER_KEY, "", "a", "jsoner_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class Companion {

        /* JADX INFO: renamed from: e3.d$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: PrimitiveValueMapDeserializer.kt */
        @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
        public /* synthetic */ class C7794a extends FunctionReferenceImpl implements Function2<DeserializedJsonView, String, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final C7794a f12877e = new C7794a();

            public C7794a() {
                super(2, DeserializedJsonView.class, "getBool", "getBool(Ljava/lang/String;)Ljava/lang/Boolean;", 0);
            }

            @Override // p522kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
            public final Boolean mo26418invoke(DeserializedJsonView p9, String p10) {
                Intrinsics.m19859f(p9, "p0");
                Intrinsics.m19859f(p10, "p1");
                return p9.mo10213g(p10);
            }
        }

        /* JADX INFO: renamed from: e3.d$a$b */
        /* JADX INFO: compiled from: PrimitiveValueMapDeserializer.kt */
        @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
        public /* synthetic */ class b extends FunctionReferenceImpl implements Function2<DeserializedJsonView, String, Integer> {

            /* JADX INFO: renamed from: e */
            public static final b f12878e = new b();

            public b() {
                super(2, DeserializedJsonView.class, "getInt", "getInt(Ljava/lang/String;)Ljava/lang/Integer;", 0);
            }

            @Override // p522kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
            public final Integer mo26418invoke(DeserializedJsonView p9, String p10) {
                Intrinsics.m19859f(p9, "p0");
                Intrinsics.m19859f(p10, "p1");
                return p9.mo10208b(p10);
            }
        }

        /* JADX INFO: renamed from: e3.d$a$c */
        /* JADX INFO: compiled from: PrimitiveValueMapDeserializer.kt */
        @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
        public /* synthetic */ class c extends FunctionReferenceImpl implements Function2<DeserializedJsonView, String, String> {

            /* JADX INFO: renamed from: e */
            public static final c f12879e = new c();

            public c() {
                super(2, DeserializedJsonView.class, "getString", "getString(Ljava/lang/String;)Ljava/lang/String;", 0);
            }

            @Override // p522kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
            public final String mo26418invoke(DeserializedJsonView p9, String p10) {
                Intrinsics.m19859f(p9, "p0");
                Intrinsics.m19859f(p10, "p1");
                return p9.mo10221o(p10);
            }
        }

        /* JADX INFO: renamed from: e3.d$a$d */
        /* JADX INFO: compiled from: PrimitiveValueMapDeserializer.kt */
        @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
        public /* synthetic */ class d extends FunctionReferenceImpl implements Function2<DeserializedJsonView, String, String> {

            /* JADX INFO: renamed from: e */
            public static final d f12880e = new d();

            public d() {
                super(2, DeserializedJsonView.class, "getString", "getString(Ljava/lang/String;)Ljava/lang/String;", 0);
            }

            @Override // p522kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
            public final String mo26418invoke(DeserializedJsonView p9, String p10) {
                Intrinsics.m19859f(p9, "p0");
                Intrinsics.m19859f(p10, "p1");
                return p9.mo10221o(p10);
            }
        }

        public Companion() {
        }

        /* JADX INFO: renamed from: a */
        public final JsonDeserializable<Map<String, Boolean>> m14489a() {
            return new PrimitiveValueMapDeserializer(b.C7796b.f12884b, C7794a.f12877e);
        }

        /* JADX INFO: renamed from: b */
        public final JsonDeserializable<Map<Integer, Integer>> m14490b() {
            return new PrimitiveValueMapDeserializer(b.a.f12882b, b.f12878e);
        }

        /* JADX INFO: renamed from: c */
        public final JsonDeserializable<Map<Integer, String>> m14491c() {
            return new PrimitiveValueMapDeserializer(b.a.f12882b, c.f12879e);
        }

        /* JADX INFO: renamed from: d */
        public final JsonDeserializable<Map<String, String>> m14492d() {
            return new PrimitiveValueMapDeserializer(b.C7796b.f12884b, d.f12880e);
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: e3.d$b */
    /* JADX INFO: compiled from: PrimitiveValueMapDeserializer.kt */
    @Metadata(m19801d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000*\u0004\b\u0002\u0010\u00012\u00020\u0002:\u0002\b\u000bB\u001f\b\u0004\u0012\u0014\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00018\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007R%\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00018\u00020\u00038\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\b\u0010\n\u0082\u0001\u0002\f\r¨\u0006\u000e"}, m19802d2 = {"Le3/d$b;", "K", "", "Lkotlin/Function1;", "", "parse", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "a", "Lkotlin/jvm/functions/Function1;", "()Lkotlin/jvm/functions/Function1;", "b", "Le3/d$b$a;", "Le3/d$b$b;", "jsoner_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static abstract class b<K> {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final Function1<String, K> parse;

        /* JADX INFO: renamed from: e3.d$b$a */
        /* JADX INFO: compiled from: PrimitiveValueMapDeserializer.kt */
        @Metadata(m19801d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m19802d2 = {"Le3/d$b$a;", "Le3/d$b;", "", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "jsoner_release"}, m19803k = 1, m19804mv = {1, 9, 0})
        public static final /* data */ class a extends b<Integer> {

            /* JADX INFO: renamed from: b */
            public static final a f12882b = new a();

            /* JADX INFO: renamed from: e3.d$b$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: PrimitiveValueMapDeserializer.kt */
            @Metadata(m19801d1 = {"\u0000\u0012\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0000\"\u0004\b\u0002\u0010\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m19802d2 = {"K", "V", "", "it", "", "a", "(Ljava/lang/String;)Ljava/lang/Integer;"}, m19803k = 3, m19804mv = {1, 9, 0})
            public static final class C7795a extends Lambda implements Function1<String, Integer> {

                /* JADX INFO: renamed from: e */
                public static final C7795a f12883e = new C7795a();

                public C7795a() {
                    super(1);
                }

                @Override // p522kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Integer invoke(String it) {
                    Intrinsics.m19859f(it, "it");
                    return StringNumberConversions.m7120m(it);
                }
            }

            public a() {
                super(C7795a.f12883e, null);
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

        /* JADX INFO: renamed from: e3.d$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: PrimitiveValueMapDeserializer.kt */
        @Metadata(m19801d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m19802d2 = {"Le3/d$b$b;", "Le3/d$b;", "", "<init>", "()V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "jsoner_release"}, m19803k = 1, m19804mv = {1, 9, 0})
        public static final /* data */ class C7796b extends b<String> {

            /* JADX INFO: renamed from: b */
            public static final C7796b f12884b = new C7796b();

            /* JADX INFO: renamed from: e3.d$b$b$a */
            /* JADX INFO: compiled from: PrimitiveValueMapDeserializer.kt */
            @Metadata(m19801d1 = {"\u0000\f\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0002\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0000\"\u0004\b\u0002\u0010\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"K", "V", "", "it", "a", "(Ljava/lang/String;)Ljava/lang/String;"}, m19803k = 3, m19804mv = {1, 9, 0})
            public static final class a extends Lambda implements Function1<String, String> {

                /* JADX INFO: renamed from: e */
                public static final a f12885e = new a();

                public a() {
                    super(1);
                }

                @Override // p522kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final String invoke(String it) {
                    Intrinsics.m19859f(it, "it");
                    return it;
                }
            }

            public C7796b() {
                super(a.f12885e, null);
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof C7796b);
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
        public final Function1<String, K> m14497a() {
            return this.parse;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public b(Function1<? super String, ? extends K> function1) {
            this.parse = function1;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PrimitiveValueMapDeserializer(b<K> keyKind, Function2<? super DeserializedJsonView, ? super String, ? extends V> valueExtractor) {
        Intrinsics.m19859f(keyKind, "keyKind");
        Intrinsics.m19859f(valueExtractor, "valueExtractor");
        this.keyKind = keyKind;
        this.valueExtractor = valueExtractor;
    }

    @Override // p238a3.JsonDeserializable
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Map<K, V> mo7a(DeserializedJsonView view) {
        V vMo26418invoke;
        Intrinsics.m19859f(view, "view");
        List<String> listMo10215i = view.mo10215i();
        if (listMo10215i == null) {
            return Maps2.m21986h();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(listMo10215i.size());
        for (String str : listMo10215i) {
            K kInvoke = this.keyKind.m14497a().invoke(str);
            if (kInvoke != null && (vMo26418invoke = this.valueExtractor.mo26418invoke(view, str)) != null) {
                linkedHashMap.put(kInvoke, vMo26418invoke);
            }
        }
        return linkedHashMap;
    }
}
