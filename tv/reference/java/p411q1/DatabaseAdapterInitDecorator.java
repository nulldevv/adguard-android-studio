package p411q1;

import androidx.annotation.VisibleForTesting;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.mobile.multikit.common.storage.p273db.driver.SqliteFunction;
import java.util.Calendar;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TimeZone;
import p003A2.AnyArrayExtensions;
import p016B6.InterfaceC0107a;
import p023C4.C0173e;
import p023C4.NetworkerCommonPart;
import p197V7.Strings2;
import p197V7.StringsJVM;
import p323h3.StorageValue;
import p351k1.Company;
import p353k3.DatabaseAdapter;
import p353k3.DatabaseTableInfo;
import p353k3.RowIterator;
import p373m3.SqliteFunctionType;
import p376m6.Unit;
import p383n3.UpsertQuery;
import p386n6.Collections5;
import p386n6.CollectionsJVM;
import p386n6._Collections;
import p402p2.C6869j;
import p402p2.Threading;
import p421r1.FilteringLogTableInfo;
import p421r1.StatisticsTableInfo;
import p509F2.Logger2;
import p509F2.LoggerFactory;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: q1.f, reason: use source file name */
/* JADX INFO: compiled from: DatabaseAdapterInitDecorator.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 ]2\u00020\u0001:\u0001^B9\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\u0010\u001a\u00028\u0000\"\u0004\b\u0000\u0010\r2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0016\u0010\u0014J\u000f\u0010\u0017\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0017\u0010\u0014J\u000f\u0010\u0018\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0018\u0010\u0014J\u000f\u0010\u0019\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0019\u0010\u0014J\u000f\u0010\u001a\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u001a\u0010\u0014J-\u0010\u001d\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u001b\u001a\u00020\u00042\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ'\u0010$\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\u001f2\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b$\u0010%J\u001f\u0010'\u001a\u00020\u001f2\u0006\u0010&\u001a\u00020\u001f2\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b'\u0010(J\u0013\u0010)\u001a\u00020\u0004*\u00020\u0004H\u0002¢\u0006\u0004\b)\u0010*J\u0017\u0010-\u001a\u00020,2\u0006\u0010+\u001a\u00020\u0004H\u0016¢\u0006\u0004\b-\u0010.J\u0017\u00101\u001a\u00020,2\u0006\u00100\u001a\u00020/H\u0016¢\u0006\u0004\b1\u00102J%\u0010\r\u001a\b\u0012\u0004\u0012\u000204032\u0006\u00100\u001a\u00020/2\u0006\u0010+\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\r\u00105J\u0017\u00108\u001a\u00020,2\u0006\u00107\u001a\u000206H\u0016¢\u0006\u0004\b8\u00109J\u001f\u0010:\u001a\u00020,2\u0006\u00100\u001a\u00020/2\u0006\u0010+\u001a\u00020\u0004H\u0016¢\u0006\u0004\b:\u0010;J\u0017\u0010<\u001a\u00020,2\u0006\u00100\u001a\u00020/H\u0016¢\u0006\u0004\b<\u00102J\u001d\u0010=\u001a\b\u0012\u0004\u0012\u00020,032\u0006\u00100\u001a\u00020/H\u0016¢\u0006\u0004\b=\u0010>J=\u0010G\u001a\u00020,2\u0006\u0010?\u001a\u00020\u00042\f\u0010B\u001a\b\u0012\u0004\u0012\u00020A0@2\u0006\u0010C\u001a\u00020A2\u0006\u0010D\u001a\u00020,2\u0006\u0010F\u001a\u00020EH\u0016¢\u0006\u0004\bG\u0010HJ\u001d\u0010J\u001a\u00020,2\f\u0010I\u001a\b\u0012\u0004\u0012\u00020\u00040@H\u0016¢\u0006\u0004\bJ\u0010KJ\u000f\u0010L\u001a\u00020\u0012H\u0016¢\u0006\u0004\bL\u0010\u0014J\u0019\u0010M\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u001b\u001a\u00020\u0004H\u0001¢\u0006\u0004\bM\u0010NJ\u0019\u0010O\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u001b\u001a\u00020\u0004H\u0001¢\u0006\u0004\bO\u0010*J\u0019\u0010P\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u001b\u001a\u00020\u0004H\u0001¢\u0006\u0004\bP\u0010*R\u0014\u0010\u0002\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bQ\u0010RR \u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bS\u0010TR\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bU\u0010VR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bW\u0010XR\u0014\u0010\\\u001a\u00020Y8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bZ\u0010[¨\u0006_"}, m19802d2 = {"Lq1/f;", "Lk3/a;", "adapter", "", "", "Lk1/c;", "domainsToCompanies", "", "publicSuffixes", "Lp2/M;", "threading", "<init>", "(Lk3/a;Ljava/util/Map;Ljava/util/Set;Lp2/M;)V", "R", "Lkotlin/Function0;", "block", "O0", "(LB6/a;)Ljava/lang/Object;", "Lm6/E;", "P0", "()V", "W", "s0", "g0", "H0", "A0", "M0", "domain", "domainMap", "U0", "(Ljava/lang/String;Ljava/util/Map;)Ljava/lang/String;", "", "averageTime", "nowMs", "Ljava/util/Calendar;", "calendar", "W0", "(JJLjava/util/Calendar;)J", "utcTimestampMs", "Q0", "(JLjava/util/Calendar;)J", "T0", "(Ljava/lang/String;)Ljava/lang/String;", "sql", "", "F0", "(Ljava/lang/String;)Z", "Lk3/d;", "tableInfo", "r0", "(Lk3/d;)Z", "Lh3/e;", "Lk3/g;", "(Lk3/d;Ljava/lang/String;)Lh3/e;", "Ln3/a;", "query", "l0", "(Ln3/a;)Z", "K0", "(Lk3/d;Ljava/lang/String;)Z", "G0", "t", "(Lk3/d;)Lh3/e;", Action.NAME_ATTRIBUTE, "", "Lm3/a;", "parameterTypes", "returnType", "deterministic", "Lcom/adguard/mobile/multikit/common/storage/db/driver/SqliteFunction;", "function", "f0", "(Ljava/lang/String;Ljava/util/List;Lm3/a;ZLcom/adguard/mobile/multikit/common/storage/db/driver/SqliteFunction;)Z", "statements", "y0", "(Ljava/util/List;)Z", "close", "V0", "(Ljava/lang/String;)Lk1/c;", "S0", "R0", "e", "Lk3/a;", IntegerTokenConverter.CONVERTER_KEY, "Ljava/util/Map;", "j", "Ljava/util/Set;", "k", "Lp2/M;", "Lp2/j;", "l", "Lp2/j;", "latch", "m", "b", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class DatabaseAdapterInitDecorator implements DatabaseAdapter {

    /* JADX INFO: renamed from: n */
    public static final Logger2 f19592n = LoggerFactory.f1319a.m1582b(Reflection.m19809b(DatabaseAdapterInitDecorator.class));

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final DatabaseAdapter adapter;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final Map<String, Company> domainsToCompanies;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final Set<String> publicSuffixes;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final Threading threading;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final C6869j latch;

    /* JADX INFO: renamed from: q1.f$a */
    /* JADX INFO: compiled from: DatabaseAdapterInitDecorator.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class a extends Lambda implements InterfaceC0107a<Unit> {
        public a() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            try {
                DatabaseAdapterInitDecorator.f19592n.info("Initializing database adapter...");
                DatabaseAdapterInitDecorator.this.m23304P0();
                DatabaseAdapterInitDecorator.this.m23311W();
                DatabaseAdapterInitDecorator.f19592n.info("Database adapter initialized");
            } catch (Throwable th) {
                try {
                    DatabaseAdapterInitDecorator.f19592n.error("Database adapter initialization failed", th);
                } finally {
                    DatabaseAdapterInitDecorator.this.latch.m23045c();
                }
            }
        }
    }

    /* JADX INFO: renamed from: q1.f$c */
    /* JADX INFO: compiled from: DatabaseAdapterInitDecorator.kt */
    @Metadata(m19801d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class c extends Lambda implements InterfaceC0107a<Boolean> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ List<String> f19600i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(List<String> list) {
            super(0);
            this.f19600i = list;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p016B6.InterfaceC0107a
        public final Boolean invoke() {
            return Boolean.valueOf(DatabaseAdapterInitDecorator.this.adapter.mo19235y0(this.f19600i));
        }
    }

    /* JADX INFO: renamed from: q1.f$d */
    /* JADX INFO: compiled from: DatabaseAdapterInitDecorator.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class d extends Lambda implements InterfaceC0107a<Unit> {
        public d() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() throws Exception {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() throws Exception {
            DatabaseAdapterInitDecorator.this.adapter.close();
        }
    }

    /* JADX INFO: renamed from: q1.f$e */
    /* JADX INFO: compiled from: DatabaseAdapterInitDecorator.kt */
    @Metadata(m19801d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class e extends Lambda implements InterfaceC0107a<Boolean> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ DatabaseTableInfo f19603i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(DatabaseTableInfo databaseTableInfo) {
            super(0);
            this.f19603i = databaseTableInfo;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p016B6.InterfaceC0107a
        public final Boolean invoke() {
            return Boolean.valueOf(DatabaseAdapterInitDecorator.this.adapter.mo19233r0(this.f19603i));
        }
    }

    /* JADX INFO: renamed from: q1.f$f */
    /* JADX INFO: compiled from: DatabaseAdapterInitDecorator.kt */
    @Metadata(m19801d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class f extends Lambda implements InterfaceC0107a<Boolean> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ DatabaseTableInfo f19605i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ String f19606j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(DatabaseTableInfo databaseTableInfo, String str) {
            super(0);
            this.f19605i = databaseTableInfo;
            this.f19606j = str;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p016B6.InterfaceC0107a
        public final Boolean invoke() {
            return Boolean.valueOf(DatabaseAdapterInitDecorator.this.adapter.mo19229K0(this.f19605i, this.f19606j));
        }
    }

    /* JADX INFO: renamed from: q1.f$g */
    /* JADX INFO: compiled from: DatabaseAdapterInitDecorator.kt */
    @Metadata(m19801d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class g extends Lambda implements InterfaceC0107a<Boolean> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ DatabaseTableInfo f19608i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(DatabaseTableInfo databaseTableInfo) {
            super(0);
            this.f19608i = databaseTableInfo;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p016B6.InterfaceC0107a
        public final Boolean invoke() {
            return Boolean.valueOf(DatabaseAdapterInitDecorator.this.adapter.mo19228G0(this.f19608i));
        }
    }

    /* JADX INFO: renamed from: q1.f$h */
    /* JADX INFO: compiled from: DatabaseAdapterInitDecorator.kt */
    @Metadata(m19801d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class h extends Lambda implements InterfaceC0107a<Boolean> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ String f19610i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(String str) {
            super(0);
            this.f19610i = str;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p016B6.InterfaceC0107a
        public final Boolean invoke() {
            return Boolean.valueOf(DatabaseAdapterInitDecorator.this.adapter.mo19227F0(this.f19610i));
        }
    }

    /* JADX INFO: renamed from: q1.f$i */
    /* JADX INFO: compiled from: DatabaseAdapterInitDecorator.kt */
    @Metadata(m19801d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class i extends Lambda implements InterfaceC0107a<Boolean> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ String f19612i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ List<SqliteFunctionType> f19613j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ SqliteFunctionType f19614k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ boolean f19615l;

        /* JADX INFO: renamed from: m */
        public final /* synthetic */ SqliteFunction f19616m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public i(String str, List<? extends SqliteFunctionType> list, SqliteFunctionType sqliteFunctionType, boolean z9, SqliteFunction sqliteFunction) {
            super(0);
            this.f19612i = str;
            this.f19613j = list;
            this.f19614k = sqliteFunctionType;
            this.f19615l = z9;
            this.f19616m = sqliteFunction;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p016B6.InterfaceC0107a
        public final Boolean invoke() {
            return Boolean.valueOf(DatabaseAdapterInitDecorator.this.adapter.mo19231f0(this.f19612i, this.f19613j, this.f19614k, this.f19615l, this.f19616m));
        }
    }

    /* JADX INFO: renamed from: q1.f$j */
    /* JADX INFO: compiled from: DatabaseAdapterInitDecorator.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"Lh3/e;", "Lk3/g;", "a", "()Lh3/e;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class j extends Lambda implements InterfaceC0107a<StorageValue<? extends RowIterator>> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ DatabaseTableInfo f19618i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ String f19619j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(DatabaseTableInfo databaseTableInfo, String str) {
            super(0);
            this.f19618i = databaseTableInfo;
            this.f19619j = str;
        }

        @Override // p016B6.InterfaceC0107a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final StorageValue<RowIterator> invoke() {
            return DatabaseAdapterInitDecorator.this.adapter.mo19230R(this.f19618i, this.f19619j);
        }
    }

    /* JADX INFO: renamed from: q1.f$k */
    /* JADX INFO: compiled from: DatabaseAdapterInitDecorator.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"Lh3/e;", "", "a", "()Lh3/e;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class k extends Lambda implements InterfaceC0107a<StorageValue<? extends Boolean>> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ DatabaseTableInfo f19621i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(DatabaseTableInfo databaseTableInfo) {
            super(0);
            this.f19621i = databaseTableInfo;
        }

        @Override // p016B6.InterfaceC0107a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final StorageValue<Boolean> invoke() {
            return DatabaseAdapterInitDecorator.this.adapter.mo19234t(this.f19621i);
        }
    }

    /* JADX INFO: renamed from: q1.f$l */
    /* JADX INFO: compiled from: DatabaseAdapterInitDecorator.kt */
    @Metadata(m19801d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class l extends Lambda implements InterfaceC0107a<Boolean> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ UpsertQuery f19623i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(UpsertQuery upsertQuery) {
            super(0);
            this.f19623i = upsertQuery;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p016B6.InterfaceC0107a
        public final Boolean invoke() {
            return Boolean.valueOf(DatabaseAdapterInitDecorator.this.adapter.mo19232l0(this.f19623i));
        }
    }

    public DatabaseAdapterInitDecorator(DatabaseAdapter adapter, Map<String, Company> domainsToCompanies, Set<String> publicSuffixes, Threading threading) {
        Intrinsics.m19859f(adapter, "adapter");
        Intrinsics.m19859f(domainsToCompanies, "domainsToCompanies");
        Intrinsics.m19859f(publicSuffixes, "publicSuffixes");
        Intrinsics.m19859f(threading, "threading");
        this.adapter = adapter;
        this.domainsToCompanies = domainsToCompanies;
        this.publicSuffixes = publicSuffixes;
        this.threading = threading;
        this.latch = new C6869j(1);
        threading.getBackground().mo22949a(new a());
    }

    /* JADX INFO: renamed from: D0 */
    public static final Object m23286D0(Object[] args) {
        String strM66b;
        Intrinsics.m19859f(args, "args");
        String strM66b2 = AnyArrayExtensions.m66b(args, 0);
        if (strM66b2 == null || (strM66b = AnyArrayExtensions.m66b(args, 1)) == null) {
            return null;
        }
        List listM7147C0 = Strings2.m7147C0(strM66b, new char[]{CoreConstants.DOT}, false, 0, 6, null);
        List listM7147C1 = Strings2.m7147C0(strM66b2, new char[]{CoreConstants.DOT}, false, 0, 6, null);
        return Long.valueOf(Intrinsics.m19854a(_Collections.m21896V0(listM7147C0, listM7147C1.size()), listM7147C1) ? 1L : 0L);
    }

    /* JADX INFO: renamed from: L0 */
    public static final Object m23288L0(Object[] args) {
        String strM66b;
        Intrinsics.m19859f(args, "args");
        String strM66b2 = AnyArrayExtensions.m66b(args, 0);
        if (strM66b2 == null || (strM66b = AnyArrayExtensions.m66b(args, 1)) == null) {
            return null;
        }
        List listM7147C0 = Strings2.m7147C0(strM66b, new char[]{CoreConstants.DOT}, false, 0, 6, null);
        List listM7147C1 = Strings2.m7147C0(strM66b2, new char[]{CoreConstants.DOT}, false, 0, 6, null);
        if (listM7147C0.size() <= listM7147C1.size()) {
            return null;
        }
        return Long.valueOf(Intrinsics.m19854a(_Collections.m21896V0(listM7147C0, listM7147C1.size()), listM7147C1) ? 1L : 0L);
    }

    /* JADX INFO: renamed from: N0 */
    public static final Object m23290N0(DatabaseAdapterInitDecorator this$0, Calendar calendar, Object[] args) {
        Intrinsics.m19859f(this$0, "this$0");
        Intrinsics.m19859f(args, "args");
        Long lM65a = AnyArrayExtensions.m65a(args, 0);
        if (lM65a != null) {
            long jLongValue = lM65a.longValue();
            Long lM65a2 = AnyArrayExtensions.m65a(args, 1);
            if (lM65a2 != null) {
                long jLongValue2 = lM65a2.longValue();
                Intrinsics.m19856c(calendar);
                return Long.valueOf(this$0.m23312W0(jLongValue, jLongValue2, calendar));
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: o0 */
    public static final Object m23297o0(DatabaseAdapterInitDecorator this$0, Object[] args) {
        String strM23309U0;
        Intrinsics.m19859f(this$0, "this$0");
        Intrinsics.m19859f(args, "args");
        String strM66b = AnyArrayExtensions.m66b(args, 0);
        if (strM66b == null || (strM23309U0 = this$0.m23309U0(strM66b, this$0.domainsToCompanies)) == null) {
            return null;
        }
        return strM23309U0;
    }

    /* JADX INFO: renamed from: v0 */
    public static final Object m23299v0(DatabaseAdapterInitDecorator this$0, Object[] args) {
        Intrinsics.m19859f(this$0, "this$0");
        Intrinsics.m19859f(args, "args");
        String strM66b = AnyArrayExtensions.m66b(args, 0);
        if (strM66b == null) {
            return null;
        }
        return this$0.m23307S0(strM66b);
    }

    /* JADX INFO: renamed from: A0 */
    public final void m23300A0() {
        DatabaseAdapter databaseAdapter = this.adapter;
        SqliteFunctionType sqliteFunctionType = SqliteFunctionType.StringUtf8;
        databaseAdapter.mo19231f0("IS_SUBDOMAIN_OR_DOMAIN", Collections5.m22328p(sqliteFunctionType, sqliteFunctionType), SqliteFunctionType.Long, true, new SqliteFunction() { // from class: q1.e
            @Override // com.adguard.mobile.multikit.common.storage.p273db.driver.SqliteFunction
            public final Object execute(Object[] objArr) {
                return DatabaseAdapterInitDecorator.m23286D0(objArr);
            }
        });
    }

    @Override // p353k3.DatabaseAdapter
    /* JADX INFO: renamed from: F0 */
    public boolean mo19227F0(String sql) {
        Intrinsics.m19859f(sql, "sql");
        return ((Boolean) m23303O0(new h(sql))).booleanValue();
    }

    @Override // p353k3.DatabaseAdapter
    /* JADX INFO: renamed from: G0 */
    public boolean mo19228G0(DatabaseTableInfo tableInfo) {
        Intrinsics.m19859f(tableInfo, "tableInfo");
        return ((Boolean) m23303O0(new g(tableInfo))).booleanValue();
    }

    /* JADX INFO: renamed from: H0 */
    public final void m23301H0() {
        DatabaseAdapter databaseAdapter = this.adapter;
        SqliteFunctionType sqliteFunctionType = SqliteFunctionType.StringUtf8;
        databaseAdapter.mo19231f0("IS_SUBDOMAIN", Collections5.m22328p(sqliteFunctionType, sqliteFunctionType), SqliteFunctionType.Long, true, new SqliteFunction() { // from class: q1.a
            @Override // com.adguard.mobile.multikit.common.storage.p273db.driver.SqliteFunction
            public final Object execute(Object[] objArr) {
                return DatabaseAdapterInitDecorator.m23288L0(objArr);
            }
        });
    }

    @Override // p353k3.DatabaseAdapter
    /* JADX INFO: renamed from: K0 */
    public boolean mo19229K0(DatabaseTableInfo tableInfo, String sql) {
        Intrinsics.m19859f(tableInfo, "tableInfo");
        Intrinsics.m19859f(sql, "sql");
        return ((Boolean) m23303O0(new f(tableInfo, sql))).booleanValue();
    }

    /* JADX INFO: renamed from: M0 */
    public final void m23302M0() {
        final Calendar calendar = Calendar.getInstance(TimeZone.getDefault());
        DatabaseAdapter databaseAdapter = this.adapter;
        SqliteFunctionType sqliteFunctionType = SqliteFunctionType.Long;
        databaseAdapter.mo19231f0("TRUNCATE_TIME", Collections5.m22328p(sqliteFunctionType, sqliteFunctionType), sqliteFunctionType, true, new SqliteFunction() { // from class: q1.b
            @Override // com.adguard.mobile.multikit.common.storage.p273db.driver.SqliteFunction
            public final Object execute(Object[] objArr) {
                return DatabaseAdapterInitDecorator.m23290N0(this.f19587a, calendar, objArr);
            }
        });
    }

    /* JADX INFO: renamed from: O0 */
    public final <R> R m23303O0(InterfaceC0107a<? extends R> block) {
        this.latch.m23043a();
        return block.invoke();
    }

    /* JADX INFO: renamed from: P0 */
    public final void m23304P0() {
        for (DatabaseTableInfo databaseTableInfo : Collections5.m22328p(StatisticsTableInfo.f20041c, FilteringLogTableInfo.f20040c)) {
            if (!Intrinsics.m19854a(this.adapter.mo19234t(databaseTableInfo).m15359a(), Boolean.TRUE)) {
                this.adapter.mo19233r0(databaseTableInfo);
            }
        }
    }

    /* JADX INFO: renamed from: Q0 */
    public final long m23305Q0(long utcTimestampMs, Calendar calendar) {
        calendar.setTimeInMillis(utcTimestampMs);
        calendar.set(5, 1);
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        return calendar.getTimeInMillis();
    }

    @Override // p353k3.DatabaseAdapter
    /* JADX INFO: renamed from: R */
    public StorageValue<RowIterator> mo19230R(DatabaseTableInfo tableInfo, String sql) {
        Intrinsics.m19859f(tableInfo, "tableInfo");
        Intrinsics.m19859f(sql, "sql");
        return (StorageValue) m23303O0(new j(tableInfo, sql));
    }

    @VisibleForTesting
    /* JADX INFO: renamed from: R0 */
    public final String m23306R0(String domain) {
        int i9 = 0;
        Intrinsics.m19859f(domain, "domain");
        String strM23308T0 = m23308T0(domain);
        if (StringsJVM.m7143y(strM23308T0) || NetworkerCommonPart.m658d(C0173e.f493n, domain, false, 2, null)) {
            return null;
        }
        List listM7147C0 = Strings2.m7147C0(strM23308T0, new char[]{CoreConstants.DOT}, false, 0, 6, null);
        int size = listM7147C0.size();
        while (i9 < size) {
            if (this.publicSuffixes.contains(_Collections.m21932v0(_Collections.m21909d0(listM7147C0, i9), ".", null, null, 0, null, null, 62, null))) {
                return i9 > 0 ? _Collections.m21932v0(_Collections.m21909d0(listM7147C0, i9 - 1), ".", null, null, 0, null, null, 62, null) : domain;
            }
            i9++;
        }
        return domain;
    }

    @VisibleForTesting
    /* JADX INFO: renamed from: S0 */
    public final String m23307S0(String domain) {
        Intrinsics.m19859f(domain, "domain");
        Company companyM23310V0 = m23310V0(domain);
        if (companyM23310V0 != null) {
            return companyM23310V0.getName();
        }
        String strM23308T0 = m23308T0(domain);
        String strM7161N0 = strM23308T0;
        while (strM7161N0.length() > 0) {
            if (this.publicSuffixes.contains(strM7161N0)) {
                int i9 = 0;
                for (int i10 = 0; i10 < strM7161N0.length(); i10++) {
                    if (strM7161N0.charAt(i10) == '.') {
                        i9++;
                    }
                }
                if (i9 < 2) {
                    break;
                }
                return strM7161N0;
            }
            strM7161N0 = Strings2.m7161N0(strM7161N0, CoreConstants.DOT, "");
            if (strM7161N0.length() == 0) {
                break;
            }
        }
        return m23306R0(strM23308T0);
    }

    /* JADX INFO: renamed from: T0 */
    public final String m23308T0(String str) {
        String lowerCase = str.toLowerCase(Locale.ROOT);
        Intrinsics.m19858e(lowerCase, "toLowerCase(...)");
        return Strings2.m7195e1(Strings2.m7199g1(Strings2.m7191c1(lowerCase).toString(), CoreConstants.DOT), CoreConstants.DOT);
    }

    /* JADX INFO: renamed from: U0 */
    public final String m23309U0(String domain, Map<String, Company> domainMap) {
        for (String strM23308T0 = m23308T0(domain); Strings2.m7164P(strM23308T0, ".", false, 2, null); strM23308T0 = Strings2.m7167Q0(strM23308T0, ".", null, 2, null)) {
            if (domainMap.get(strM23308T0) != null) {
                return strM23308T0;
            }
        }
        return m23306R0(domain);
    }

    @VisibleForTesting
    /* JADX INFO: renamed from: V0 */
    public final Company m23310V0(String domain) {
        Intrinsics.m19859f(domain, "domain");
        for (String strM23308T0 = m23308T0(domain); strM23308T0.length() > 0; strM23308T0 = Strings2.m7165P0(strM23308T0, CoreConstants.DOT, null, 2, null)) {
            Company company = this.domainsToCompanies.get(strM23308T0);
            if (company != null) {
                return company;
            }
            if (!Strings2.m7162O(strM23308T0, CoreConstants.DOT, false, 2, null)) {
                break;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: W */
    public final void m23311W() {
        m23314s0();
        m23313g0();
        m23301H0();
        m23300A0();
        m23302M0();
    }

    /* JADX INFO: renamed from: W0 */
    public final long m23312W0(long averageTime, long nowMs, Calendar calendar) {
        long j9;
        long j10 = ((long) 24) * CoreConstants.MILLIS_IN_ONE_HOUR;
        long j11 = (nowMs - averageTime) / j10;
        if (j11 < 0) {
            return averageTime;
        }
        if (j11 < 1) {
            j9 = averageTime % CoreConstants.MILLIS_IN_ONE_HOUR;
        } else if (j11 < 8) {
            j9 = averageTime % (((long) 6) * CoreConstants.MILLIS_IN_ONE_HOUR);
        } else {
            if (j11 >= 30) {
                return m23305Q0(averageTime, calendar);
            }
            j9 = averageTime % j10;
        }
        return averageTime - j9;
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        m23303O0(new d());
    }

    @Override // p353k3.DatabaseAdapter
    /* JADX INFO: renamed from: f0 */
    public boolean mo19231f0(String name, List<? extends SqliteFunctionType> parameterTypes, SqliteFunctionType returnType, boolean deterministic, SqliteFunction function) {
        Intrinsics.m19859f(name, "name");
        Intrinsics.m19859f(parameterTypes, "parameterTypes");
        Intrinsics.m19859f(returnType, "returnType");
        Intrinsics.m19859f(function, "function");
        return ((Boolean) m23303O0(new i(name, parameterTypes, returnType, deterministic, function))).booleanValue();
    }

    /* JADX INFO: renamed from: g0 */
    public final void m23313g0() {
        DatabaseAdapter databaseAdapter = this.adapter;
        SqliteFunctionType sqliteFunctionType = SqliteFunctionType.StringUtf8;
        databaseAdapter.mo19231f0("GET_COMPANY_DOMAIN", CollectionsJVM.m22317e(sqliteFunctionType), sqliteFunctionType, true, new SqliteFunction() { // from class: q1.c
            @Override // com.adguard.mobile.multikit.common.storage.p273db.driver.SqliteFunction
            public final Object execute(Object[] objArr) {
                return DatabaseAdapterInitDecorator.m23297o0(this.f19589a, objArr);
            }
        });
    }

    @Override // p353k3.DatabaseAdapter
    /* JADX INFO: renamed from: l0 */
    public boolean mo19232l0(UpsertQuery query) {
        Intrinsics.m19859f(query, "query");
        return ((Boolean) m23303O0(new l(query))).booleanValue();
    }

    @Override // p353k3.DatabaseAdapter
    /* JADX INFO: renamed from: r0 */
    public boolean mo19233r0(DatabaseTableInfo tableInfo) {
        Intrinsics.m19859f(tableInfo, "tableInfo");
        return ((Boolean) m23303O0(new e(tableInfo))).booleanValue();
    }

    /* JADX INFO: renamed from: s0 */
    public final void m23314s0() {
        DatabaseAdapter databaseAdapter = this.adapter;
        SqliteFunctionType sqliteFunctionType = SqliteFunctionType.StringUtf8;
        databaseAdapter.mo19231f0("GET_COMPANY_ID", CollectionsJVM.m22317e(sqliteFunctionType), sqliteFunctionType, true, new SqliteFunction() { // from class: q1.d
            @Override // com.adguard.mobile.multikit.common.storage.p273db.driver.SqliteFunction
            public final Object execute(Object[] objArr) {
                return DatabaseAdapterInitDecorator.m23299v0(this.f19590a, objArr);
            }
        });
    }

    @Override // p353k3.DatabaseAdapter
    /* JADX INFO: renamed from: t */
    public StorageValue<Boolean> mo19234t(DatabaseTableInfo tableInfo) {
        Intrinsics.m19859f(tableInfo, "tableInfo");
        return (StorageValue) m23303O0(new k(tableInfo));
    }

    @Override // p353k3.DatabaseAdapter
    /* JADX INFO: renamed from: y0 */
    public boolean mo19235y0(List<String> statements) {
        Intrinsics.m19859f(statements, "statements");
        return ((Boolean) m23303O0(new c(statements))).booleanValue();
    }
}
