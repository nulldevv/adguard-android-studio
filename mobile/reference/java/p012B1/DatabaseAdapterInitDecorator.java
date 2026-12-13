package p012B1;

import androidx.annotation.VisibleForTesting;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.mobile.multikit.common.storage.p299db.driver.SqliteFunction;
import java.util.Calendar;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TimeZone;
import kotlin.Logger2;
import kotlin.LoggerFactory;
import p022C1.FilteringLogTableInfo;
import p022C1.StatisticsTableInfo;
import p066G5.C0661e;
import p066G5.NetworkerCommonPart;
import p139N8.Strings2;
import p139N8.StringsJVM;
import p320e4.StorageValue;
import p323e7.Unit;
import p334f7.Collections4;
import p334f7.CollectionsJVM;
import p334f7._Collections;
import p353h4.DatabaseAdapter;
import p353h4.DatabaseTableInfo;
import p353h4.RowIterator;
import p375j4.SqliteFunctionType;
import p386k4.UpsertQuery;
import p407m3.C9591k;
import p407m3.Threading;
import p482t1.Company;
import p488t7.InterfaceC10177a;
import p528x3.AnyArrayExtensions;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: B1.f, reason: use source file name */
/* JADX INFO: compiled from: DatabaseAdapterInitDecorator.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 ^2\u00020\u0001:\u0001_B9\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\u0010\u001a\u00028\u0000\"\u0004\b\u0000\u0010\r2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0016\u0010\u0014J\u000f\u0010\u0017\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0017\u0010\u0014J\u000f\u0010\u0018\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0018\u0010\u0014J\u000f\u0010\u0019\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0019\u0010\u0014J\u000f\u0010\u001a\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u001a\u0010\u0014J-\u0010\u001d\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u001b\u001a\u00020\u00042\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ'\u0010$\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\u001f2\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b$\u0010%J\u001f\u0010'\u001a\u00020\u001f2\u0006\u0010&\u001a\u00020\u001f2\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b'\u0010(J\u0013\u0010)\u001a\u00020\u0004*\u00020\u0004H\u0002¢\u0006\u0004\b)\u0010*J\u0017\u0010-\u001a\u00020,2\u0006\u0010+\u001a\u00020\u0004H\u0016¢\u0006\u0004\b-\u0010.J\u0017\u00101\u001a\u00020,2\u0006\u00100\u001a\u00020/H\u0016¢\u0006\u0004\b1\u00102J%\u00105\u001a\b\u0012\u0004\u0012\u000204032\u0006\u00100\u001a\u00020/2\u0006\u0010+\u001a\u00020\u0004H\u0016¢\u0006\u0004\b5\u00106J\u0017\u00109\u001a\u00020,2\u0006\u00108\u001a\u000207H\u0016¢\u0006\u0004\b9\u0010:J\u001f\u0010;\u001a\u00020,2\u0006\u00100\u001a\u00020/2\u0006\u0010+\u001a\u00020\u0004H\u0016¢\u0006\u0004\b;\u0010<J\u0017\u0010=\u001a\u00020,2\u0006\u00100\u001a\u00020/H\u0016¢\u0006\u0004\b=\u00102J\u001d\u0010>\u001a\b\u0012\u0004\u0012\u00020,032\u0006\u00100\u001a\u00020/H\u0016¢\u0006\u0004\b>\u0010?J=\u0010H\u001a\u00020,2\u0006\u0010@\u001a\u00020\u00042\f\u0010C\u001a\b\u0012\u0004\u0012\u00020B0A2\u0006\u0010D\u001a\u00020B2\u0006\u0010E\u001a\u00020,2\u0006\u0010G\u001a\u00020FH\u0016¢\u0006\u0004\bH\u0010IJ\u001d\u0010K\u001a\u00020,2\f\u0010J\u001a\b\u0012\u0004\u0012\u00020\u00040AH\u0016¢\u0006\u0004\bK\u0010LJ\u000f\u0010M\u001a\u00020\u0012H\u0016¢\u0006\u0004\bM\u0010\u0014J\u0019\u0010N\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u001b\u001a\u00020\u0004H\u0001¢\u0006\u0004\bN\u0010OJ\u0019\u0010P\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u001b\u001a\u00020\u0004H\u0001¢\u0006\u0004\bP\u0010*J\u0019\u0010Q\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u001b\u001a\u00020\u0004H\u0001¢\u0006\u0004\bQ\u0010*R\u0014\u0010\u0002\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bR\u0010SR \u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bT\u0010UR\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bV\u0010WR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bX\u0010YR\u0014\u0010]\u001a\u00020Z8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b[\u0010\\¨\u0006`"}, m34209d2 = {"LB1/f;", "Lh4/a;", "adapter", "", "", "Lt1/c;", "domainsToCompanies", "", "publicSuffixes", "Lm3/N;", "threading", "<init>", "(Lh4/a;Ljava/util/Map;Ljava/util/Set;Lm3/N;)V", "R", "Lkotlin/Function0;", "block", "T0", "(Lt7/a;)Ljava/lang/Object;", "Le7/E;", "U0", "()V", "f0", "s0", "l0", "P0", "E0", "R0", "domain", "domainMap", "Z0", "(Ljava/lang/String;Ljava/util/Map;)Ljava/lang/String;", "", "averageTime", "nowMs", "Ljava/util/Calendar;", "calendar", "b1", "(JJLjava/util/Calendar;)J", "utcTimestampMs", "V0", "(JLjava/util/Calendar;)J", "Y0", "(Ljava/lang/String;)Ljava/lang/String;", "sql", "", "M0", "(Ljava/lang/String;)Z", "Lh4/d;", "tableInfo", "E", "(Lh4/d;)Z", "Le4/e;", "Lh4/g;", "A", "(Lh4/d;Ljava/lang/String;)Le4/e;", "Lk4/a;", "query", "N0", "(Lk4/a;)Z", "u0", "(Lh4/d;Ljava/lang/String;)Z", "m0", "k0", "(Lh4/d;)Le4/e;", Action.NAME_ATTRIBUTE, "", "Lj4/a;", "parameterTypes", "returnType", "deterministic", "Lcom/adguard/mobile/multikit/common/storage/db/driver/SqliteFunction;", "function", "z0", "(Ljava/lang/String;Ljava/util/List;Lj4/a;ZLcom/adguard/mobile/multikit/common/storage/db/driver/SqliteFunction;)Z", "statements", "C0", "(Ljava/util/List;)Z", "close", "a1", "(Ljava/lang/String;)Lt1/c;", "X0", "W0", "e", "Lh4/a;", IntegerTokenConverter.CONVERTER_KEY, "Ljava/util/Map;", "j", "Ljava/util/Set;", "k", "Lm3/N;", "Lm3/k;", "l", "Lm3/k;", "latch", "m", "b", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class DatabaseAdapterInitDecorator implements DatabaseAdapter {

    /* JADX INFO: renamed from: n */
    public static final Logger2 f450n = LoggerFactory.f756a.m1215b(Reflection.m34216b(DatabaseAdapterInitDecorator.class));

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final DatabaseAdapter adapter;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final Map<String, Company> domainsToCompanies;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final Set<String> publicSuffixes;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final Threading threading;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final C9591k latch;

    /* JADX INFO: renamed from: B1.f$a */
    /* JADX INFO: compiled from: DatabaseAdapterInitDecorator.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class a extends Lambda implements InterfaceC10177a<Unit> {
        public a() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            try {
                DatabaseAdapterInitDecorator.f450n.info("Initializing database adapter...");
                DatabaseAdapterInitDecorator.this.m644U0();
                DatabaseAdapterInitDecorator.this.m652f0();
                DatabaseAdapterInitDecorator.f450n.info("Database adapter initialized");
            } catch (Throwable th) {
                try {
                    DatabaseAdapterInitDecorator.f450n.error("Database adapter initialization failed", th);
                } finally {
                    DatabaseAdapterInitDecorator.this.latch.m35028c();
                }
            }
        }
    }

    /* JADX INFO: renamed from: B1.f$c */
    /* JADX INFO: compiled from: DatabaseAdapterInitDecorator.kt */
    @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class c extends Lambda implements InterfaceC10177a<Boolean> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ List<String> f458i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(List<String> list) {
            super(0);
            this.f458i = list;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Boolean invoke() {
            return Boolean.valueOf(DatabaseAdapterInitDecorator.this.adapter.mo636C0(this.f458i));
        }
    }

    /* JADX INFO: renamed from: B1.f$d */
    /* JADX INFO: compiled from: DatabaseAdapterInitDecorator.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class d extends Lambda implements InterfaceC10177a<Unit> {
        public d() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() throws Exception {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() throws Exception {
            DatabaseAdapterInitDecorator.this.adapter.close();
        }
    }

    /* JADX INFO: renamed from: B1.f$e */
    /* JADX INFO: compiled from: DatabaseAdapterInitDecorator.kt */
    @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class e extends Lambda implements InterfaceC10177a<Boolean> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ DatabaseTableInfo f461i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(DatabaseTableInfo databaseTableInfo) {
            super(0);
            this.f461i = databaseTableInfo;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Boolean invoke() {
            return Boolean.valueOf(DatabaseAdapterInitDecorator.this.adapter.mo637E(this.f461i));
        }
    }

    /* JADX INFO: renamed from: B1.f$f */
    /* JADX INFO: compiled from: DatabaseAdapterInitDecorator.kt */
    @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class f extends Lambda implements InterfaceC10177a<Boolean> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ DatabaseTableInfo f463i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ String f464j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(DatabaseTableInfo databaseTableInfo, String str) {
            super(0);
            this.f463i = databaseTableInfo;
            this.f464j = str;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Boolean invoke() {
            return Boolean.valueOf(DatabaseAdapterInitDecorator.this.adapter.mo657u0(this.f463i, this.f464j));
        }
    }

    /* JADX INFO: renamed from: B1.f$g */
    /* JADX INFO: compiled from: DatabaseAdapterInitDecorator.kt */
    @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class g extends Lambda implements InterfaceC10177a<Boolean> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ DatabaseTableInfo f466i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(DatabaseTableInfo databaseTableInfo) {
            super(0);
            this.f466i = databaseTableInfo;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Boolean invoke() {
            return Boolean.valueOf(DatabaseAdapterInitDecorator.this.adapter.mo655m0(this.f466i));
        }
    }

    /* JADX INFO: renamed from: B1.f$h */
    /* JADX INFO: compiled from: DatabaseAdapterInitDecorator.kt */
    @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class h extends Lambda implements InterfaceC10177a<Boolean> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ String f468i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(String str) {
            super(0);
            this.f468i = str;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Boolean invoke() {
            return Boolean.valueOf(DatabaseAdapterInitDecorator.this.adapter.mo639M0(this.f468i));
        }
    }

    /* JADX INFO: renamed from: B1.f$i */
    /* JADX INFO: compiled from: DatabaseAdapterInitDecorator.kt */
    @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class i extends Lambda implements InterfaceC10177a<Boolean> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ String f470i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ List<SqliteFunctionType> f471j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ SqliteFunctionType f472k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ boolean f473l;

        /* JADX INFO: renamed from: m */
        public final /* synthetic */ SqliteFunction f474m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public i(String str, List<? extends SqliteFunctionType> list, SqliteFunctionType sqliteFunctionType, boolean z9, SqliteFunction sqliteFunction) {
            super(0);
            this.f470i = str;
            this.f471j = list;
            this.f472k = sqliteFunctionType;
            this.f473l = z9;
            this.f474m = sqliteFunction;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Boolean invoke() {
            return Boolean.valueOf(DatabaseAdapterInitDecorator.this.adapter.mo658z0(this.f470i, this.f471j, this.f472k, this.f473l, this.f474m));
        }
    }

    /* JADX INFO: renamed from: B1.f$j */
    /* JADX INFO: compiled from: DatabaseAdapterInitDecorator.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"Le4/e;", "Lh4/g;", "a", "()Le4/e;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class j extends Lambda implements InterfaceC10177a<StorageValue<? extends RowIterator>> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ DatabaseTableInfo f476i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ String f477j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(DatabaseTableInfo databaseTableInfo, String str) {
            super(0);
            this.f476i = databaseTableInfo;
            this.f477j = str;
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final StorageValue<RowIterator> invoke() {
            return DatabaseAdapterInitDecorator.this.adapter.mo635A(this.f476i, this.f477j);
        }
    }

    /* JADX INFO: renamed from: B1.f$k */
    /* JADX INFO: compiled from: DatabaseAdapterInitDecorator.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"Le4/e;", "", "a", "()Le4/e;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class k extends Lambda implements InterfaceC10177a<StorageValue<? extends Boolean>> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ DatabaseTableInfo f479i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(DatabaseTableInfo databaseTableInfo) {
            super(0);
            this.f479i = databaseTableInfo;
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final StorageValue<Boolean> invoke() {
            return DatabaseAdapterInitDecorator.this.adapter.mo653k0(this.f479i);
        }
    }

    /* JADX INFO: renamed from: B1.f$l */
    /* JADX INFO: compiled from: DatabaseAdapterInitDecorator.kt */
    @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class l extends Lambda implements InterfaceC10177a<Boolean> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ UpsertQuery f481i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(UpsertQuery upsertQuery) {
            super(0);
            this.f481i = upsertQuery;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Boolean invoke() {
            return Boolean.valueOf(DatabaseAdapterInitDecorator.this.adapter.mo640N0(this.f481i));
        }
    }

    public DatabaseAdapterInitDecorator(DatabaseAdapter adapter, Map<String, Company> domainsToCompanies, Set<String> publicSuffixes, Threading threading) {
        Intrinsics3.m34267g(adapter, "adapter");
        Intrinsics3.m34267g(domainsToCompanies, "domainsToCompanies");
        Intrinsics3.m34267g(publicSuffixes, "publicSuffixes");
        Intrinsics3.m34267g(threading, "threading");
        this.adapter = adapter;
        this.domainsToCompanies = domainsToCompanies;
        this.publicSuffixes = publicSuffixes;
        this.threading = threading;
        this.latch = new C9591k(1);
        threading.getBackground().mo34931d(new a());
    }

    /* JADX INFO: renamed from: I0 */
    public static final Object m621I0(Object[] args) {
        String strM39792b;
        Intrinsics3.m34267g(args, "args");
        String strM39792b2 = AnyArrayExtensions.m39792b(args, 0);
        if (strM39792b2 == null || (strM39792b = AnyArrayExtensions.m39792b(args, 1)) == null) {
            return null;
        }
        List listM9001C0 = Strings2.m9001C0(strM39792b, new char[]{CoreConstants.DOT}, false, 0, 6, null);
        List listM9001C1 = Strings2.m9001C0(strM39792b2, new char[]{CoreConstants.DOT}, false, 0, 6, null);
        return Long.valueOf(Intrinsics3.m34262b(_Collections.m28188V0(listM9001C0, listM9001C1.size()), listM9001C1) ? 1L : 0L);
    }

    /* JADX INFO: renamed from: Q0 */
    public static final Object m624Q0(Object[] args) {
        String strM39792b;
        Intrinsics3.m34267g(args, "args");
        String strM39792b2 = AnyArrayExtensions.m39792b(args, 0);
        if (strM39792b2 == null || (strM39792b = AnyArrayExtensions.m39792b(args, 1)) == null) {
            return null;
        }
        List listM9001C0 = Strings2.m9001C0(strM39792b, new char[]{CoreConstants.DOT}, false, 0, 6, null);
        List listM9001C1 = Strings2.m9001C0(strM39792b2, new char[]{CoreConstants.DOT}, false, 0, 6, null);
        if (listM9001C0.size() <= listM9001C1.size()) {
            return null;
        }
        return Long.valueOf(Intrinsics3.m34262b(_Collections.m28188V0(listM9001C0, listM9001C1.size()), listM9001C1) ? 1L : 0L);
    }

    /* JADX INFO: renamed from: S0 */
    public static final Object m626S0(DatabaseAdapterInitDecorator this$0, Calendar calendar, Object[] args) {
        Intrinsics3.m34267g(this$0, "this$0");
        Intrinsics3.m34267g(args, "args");
        Long lM39791a = AnyArrayExtensions.m39791a(args, 0);
        if (lM39791a != null) {
            long jLongValue = lM39791a.longValue();
            Long lM39791a2 = AnyArrayExtensions.m39791a(args, 1);
            if (lM39791a2 != null) {
                long jLongValue2 = lM39791a2.longValue();
                Intrinsics3.m34264d(calendar);
                return Long.valueOf(this$0.m651b1(jLongValue, jLongValue2, calendar));
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: p0 */
    public static final Object m632p0(DatabaseAdapterInitDecorator this$0, Object[] args) {
        String strM649Z0;
        Intrinsics3.m34267g(this$0, "this$0");
        Intrinsics3.m34267g(args, "args");
        String strM39792b = AnyArrayExtensions.m39792b(args, 0);
        if (strM39792b == null || (strM649Z0 = this$0.m649Z0(strM39792b, this$0.domainsToCompanies)) == null) {
            return null;
        }
        return strM649Z0;
    }

    /* JADX INFO: renamed from: x0 */
    public static final Object m634x0(DatabaseAdapterInitDecorator this$0, Object[] args) {
        Intrinsics3.m34267g(this$0, "this$0");
        Intrinsics3.m34267g(args, "args");
        String strM39792b = AnyArrayExtensions.m39792b(args, 0);
        if (strM39792b == null) {
            return null;
        }
        return this$0.m647X0(strM39792b);
    }

    @Override // p353h4.DatabaseAdapter
    /* JADX INFO: renamed from: A */
    public StorageValue<RowIterator> mo635A(DatabaseTableInfo tableInfo, String sql) {
        Intrinsics3.m34267g(tableInfo, "tableInfo");
        Intrinsics3.m34267g(sql, "sql");
        return (StorageValue) m643T0(new j(tableInfo, sql));
    }

    @Override // p353h4.DatabaseAdapter
    /* JADX INFO: renamed from: C0 */
    public boolean mo636C0(List<String> statements) {
        Intrinsics3.m34267g(statements, "statements");
        return ((Boolean) m643T0(new c(statements))).booleanValue();
    }

    @Override // p353h4.DatabaseAdapter
    /* JADX INFO: renamed from: E */
    public boolean mo637E(DatabaseTableInfo tableInfo) {
        Intrinsics3.m34267g(tableInfo, "tableInfo");
        return ((Boolean) m643T0(new e(tableInfo))).booleanValue();
    }

    /* JADX INFO: renamed from: E0 */
    public final void m638E0() {
        DatabaseAdapter databaseAdapter = this.adapter;
        SqliteFunctionType sqliteFunctionType = SqliteFunctionType.StringUtf8;
        databaseAdapter.mo658z0("IS_SUBDOMAIN_OR_DOMAIN", Collections4.m28627p(sqliteFunctionType, sqliteFunctionType), SqliteFunctionType.Long, true, new SqliteFunction() { // from class: B1.e
            @Override // com.adguard.mobile.multikit.common.storage.p299db.driver.SqliteFunction
            public final Object execute(Object[] objArr) {
                return DatabaseAdapterInitDecorator.m621I0(objArr);
            }
        });
    }

    @Override // p353h4.DatabaseAdapter
    /* JADX INFO: renamed from: M0 */
    public boolean mo639M0(String sql) {
        Intrinsics3.m34267g(sql, "sql");
        return ((Boolean) m643T0(new h(sql))).booleanValue();
    }

    @Override // p353h4.DatabaseAdapter
    /* JADX INFO: renamed from: N0 */
    public boolean mo640N0(UpsertQuery query) {
        Intrinsics3.m34267g(query, "query");
        return ((Boolean) m643T0(new l(query))).booleanValue();
    }

    /* JADX INFO: renamed from: P0 */
    public final void m641P0() {
        DatabaseAdapter databaseAdapter = this.adapter;
        SqliteFunctionType sqliteFunctionType = SqliteFunctionType.StringUtf8;
        databaseAdapter.mo658z0("IS_SUBDOMAIN", Collections4.m28627p(sqliteFunctionType, sqliteFunctionType), SqliteFunctionType.Long, true, new SqliteFunction() { // from class: B1.a
            @Override // com.adguard.mobile.multikit.common.storage.p299db.driver.SqliteFunction
            public final Object execute(Object[] objArr) {
                return DatabaseAdapterInitDecorator.m624Q0(objArr);
            }
        });
    }

    /* JADX INFO: renamed from: R0 */
    public final void m642R0() {
        final Calendar calendar = Calendar.getInstance(TimeZone.getDefault());
        DatabaseAdapter databaseAdapter = this.adapter;
        SqliteFunctionType sqliteFunctionType = SqliteFunctionType.Long;
        databaseAdapter.mo658z0("TRUNCATE_TIME", Collections4.m28627p(sqliteFunctionType, sqliteFunctionType), sqliteFunctionType, true, new SqliteFunction() { // from class: B1.b
            @Override // com.adguard.mobile.multikit.common.storage.p299db.driver.SqliteFunction
            public final Object execute(Object[] objArr) {
                return DatabaseAdapterInitDecorator.m626S0(this.f445a, calendar, objArr);
            }
        });
    }

    /* JADX INFO: renamed from: T0 */
    public final <R> R m643T0(InterfaceC10177a<? extends R> block) {
        this.latch.m35026a();
        return block.invoke();
    }

    /* JADX INFO: renamed from: U0 */
    public final void m644U0() {
        for (DatabaseTableInfo databaseTableInfo : Collections4.m28627p(StatisticsTableInfo.f681c, FilteringLogTableInfo.f680c)) {
            if (!Intrinsics3.m34262b(this.adapter.mo653k0(databaseTableInfo).m27612a(), Boolean.TRUE)) {
                this.adapter.mo637E(databaseTableInfo);
            }
        }
    }

    /* JADX INFO: renamed from: V0 */
    public final long m645V0(long utcTimestampMs, Calendar calendar) {
        calendar.setTimeInMillis(utcTimestampMs);
        calendar.set(5, 1);
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        return calendar.getTimeInMillis();
    }

    @VisibleForTesting
    /* JADX INFO: renamed from: W0 */
    public final String m646W0(String domain) {
        int i10 = 0;
        Intrinsics3.m34267g(domain, "domain");
        String strM648Y0 = m648Y0(domain);
        if (StringsJVM.m8997y(strM648Y0) || NetworkerCommonPart.m3784d(C0661e.f2609n, domain, false, 2, null)) {
            return null;
        }
        List listM9001C0 = Strings2.m9001C0(strM648Y0, new char[]{CoreConstants.DOT}, false, 0, 6, null);
        int size = listM9001C0.size();
        while (i10 < size) {
            if (this.publicSuffixes.contains(_Collections.m28223u0(_Collections.m28201d0(listM9001C0, i10), ".", null, null, 0, null, null, 62, null))) {
                return i10 > 0 ? _Collections.m28223u0(_Collections.m28201d0(listM9001C0, i10 - 1), ".", null, null, 0, null, null, 62, null) : domain;
            }
            i10++;
        }
        return domain;
    }

    @VisibleForTesting
    /* JADX INFO: renamed from: X0 */
    public final String m647X0(String domain) {
        Intrinsics3.m34267g(domain, "domain");
        Company companyM650a1 = m650a1(domain);
        if (companyM650a1 != null) {
            return companyM650a1.getName();
        }
        String strM648Y0 = m648Y0(domain);
        String strM9015N0 = strM648Y0;
        while (strM9015N0.length() > 0) {
            if (this.publicSuffixes.contains(strM9015N0)) {
                int i10 = 0;
                for (int i11 = 0; i11 < strM9015N0.length(); i11++) {
                    if (strM9015N0.charAt(i11) == '.') {
                        i10++;
                    }
                }
                if (i10 < 2) {
                    break;
                }
                return strM9015N0;
            }
            strM9015N0 = Strings2.m9015N0(strM9015N0, CoreConstants.DOT, "");
            if (strM9015N0.length() == 0) {
                break;
            }
        }
        return m646W0(strM648Y0);
    }

    /* JADX INFO: renamed from: Y0 */
    public final String m648Y0(String str) {
        String lowerCase = str.toLowerCase(Locale.ROOT);
        Intrinsics3.m34266f(lowerCase, "toLowerCase(...)");
        return Strings2.m9049e1(Strings2.m9053g1(Strings2.m9045c1(lowerCase).toString(), CoreConstants.DOT), CoreConstants.DOT);
    }

    /* JADX INFO: renamed from: Z0 */
    public final String m649Z0(String domain, Map<String, Company> domainMap) {
        for (String strM648Y0 = m648Y0(domain); Strings2.m9018P(strM648Y0, ".", false, 2, null); strM648Y0 = Strings2.m9021Q0(strM648Y0, ".", null, 2, null)) {
            if (domainMap.get(strM648Y0) != null) {
                return strM648Y0;
            }
        }
        return m646W0(domain);
    }

    @VisibleForTesting
    /* JADX INFO: renamed from: a1 */
    public final Company m650a1(String domain) {
        Intrinsics3.m34267g(domain, "domain");
        for (String strM648Y0 = m648Y0(domain); strM648Y0.length() > 0; strM648Y0 = Strings2.m9019P0(strM648Y0, CoreConstants.DOT, null, 2, null)) {
            Company company = this.domainsToCompanies.get(strM648Y0);
            if (company != null) {
                return company;
            }
            if (!Strings2.m9016O(strM648Y0, CoreConstants.DOT, false, 2, null)) {
                break;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: b1 */
    public final long m651b1(long averageTime, long nowMs, Calendar calendar) {
        long j10;
        long j11 = ((long) 24) * CoreConstants.MILLIS_IN_ONE_HOUR;
        long j12 = (nowMs - averageTime) / j11;
        if (j12 < 0) {
            return averageTime;
        }
        if (j12 < 1) {
            j10 = averageTime % CoreConstants.MILLIS_IN_ONE_HOUR;
        } else if (j12 < 8) {
            j10 = averageTime % (((long) 6) * CoreConstants.MILLIS_IN_ONE_HOUR);
        } else {
            if (j12 >= 30) {
                return m645V0(averageTime, calendar);
            }
            j10 = averageTime % j11;
        }
        return averageTime - j10;
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        m643T0(new d());
    }

    /* JADX INFO: renamed from: f0 */
    public final void m652f0() {
        m656s0();
        m654l0();
        m641P0();
        m638E0();
        m642R0();
    }

    @Override // p353h4.DatabaseAdapter
    /* JADX INFO: renamed from: k0 */
    public StorageValue<Boolean> mo653k0(DatabaseTableInfo tableInfo) {
        Intrinsics3.m34267g(tableInfo, "tableInfo");
        return (StorageValue) m643T0(new k(tableInfo));
    }

    /* JADX INFO: renamed from: l0 */
    public final void m654l0() {
        DatabaseAdapter databaseAdapter = this.adapter;
        SqliteFunctionType sqliteFunctionType = SqliteFunctionType.StringUtf8;
        databaseAdapter.mo658z0("GET_COMPANY_DOMAIN", CollectionsJVM.m28616e(sqliteFunctionType), sqliteFunctionType, true, new SqliteFunction() { // from class: B1.c
            @Override // com.adguard.mobile.multikit.common.storage.p299db.driver.SqliteFunction
            public final Object execute(Object[] objArr) {
                return DatabaseAdapterInitDecorator.m632p0(this.f447a, objArr);
            }
        });
    }

    @Override // p353h4.DatabaseAdapter
    /* JADX INFO: renamed from: m0 */
    public boolean mo655m0(DatabaseTableInfo tableInfo) {
        Intrinsics3.m34267g(tableInfo, "tableInfo");
        return ((Boolean) m643T0(new g(tableInfo))).booleanValue();
    }

    /* JADX INFO: renamed from: s0 */
    public final void m656s0() {
        DatabaseAdapter databaseAdapter = this.adapter;
        SqliteFunctionType sqliteFunctionType = SqliteFunctionType.StringUtf8;
        databaseAdapter.mo658z0("GET_COMPANY_ID", CollectionsJVM.m28616e(sqliteFunctionType), sqliteFunctionType, true, new SqliteFunction() { // from class: B1.d
            @Override // com.adguard.mobile.multikit.common.storage.p299db.driver.SqliteFunction
            public final Object execute(Object[] objArr) {
                return DatabaseAdapterInitDecorator.m634x0(this.f448a, objArr);
            }
        });
    }

    @Override // p353h4.DatabaseAdapter
    /* JADX INFO: renamed from: u0 */
    public boolean mo657u0(DatabaseTableInfo tableInfo, String sql) {
        Intrinsics3.m34267g(tableInfo, "tableInfo");
        Intrinsics3.m34267g(sql, "sql");
        return ((Boolean) m643T0(new f(tableInfo, sql))).booleanValue();
    }

    @Override // p353h4.DatabaseAdapter
    /* JADX INFO: renamed from: z0 */
    public boolean mo658z0(String name, List<? extends SqliteFunctionType> parameterTypes, SqliteFunctionType returnType, boolean deterministic, SqliteFunction function) {
        Intrinsics3.m34267g(name, "name");
        Intrinsics3.m34267g(parameterTypes, "parameterTypes");
        Intrinsics3.m34267g(returnType, "returnType");
        Intrinsics3.m34267g(function, "function");
        return ((Boolean) m643T0(new i(name, parameterTypes, returnType, deterministic, function))).booleanValue();
    }
}
