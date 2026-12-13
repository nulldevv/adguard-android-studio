package p042E1;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.util.Iterator;
import java.util.List;
import p234X3.JsonSerializer2;
import p265a4.ListDeserializer;
import p291c4.DeserializedJsonView;
import p291c4.SerializedJsonView;
import p323e7.Unit;
import p334f7._Collections;
import p427o1.DnsFilterMeta;
import p430o4.PreferencesAdapter;
import p438p1.Filter2;
import p528x3.CollectionExtensions;
import p546z1.StorageKey2;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: E1.j, reason: use source file name */
/* JADX INFO: compiled from: DnsFiltersStorageImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR:\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f2\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\n\u0010\u0011\"\u0004\b\u0012\u0010\u0013R:\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\f2\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\f8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0010\u001a\u0004\b\u0017\u0010\u0011\"\u0004\b\u0018\u0010\u0013R.\u0010\u001f\u001a\u0004\u0018\u00010\u001a2\b\u0010\u000e\u001a\u0004\u0018\u00010\u001a8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u001b\u001a\u0004\b\u0016\u0010\u001c\"\u0004\b\u001d\u0010\u001eR:\u0010\"\u001a\n\u0012\u0004\u0012\u00020 \u0018\u00010\f2\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020 \u0018\u00010\f8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b!\u0010\u0010\u001a\u0004\b\b\u0010\u0011\"\u0004\b!\u0010\u0013R:\u0010$\u001a\n\u0012\u0004\u0012\u00020 \u0018\u00010\f2\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020 \u0018\u00010\f8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b#\u0010\u0010\u001a\u0004\b\u000f\u0010\u0011\"\u0004\b#\u0010\u0013¨\u0006%"}, m34209d2 = {"LE1/j;", "LE1/i;", "Lo4/b;", "prefsAdapter", "LX3/c;", "jsonSerializer", "<init>", "(Lo4/b;LX3/c;)V", "a", "Lo4/b;", "b", "LX3/c;", "", "Lp1/a;", "value", "c", "Ljava/util/List;", "()Ljava/util/List;", "setList", "(Ljava/util/List;)V", "list", "Lo1/a;", DateTokenConverter.CONVERTER_KEY, "e", "setMetaList", "metaList", "", "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", "h", "(Ljava/lang/Boolean;)V", "userFiltersEnabled", "", "f", "allUserRules", "g", "disabledUserRules", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class DnsFiltersStorageImpl implements DnsFiltersStorage {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final PreferencesAdapter prefsAdapter;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final JsonSerializer2 jsonSerializer;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public List<? extends Filter2> list;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public List<DnsFilterMeta> metaList;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public Boolean userFiltersEnabled;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public List<String> allUserRules;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public List<String> disabledUserRules;

    /* JADX INFO: renamed from: E1.j$a */
    /* JADX INFO: compiled from: DnsFiltersStorageImpl.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "", "a", "(Ljava/lang/String;)Ljava/util/List;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class a extends Lambda implements Function1<String, List<? extends String>> {

        /* JADX INFO: renamed from: E1.j$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: DnsFiltersStorageImpl.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lc4/a;", "view", "", "", "a", "(Lc4/a;)Ljava/util/List;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C10869a extends Lambda implements Function1<DeserializedJsonView, List<? extends String>> {

            /* JADX INFO: renamed from: e */
            public static final C10869a f1611e = new C10869a();

            /* JADX INFO: renamed from: E1.j$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: DnsFiltersStorageImpl.kt */
            @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "array", "", "a", "(Lc4/a;)Ljava/lang/String;"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C10870a extends Lambda implements Function1<DeserializedJsonView, String> {

                /* JADX INFO: renamed from: e */
                public static final C10870a f1612e = new C10870a();

                public C10870a() {
                    super(1);
                }

                @Override // p568kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final String invoke(DeserializedJsonView array) {
                    Intrinsics3.m34267g(array, "array");
                    return array.mo13967e();
                }
            }

            public C10869a() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final List<String> invoke(DeserializedJsonView view) {
                Intrinsics3.m34267g(view, "view");
                List listMo13970h = view.mo13970h(C10870a.f1612e);
                if (listMo13970h != null) {
                    return _Collections.m28211i0(listMo13970h);
                }
                return null;
            }
        }

        public a() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List<String> invoke(String it) {
            Intrinsics3.m34267g(it, "it");
            return (List) DnsFiltersStorageImpl.this.jsonSerializer.mo13516a(it, C10869a.f1611e);
        }
    }

    /* JADX INFO: renamed from: E1.j$b */
    /* JADX INFO: compiled from: DnsFiltersStorageImpl.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "", "rules", "a", "(Ljava/util/List;)Ljava/lang/String;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class b extends Lambda implements Function1<List<? extends String>, String> {

        /* JADX INFO: renamed from: E1.j$b$a */
        /* JADX INFO: compiled from: DnsFiltersStorageImpl.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/b;", "jsonView", "Le7/E;", "a", "(Lc4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<SerializedJsonView, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ List<String> f1614e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(List<String> list) {
                super(1);
                this.f1614e = list;
            }

            /* JADX INFO: renamed from: a */
            public final void m2562a(SerializedJsonView jsonView) {
                Intrinsics3.m34267g(jsonView, "jsonView");
                Iterator<T> it = this.f1614e.iterator();
                while (it.hasNext()) {
                    jsonView.mo13999g((String) it.next());
                }
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(SerializedJsonView serializedJsonView) {
                m2562a(serializedJsonView);
                return Unit.f31232a;
            }
        }

        public b() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(List<String> rules) {
            Intrinsics3.m34267g(rules, "rules");
            return DnsFiltersStorageImpl.this.jsonSerializer.mo13519d(new a(rules));
        }
    }

    /* JADX INFO: renamed from: E1.j$c */
    /* JADX INFO: compiled from: DnsFiltersStorageImpl.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "", "a", "(Ljava/lang/String;)Ljava/util/List;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class c extends Lambda implements Function1<String, List<? extends String>> {

        /* JADX INFO: renamed from: E1.j$c$a */
        /* JADX INFO: compiled from: DnsFiltersStorageImpl.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lc4/a;", "view", "", "", "a", "(Lc4/a;)Ljava/util/List;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<DeserializedJsonView, List<? extends String>> {

            /* JADX INFO: renamed from: e */
            public static final a f1616e = new a();

            /* JADX INFO: renamed from: E1.j$c$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: DnsFiltersStorageImpl.kt */
            @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "array", "", "a", "(Lc4/a;)Ljava/lang/String;"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C10871a extends Lambda implements Function1<DeserializedJsonView, String> {

                /* JADX INFO: renamed from: e */
                public static final C10871a f1617e = new C10871a();

                public C10871a() {
                    super(1);
                }

                @Override // p568kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final String invoke(DeserializedJsonView array) {
                    Intrinsics3.m34267g(array, "array");
                    return array.mo13967e();
                }
            }

            public a() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final List<String> invoke(DeserializedJsonView view) {
                Intrinsics3.m34267g(view, "view");
                List listMo13970h = view.mo13970h(C10871a.f1617e);
                if (listMo13970h != null) {
                    return _Collections.m28211i0(listMo13970h);
                }
                return null;
            }
        }

        public c() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List<String> invoke(String it) {
            Intrinsics3.m34267g(it, "it");
            return (List) DnsFiltersStorageImpl.this.jsonSerializer.mo13516a(it, a.f1616e);
        }
    }

    /* JADX INFO: renamed from: E1.j$d */
    /* JADX INFO: compiled from: DnsFiltersStorageImpl.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "", "rules", "a", "(Ljava/util/List;)Ljava/lang/String;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class d extends Lambda implements Function1<List<? extends String>, String> {

        /* JADX INFO: renamed from: E1.j$d$a */
        /* JADX INFO: compiled from: DnsFiltersStorageImpl.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/b;", "jsonView", "Le7/E;", "a", "(Lc4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<SerializedJsonView, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ List<String> f1619e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(List<String> list) {
                super(1);
                this.f1619e = list;
            }

            /* JADX INFO: renamed from: a */
            public final void m2567a(SerializedJsonView jsonView) {
                Intrinsics3.m34267g(jsonView, "jsonView");
                Iterator<T> it = this.f1619e.iterator();
                while (it.hasNext()) {
                    jsonView.mo13999g((String) it.next());
                }
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(SerializedJsonView serializedJsonView) {
                m2567a(serializedJsonView);
                return Unit.f31232a;
            }
        }

        public d() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(List<String> rules) {
            Intrinsics3.m34267g(rules, "rules");
            return DnsFiltersStorageImpl.this.jsonSerializer.mo13519d(new a(rules));
        }
    }

    /* JADX INFO: renamed from: E1.j$e */
    /* JADX INFO: compiled from: DnsFiltersStorageImpl.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"", "it", "", "Lp1/a;", "a", "(Ljava/lang/String;)Ljava/util/List;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class e extends Lambda implements Function1<String, List<? extends Filter2>> {
        public e() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List<Filter2> invoke(String it) {
            Intrinsics3.m34267g(it, "it");
            return (List) DnsFiltersStorageImpl.this.jsonSerializer.mo13517b(it, new ListDeserializer(Filter2.INSTANCE));
        }
    }

    /* JADX INFO: renamed from: E1.j$f */
    /* JADX INFO: compiled from: DnsFiltersStorageImpl.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"", "it", "", "Lo1/a;", "a", "(Ljava/lang/String;)Ljava/util/List;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class f extends Lambda implements Function1<String, List<? extends DnsFilterMeta>> {
        public f() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List<DnsFilterMeta> invoke(String it) {
            Intrinsics3.m34267g(it, "it");
            return (List) DnsFiltersStorageImpl.this.jsonSerializer.mo13517b(it, new ListDeserializer(DnsFilterMeta.INSTANCE));
        }
    }

    public DnsFiltersStorageImpl(PreferencesAdapter prefsAdapter, JsonSerializer2 jsonSerializer) {
        Intrinsics3.m34267g(prefsAdapter, "prefsAdapter");
        Intrinsics3.m34267g(jsonSerializer, "jsonSerializer");
        this.prefsAdapter = prefsAdapter;
        this.jsonSerializer = jsonSerializer;
    }

    @Override // p042E1.DnsFiltersStorage
    /* JADX INFO: renamed from: a */
    public List<String> mo2549a() {
        return (List) this.prefsAdapter.mo9381c(StorageKey2.DnsUserRules, this.allUserRules, new a());
    }

    @Override // p042E1.DnsFiltersStorage
    /* JADX INFO: renamed from: b */
    public List<Filter2> mo2550b() {
        return (List) this.prefsAdapter.mo9381c(StorageKey2.DnsFiltersList, this.list, new e());
    }

    @Override // p042E1.DnsFiltersStorage
    /* JADX INFO: renamed from: c */
    public List<String> mo2551c() {
        return (List) this.prefsAdapter.mo9381c(StorageKey2.DisabledDnsUserRules, this.disabledUserRules, new c());
    }

    @Override // p042E1.DnsFiltersStorage
    /* JADX INFO: renamed from: d */
    public Boolean mo2552d() {
        return this.prefsAdapter.mo9397s(StorageKey2.DnsUserFilterEnabled, this.userFiltersEnabled);
    }

    @Override // p042E1.DnsFiltersStorage
    /* JADX INFO: renamed from: e */
    public List<DnsFilterMeta> mo2553e() {
        return (List) this.prefsAdapter.mo9381c(StorageKey2.DnsFiltersMeta, this.metaList, new f());
    }

    @Override // p042E1.DnsFiltersStorage
    /* JADX INFO: renamed from: f */
    public void mo2554f(List<String> list) {
        this.prefsAdapter.mo9387i(StorageKey2.DnsUserRules, CollectionExtensions.m39815b(list), new b());
    }

    @Override // p042E1.DnsFiltersStorage
    /* JADX INFO: renamed from: g */
    public void mo2555g(List<String> list) {
        this.prefsAdapter.mo9387i(StorageKey2.DisabledDnsUserRules, CollectionExtensions.m39815b(list), new d());
    }

    @Override // p042E1.DnsFiltersStorage
    /* JADX INFO: renamed from: h */
    public void mo2556h(Boolean bool) {
        this.prefsAdapter.mo9391m(StorageKey2.DnsUserFilterEnabled, bool);
    }
}
