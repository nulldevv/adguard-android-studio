package p401p1;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.core.app.NotificationCompat;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.fasterxml.jackson.core.JsonLocation;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import p036E.FilterEventType;
import p036E.FilterRequestOrigin;
import p036E.FilterRequestType;
import p238a3.JsonSerializer2;
import p303f3.DeserializedJsonView;
import p303f3.SerializedJsonView;
import p332i2.ResourceType;
import p353k3.DatabaseAdapter;
import p353k3.Row2;
import p353k3.RowIterator;
import p363l3.ColumnValue;
import p376m6.Tuples3;
import p376m6.Unit;
import p383n3.UpsertQuery;
import p386n6.Collections5;
import p386n6.Iterables2;
import p386n6.Maps2;
import p386n6._Collections;
import p391o1.StorageKey2;
import p411q1.PersistentFilteringLogData;
import p421r1.FilteringLogTableInfo;
import p423r3.PreferencesAdapter;
import p456u6.EnumEntries;
import p456u6.EnumEntries2;
import p506z6.AutoCloseableJVM;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: p1.d, reason: use source file name */
/* JADX INFO: compiled from: FilteringLogStorageImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ%\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0014\u001a\u00020\u00132\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\rH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u001d\u0010\u0017\u001a\u00020\u00132\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0016¢\u0006\u0004\b\u0017\u0010\u0015J\u000f\u0010\u0018\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u001aR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR:\u0010(\u001a\n\u0012\u0004\u0012\u00020 \u0018\u00010\u001f2\u000e\u0010!\u001a\n\u0012\u0004\u0012\u00020 \u0018\u00010\u001f8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R:\u0010,\u001a\n\u0012\u0004\u0012\u00020)\u0018\u00010\u001f2\u000e\u0010!\u001a\n\u0012\u0004\u0012\u00020)\u0018\u00010\u001f8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b*\u0010#\u001a\u0004\b\"\u0010%\"\u0004\b+\u0010'R:\u00101\u001a\n\u0012\u0004\u0012\u00020-\u0018\u00010\u001f2\u000e\u0010!\u001a\n\u0012\u0004\u0012\u00020-\u0018\u00010\u001f8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b.\u0010#\u001a\u0004\b/\u0010%\"\u0004\b0\u0010'R:\u00105\u001a\n\u0012\u0004\u0012\u000202\u0018\u00010\u001f2\u000e\u0010!\u001a\n\u0012\u0004\u0012\u000202\u0018\u00010\u001f8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b3\u0010#\u001a\u0004\b*\u0010%\"\u0004\b4\u0010'R:\u00107\u001a\n\u0012\u0004\u0012\u000206\u0018\u00010\u001f2\u000e\u0010!\u001a\n\u0012\u0004\u0012\u000206\u0018\u00010\u001f8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010#\u001a\u0004\b.\u0010%\"\u0004\b\u001d\u0010'R:\u00109\u001a\n\u0012\u0004\u0012\u000206\u0018\u00010\u001f2\u000e\u0010!\u001a\n\u0012\u0004\u0012\u000206\u0018\u00010\u001f8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b$\u0010#\u001a\u0004\b3\u0010%\"\u0004\b8\u0010'R.\u0010?\u001a\u0004\u0018\u00010:2\b\u0010!\u001a\u0004\u0018\u00010:8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010;\u001a\u0004\b\u001b\u0010<\"\u0004\b=\u0010>¨\u0006@"}, m19802d2 = {"Lp1/d;", "Lp1/c;", "Lr3/b;", "prefsAdapter", "Lk3/a;", "dbAdapter", "La3/c;", "jsonSerializer", "<init>", "(Lr3/b;Lk3/a;La3/c;)V", "", "limit", TypedValues.Cycle.S_WAVE_OFFSET, "", "Lq1/g;", "j", "(II)Ljava/util/List;", "", "ids", "Lm6/E;", "h", "(Ljava/util/List;)V", "list", "k", "a", "()V", "Lr3/b;", "b", "Lk3/a;", "c", "La3/c;", "", "LE/g;", "value", DateTokenConverter.CONVERTER_KEY, "Ljava/util/Set;", IntegerTokenConverter.CONVERTER_KEY, "()Ljava/util/Set;", "setFilterRequestsTypes", "(Ljava/util/Set;)V", "filterRequestsTypes", "LE/f;", "e", "setFilterRequestsOrigins", "filterRequestsOrigins", "LE/e;", "f", "l", "setFilterEventTypes", "filterEventTypes", "Li2/a;", "g", "setFilterResourceTypes", "filterResourceTypes", "", "filterApps", "setFilterCompanies", "filterCompanies", "", "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", "setShowUniqueUrlsOnly", "(Ljava/lang/Boolean;)V", "showUniqueUrlsOnly", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class FilteringLogStorageImpl implements FilteringLogStorage {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final PreferencesAdapter prefsAdapter;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final DatabaseAdapter dbAdapter;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final JsonSerializer2 jsonSerializer;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public Set<? extends FilterRequestType> filterRequestsTypes;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public Set<? extends FilterRequestOrigin> filterRequestsOrigins;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public Set<? extends FilterEventType> filterEventTypes;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public Set<? extends ResourceType> filterResourceTypes;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public Set<String> filterApps;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public Set<String> filterCompanies;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public Boolean showUniqueUrlsOnly;

    /* JADX INFO: renamed from: p1.d$a */
    /* JADX INFO: compiled from: FilteringLogStorageImpl.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\"\n\u0002\b\u0002\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"", "it", "", "a", "(Ljava/lang/String;)Ljava/util/Set;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class a extends Lambda implements Function1<String, Set<? extends String>> {

        /* JADX INFO: renamed from: p1.d$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: FilteringLogStorageImpl.kt */
        @Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0004\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"Lf3/a;", "arrayView", "", "", "a", "(Lf3/a;)Ljava/util/List;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class C7848a extends Lambda implements Function1<DeserializedJsonView, List<? extends String>> {

            /* JADX INFO: renamed from: e */
            public static final C7848a f19280e = new C7848a();

            /* JADX INFO: renamed from: p1.d$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: FilteringLogStorageImpl.kt */
            @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lf3/a;", "itemView", "", "a", "(Lf3/a;)Ljava/lang/String;"}, m19803k = 3, m19804mv = {1, 9, 0})
            public static final class C7849a extends Lambda implements Function1<DeserializedJsonView, String> {

                /* JADX INFO: renamed from: e */
                public static final C7849a f19281e = new C7849a();

                public C7849a() {
                    super(1);
                }

                @Override // p522kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final String invoke(DeserializedJsonView itemView) {
                    Intrinsics.m19859f(itemView, "itemView");
                    return itemView.mo10211e();
                }
            }

            public C7848a() {
                super(1);
            }

            @Override // p522kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final List<String> invoke(DeserializedJsonView arrayView) {
                Intrinsics.m19859f(arrayView, "arrayView");
                return arrayView.mo10214h(C7849a.f19281e);
            }
        }

        public a() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Set<String> invoke(String it) {
            List listM21920j0;
            Intrinsics.m19859f(it, "it");
            List list = (List) FilteringLogStorageImpl.this.jsonSerializer.mo8707b(it, C7848a.f19280e);
            if (list == null || (listM21920j0 = _Collections.m21920j0(list)) == null) {
                return null;
            }
            return _Collections.m21910d1(listM21920j0);
        }
    }

    /* JADX INFO: renamed from: p1.d$b */
    /* JADX INFO: compiled from: FilteringLogStorageImpl.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"", "", "appSet", "a", "(Ljava/util/Set;)Ljava/lang/String;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class b extends Lambda implements Function1<Set<? extends String>, String> {

        /* JADX INFO: renamed from: p1.d$b$a */
        /* JADX INFO: compiled from: FilteringLogStorageImpl.kt */
        @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lf3/b;", "jsonView", "Lm6/E;", "a", "(Lf3/b;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<SerializedJsonView, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Set<String> f19283e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(Set<String> set) {
                super(1);
                this.f19283e = set;
            }

            /* JADX INFO: renamed from: a */
            public final void m22925a(SerializedJsonView jsonView) {
                Intrinsics.m19859f(jsonView, "jsonView");
                Iterator<T> it = this.f19283e.iterator();
                while (it.hasNext()) {
                    jsonView.mo10238d((String) it.next());
                }
            }

            @Override // p522kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(SerializedJsonView serializedJsonView) {
                m22925a(serializedJsonView);
                return Unit.f18551a;
            }
        }

        public b() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(Set<String> appSet) {
            Intrinsics.m19859f(appSet, "appSet");
            return FilteringLogStorageImpl.this.jsonSerializer.mo8709d(new a(appSet));
        }
    }

    /* JADX INFO: renamed from: p1.d$c */
    /* JADX INFO: compiled from: FilteringLogStorageImpl.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\"\n\u0002\b\u0002\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"", "it", "", "a", "(Ljava/lang/String;)Ljava/util/Set;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class c extends Lambda implements Function1<String, Set<? extends String>> {

        /* JADX INFO: renamed from: p1.d$c$a */
        /* JADX INFO: compiled from: FilteringLogStorageImpl.kt */
        @Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0004\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"Lf3/a;", "arrayView", "", "", "a", "(Lf3/a;)Ljava/util/List;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<DeserializedJsonView, List<? extends String>> {

            /* JADX INFO: renamed from: e */
            public static final a f19285e = new a();

            /* JADX INFO: renamed from: p1.d$c$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: FilteringLogStorageImpl.kt */
            @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lf3/a;", "itemView", "", "a", "(Lf3/a;)Ljava/lang/String;"}, m19803k = 3, m19804mv = {1, 9, 0})
            public static final class C7850a extends Lambda implements Function1<DeserializedJsonView, String> {

                /* JADX INFO: renamed from: e */
                public static final C7850a f19286e = new C7850a();

                public C7850a() {
                    super(1);
                }

                @Override // p522kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final String invoke(DeserializedJsonView itemView) {
                    Intrinsics.m19859f(itemView, "itemView");
                    return itemView.mo10211e();
                }
            }

            public a() {
                super(1);
            }

            @Override // p522kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final List<String> invoke(DeserializedJsonView arrayView) {
                Intrinsics.m19859f(arrayView, "arrayView");
                return arrayView.mo10214h(C7850a.f19286e);
            }
        }

        public c() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Set<String> invoke(String it) {
            List listM21920j0;
            Intrinsics.m19859f(it, "it");
            List list = (List) FilteringLogStorageImpl.this.jsonSerializer.mo8707b(it, a.f19285e);
            if (list == null || (listM21920j0 = _Collections.m21920j0(list)) == null) {
                return null;
            }
            return _Collections.m21910d1(listM21920j0);
        }
    }

    /* JADX INFO: renamed from: p1.d$d */
    /* JADX INFO: compiled from: FilteringLogStorageImpl.kt */
    @Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"", "it", "", "LE/e;", "a", "(Ljava/lang/String;)Ljava/util/Set;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class d extends Lambda implements Function1<String, Set<? extends FilterEventType>> {

        /* JADX INFO: renamed from: p1.d$d$a */
        /* JADX INFO: compiled from: FilteringLogStorageImpl.kt */
        @Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"Lf3/a;", "arrayView", "", "LE/e;", "a", "(Lf3/a;)Ljava/util/List;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<DeserializedJsonView, List<? extends FilterEventType>> {

            /* JADX INFO: renamed from: e */
            public static final a f19288e = new a();

            /* JADX INFO: renamed from: p1.d$d$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: FilteringLogStorageImpl.kt */
            @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lf3/a;", "itemView", "LE/e;", "a", "(Lf3/a;)LE/e;"}, m19803k = 3, m19804mv = {1, 9, 0})
            public static final class C7851a extends Lambda implements Function1<DeserializedJsonView, FilterEventType> {

                /* JADX INFO: renamed from: e */
                public static final C7851a f19289e = new C7851a();

                public C7851a() {
                    super(1);
                }

                @Override // p522kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final FilterEventType invoke(DeserializedJsonView itemView) {
                    Intrinsics.m19859f(itemView, "itemView");
                    return FilterEventType.INSTANCE.m851a(itemView.mo10211e());
                }
            }

            public a() {
                super(1);
            }

            @Override // p522kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final List<FilterEventType> invoke(DeserializedJsonView arrayView) {
                Intrinsics.m19859f(arrayView, "arrayView");
                List listMo10214h = arrayView.mo10214h(C7851a.f19289e);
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
        public final Set<FilterEventType> invoke(String it) {
            Intrinsics.m19859f(it, "it");
            List list = (List) FilteringLogStorageImpl.this.jsonSerializer.mo8707b(it, a.f19288e);
            if (list != null) {
                return _Collections.m21910d1(list);
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: p1.d$e */
    /* JADX INFO: compiled from: FilteringLogStorageImpl.kt */
    @Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"", "it", "", "LE/f;", "a", "(Ljava/lang/String;)Ljava/util/Set;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class e extends Lambda implements Function1<String, Set<? extends FilterRequestOrigin>> {

        /* JADX INFO: renamed from: p1.d$e$a */
        /* JADX INFO: compiled from: FilteringLogStorageImpl.kt */
        @Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"Lf3/a;", "arrayView", "", "LE/f;", "a", "(Lf3/a;)Ljava/util/List;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<DeserializedJsonView, List<? extends FilterRequestOrigin>> {

            /* JADX INFO: renamed from: e */
            public static final a f19291e = new a();

            /* JADX INFO: renamed from: p1.d$e$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: FilteringLogStorageImpl.kt */
            @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lf3/a;", "itemView", "LE/f;", "a", "(Lf3/a;)LE/f;"}, m19803k = 3, m19804mv = {1, 9, 0})
            public static final class C7852a extends Lambda implements Function1<DeserializedJsonView, FilterRequestOrigin> {

                /* JADX INFO: renamed from: e */
                public static final C7852a f19292e = new C7852a();

                public C7852a() {
                    super(1);
                }

                @Override // p522kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final FilterRequestOrigin invoke(DeserializedJsonView itemView) {
                    Intrinsics.m19859f(itemView, "itemView");
                    return FilterRequestOrigin.INSTANCE.m852a(itemView.mo10211e());
                }
            }

            public a() {
                super(1);
            }

            @Override // p522kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final List<FilterRequestOrigin> invoke(DeserializedJsonView arrayView) {
                Intrinsics.m19859f(arrayView, "arrayView");
                List listMo10214h = arrayView.mo10214h(C7852a.f19292e);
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
        public final Set<FilterRequestOrigin> invoke(String it) {
            Intrinsics.m19859f(it, "it");
            List list = (List) FilteringLogStorageImpl.this.jsonSerializer.mo8707b(it, a.f19291e);
            if (list != null) {
                return _Collections.m21910d1(list);
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: p1.d$f */
    /* JADX INFO: compiled from: FilteringLogStorageImpl.kt */
    @Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"", "it", "", "LE/g;", "a", "(Ljava/lang/String;)Ljava/util/Set;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class f extends Lambda implements Function1<String, Set<? extends FilterRequestType>> {

        /* JADX INFO: renamed from: p1.d$f$a */
        /* JADX INFO: compiled from: FilteringLogStorageImpl.kt */
        @Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"Lf3/a;", "arrayView", "", "LE/g;", "a", "(Lf3/a;)Ljava/util/List;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<DeserializedJsonView, List<? extends FilterRequestType>> {

            /* JADX INFO: renamed from: e */
            public static final a f19294e = new a();

            /* JADX INFO: renamed from: p1.d$f$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: FilteringLogStorageImpl.kt */
            @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lf3/a;", "itemView", "LE/g;", "a", "(Lf3/a;)LE/g;"}, m19803k = 3, m19804mv = {1, 9, 0})
            public static final class C7853a extends Lambda implements Function1<DeserializedJsonView, FilterRequestType> {

                /* JADX INFO: renamed from: e */
                public static final C7853a f19295e = new C7853a();

                public C7853a() {
                    super(1);
                }

                @Override // p522kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final FilterRequestType invoke(DeserializedJsonView itemView) {
                    Intrinsics.m19859f(itemView, "itemView");
                    return FilterRequestType.INSTANCE.m853a(itemView.mo10211e());
                }
            }

            public a() {
                super(1);
            }

            @Override // p522kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final List<FilterRequestType> invoke(DeserializedJsonView arrayView) {
                Intrinsics.m19859f(arrayView, "arrayView");
                List listMo10214h = arrayView.mo10214h(C7853a.f19295e);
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
        public final Set<FilterRequestType> invoke(String it) {
            Intrinsics.m19859f(it, "it");
            List list = (List) FilteringLogStorageImpl.this.jsonSerializer.mo8707b(it, a.f19294e);
            if (list != null) {
                return _Collections.m21910d1(list);
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: p1.d$g */
    /* JADX INFO: compiled from: FilteringLogStorageImpl.kt */
    @Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"", "it", "", "Li2/a;", "a", "(Ljava/lang/String;)Ljava/util/Set;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class g extends Lambda implements Function1<String, Set<? extends ResourceType>> {

        /* JADX INFO: renamed from: p1.d$g$a */
        /* JADX INFO: compiled from: FilteringLogStorageImpl.kt */
        @Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"Lf3/a;", "arrayView", "", "Li2/a;", "a", "(Lf3/a;)Ljava/util/List;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<DeserializedJsonView, List<? extends ResourceType>> {

            /* JADX INFO: renamed from: e */
            public static final a f19297e = new a();

            /* JADX INFO: renamed from: p1.d$g$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: FilteringLogStorageImpl.kt */
            @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lf3/a;", "itemView", "Li2/a;", "a", "(Lf3/a;)Li2/a;"}, m19803k = 3, m19804mv = {1, 9, 0})
            public static final class C7854a extends Lambda implements Function1<DeserializedJsonView, ResourceType> {

                /* JADX INFO: renamed from: e */
                public static final C7854a f19298e = new C7854a();

                /* JADX INFO: renamed from: p1.d$g$a$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: FilteringLogStorageImpl.kt */
                @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
                public /* synthetic */ class C7855a {

                    /* JADX INFO: renamed from: a */
                    public static final /* synthetic */ EnumEntries<ResourceType> f19299a = EnumEntries2.m25252a(ResourceType.values());
                }

                public C7854a() {
                    super(1);
                }

                @Override // p522kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final ResourceType invoke(DeserializedJsonView itemView) {
                    ResourceType next;
                    Intrinsics.m19859f(itemView, "itemView");
                    String strMo10211e = itemView.mo10211e();
                    Iterator<ResourceType> it = C7855a.f19299a.iterator();
                    while (it.hasNext()) {
                        next = it.next();
                        if (Intrinsics.m19854a(next.name(), strMo10211e)) {
                            return next;
                        }
                    }
                    next = null;
                    return next;
                }
            }

            public a() {
                super(1);
            }

            @Override // p522kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final List<ResourceType> invoke(DeserializedJsonView arrayView) {
                Intrinsics.m19859f(arrayView, "arrayView");
                return arrayView.mo10214h(C7854a.f19298e);
            }
        }

        public g() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Set<ResourceType> invoke(String it) {
            List listM21920j0;
            Intrinsics.m19859f(it, "it");
            List list = (List) FilteringLogStorageImpl.this.jsonSerializer.mo8707b(it, a.f19297e);
            if (list == null || (listM21920j0 = _Collections.m21920j0(list)) == null) {
                return null;
            }
            return _Collections.m21910d1(listM21920j0);
        }
    }

    public FilteringLogStorageImpl(PreferencesAdapter prefsAdapter, DatabaseAdapter dbAdapter, JsonSerializer2 jsonSerializer) {
        Intrinsics.m19859f(prefsAdapter, "prefsAdapter");
        Intrinsics.m19859f(dbAdapter, "dbAdapter");
        Intrinsics.m19859f(jsonSerializer, "jsonSerializer");
        this.prefsAdapter = prefsAdapter;
        this.dbAdapter = dbAdapter;
        this.jsonSerializer = jsonSerializer;
    }

    @Override // p401p1.FilteringLogStorage
    /* JADX INFO: renamed from: a */
    public void mo22908a() {
        this.dbAdapter.mo19229K0(FilteringLogTableInfo.f20040c, "DELETE FROM filtering_log");
    }

    @Override // p401p1.FilteringLogStorage
    /* JADX INFO: renamed from: b */
    public Boolean mo22909b() {
        return this.prefsAdapter.mo18780a(StorageKey2.ShowUniqueUrlsOnly, this.showUniqueUrlsOnly);
    }

    @Override // p401p1.FilteringLogStorage
    /* JADX INFO: renamed from: c */
    public void mo22910c(Set<String> set) {
        this.prefsAdapter.mo18798s(StorageKey2.FilterApps, set, new b());
    }

    @Override // p401p1.FilteringLogStorage
    /* JADX INFO: renamed from: d */
    public Set<FilterRequestOrigin> mo22911d() {
        return (Set) this.prefsAdapter.mo18794o(StorageKey2.FilterRequestsOrigins, this.filterRequestsOrigins, new e());
    }

    @Override // p401p1.FilteringLogStorage
    /* JADX INFO: renamed from: e */
    public Set<ResourceType> mo22912e() {
        return (Set) this.prefsAdapter.mo18794o(StorageKey2.FilterResourceTypes, this.filterResourceTypes, new g());
    }

    @Override // p401p1.FilteringLogStorage
    /* JADX INFO: renamed from: f */
    public Set<String> mo22913f() {
        return (Set) this.prefsAdapter.mo18794o(StorageKey2.FilterApps, this.filterApps, new a());
    }

    @Override // p401p1.FilteringLogStorage
    /* JADX INFO: renamed from: g */
    public Set<String> mo22914g() {
        return (Set) this.prefsAdapter.mo18794o(StorageKey2.FilterCompanies, this.filterCompanies, new c());
    }

    @Override // p401p1.FilteringLogStorage
    /* JADX INFO: renamed from: h */
    public void mo22915h(List<Long> ids) {
        Intrinsics.m19859f(ids, "ids");
        if (ids.isEmpty()) {
            return;
        }
        Iterator it = _Collections.m21903a0(ids, JsonLocation.MAX_CONTENT_SNIPPET).iterator();
        while (it.hasNext()) {
            String strM21932v0 = _Collections.m21932v0((List) it.next(), ",", null, null, 0, null, null, 62, null);
            this.dbAdapter.mo19229K0(FilteringLogTableInfo.f20040c, "DELETE FROM filtering_log WHERE id IN (" + strM21932v0 + ")");
        }
    }

    @Override // p401p1.FilteringLogStorage
    /* JADX INFO: renamed from: i */
    public Set<FilterRequestType> mo22916i() {
        return (Set) this.prefsAdapter.mo18794o(StorageKey2.FilterRequestsTypes, this.filterRequestsTypes, new f());
    }

    @Override // p401p1.FilteringLogStorage
    /* JADX INFO: renamed from: j */
    public List<PersistentFilteringLogData> mo22917j(int limit, int offset) throws Exception {
        Long lMo19269a;
        String str = "SELECT * FROM filtering_log LIMIT " + limit + " OFFSET " + offset;
        ArrayList arrayList = new ArrayList();
        RowIterator rowIteratorM15359a = this.dbAdapter.mo19230R(FilteringLogTableInfo.f20040c, str).m15359a();
        if (rowIteratorM15359a == null) {
            return Collections5.m22325m();
        }
        try {
            for (Row2 row2 : rowIteratorM15359a) {
                String strMo19272d = row2.mo19272d(NotificationCompat.CATEGORY_EVENT);
                if (strMo19272d != null && (lMo19269a = row2.mo19269a("id")) != null) {
                    long jLongValue = lMo19269a.longValue();
                    PersistentFilteringLogData persistentFilteringLogData = new PersistentFilteringLogData(strMo19272d);
                    persistentFilteringLogData.m23319c(jLongValue);
                    arrayList.add(persistentFilteringLogData);
                }
            }
            Unit unit = Unit.f18551a;
            AutoCloseableJVM.m26383a(rowIteratorM15359a, null);
            return arrayList;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                AutoCloseableJVM.m26383a(rowIteratorM15359a, th);
                throw th2;
            }
        }
    }

    @Override // p401p1.FilteringLogStorage
    /* JADX INFO: renamed from: k */
    public void mo22918k(List<PersistentFilteringLogData> list) {
        Intrinsics.m19859f(list, "list");
        FilteringLogTableInfo filteringLogTableInfo = FilteringLogTableInfo.f20040c;
        ArrayList arrayList = new ArrayList(Iterables2.m22336x(list, 10));
        for (PersistentFilteringLogData persistentFilteringLogData : list) {
            arrayList.add(Maps2.m21989k(Tuples3.m21624a("id", new ColumnValue.Long(persistentFilteringLogData.getId())), Tuples3.m21624a(NotificationCompat.CATEGORY_EVENT, new ColumnValue.StringUtf8(persistentFilteringLogData.getEvent()))));
        }
        this.dbAdapter.mo19232l0(new UpsertQuery(filteringLogTableInfo, _Collections.m21906b1(arrayList)));
    }

    @Override // p401p1.FilteringLogStorage
    /* JADX INFO: renamed from: l */
    public Set<FilterEventType> mo22919l() {
        return (Set) this.prefsAdapter.mo18794o(StorageKey2.FilterEventTypes, this.filterEventTypes, new d());
    }
}
