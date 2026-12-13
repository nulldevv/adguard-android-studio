package p002A1;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.core.app.NotificationCompat;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.fasterxml.jackson.core.JsonLocation;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import p012B1.PersistentFilteringLogData;
import p022C1.FilteringLogTableInfo;
import p060G.FilterEventType;
import p060G.FilterRequestOrigin;
import p060G.FilterRequestType;
import p234X3.JsonSerializer2;
import p291c4.DeserializedJsonView;
import p291c4.SerializedJsonView;
import p308d3.ResourceType;
import p323e7.Tuples3;
import p323e7.Unit;
import p334f7.Collections4;
import p334f7.Iterables2;
import p334f7.Maps2;
import p334f7._Collections;
import p353h4.DatabaseAdapter;
import p353h4.Row2;
import p353h4.RowIterator;
import p364i4.ColumnValue;
import p386k4.UpsertQuery;
import p411m7.EnumEntries;
import p411m7.EnumEntries2;
import p430o4.PreferencesAdapter;
import p466r7.AutoCloseableJVM;
import p546z1.StorageKey2;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.functions.Function2;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: A1.d, reason: use source file name */
/* JADX INFO: compiled from: FilteringLogStorageImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ%\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0014\u001a\u00020\u00132\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\rH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u001d\u0010\u0017\u001a\u00020\u00132\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0016¢\u0006\u0004\b\u0017\u0010\u0015J\u000f\u0010\u0018\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR:\u0010)\u001a\n\u0012\u0004\u0012\u00020!\u0018\u00010 2\u000e\u0010\"\u001a\n\u0012\u0004\u0012\u00020!\u0018\u00010 8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R:\u0010.\u001a\n\u0012\u0004\u0012\u00020*\u0018\u00010 2\u000e\u0010\"\u001a\n\u0012\u0004\u0012\u00020*\u0018\u00010 8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b+\u0010$\u001a\u0004\b,\u0010&\"\u0004\b-\u0010(R:\u00103\u001a\n\u0012\u0004\u0012\u00020/\u0018\u00010 2\u000e\u0010\"\u001a\n\u0012\u0004\u0012\u00020/\u0018\u00010 8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b0\u0010$\u001a\u0004\b1\u0010&\"\u0004\b2\u0010(R:\u00108\u001a\n\u0012\u0004\u0012\u000204\u0018\u00010 2\u000e\u0010\"\u001a\n\u0012\u0004\u0012\u000204\u0018\u00010 8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b5\u0010$\u001a\u0004\b6\u0010&\"\u0004\b7\u0010(R:\u0010=\u001a\n\u0012\u0004\u0012\u000209\u0018\u00010 2\u000e\u0010\"\u001a\n\u0012\u0004\u0012\u000209\u0018\u00010 8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b:\u0010$\u001a\u0004\b;\u0010&\"\u0004\b<\u0010(R:\u0010A\u001a\n\u0012\u0004\u0012\u000209\u0018\u00010 2\u000e\u0010\"\u001a\n\u0012\u0004\u0012\u000209\u0018\u00010 8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b>\u0010$\u001a\u0004\b?\u0010&\"\u0004\b@\u0010(R.\u0010I\u001a\u0004\u0018\u00010B2\b\u0010\"\u001a\u0004\u0018\u00010B8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\bC\u0010D\u001a\u0004\bE\u0010F\"\u0004\bG\u0010H¨\u0006J"}, m34209d2 = {"LA1/d;", "LA1/c;", "Lo4/b;", "prefsAdapter", "Lh4/a;", "dbAdapter", "LX3/c;", "jsonSerializer", "<init>", "(Lo4/b;Lh4/a;LX3/c;)V", "", "limit", TypedValues.Cycle.S_WAVE_OFFSET, "", "LB1/g;", "X2", "(II)Ljava/util/List;", "", "ids", "Le7/E;", "V2", "(Ljava/util/List;)V", "list", "Y2", "L1", "()V", "a", "Lo4/b;", "b", "Lh4/a;", "c", "LX3/c;", "", "LG/g;", "value", DateTokenConverter.CONVERTER_KEY, "Ljava/util/Set;", "W2", "()Ljava/util/Set;", "a3", "(Ljava/util/Set;)V", "filterRequestsTypes", "LG/f;", "e", "T2", "Z2", "filterRequestsOrigins", "LG/e;", "f", "S2", "O2", "filterEventTypes", "Ld3/a;", "g", "R0", "e2", "filterResourceTypes", "", "h", "U0", "D", "filterApps", IntegerTokenConverter.CONVERTER_KEY, "K1", "c2", "filterCompanies", "", "j", "Ljava/lang/Boolean;", "z", "()Ljava/lang/Boolean;", "U2", "(Ljava/lang/Boolean;)V", "showUniqueUrlsOnly", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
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

    /* JADX INFO: renamed from: A1.d$a */
    /* JADX INFO: compiled from: FilteringLogStorageImpl.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\"\n\u0002\b\u0002\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "", "a", "(Ljava/lang/String;)Ljava/util/Set;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class a extends Lambda implements Function1<String, Set<? extends String>> {

        /* JADX INFO: renamed from: A1.d$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: FilteringLogStorageImpl.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0004\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lc4/a;", "arrayView", "", "", "a", "(Lc4/a;)Ljava/util/List;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C10819a extends Lambda implements Function1<DeserializedJsonView, List<? extends String>> {

            /* JADX INFO: renamed from: e */
            public static final C10819a f74e = new C10819a();

            /* JADX INFO: renamed from: A1.d$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: FilteringLogStorageImpl.kt */
            @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "itemView", "", "a", "(Lc4/a;)Ljava/lang/String;"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C10820a extends Lambda implements Function1<DeserializedJsonView, String> {

                /* JADX INFO: renamed from: e */
                public static final C10820a f75e = new C10820a();

                public C10820a() {
                    super(1);
                }

                @Override // p568kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final String invoke(DeserializedJsonView itemView) {
                    Intrinsics3.m34267g(itemView, "itemView");
                    return itemView.mo13967e();
                }
            }

            public C10819a() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final List<String> invoke(DeserializedJsonView arrayView) {
                Intrinsics3.m34267g(arrayView, "arrayView");
                return arrayView.mo13970h(C10820a.f75e);
            }
        }

        public a() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Set<String> invoke(String it) {
            List listM28211i0;
            Intrinsics3.m34267g(it, "it");
            List list = (List) FilteringLogStorageImpl.this.jsonSerializer.mo13516a(it, C10819a.f74e);
            if (list == null || (listM28211i0 = _Collections.m28211i0(list)) == null) {
                return null;
            }
            return _Collections.m28202d1(listM28211i0);
        }
    }

    /* JADX INFO: renamed from: A1.d$b */
    /* JADX INFO: compiled from: FilteringLogStorageImpl.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "", "appSet", "a", "(Ljava/util/Set;)Ljava/lang/String;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class b extends Lambda implements Function1<Set<? extends String>, String> {

        /* JADX INFO: renamed from: A1.d$b$a */
        /* JADX INFO: compiled from: FilteringLogStorageImpl.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/b;", "jsonView", "Le7/E;", "a", "(Lc4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<SerializedJsonView, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Set<String> f77e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(Set<String> set) {
                super(1);
                this.f77e = set;
            }

            /* JADX INFO: renamed from: a */
            public final void m55a(SerializedJsonView jsonView) {
                Intrinsics3.m34267g(jsonView, "jsonView");
                Iterator<T> it = this.f77e.iterator();
                while (it.hasNext()) {
                    jsonView.mo13999g((String) it.next());
                }
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(SerializedJsonView serializedJsonView) {
                m55a(serializedJsonView);
                return Unit.f31232a;
            }
        }

        public b() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(Set<String> appSet) {
            Intrinsics3.m34267g(appSet, "appSet");
            return FilteringLogStorageImpl.this.jsonSerializer.mo13519d(new a(appSet));
        }
    }

    /* JADX INFO: renamed from: A1.d$c */
    /* JADX INFO: compiled from: FilteringLogStorageImpl.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\"\n\u0002\b\u0002\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "", "a", "(Ljava/lang/String;)Ljava/util/Set;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class c extends Lambda implements Function1<String, Set<? extends String>> {

        /* JADX INFO: renamed from: A1.d$c$a */
        /* JADX INFO: compiled from: FilteringLogStorageImpl.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0004\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lc4/a;", "arrayView", "", "", "a", "(Lc4/a;)Ljava/util/List;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<DeserializedJsonView, List<? extends String>> {

            /* JADX INFO: renamed from: e */
            public static final a f79e = new a();

            /* JADX INFO: renamed from: A1.d$c$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: FilteringLogStorageImpl.kt */
            @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "itemView", "", "a", "(Lc4/a;)Ljava/lang/String;"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C10821a extends Lambda implements Function1<DeserializedJsonView, String> {

                /* JADX INFO: renamed from: e */
                public static final C10821a f80e = new C10821a();

                public C10821a() {
                    super(1);
                }

                @Override // p568kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final String invoke(DeserializedJsonView itemView) {
                    Intrinsics3.m34267g(itemView, "itemView");
                    return itemView.mo13967e();
                }
            }

            public a() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final List<String> invoke(DeserializedJsonView arrayView) {
                Intrinsics3.m34267g(arrayView, "arrayView");
                return arrayView.mo13970h(C10821a.f80e);
            }
        }

        public c() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Set<String> invoke(String it) {
            List listM28211i0;
            Intrinsics3.m34267g(it, "it");
            List list = (List) FilteringLogStorageImpl.this.jsonSerializer.mo13516a(it, a.f79e);
            if (list == null || (listM28211i0 = _Collections.m28211i0(list)) == null) {
                return null;
            }
            return _Collections.m28202d1(listM28211i0);
        }
    }

    /* JADX INFO: renamed from: A1.d$d */
    /* JADX INFO: compiled from: FilteringLogStorageImpl.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "", "companySet", "a", "(Ljava/util/Set;)Ljava/lang/String;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class d extends Lambda implements Function1<Set<? extends String>, String> {

        /* JADX INFO: renamed from: A1.d$d$a */
        /* JADX INFO: compiled from: FilteringLogStorageImpl.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/b;", "jsonView", "Le7/E;", "a", "(Lc4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<SerializedJsonView, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Set<String> f82e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(Set<String> set) {
                super(1);
                this.f82e = set;
            }

            /* JADX INFO: renamed from: a */
            public final void m60a(SerializedJsonView jsonView) {
                Intrinsics3.m34267g(jsonView, "jsonView");
                Iterator<T> it = this.f82e.iterator();
                while (it.hasNext()) {
                    jsonView.mo13999g((String) it.next());
                }
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(SerializedJsonView serializedJsonView) {
                m60a(serializedJsonView);
                return Unit.f31232a;
            }
        }

        public d() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(Set<String> companySet) {
            Intrinsics3.m34267g(companySet, "companySet");
            return FilteringLogStorageImpl.this.jsonSerializer.mo13519d(new a(companySet));
        }
    }

    /* JADX INFO: renamed from: A1.d$e */
    /* JADX INFO: compiled from: FilteringLogStorageImpl.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"", "it", "", "LG/e;", "a", "(Ljava/lang/String;)Ljava/util/Set;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class e extends Lambda implements Function1<String, Set<? extends FilterEventType>> {

        /* JADX INFO: renamed from: A1.d$e$a */
        /* JADX INFO: compiled from: FilteringLogStorageImpl.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lc4/a;", "arrayView", "", "LG/e;", "a", "(Lc4/a;)Ljava/util/List;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<DeserializedJsonView, List<? extends FilterEventType>> {

            /* JADX INFO: renamed from: e */
            public static final a f84e = new a();

            /* JADX INFO: renamed from: A1.d$e$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: FilteringLogStorageImpl.kt */
            @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "itemView", "LG/e;", "a", "(Lc4/a;)LG/e;"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C10822a extends Lambda implements Function1<DeserializedJsonView, FilterEventType> {

                /* JADX INFO: renamed from: e */
                public static final C10822a f85e = new C10822a();

                public C10822a() {
                    super(1);
                }

                @Override // p568kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final FilterEventType invoke(DeserializedJsonView itemView) {
                    Intrinsics3.m34267g(itemView, "itemView");
                    return FilterEventType.INSTANCE.m3346a(itemView.mo13967e());
                }
            }

            public a() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final List<FilterEventType> invoke(DeserializedJsonView arrayView) {
                Intrinsics3.m34267g(arrayView, "arrayView");
                List listMo13970h = arrayView.mo13970h(C10822a.f85e);
                if (listMo13970h != null) {
                    return _Collections.m28211i0(listMo13970h);
                }
                return null;
            }
        }

        public e() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Set<FilterEventType> invoke(String it) {
            Intrinsics3.m34267g(it, "it");
            List list = (List) FilteringLogStorageImpl.this.jsonSerializer.mo13516a(it, a.f84e);
            if (list != null) {
                return _Collections.m28202d1(list);
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: A1.d$f */
    /* JADX INFO: compiled from: FilteringLogStorageImpl.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"", "LG/e;", "eventSet", "", "a", "(Ljava/util/Set;)Ljava/lang/String;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class f extends Lambda implements Function1<Set<? extends FilterEventType>, String> {

        /* JADX INFO: renamed from: A1.d$f$a */
        /* JADX INFO: compiled from: FilteringLogStorageImpl.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/b;", "jsonView", "Le7/E;", "a", "(Lc4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<SerializedJsonView, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Set<FilterEventType> f87e;

            /* JADX INFO: renamed from: A1.d$f$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: FilteringLogStorageImpl.kt */
            @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"Lc4/b;", "v", "LG/e;", "item", "Le7/E;", "a", "(Lc4/b;LG/e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C10823a extends Lambda implements Function2<SerializedJsonView, FilterEventType, Unit> {

                /* JADX INFO: renamed from: e */
                public static final C10823a f88e = new C10823a();

                public C10823a() {
                    super(2);
                }

                /* JADX INFO: renamed from: a */
                public final void m66a(SerializedJsonView v10, FilterEventType item) {
                    Intrinsics3.m34267g(v10, "v");
                    Intrinsics3.m34267g(item, "item");
                    v10.mo13999g(item.toJsonString());
                }

                @Override // p568kotlin.jvm.functions.Function2
                /* JADX INFO: renamed from: invoke */
                public /* bridge */ /* synthetic */ Unit mo40893invoke(SerializedJsonView serializedJsonView, FilterEventType filterEventType) {
                    m66a(serializedJsonView, filterEventType);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(Set<? extends FilterEventType> set) {
                super(1);
                this.f87e = set;
            }

            /* JADX INFO: renamed from: a */
            public final void m65a(SerializedJsonView jsonView) {
                Intrinsics3.m34267g(jsonView, "jsonView");
                jsonView.mo13996d(this.f87e, C10823a.f88e);
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(SerializedJsonView serializedJsonView) {
                m65a(serializedJsonView);
                return Unit.f31232a;
            }
        }

        public f() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(Set<? extends FilterEventType> eventSet) {
            Intrinsics3.m34267g(eventSet, "eventSet");
            return FilteringLogStorageImpl.this.jsonSerializer.mo13519d(new a(eventSet));
        }
    }

    /* JADX INFO: renamed from: A1.d$g */
    /* JADX INFO: compiled from: FilteringLogStorageImpl.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"", "it", "", "LG/f;", "a", "(Ljava/lang/String;)Ljava/util/Set;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class g extends Lambda implements Function1<String, Set<? extends FilterRequestOrigin>> {

        /* JADX INFO: renamed from: A1.d$g$a */
        /* JADX INFO: compiled from: FilteringLogStorageImpl.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lc4/a;", "arrayView", "", "LG/f;", "a", "(Lc4/a;)Ljava/util/List;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<DeserializedJsonView, List<? extends FilterRequestOrigin>> {

            /* JADX INFO: renamed from: e */
            public static final a f90e = new a();

            /* JADX INFO: renamed from: A1.d$g$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: FilteringLogStorageImpl.kt */
            @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "itemView", "LG/f;", "a", "(Lc4/a;)LG/f;"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C10824a extends Lambda implements Function1<DeserializedJsonView, FilterRequestOrigin> {

                /* JADX INFO: renamed from: e */
                public static final C10824a f91e = new C10824a();

                public C10824a() {
                    super(1);
                }

                @Override // p568kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final FilterRequestOrigin invoke(DeserializedJsonView itemView) {
                    Intrinsics3.m34267g(itemView, "itemView");
                    return FilterRequestOrigin.INSTANCE.m3347a(itemView.mo13967e());
                }
            }

            public a() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final List<FilterRequestOrigin> invoke(DeserializedJsonView arrayView) {
                Intrinsics3.m34267g(arrayView, "arrayView");
                List listMo13970h = arrayView.mo13970h(C10824a.f91e);
                if (listMo13970h != null) {
                    return _Collections.m28211i0(listMo13970h);
                }
                return null;
            }
        }

        public g() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Set<FilterRequestOrigin> invoke(String it) {
            Intrinsics3.m34267g(it, "it");
            List list = (List) FilteringLogStorageImpl.this.jsonSerializer.mo13516a(it, a.f90e);
            if (list != null) {
                return _Collections.m28202d1(list);
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: A1.d$h */
    /* JADX INFO: compiled from: FilteringLogStorageImpl.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"", "LG/f;", "originSet", "", "a", "(Ljava/util/Set;)Ljava/lang/String;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class h extends Lambda implements Function1<Set<? extends FilterRequestOrigin>, String> {

        /* JADX INFO: renamed from: A1.d$h$a */
        /* JADX INFO: compiled from: FilteringLogStorageImpl.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/b;", "jsonView", "Le7/E;", "a", "(Lc4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<SerializedJsonView, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Set<FilterRequestOrigin> f93e;

            /* JADX INFO: renamed from: A1.d$h$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: FilteringLogStorageImpl.kt */
            @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"Lc4/b;", "v", "LG/f;", "item", "Le7/E;", "a", "(Lc4/b;LG/f;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C10825a extends Lambda implements Function2<SerializedJsonView, FilterRequestOrigin, Unit> {

                /* JADX INFO: renamed from: e */
                public static final C10825a f94e = new C10825a();

                public C10825a() {
                    super(2);
                }

                /* JADX INFO: renamed from: a */
                public final void m72a(SerializedJsonView v10, FilterRequestOrigin item) {
                    Intrinsics3.m34267g(v10, "v");
                    Intrinsics3.m34267g(item, "item");
                    v10.mo13999g(item.toJsonString());
                }

                @Override // p568kotlin.jvm.functions.Function2
                /* JADX INFO: renamed from: invoke */
                public /* bridge */ /* synthetic */ Unit mo40893invoke(SerializedJsonView serializedJsonView, FilterRequestOrigin filterRequestOrigin) {
                    m72a(serializedJsonView, filterRequestOrigin);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(Set<? extends FilterRequestOrigin> set) {
                super(1);
                this.f93e = set;
            }

            /* JADX INFO: renamed from: a */
            public final void m71a(SerializedJsonView jsonView) {
                Intrinsics3.m34267g(jsonView, "jsonView");
                jsonView.mo13996d(this.f93e, C10825a.f94e);
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(SerializedJsonView serializedJsonView) {
                m71a(serializedJsonView);
                return Unit.f31232a;
            }
        }

        public h() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(Set<? extends FilterRequestOrigin> originSet) {
            Intrinsics3.m34267g(originSet, "originSet");
            return FilteringLogStorageImpl.this.jsonSerializer.mo13519d(new a(originSet));
        }
    }

    /* JADX INFO: renamed from: A1.d$i */
    /* JADX INFO: compiled from: FilteringLogStorageImpl.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"", "it", "", "LG/g;", "a", "(Ljava/lang/String;)Ljava/util/Set;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class i extends Lambda implements Function1<String, Set<? extends FilterRequestType>> {

        /* JADX INFO: renamed from: A1.d$i$a */
        /* JADX INFO: compiled from: FilteringLogStorageImpl.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lc4/a;", "arrayView", "", "LG/g;", "a", "(Lc4/a;)Ljava/util/List;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<DeserializedJsonView, List<? extends FilterRequestType>> {

            /* JADX INFO: renamed from: e */
            public static final a f96e = new a();

            /* JADX INFO: renamed from: A1.d$i$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: FilteringLogStorageImpl.kt */
            @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "itemView", "LG/g;", "a", "(Lc4/a;)LG/g;"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C10826a extends Lambda implements Function1<DeserializedJsonView, FilterRequestType> {

                /* JADX INFO: renamed from: e */
                public static final C10826a f97e = new C10826a();

                public C10826a() {
                    super(1);
                }

                @Override // p568kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final FilterRequestType invoke(DeserializedJsonView itemView) {
                    Intrinsics3.m34267g(itemView, "itemView");
                    return FilterRequestType.INSTANCE.m3348a(itemView.mo13967e());
                }
            }

            public a() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final List<FilterRequestType> invoke(DeserializedJsonView arrayView) {
                Intrinsics3.m34267g(arrayView, "arrayView");
                List listMo13970h = arrayView.mo13970h(C10826a.f97e);
                if (listMo13970h != null) {
                    return _Collections.m28211i0(listMo13970h);
                }
                return null;
            }
        }

        public i() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Set<FilterRequestType> invoke(String it) {
            Intrinsics3.m34267g(it, "it");
            List list = (List) FilteringLogStorageImpl.this.jsonSerializer.mo13516a(it, a.f96e);
            if (list != null) {
                return _Collections.m28202d1(list);
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: A1.d$j */
    /* JADX INFO: compiled from: FilteringLogStorageImpl.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"", "LG/g;", "typeSet", "", "a", "(Ljava/util/Set;)Ljava/lang/String;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class j extends Lambda implements Function1<Set<? extends FilterRequestType>, String> {

        /* JADX INFO: renamed from: A1.d$j$a */
        /* JADX INFO: compiled from: FilteringLogStorageImpl.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/b;", "jsonView", "Le7/E;", "a", "(Lc4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<SerializedJsonView, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Set<FilterRequestType> f99e;

            /* JADX INFO: renamed from: A1.d$j$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: FilteringLogStorageImpl.kt */
            @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"Lc4/b;", "v", "LG/g;", "item", "Le7/E;", "a", "(Lc4/b;LG/g;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C10827a extends Lambda implements Function2<SerializedJsonView, FilterRequestType, Unit> {

                /* JADX INFO: renamed from: e */
                public static final C10827a f100e = new C10827a();

                public C10827a() {
                    super(2);
                }

                /* JADX INFO: renamed from: a */
                public final void m78a(SerializedJsonView v10, FilterRequestType item) {
                    Intrinsics3.m34267g(v10, "v");
                    Intrinsics3.m34267g(item, "item");
                    v10.mo13999g(item.toJsonString());
                }

                @Override // p568kotlin.jvm.functions.Function2
                /* JADX INFO: renamed from: invoke */
                public /* bridge */ /* synthetic */ Unit mo40893invoke(SerializedJsonView serializedJsonView, FilterRequestType filterRequestType) {
                    m78a(serializedJsonView, filterRequestType);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(Set<? extends FilterRequestType> set) {
                super(1);
                this.f99e = set;
            }

            /* JADX INFO: renamed from: a */
            public final void m77a(SerializedJsonView jsonView) {
                Intrinsics3.m34267g(jsonView, "jsonView");
                jsonView.mo13996d(this.f99e, C10827a.f100e);
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(SerializedJsonView serializedJsonView) {
                m77a(serializedJsonView);
                return Unit.f31232a;
            }
        }

        public j() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(Set<? extends FilterRequestType> typeSet) {
            Intrinsics3.m34267g(typeSet, "typeSet");
            return FilteringLogStorageImpl.this.jsonSerializer.mo13519d(new a(typeSet));
        }
    }

    /* JADX INFO: renamed from: A1.d$k */
    /* JADX INFO: compiled from: FilteringLogStorageImpl.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"", "it", "", "Ld3/a;", "a", "(Ljava/lang/String;)Ljava/util/Set;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class k extends Lambda implements Function1<String, Set<? extends ResourceType>> {

        /* JADX INFO: renamed from: A1.d$k$a */
        /* JADX INFO: compiled from: FilteringLogStorageImpl.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lc4/a;", "arrayView", "", "Ld3/a;", "a", "(Lc4/a;)Ljava/util/List;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<DeserializedJsonView, List<? extends ResourceType>> {

            /* JADX INFO: renamed from: e */
            public static final a f102e = new a();

            /* JADX INFO: renamed from: A1.d$k$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: FilteringLogStorageImpl.kt */
            @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "itemView", "Ld3/a;", "a", "(Lc4/a;)Ld3/a;"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C10828a extends Lambda implements Function1<DeserializedJsonView, ResourceType> {

                /* JADX INFO: renamed from: e */
                public static final C10828a f103e = new C10828a();

                /* JADX INFO: renamed from: A1.d$k$a$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: FilteringLogStorageImpl.kt */
                @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
                public /* synthetic */ class C10829a {

                    /* JADX INFO: renamed from: a */
                    public static final /* synthetic */ EnumEntries<ResourceType> f104a = EnumEntries2.m35125a(ResourceType.values());
                }

                public C10828a() {
                    super(1);
                }

                @Override // p568kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final ResourceType invoke(DeserializedJsonView itemView) {
                    ResourceType next;
                    Intrinsics3.m34267g(itemView, "itemView");
                    String strMo13967e = itemView.mo13967e();
                    Iterator<ResourceType> it = C10829a.f104a.iterator();
                    while (it.hasNext()) {
                        next = it.next();
                        if (Intrinsics3.m34262b(next.name(), strMo13967e)) {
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

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final List<ResourceType> invoke(DeserializedJsonView arrayView) {
                Intrinsics3.m34267g(arrayView, "arrayView");
                return arrayView.mo13970h(C10828a.f103e);
            }
        }

        public k() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Set<ResourceType> invoke(String it) {
            List listM28211i0;
            Intrinsics3.m34267g(it, "it");
            List list = (List) FilteringLogStorageImpl.this.jsonSerializer.mo13516a(it, a.f102e);
            if (list == null || (listM28211i0 = _Collections.m28211i0(list)) == null) {
                return null;
            }
            return _Collections.m28202d1(listM28211i0);
        }
    }

    /* JADX INFO: renamed from: A1.d$l */
    /* JADX INFO: compiled from: FilteringLogStorageImpl.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"", "Ld3/a;", "typeSet", "", "a", "(Ljava/util/Set;)Ljava/lang/String;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class l extends Lambda implements Function1<Set<? extends ResourceType>, String> {

        /* JADX INFO: renamed from: A1.d$l$a */
        /* JADX INFO: compiled from: FilteringLogStorageImpl.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/b;", "jsonView", "Le7/E;", "a", "(Lc4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<SerializedJsonView, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Set<ResourceType> f106e;

            /* JADX INFO: renamed from: A1.d$l$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: FilteringLogStorageImpl.kt */
            @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"Lc4/b;", "v", "Ld3/a;", "item", "Le7/E;", "a", "(Lc4/b;Ld3/a;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C10830a extends Lambda implements Function2<SerializedJsonView, ResourceType, Unit> {

                /* JADX INFO: renamed from: e */
                public static final C10830a f107e = new C10830a();

                public C10830a() {
                    super(2);
                }

                /* JADX INFO: renamed from: a */
                public final void m84a(SerializedJsonView v10, ResourceType item) {
                    Intrinsics3.m34267g(v10, "v");
                    Intrinsics3.m34267g(item, "item");
                    v10.mo13999g(item.name());
                }

                @Override // p568kotlin.jvm.functions.Function2
                /* JADX INFO: renamed from: invoke */
                public /* bridge */ /* synthetic */ Unit mo40893invoke(SerializedJsonView serializedJsonView, ResourceType resourceType) {
                    m84a(serializedJsonView, resourceType);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(Set<? extends ResourceType> set) {
                super(1);
                this.f106e = set;
            }

            /* JADX INFO: renamed from: a */
            public final void m83a(SerializedJsonView jsonView) {
                Intrinsics3.m34267g(jsonView, "jsonView");
                jsonView.mo13996d(this.f106e, C10830a.f107e);
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(SerializedJsonView serializedJsonView) {
                m83a(serializedJsonView);
                return Unit.f31232a;
            }
        }

        public l() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(Set<? extends ResourceType> typeSet) {
            Intrinsics3.m34267g(typeSet, "typeSet");
            return FilteringLogStorageImpl.this.jsonSerializer.mo13519d(new a(typeSet));
        }
    }

    public FilteringLogStorageImpl(PreferencesAdapter prefsAdapter, DatabaseAdapter dbAdapter, JsonSerializer2 jsonSerializer) {
        Intrinsics3.m34267g(prefsAdapter, "prefsAdapter");
        Intrinsics3.m34267g(dbAdapter, "dbAdapter");
        Intrinsics3.m34267g(jsonSerializer, "jsonSerializer");
        this.prefsAdapter = prefsAdapter;
        this.dbAdapter = dbAdapter;
        this.jsonSerializer = jsonSerializer;
    }

    @Override // p002A1.FilteringLogStorage
    /* JADX INFO: renamed from: D */
    public void mo32D(Set<String> set) {
        this.prefsAdapter.mo9387i(StorageKey2.FilterApps, set, new b());
    }

    @Override // p002A1.FilteringLogStorage
    /* JADX INFO: renamed from: K1 */
    public Set<String> mo33K1() {
        return (Set) this.prefsAdapter.mo9381c(StorageKey2.FilterCompanies, this.filterCompanies, new c());
    }

    @Override // p002A1.FilteringLogStorage
    /* JADX INFO: renamed from: L1 */
    public void mo34L1() {
        this.dbAdapter.mo657u0(FilteringLogTableInfo.f680c, "DELETE FROM filtering_log");
    }

    @Override // p002A1.FilteringLogStorage
    /* JADX INFO: renamed from: O2 */
    public void mo35O2(Set<? extends FilterEventType> set) {
        this.prefsAdapter.mo9387i(StorageKey2.FilterEventTypes, set, new f());
    }

    @Override // p002A1.FilteringLogStorage
    /* JADX INFO: renamed from: R0 */
    public Set<ResourceType> mo36R0() {
        return (Set) this.prefsAdapter.mo9381c(StorageKey2.FilterResourceTypes, this.filterResourceTypes, new k());
    }

    @Override // p002A1.FilteringLogStorage
    /* JADX INFO: renamed from: S2 */
    public Set<FilterEventType> mo37S2() {
        return (Set) this.prefsAdapter.mo9381c(StorageKey2.FilterEventTypes, this.filterEventTypes, new e());
    }

    @Override // p002A1.FilteringLogStorage
    /* JADX INFO: renamed from: T2 */
    public Set<FilterRequestOrigin> mo38T2() {
        return (Set) this.prefsAdapter.mo9381c(StorageKey2.FilterRequestsOrigins, this.filterRequestsOrigins, new g());
    }

    @Override // p002A1.FilteringLogStorage
    /* JADX INFO: renamed from: U0 */
    public Set<String> mo39U0() {
        return (Set) this.prefsAdapter.mo9381c(StorageKey2.FilterApps, this.filterApps, new a());
    }

    @Override // p002A1.FilteringLogStorage
    /* JADX INFO: renamed from: U2 */
    public void mo40U2(Boolean bool) {
        this.prefsAdapter.mo9391m(StorageKey2.ShowUniqueUrlsOnly, bool);
    }

    @Override // p002A1.FilteringLogStorage
    /* JADX INFO: renamed from: V2 */
    public void mo41V2(List<Long> ids) {
        Intrinsics3.m34267g(ids, "ids");
        if (ids.isEmpty()) {
            return;
        }
        Iterator it = _Collections.m28195a0(ids, JsonLocation.MAX_CONTENT_SNIPPET).iterator();
        while (it.hasNext()) {
            String strM28223u0 = _Collections.m28223u0((List) it.next(), ",", null, null, 0, null, null, 62, null);
            this.dbAdapter.mo657u0(FilteringLogTableInfo.f680c, "DELETE FROM filtering_log WHERE id IN (" + strM28223u0 + ")");
        }
    }

    @Override // p002A1.FilteringLogStorage
    /* JADX INFO: renamed from: W2 */
    public Set<FilterRequestType> mo42W2() {
        return (Set) this.prefsAdapter.mo9381c(StorageKey2.FilterRequestsTypes, this.filterRequestsTypes, new i());
    }

    @Override // p002A1.FilteringLogStorage
    /* JADX INFO: renamed from: X2 */
    public List<PersistentFilteringLogData> mo43X2(int limit, int offset) throws Exception {
        Long lMo29549a;
        String str = "SELECT * FROM filtering_log LIMIT " + limit + " OFFSET " + offset;
        ArrayList arrayList = new ArrayList();
        RowIterator rowIteratorM27612a = this.dbAdapter.mo635A(FilteringLogTableInfo.f680c, str).m27612a();
        if (rowIteratorM27612a == null) {
            return Collections4.m28624m();
        }
        try {
            for (Row2 row2 : rowIteratorM27612a) {
                String strMo29552d = row2.mo29552d(NotificationCompat.CATEGORY_EVENT);
                if (strMo29552d != null && (lMo29549a = row2.mo29549a("id")) != null) {
                    long jLongValue = lMo29549a.longValue();
                    PersistentFilteringLogData persistentFilteringLogData = new PersistentFilteringLogData(strMo29552d);
                    persistentFilteringLogData.m663c(jLongValue);
                    arrayList.add(persistentFilteringLogData);
                }
            }
            Unit unit = Unit.f31232a;
            AutoCloseableJVM.m37778a(rowIteratorM27612a, null);
            return arrayList;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                AutoCloseableJVM.m37778a(rowIteratorM27612a, th);
                throw th2;
            }
        }
    }

    @Override // p002A1.FilteringLogStorage
    /* JADX INFO: renamed from: Y2 */
    public void mo44Y2(List<PersistentFilteringLogData> list) {
        Intrinsics3.m34267g(list, "list");
        FilteringLogTableInfo filteringLogTableInfo = FilteringLogTableInfo.f680c;
        ArrayList arrayList = new ArrayList(Iterables2.m28635x(list, 10));
        for (PersistentFilteringLogData persistentFilteringLogData : list) {
            arrayList.add(Maps2.m28281k(Tuples3.m27680a("id", new ColumnValue.Long(persistentFilteringLogData.getId())), Tuples3.m27680a(NotificationCompat.CATEGORY_EVENT, new ColumnValue.StringUtf8(persistentFilteringLogData.getEvent()))));
        }
        this.dbAdapter.mo640N0(new UpsertQuery(filteringLogTableInfo, _Collections.m28198b1(arrayList)));
    }

    @Override // p002A1.FilteringLogStorage
    /* JADX INFO: renamed from: Z2 */
    public void mo45Z2(Set<? extends FilterRequestOrigin> set) {
        this.prefsAdapter.mo9387i(StorageKey2.FilterRequestsOrigins, set, new h());
    }

    @Override // p002A1.FilteringLogStorage
    /* JADX INFO: renamed from: a3 */
    public void mo46a3(Set<? extends FilterRequestType> set) {
        this.prefsAdapter.mo9387i(StorageKey2.FilterRequestsTypes, set, new j());
    }

    @Override // p002A1.FilteringLogStorage
    /* JADX INFO: renamed from: c2 */
    public void mo47c2(Set<String> set) {
        this.prefsAdapter.mo9387i(StorageKey2.FilterCompanies, set, new d());
    }

    @Override // p002A1.FilteringLogStorage
    /* JADX INFO: renamed from: e2 */
    public void mo48e2(Set<? extends ResourceType> set) {
        this.prefsAdapter.mo9387i(StorageKey2.FilterResourceTypes, set, new l());
    }

    @Override // p002A1.FilteringLogStorage
    /* JADX INFO: renamed from: z */
    public Boolean mo49z() {
        return this.prefsAdapter.mo9397s(StorageKey2.ShowUniqueUrlsOnly, this.showUniqueUrlsOnly);
    }
}
