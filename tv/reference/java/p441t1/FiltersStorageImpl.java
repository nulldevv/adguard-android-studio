package p441t1;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import p003A2.CollectionExtensions;
import p238a3.JsonSerializer2;
import p283d3.ListDeserializer;
import p303f3.DeserializedJsonView;
import p303f3.SerializedJsonView;
import p321h1.Filter2;
import p321h1.FilterMeta;
import p376m6.Unit;
import p386n6._Collections;
import p391o1.StorageKey2;
import p423r3.PreferencesAdapter;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: t1.u, reason: use source file name */
/* JADX INFO: compiled from: FiltersStorageImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\"\n\u0002\u0010\b\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR:\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f2\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\n\u0010\u0011\"\u0004\b\u0012\u0010\u0013R:\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\f2\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\f8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0010\u001a\u0004\b\u0017\u0010\u0011\"\u0004\b\u0018\u0010\u0013R.\u0010\u001f\u001a\u0004\u0018\u00010\u001a2\b\u0010\u000e\u001a\u0004\u0018\u00010\u001a8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u001b\u001a\u0004\b\u0016\u0010\u001c\"\u0004\b\u001d\u0010\u001eR:\u0010\"\u001a\n\u0012\u0004\u0012\u00020 \u0018\u00010\f2\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020 \u0018\u00010\f8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b!\u0010\u0010\u001a\u0004\b\b\u0010\u0011\"\u0004\b!\u0010\u0013R:\u0010%\u001a\n\u0012\u0004\u0012\u00020 \u0018\u00010\f2\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020 \u0018\u00010\f8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b#\u0010\u0010\u001a\u0004\b\u000f\u0010\u0011\"\u0004\b$\u0010\u0013R.\u0010'\u001a\u0004\u0018\u00010\u001a2\b\u0010\u000e\u001a\u0004\u0018\u00010\u001a8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b$\u0010\u001b\u001a\u0004\b#\u0010\u001c\"\u0004\b&\u0010\u001eR.\u0010-\u001a\u0004\u0018\u00010 2\b\u0010\u000e\u001a\u0004\u0018\u00010 8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R.\u00100\u001a\u0004\u0018\u00010 2\b\u0010\u000e\u001a\u0004\u0018\u00010 8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b&\u0010(\u001a\u0004\b.\u0010*\"\u0004\b/\u0010,R:\u00108\u001a\n\u0012\u0004\u0012\u000202\u0018\u0001012\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u000202\u0018\u0001018V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b+\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107¨\u00069"}, m19802d2 = {"Lt1/u;", "Lt1/t;", "Lr3/b;", "prefsAdapter", "La3/c;", "jsonSerializer", "<init>", "(Lr3/b;La3/c;)V", "a", "Lr3/b;", "b", "La3/c;", "", "Lh1/a;", "value", "c", "Ljava/util/List;", "()Ljava/util/List;", "setList", "(Ljava/util/List;)V", "list", "Lh1/b;", DateTokenConverter.CONVERTER_KEY, "e", "setMetaList", "metaList", "", "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", IntegerTokenConverter.CONVERTER_KEY, "(Ljava/lang/Boolean;)V", "userFiltersEnabled", "", "f", "allUserRules", "g", "h", "disabledUserRules", "j", "allowListEnabled", "Ljava/lang/String;", "m", "()Ljava/lang/String;", "k", "(Ljava/lang/String;)V", "allAllowListRules", "r0", "N", "disabledAllowListRules", "", "", "Ljava/util/Set;", "l", "()Ljava/util/Set;", "setAnnoyanceFilterIdsWithConsentApproved", "(Ljava/util/Set;)V", "annoyanceFilterIdsWithConsentApproved", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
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

    /* JADX INFO: renamed from: t1.u$a */
    /* JADX INFO: compiled from: FiltersStorageImpl.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"", "it", "", "a", "(Ljava/lang/String;)Ljava/util/List;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class a extends Lambda implements Function1<String, List<? extends String>> {

        /* JADX INFO: renamed from: t1.u$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: FiltersStorageImpl.kt */
        @Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"Lf3/a;", "jsonView", "", "", "a", "(Lf3/a;)Ljava/util/List;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class C7899a extends Lambda implements Function1<DeserializedJsonView, List<? extends String>> {

            /* JADX INFO: renamed from: e */
            public static final C7899a f20709e = new C7899a();

            /* JADX INFO: renamed from: t1.u$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: FiltersStorageImpl.kt */
            @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lf3/a;", "arrayView", "", "a", "(Lf3/a;)Ljava/lang/String;"}, m19803k = 3, m19804mv = {1, 9, 0})
            public static final class C7900a extends Lambda implements Function1<DeserializedJsonView, String> {

                /* JADX INFO: renamed from: e */
                public static final C7900a f20710e = new C7900a();

                public C7900a() {
                    super(1);
                }

                @Override // p522kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final String invoke(DeserializedJsonView arrayView) {
                    Intrinsics.m19859f(arrayView, "arrayView");
                    return arrayView.mo10211e();
                }
            }

            public C7899a() {
                super(1);
            }

            @Override // p522kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final List<String> invoke(DeserializedJsonView jsonView) {
                List listM21920j0;
                Intrinsics.m19859f(jsonView, "jsonView");
                List listMo10214h = jsonView.mo10214h(C7900a.f20710e);
                if (listMo10214h == null || (listM21920j0 = _Collections.m21920j0(listMo10214h)) == null) {
                    return null;
                }
                return _Collections.m21902Z0(listM21920j0);
            }
        }

        public a() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List<String> invoke(String it) {
            Intrinsics.m19859f(it, "it");
            return (List) FiltersStorageImpl.this.jsonSerializer.mo8707b(it, C7899a.f20709e);
        }
    }

    /* JADX INFO: renamed from: t1.u$b */
    /* JADX INFO: compiled from: FiltersStorageImpl.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"", "", "listValue", "a", "(Ljava/util/List;)Ljava/lang/String;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class b extends Lambda implements Function1<List<? extends String>, String> {

        /* JADX INFO: renamed from: t1.u$b$a */
        /* JADX INFO: compiled from: FiltersStorageImpl.kt */
        @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lf3/b;", "jsonView", "Lm6/E;", "a", "(Lf3/b;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<SerializedJsonView, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ List<String> f20712e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(List<String> list) {
                super(1);
                this.f20712e = list;
            }

            /* JADX INFO: renamed from: a */
            public final void m24622a(SerializedJsonView jsonView) {
                Intrinsics.m19859f(jsonView, "jsonView");
                Iterator<T> it = this.f20712e.iterator();
                while (it.hasNext()) {
                    jsonView.mo10238d((String) it.next());
                }
            }

            @Override // p522kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(SerializedJsonView serializedJsonView) {
                m24622a(serializedJsonView);
                return Unit.f18551a;
            }
        }

        public b() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(List<String> listValue) {
            Intrinsics.m19859f(listValue, "listValue");
            return FiltersStorageImpl.this.jsonSerializer.mo8709d(new a(listValue));
        }
    }

    /* JADX INFO: renamed from: t1.u$c */
    /* JADX INFO: compiled from: FiltersStorageImpl.kt */
    @Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\"\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"", "it", "", "", "a", "(Ljava/lang/String;)Ljava/util/Set;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class c extends Lambda implements Function1<String, Set<? extends Integer>> {

        /* JADX INFO: renamed from: t1.u$c$a */
        /* JADX INFO: compiled from: FiltersStorageImpl.kt */
        @Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"Lf3/a;", "jsonView", "", "", "a", "(Lf3/a;)Ljava/util/Set;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<DeserializedJsonView, Set<? extends Integer>> {

            /* JADX INFO: renamed from: e */
            public static final a f20714e = new a();

            /* JADX INFO: renamed from: t1.u$c$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: FiltersStorageImpl.kt */
            @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lf3/a;", "arrayView", "", "a", "(Lf3/a;)Ljava/lang/Integer;"}, m19803k = 3, m19804mv = {1, 9, 0})
            public static final class C7901a extends Lambda implements Function1<DeserializedJsonView, Integer> {

                /* JADX INFO: renamed from: e */
                public static final C7901a f20715e = new C7901a();

                public C7901a() {
                    super(1);
                }

                @Override // p522kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Integer invoke(DeserializedJsonView arrayView) {
                    Intrinsics.m19859f(arrayView, "arrayView");
                    return arrayView.mo10210d();
                }
            }

            public a() {
                super(1);
            }

            @Override // p522kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Set<Integer> invoke(DeserializedJsonView jsonView) {
                List listM21920j0;
                Intrinsics.m19859f(jsonView, "jsonView");
                List listMo10214h = jsonView.mo10214h(C7901a.f20715e);
                if (listMo10214h == null || (listM21920j0 = _Collections.m21920j0(listMo10214h)) == null) {
                    return null;
                }
                return _Collections.m21910d1(listM21920j0);
            }
        }

        public c() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Set<Integer> invoke(String it) {
            Intrinsics.m19859f(it, "it");
            return (Set) FiltersStorageImpl.this.jsonSerializer.mo8707b(it, a.f20714e);
        }
    }

    /* JADX INFO: renamed from: t1.u$d */
    /* JADX INFO: compiled from: FiltersStorageImpl.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"", "it", "", "a", "(Ljava/lang/String;)Ljava/util/List;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class d extends Lambda implements Function1<String, List<? extends String>> {

        /* JADX INFO: renamed from: t1.u$d$a */
        /* JADX INFO: compiled from: FiltersStorageImpl.kt */
        @Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"Lf3/a;", "jsonView", "", "", "a", "(Lf3/a;)Ljava/util/List;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<DeserializedJsonView, List<? extends String>> {

            /* JADX INFO: renamed from: e */
            public static final a f20717e = new a();

            /* JADX INFO: renamed from: t1.u$d$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: FiltersStorageImpl.kt */
            @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lf3/a;", "arrayView", "", "a", "(Lf3/a;)Ljava/lang/String;"}, m19803k = 3, m19804mv = {1, 9, 0})
            public static final class C7902a extends Lambda implements Function1<DeserializedJsonView, String> {

                /* JADX INFO: renamed from: e */
                public static final C7902a f20718e = new C7902a();

                public C7902a() {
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
                List listM21920j0;
                Intrinsics.m19859f(jsonView, "jsonView");
                List listMo10214h = jsonView.mo10214h(C7902a.f20718e);
                if (listMo10214h == null || (listM21920j0 = _Collections.m21920j0(listMo10214h)) == null) {
                    return null;
                }
                return _Collections.m21902Z0(listM21920j0);
            }
        }

        public d() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List<String> invoke(String it) {
            Intrinsics.m19859f(it, "it");
            return (List) FiltersStorageImpl.this.jsonSerializer.mo8707b(it, a.f20717e);
        }
    }

    /* JADX INFO: renamed from: t1.u$e */
    /* JADX INFO: compiled from: FiltersStorageImpl.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"", "", "listValue", "a", "(Ljava/util/List;)Ljava/lang/String;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class e extends Lambda implements Function1<List<? extends String>, String> {

        /* JADX INFO: renamed from: t1.u$e$a */
        /* JADX INFO: compiled from: FiltersStorageImpl.kt */
        @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lf3/b;", "jsonView", "Lm6/E;", "a", "(Lf3/b;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<SerializedJsonView, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ List<String> f20720e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(List<String> list) {
                super(1);
                this.f20720e = list;
            }

            /* JADX INFO: renamed from: a */
            public final void m24630a(SerializedJsonView jsonView) {
                Intrinsics.m19859f(jsonView, "jsonView");
                Iterator<T> it = this.f20720e.iterator();
                while (it.hasNext()) {
                    jsonView.mo10238d((String) it.next());
                }
            }

            @Override // p522kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(SerializedJsonView serializedJsonView) {
                m24630a(serializedJsonView);
                return Unit.f18551a;
            }
        }

        public e() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(List<String> listValue) {
            Intrinsics.m19859f(listValue, "listValue");
            return FiltersStorageImpl.this.jsonSerializer.mo8709d(new a(listValue));
        }
    }

    /* JADX INFO: renamed from: t1.u$f */
    /* JADX INFO: compiled from: FiltersStorageImpl.kt */
    @Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"", "it", "", "Lh1/a;", "a", "(Ljava/lang/String;)Ljava/util/List;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class f extends Lambda implements Function1<String, List<? extends Filter2>> {
        public f() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List<Filter2> invoke(String it) {
            Intrinsics.m19859f(it, "it");
            return (List) FiltersStorageImpl.this.jsonSerializer.mo8706a(it, new ListDeserializer(Filter2.INSTANCE));
        }
    }

    /* JADX INFO: renamed from: t1.u$g */
    /* JADX INFO: compiled from: FiltersStorageImpl.kt */
    @Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"", "it", "", "Lh1/b;", "a", "(Ljava/lang/String;)Ljava/util/List;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class g extends Lambda implements Function1<String, List<? extends FilterMeta>> {
        public g() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List<FilterMeta> invoke(String it) {
            Intrinsics.m19859f(it, "it");
            return (List) FiltersStorageImpl.this.jsonSerializer.mo8706a(it, new ListDeserializer(FilterMeta.INSTANCE));
        }
    }

    public FiltersStorageImpl(PreferencesAdapter prefsAdapter, JsonSerializer2 jsonSerializer) {
        Intrinsics.m19859f(prefsAdapter, "prefsAdapter");
        Intrinsics.m19859f(jsonSerializer, "jsonSerializer");
        this.prefsAdapter = prefsAdapter;
        this.jsonSerializer = jsonSerializer;
    }

    @Override // p441t1.FiltersStorage
    /* JADX INFO: renamed from: N */
    public void mo24602N(String str) {
        this.prefsAdapter.mo18797r(StorageKey2.DisabledAllowListRules, str);
    }

    @Override // p441t1.FiltersStorage
    /* JADX INFO: renamed from: a */
    public List<String> mo24603a() {
        return (List) this.prefsAdapter.mo18794o(StorageKey2.AllUserFilterRules, this.allUserRules, new a());
    }

    @Override // p441t1.FiltersStorage
    /* JADX INFO: renamed from: b */
    public List<Filter2> mo24604b() {
        return (List) this.prefsAdapter.mo18794o(StorageKey2.FiltersList, this.list, new f());
    }

    @Override // p441t1.FiltersStorage
    /* JADX INFO: renamed from: c */
    public List<String> mo24605c() {
        return (List) this.prefsAdapter.mo18794o(StorageKey2.DisabledUserFilterRules, this.disabledUserRules, new d());
    }

    @Override // p441t1.FiltersStorage
    /* JADX INFO: renamed from: d */
    public Boolean mo24606d() {
        return this.prefsAdapter.mo18780a(StorageKey2.UserFilterEnabled, this.userFiltersEnabled);
    }

    @Override // p441t1.FiltersStorage
    /* JADX INFO: renamed from: e */
    public List<FilterMeta> mo24607e() {
        return (List) this.prefsAdapter.mo18794o(StorageKey2.FiltersMeta, this.metaList, new g());
    }

    @Override // p441t1.FiltersStorage
    /* JADX INFO: renamed from: f */
    public void mo24608f(List<String> list) {
        this.prefsAdapter.mo18798s(StorageKey2.AllUserFilterRules, CollectionExtensions.m86b(list), new b());
    }

    @Override // p441t1.FiltersStorage
    /* JADX INFO: renamed from: g */
    public Boolean mo24609g() {
        return this.prefsAdapter.mo18780a(StorageKey2.AllowListEnabled, this.allowListEnabled);
    }

    @Override // p441t1.FiltersStorage
    /* JADX INFO: renamed from: h */
    public void mo24610h(List<String> list) {
        this.prefsAdapter.mo18798s(StorageKey2.DisabledUserFilterRules, CollectionExtensions.m86b(list), new e());
    }

    @Override // p441t1.FiltersStorage
    /* JADX INFO: renamed from: i */
    public void mo24611i(Boolean bool) {
        this.prefsAdapter.mo18796q(StorageKey2.UserFilterEnabled, bool);
    }

    @Override // p441t1.FiltersStorage
    /* JADX INFO: renamed from: j */
    public void mo24612j(Boolean bool) {
        this.prefsAdapter.mo18796q(StorageKey2.AllowListEnabled, bool);
    }

    @Override // p441t1.FiltersStorage
    /* JADX INFO: renamed from: k */
    public void mo24613k(String str) {
        this.prefsAdapter.mo18797r(StorageKey2.AllAllowListRules, str);
    }

    @Override // p441t1.FiltersStorage
    /* JADX INFO: renamed from: l */
    public Set<Integer> mo24614l() {
        return (Set) this.prefsAdapter.mo18794o(StorageKey2.AnnoyanceFilterIdsWithConsentApproved, this.annoyanceFilterIdsWithConsentApproved, new c());
    }

    @Override // p441t1.FiltersStorage
    /* JADX INFO: renamed from: m */
    public String mo24615m() {
        return this.prefsAdapter.mo18782c(StorageKey2.AllAllowListRules, this.allAllowListRules);
    }

    @Override // p441t1.FiltersStorage
    /* JADX INFO: renamed from: r0 */
    public String mo24616r0() {
        return this.prefsAdapter.mo18782c(StorageKey2.DisabledAllowListRules, this.disabledAllowListRules);
    }
}
