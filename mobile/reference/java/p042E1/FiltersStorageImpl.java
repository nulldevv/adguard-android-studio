package p042E1;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import p234X3.JsonSerializer2;
import p265a4.ListDeserializer;
import p291c4.DeserializedJsonView;
import p291c4.SerializedJsonView;
import p323e7.Unit;
import p334f7._Collections;
import p430o4.PreferencesAdapter;
import p438p1.Filter2;
import p438p1.FilterMeta;
import p528x3.CollectionExtensions;
import p546z1.StorageKey2;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: E1.u, reason: use source file name */
/* JADX INFO: compiled from: FiltersStorageImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0010\"\n\u0002\u0010\b\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR:\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f2\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\n\u0010\u0011\"\u0004\b\u0012\u0010\u0013R:\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\f2\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\f8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0010\u001a\u0004\b\u0017\u0010\u0011\"\u0004\b\u0018\u0010\u0013R.\u0010\u001f\u001a\u0004\u0018\u00010\u001a2\b\u0010\u000e\u001a\u0004\u0018\u00010\u001a8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u001b\u001a\u0004\b\u0016\u0010\u001c\"\u0004\b\u001d\u0010\u001eR:\u0010\"\u001a\n\u0012\u0004\u0012\u00020 \u0018\u00010\f2\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020 \u0018\u00010\f8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b!\u0010\u0010\u001a\u0004\b\b\u0010\u0011\"\u0004\b!\u0010\u0013R:\u0010$\u001a\n\u0012\u0004\u0012\u00020 \u0018\u00010\f2\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020 \u0018\u00010\f8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b#\u0010\u0010\u001a\u0004\b\u000f\u0010\u0011\"\u0004\b#\u0010\u0013R.\u0010'\u001a\u0004\u0018\u00010\u001a2\b\u0010\u000e\u001a\u0004\u0018\u00010\u001a8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001b\u001a\u0004\b%\u0010\u001c\"\u0004\b&\u0010\u001eR.\u0010.\u001a\u0004\u0018\u00010 2\b\u0010\u000e\u001a\u0004\u0018\u00010 8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R.\u00101\u001a\u0004\u0018\u00010 2\b\u0010\u000e\u001a\u0004\u0018\u00010 8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b%\u0010)\u001a\u0004\b/\u0010+\"\u0004\b0\u0010-R:\u0010:\u001a\n\u0012\u0004\u0012\u000203\u0018\u0001022\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u000203\u0018\u0001028V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109¨\u0006;"}, m34209d2 = {"LE1/u;", "LE1/t;", "Lo4/b;", "prefsAdapter", "LX3/c;", "jsonSerializer", "<init>", "(Lo4/b;LX3/c;)V", "a", "Lo4/b;", "b", "LX3/c;", "", "Lp1/a;", "value", "c", "Ljava/util/List;", "()Ljava/util/List;", "setList", "(Ljava/util/List;)V", "list", "Lp1/b;", DateTokenConverter.CONVERTER_KEY, "e", "setMetaList", "metaList", "", "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", "h", "(Ljava/lang/Boolean;)V", "userFiltersEnabled", "", "f", "allUserRules", "g", "disabledUserRules", "j", "y3", "allowListEnabled", IntegerTokenConverter.CONVERTER_KEY, "Ljava/lang/String;", "C3", "()Ljava/lang/String;", "z3", "(Ljava/lang/String;)V", "allAllowListRules", "x3", "R1", "disabledAllowListRules", "", "", "k", "Ljava/util/Set;", "A3", "()Ljava/util/Set;", "B3", "(Ljava/util/Set;)V", "annoyanceFilterIdsWithConsentApproved", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class FiltersStorageImpl implements FiltersStorage {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final PreferencesAdapter prefsAdapter;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final JsonSerializer2 jsonSerializer;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public List<? extends Filter2> list;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public List<FilterMeta> metaList;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public Boolean userFiltersEnabled;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public List<String> allUserRules;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public List<String> disabledUserRules;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public Boolean allowListEnabled;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public String allAllowListRules;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public String disabledAllowListRules;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public Set<Integer> annoyanceFilterIdsWithConsentApproved;

    /* JADX INFO: renamed from: E1.u$a */
    /* JADX INFO: compiled from: FiltersStorageImpl.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "", "a", "(Ljava/lang/String;)Ljava/util/List;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class a extends Lambda implements Function1<String, List<? extends String>> {

        /* JADX INFO: renamed from: E1.u$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: FiltersStorageImpl.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lc4/a;", "jsonView", "", "", "a", "(Lc4/a;)Ljava/util/List;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C10876a extends Lambda implements Function1<DeserializedJsonView, List<? extends String>> {

            /* JADX INFO: renamed from: e */
            public static final C10876a f1750e = new C10876a();

            /* JADX INFO: renamed from: E1.u$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: FiltersStorageImpl.kt */
            @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "arrayView", "", "a", "(Lc4/a;)Ljava/lang/String;"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C10877a extends Lambda implements Function1<DeserializedJsonView, String> {

                /* JADX INFO: renamed from: e */
                public static final C10877a f1751e = new C10877a();

                public C10877a() {
                    super(1);
                }

                @Override // p568kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final String invoke(DeserializedJsonView arrayView) {
                    Intrinsics3.m34267g(arrayView, "arrayView");
                    return arrayView.mo13967e();
                }
            }

            public C10876a() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final List<String> invoke(DeserializedJsonView jsonView) {
                List listM28211i0;
                Intrinsics3.m34267g(jsonView, "jsonView");
                List listMo13970h = jsonView.mo13970h(C10877a.f1751e);
                if (listMo13970h == null || (listM28211i0 = _Collections.m28211i0(listMo13970h)) == null) {
                    return null;
                }
                return _Collections.m28194Z0(listM28211i0);
            }
        }

        public a() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List<String> invoke(String it) {
            Intrinsics3.m34267g(it, "it");
            return (List) FiltersStorageImpl.this.jsonSerializer.mo13516a(it, C10876a.f1750e);
        }
    }

    /* JADX INFO: renamed from: E1.u$b */
    /* JADX INFO: compiled from: FiltersStorageImpl.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "", "listValue", "a", "(Ljava/util/List;)Ljava/lang/String;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class b extends Lambda implements Function1<List<? extends String>, String> {

        /* JADX INFO: renamed from: E1.u$b$a */
        /* JADX INFO: compiled from: FiltersStorageImpl.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/b;", "jsonView", "Le7/E;", "a", "(Lc4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<SerializedJsonView, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ List<String> f1753e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(List<String> list) {
                super(1);
                this.f1753e = list;
            }

            /* JADX INFO: renamed from: a */
            public final void m2769a(SerializedJsonView jsonView) {
                Intrinsics3.m34267g(jsonView, "jsonView");
                Iterator<T> it = this.f1753e.iterator();
                while (it.hasNext()) {
                    jsonView.mo13999g((String) it.next());
                }
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(SerializedJsonView serializedJsonView) {
                m2769a(serializedJsonView);
                return Unit.f31232a;
            }
        }

        public b() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(List<String> listValue) {
            Intrinsics3.m34267g(listValue, "listValue");
            return FiltersStorageImpl.this.jsonSerializer.mo13519d(new a(listValue));
        }
    }

    /* JADX INFO: renamed from: E1.u$c */
    /* JADX INFO: compiled from: FiltersStorageImpl.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\"\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"", "it", "", "", "a", "(Ljava/lang/String;)Ljava/util/Set;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class c extends Lambda implements Function1<String, Set<? extends Integer>> {

        /* JADX INFO: renamed from: E1.u$c$a */
        /* JADX INFO: compiled from: FiltersStorageImpl.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lc4/a;", "jsonView", "", "", "a", "(Lc4/a;)Ljava/util/Set;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<DeserializedJsonView, Set<? extends Integer>> {

            /* JADX INFO: renamed from: e */
            public static final a f1755e = new a();

            /* JADX INFO: renamed from: E1.u$c$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: FiltersStorageImpl.kt */
            @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "arrayView", "", "a", "(Lc4/a;)Ljava/lang/Integer;"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C10878a extends Lambda implements Function1<DeserializedJsonView, Integer> {

                /* JADX INFO: renamed from: e */
                public static final C10878a f1756e = new C10878a();

                public C10878a() {
                    super(1);
                }

                @Override // p568kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Integer invoke(DeserializedJsonView arrayView) {
                    Intrinsics3.m34267g(arrayView, "arrayView");
                    return arrayView.mo13966d();
                }
            }

            public a() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Set<Integer> invoke(DeserializedJsonView jsonView) {
                List listM28211i0;
                Intrinsics3.m34267g(jsonView, "jsonView");
                List listMo13970h = jsonView.mo13970h(C10878a.f1756e);
                if (listMo13970h == null || (listM28211i0 = _Collections.m28211i0(listMo13970h)) == null) {
                    return null;
                }
                return _Collections.m28202d1(listM28211i0);
            }
        }

        public c() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Set<Integer> invoke(String it) {
            Intrinsics3.m34267g(it, "it");
            return (Set) FiltersStorageImpl.this.jsonSerializer.mo13516a(it, a.f1755e);
        }
    }

    /* JADX INFO: renamed from: E1.u$d */
    /* JADX INFO: compiled from: FiltersStorageImpl.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0010\"\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"", "", "setValue", "", "a", "(Ljava/util/Set;)Ljava/lang/String;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class d extends Lambda implements Function1<Set<? extends Integer>, String> {

        /* JADX INFO: renamed from: E1.u$d$a */
        /* JADX INFO: compiled from: FiltersStorageImpl.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/b;", "jsonView", "Le7/E;", "a", "(Lc4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<SerializedJsonView, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Set<Integer> f1758e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(Set<Integer> set) {
                super(1);
                this.f1758e = set;
            }

            /* JADX INFO: renamed from: a */
            public final void m2774a(SerializedJsonView jsonView) {
                Intrinsics3.m34267g(jsonView, "jsonView");
                Iterator<T> it = this.f1758e.iterator();
                while (it.hasNext()) {
                    jsonView.mo14001i(Integer.valueOf(((Number) it.next()).intValue()));
                }
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(SerializedJsonView serializedJsonView) {
                m2774a(serializedJsonView);
                return Unit.f31232a;
            }
        }

        public d() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(Set<Integer> setValue) {
            Intrinsics3.m34267g(setValue, "setValue");
            return FiltersStorageImpl.this.jsonSerializer.mo13519d(new a(setValue));
        }
    }

    /* JADX INFO: renamed from: E1.u$e */
    /* JADX INFO: compiled from: FiltersStorageImpl.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "", "a", "(Ljava/lang/String;)Ljava/util/List;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class e extends Lambda implements Function1<String, List<? extends String>> {

        /* JADX INFO: renamed from: E1.u$e$a */
        /* JADX INFO: compiled from: FiltersStorageImpl.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lc4/a;", "jsonView", "", "", "a", "(Lc4/a;)Ljava/util/List;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<DeserializedJsonView, List<? extends String>> {

            /* JADX INFO: renamed from: e */
            public static final a f1760e = new a();

            /* JADX INFO: renamed from: E1.u$e$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: FiltersStorageImpl.kt */
            @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "arrayView", "", "a", "(Lc4/a;)Ljava/lang/String;"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C10879a extends Lambda implements Function1<DeserializedJsonView, String> {

                /* JADX INFO: renamed from: e */
                public static final C10879a f1761e = new C10879a();

                public C10879a() {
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
                List listM28211i0;
                Intrinsics3.m34267g(jsonView, "jsonView");
                List listMo13970h = jsonView.mo13970h(C10879a.f1761e);
                if (listMo13970h == null || (listM28211i0 = _Collections.m28211i0(listMo13970h)) == null) {
                    return null;
                }
                return _Collections.m28194Z0(listM28211i0);
            }
        }

        public e() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List<String> invoke(String it) {
            Intrinsics3.m34267g(it, "it");
            return (List) FiltersStorageImpl.this.jsonSerializer.mo13516a(it, a.f1760e);
        }
    }

    /* JADX INFO: renamed from: E1.u$f */
    /* JADX INFO: compiled from: FiltersStorageImpl.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "", "listValue", "a", "(Ljava/util/List;)Ljava/lang/String;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class f extends Lambda implements Function1<List<? extends String>, String> {

        /* JADX INFO: renamed from: E1.u$f$a */
        /* JADX INFO: compiled from: FiltersStorageImpl.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/b;", "jsonView", "Le7/E;", "a", "(Lc4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<SerializedJsonView, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ List<String> f1763e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(List<String> list) {
                super(1);
                this.f1763e = list;
            }

            /* JADX INFO: renamed from: a */
            public final void m2779a(SerializedJsonView jsonView) {
                Intrinsics3.m34267g(jsonView, "jsonView");
                Iterator<T> it = this.f1763e.iterator();
                while (it.hasNext()) {
                    jsonView.mo13999g((String) it.next());
                }
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(SerializedJsonView serializedJsonView) {
                m2779a(serializedJsonView);
                return Unit.f31232a;
            }
        }

        public f() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(List<String> listValue) {
            Intrinsics3.m34267g(listValue, "listValue");
            return FiltersStorageImpl.this.jsonSerializer.mo13519d(new a(listValue));
        }
    }

    /* JADX INFO: renamed from: E1.u$g */
    /* JADX INFO: compiled from: FiltersStorageImpl.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"", "it", "", "Lp1/a;", "a", "(Ljava/lang/String;)Ljava/util/List;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class g extends Lambda implements Function1<String, List<? extends Filter2>> {
        public g() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List<Filter2> invoke(String it) {
            Intrinsics3.m34267g(it, "it");
            return (List) FiltersStorageImpl.this.jsonSerializer.mo13517b(it, new ListDeserializer(Filter2.INSTANCE));
        }
    }

    /* JADX INFO: renamed from: E1.u$h */
    /* JADX INFO: compiled from: FiltersStorageImpl.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"", "it", "", "Lp1/b;", "a", "(Ljava/lang/String;)Ljava/util/List;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class h extends Lambda implements Function1<String, List<? extends FilterMeta>> {
        public h() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List<FilterMeta> invoke(String it) {
            Intrinsics3.m34267g(it, "it");
            return (List) FiltersStorageImpl.this.jsonSerializer.mo13517b(it, new ListDeserializer(FilterMeta.INSTANCE));
        }
    }

    public FiltersStorageImpl(PreferencesAdapter prefsAdapter, JsonSerializer2 jsonSerializer) {
        Intrinsics3.m34267g(prefsAdapter, "prefsAdapter");
        Intrinsics3.m34267g(jsonSerializer, "jsonSerializer");
        this.prefsAdapter = prefsAdapter;
        this.jsonSerializer = jsonSerializer;
    }

    @Override // p042E1.FiltersStorage
    /* JADX INFO: renamed from: A3 */
    public Set<Integer> mo2748A3() {
        return (Set) this.prefsAdapter.mo9381c(StorageKey2.AnnoyanceFilterIdsWithConsentApproved, this.annoyanceFilterIdsWithConsentApproved, new c());
    }

    @Override // p042E1.FiltersStorage
    /* JADX INFO: renamed from: B3 */
    public void mo2749B3(Set<Integer> set) {
        this.prefsAdapter.mo9387i(StorageKey2.AnnoyanceFilterIdsWithConsentApproved, CollectionExtensions.m39815b(set), new d());
    }

    @Override // p042E1.FiltersStorage
    /* JADX INFO: renamed from: C3 */
    public String mo2750C3() {
        return this.prefsAdapter.mo9392n(StorageKey2.AllAllowListRules, this.allAllowListRules);
    }

    @Override // p042E1.FiltersStorage
    /* JADX INFO: renamed from: R1 */
    public void mo2751R1(String str) {
        this.prefsAdapter.mo9388j(StorageKey2.DisabledAllowListRules, str);
    }

    @Override // p042E1.FiltersStorage
    /* JADX INFO: renamed from: a */
    public List<String> mo2752a() {
        return (List) this.prefsAdapter.mo9381c(StorageKey2.AllUserFilterRules, this.allUserRules, new a());
    }

    @Override // p042E1.FiltersStorage
    /* JADX INFO: renamed from: b */
    public List<Filter2> mo2753b() {
        return (List) this.prefsAdapter.mo9381c(StorageKey2.FiltersList, this.list, new g());
    }

    @Override // p042E1.FiltersStorage
    /* JADX INFO: renamed from: c */
    public List<String> mo2754c() {
        return (List) this.prefsAdapter.mo9381c(StorageKey2.DisabledUserFilterRules, this.disabledUserRules, new e());
    }

    @Override // p042E1.FiltersStorage
    /* JADX INFO: renamed from: d */
    public Boolean mo2755d() {
        return this.prefsAdapter.mo9397s(StorageKey2.UserFilterEnabled, this.userFiltersEnabled);
    }

    @Override // p042E1.FiltersStorage
    /* JADX INFO: renamed from: e */
    public List<FilterMeta> mo2756e() {
        return (List) this.prefsAdapter.mo9381c(StorageKey2.FiltersMeta, this.metaList, new h());
    }

    @Override // p042E1.FiltersStorage
    /* JADX INFO: renamed from: f */
    public void mo2757f(List<String> list) {
        this.prefsAdapter.mo9387i(StorageKey2.AllUserFilterRules, CollectionExtensions.m39815b(list), new b());
    }

    @Override // p042E1.FiltersStorage
    /* JADX INFO: renamed from: g */
    public void mo2758g(List<String> list) {
        this.prefsAdapter.mo9387i(StorageKey2.DisabledUserFilterRules, CollectionExtensions.m39815b(list), new f());
    }

    @Override // p042E1.FiltersStorage
    /* JADX INFO: renamed from: h */
    public void mo2759h(Boolean bool) {
        this.prefsAdapter.mo9391m(StorageKey2.UserFilterEnabled, bool);
    }

    @Override // p042E1.FiltersStorage
    /* JADX INFO: renamed from: j */
    public Boolean mo2760j() {
        return this.prefsAdapter.mo9397s(StorageKey2.AllowListEnabled, this.allowListEnabled);
    }

    @Override // p042E1.FiltersStorage
    /* JADX INFO: renamed from: x3 */
    public String mo2761x3() {
        return this.prefsAdapter.mo9392n(StorageKey2.DisabledAllowListRules, this.disabledAllowListRules);
    }

    @Override // p042E1.FiltersStorage
    /* JADX INFO: renamed from: y3 */
    public void mo2762y3(Boolean bool) {
        this.prefsAdapter.mo9391m(StorageKey2.AllowListEnabled, bool);
    }

    @Override // p042E1.FiltersStorage
    /* JADX INFO: renamed from: z3 */
    public void mo2763z3(String str) {
        this.prefsAdapter.mo9388j(StorageKey2.AllAllowListRules, str);
    }
}
