package p441t1;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.Iterator;
import java.util.List;
import p003A2.CollectionExtensions;
import p238a3.JsonSerializer2;
import p283d3.ListDeserializer;
import p303f3.DeserializedJsonView;
import p303f3.SerializedJsonView;
import p311g1.DnsFilterMeta;
import p321h1.Filter2;
import p376m6.Unit;
import p386n6._Collections;
import p391o1.StorageKey2;
import p423r3.PreferencesAdapter;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: t1.j, reason: use source file name */
/* JADX INFO: compiled from: DnsFiltersStorageImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR:\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f2\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\n\u0010\u0011\"\u0004\b\u0012\u0010\u0013R:\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\f2\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\f8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0010\u001a\u0004\b\u0017\u0010\u0011\"\u0004\b\u0018\u0010\u0013R.\u0010\u001f\u001a\u0004\u0018\u00010\u001a2\b\u0010\u000e\u001a\u0004\u0018\u00010\u001a8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u001b\u001a\u0004\b\u0016\u0010\u001c\"\u0004\b\u001d\u0010\u001eR:\u0010\"\u001a\n\u0012\u0004\u0012\u00020 \u0018\u00010\f2\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020 \u0018\u00010\f8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b!\u0010\u0010\u001a\u0004\b\b\u0010\u0011\"\u0004\b!\u0010\u0013R:\u0010%\u001a\n\u0012\u0004\u0012\u00020 \u0018\u00010\f2\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020 \u0018\u00010\f8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b#\u0010\u0010\u001a\u0004\b\u000f\u0010\u0011\"\u0004\b$\u0010\u0013¨\u0006&"}, m19802d2 = {"Lt1/j;", "Lt1/i;", "Lr3/b;", "prefsAdapter", "La3/c;", "jsonSerializer", "<init>", "(Lr3/b;La3/c;)V", "a", "Lr3/b;", "b", "La3/c;", "", "Lh1/a;", "value", "c", "Ljava/util/List;", "()Ljava/util/List;", "setList", "(Ljava/util/List;)V", "list", "Lg1/a;", DateTokenConverter.CONVERTER_KEY, "e", "setMetaList", "metaList", "", "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", IntegerTokenConverter.CONVERTER_KEY, "(Ljava/lang/Boolean;)V", "userFiltersEnabled", "", "f", "allUserRules", "g", "h", "disabledUserRules", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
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

    /* JADX INFO: renamed from: t1.j$a */
    /* JADX INFO: compiled from: DnsFiltersStorageImpl.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"", "it", "", "a", "(Ljava/lang/String;)Ljava/util/List;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class a extends Lambda implements Function1<String, List<? extends String>> {

        /* JADX INFO: renamed from: t1.j$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: DnsFiltersStorageImpl.kt */
        @Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"Lf3/a;", "view", "", "", "a", "(Lf3/a;)Ljava/util/List;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class C7892a extends Lambda implements Function1<DeserializedJsonView, List<? extends String>> {

            /* JADX INFO: renamed from: e */
            public static final C7892a f20582e = new C7892a();

            /* JADX INFO: renamed from: t1.j$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: DnsFiltersStorageImpl.kt */
            @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lf3/a;", "array", "", "a", "(Lf3/a;)Ljava/lang/String;"}, m19803k = 3, m19804mv = {1, 9, 0})
            public static final class C7893a extends Lambda implements Function1<DeserializedJsonView, String> {

                /* JADX INFO: renamed from: e */
                public static final C7893a f20583e = new C7893a();

                public C7893a() {
                    super(1);
                }

                @Override // p522kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final String invoke(DeserializedJsonView array) {
                    Intrinsics.m19859f(array, "array");
                    return array.mo10211e();
                }
            }

            public C7892a() {
                super(1);
            }

            @Override // p522kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final List<String> invoke(DeserializedJsonView view) {
                Intrinsics.m19859f(view, "view");
                List listMo10214h = view.mo10214h(C7893a.f20583e);
                if (listMo10214h != null) {
                    return _Collections.m21920j0(listMo10214h);
                }
                return null;
            }
        }

        public a() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List<String> invoke(String it) {
            Intrinsics.m19859f(it, "it");
            return (List) DnsFiltersStorageImpl.this.jsonSerializer.mo8707b(it, C7892a.f20582e);
        }
    }

    /* JADX INFO: renamed from: t1.j$b */
    /* JADX INFO: compiled from: DnsFiltersStorageImpl.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"", "", "rules", "a", "(Ljava/util/List;)Ljava/lang/String;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class b extends Lambda implements Function1<List<? extends String>, String> {

        /* JADX INFO: renamed from: t1.j$b$a */
        /* JADX INFO: compiled from: DnsFiltersStorageImpl.kt */
        @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lf3/b;", "jsonView", "Lm6/E;", "a", "(Lf3/b;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<SerializedJsonView, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ List<String> f20585e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(List<String> list) {
                super(1);
                this.f20585e = list;
            }

            /* JADX INFO: renamed from: a */
            public final void m24490a(SerializedJsonView jsonView) {
                Intrinsics.m19859f(jsonView, "jsonView");
                Iterator<T> it = this.f20585e.iterator();
                while (it.hasNext()) {
                    jsonView.mo10238d((String) it.next());
                }
            }

            @Override // p522kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(SerializedJsonView serializedJsonView) {
                m24490a(serializedJsonView);
                return Unit.f18551a;
            }
        }

        public b() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(List<String> rules) {
            Intrinsics.m19859f(rules, "rules");
            return DnsFiltersStorageImpl.this.jsonSerializer.mo8709d(new a(rules));
        }
    }

    /* JADX INFO: renamed from: t1.j$c */
    /* JADX INFO: compiled from: DnsFiltersStorageImpl.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"", "it", "", "a", "(Ljava/lang/String;)Ljava/util/List;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class c extends Lambda implements Function1<String, List<? extends String>> {

        /* JADX INFO: renamed from: t1.j$c$a */
        /* JADX INFO: compiled from: DnsFiltersStorageImpl.kt */
        @Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"Lf3/a;", "view", "", "", "a", "(Lf3/a;)Ljava/util/List;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<DeserializedJsonView, List<? extends String>> {

            /* JADX INFO: renamed from: e */
            public static final a f20587e = new a();

            /* JADX INFO: renamed from: t1.j$c$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: DnsFiltersStorageImpl.kt */
            @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lf3/a;", "array", "", "a", "(Lf3/a;)Ljava/lang/String;"}, m19803k = 3, m19804mv = {1, 9, 0})
            public static final class C7894a extends Lambda implements Function1<DeserializedJsonView, String> {

                /* JADX INFO: renamed from: e */
                public static final C7894a f20588e = new C7894a();

                public C7894a() {
                    super(1);
                }

                @Override // p522kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final String invoke(DeserializedJsonView array) {
                    Intrinsics.m19859f(array, "array");
                    return array.mo10211e();
                }
            }

            public a() {
                super(1);
            }

            @Override // p522kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final List<String> invoke(DeserializedJsonView view) {
                Intrinsics.m19859f(view, "view");
                List listMo10214h = view.mo10214h(C7894a.f20588e);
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
            return (List) DnsFiltersStorageImpl.this.jsonSerializer.mo8707b(it, a.f20587e);
        }
    }

    /* JADX INFO: renamed from: t1.j$d */
    /* JADX INFO: compiled from: DnsFiltersStorageImpl.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"", "", "rules", "a", "(Ljava/util/List;)Ljava/lang/String;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class d extends Lambda implements Function1<List<? extends String>, String> {

        /* JADX INFO: renamed from: t1.j$d$a */
        /* JADX INFO: compiled from: DnsFiltersStorageImpl.kt */
        @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lf3/b;", "jsonView", "Lm6/E;", "a", "(Lf3/b;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<SerializedJsonView, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ List<String> f20590e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(List<String> list) {
                super(1);
                this.f20590e = list;
            }

            /* JADX INFO: renamed from: a */
            public final void m24495a(SerializedJsonView jsonView) {
                Intrinsics.m19859f(jsonView, "jsonView");
                Iterator<T> it = this.f20590e.iterator();
                while (it.hasNext()) {
                    jsonView.mo10238d((String) it.next());
                }
            }

            @Override // p522kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(SerializedJsonView serializedJsonView) {
                m24495a(serializedJsonView);
                return Unit.f18551a;
            }
        }

        public d() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(List<String> rules) {
            Intrinsics.m19859f(rules, "rules");
            return DnsFiltersStorageImpl.this.jsonSerializer.mo8709d(new a(rules));
        }
    }

    /* JADX INFO: renamed from: t1.j$e */
    /* JADX INFO: compiled from: DnsFiltersStorageImpl.kt */
    @Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"", "it", "", "Lh1/a;", "a", "(Ljava/lang/String;)Ljava/util/List;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class e extends Lambda implements Function1<String, List<? extends Filter2>> {
        public e() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List<Filter2> invoke(String it) {
            Intrinsics.m19859f(it, "it");
            return (List) DnsFiltersStorageImpl.this.jsonSerializer.mo8706a(it, new ListDeserializer(Filter2.INSTANCE));
        }
    }

    /* JADX INFO: renamed from: t1.j$f */
    /* JADX INFO: compiled from: DnsFiltersStorageImpl.kt */
    @Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"", "it", "", "Lg1/a;", "a", "(Ljava/lang/String;)Ljava/util/List;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class f extends Lambda implements Function1<String, List<? extends DnsFilterMeta>> {
        public f() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List<DnsFilterMeta> invoke(String it) {
            Intrinsics.m19859f(it, "it");
            return (List) DnsFiltersStorageImpl.this.jsonSerializer.mo8706a(it, new ListDeserializer(DnsFilterMeta.INSTANCE));
        }
    }

    public DnsFiltersStorageImpl(PreferencesAdapter prefsAdapter, JsonSerializer2 jsonSerializer) {
        Intrinsics.m19859f(prefsAdapter, "prefsAdapter");
        Intrinsics.m19859f(jsonSerializer, "jsonSerializer");
        this.prefsAdapter = prefsAdapter;
        this.jsonSerializer = jsonSerializer;
    }

    @Override // p441t1.DnsFiltersStorage
    /* JADX INFO: renamed from: a */
    public List<String> mo24477a() {
        return (List) this.prefsAdapter.mo18794o(StorageKey2.DnsUserRules, this.allUserRules, new a());
    }

    @Override // p441t1.DnsFiltersStorage
    /* JADX INFO: renamed from: b */
    public List<Filter2> mo24478b() {
        return (List) this.prefsAdapter.mo18794o(StorageKey2.DnsFiltersList, this.list, new e());
    }

    @Override // p441t1.DnsFiltersStorage
    /* JADX INFO: renamed from: c */
    public List<String> mo24479c() {
        return (List) this.prefsAdapter.mo18794o(StorageKey2.DisabledDnsUserRules, this.disabledUserRules, new c());
    }

    @Override // p441t1.DnsFiltersStorage
    /* JADX INFO: renamed from: d */
    public Boolean mo24480d() {
        return this.prefsAdapter.mo18780a(StorageKey2.DnsUserFilterEnabled, this.userFiltersEnabled);
    }

    @Override // p441t1.DnsFiltersStorage
    /* JADX INFO: renamed from: e */
    public List<DnsFilterMeta> mo24481e() {
        return (List) this.prefsAdapter.mo18794o(StorageKey2.DnsFiltersMeta, this.metaList, new f());
    }

    @Override // p441t1.DnsFiltersStorage
    /* JADX INFO: renamed from: f */
    public void mo24482f(List<String> list) {
        this.prefsAdapter.mo18798s(StorageKey2.DnsUserRules, CollectionExtensions.m86b(list), new b());
    }

    @Override // p441t1.DnsFiltersStorage
    /* JADX INFO: renamed from: h */
    public void mo24483h(List<String> list) {
        this.prefsAdapter.mo18798s(StorageKey2.DisabledDnsUserRules, CollectionExtensions.m86b(list), new d());
    }

    @Override // p441t1.DnsFiltersStorage
    /* JADX INFO: renamed from: i */
    public void mo24484i(Boolean bool) {
        this.prefsAdapter.mo18796q(StorageKey2.DnsUserFilterEnabled, bool);
    }
}
