package p353k3;

import ch.qos.logback.classic.spi.CallerData;
import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.mobile.multikit.common.storage.p273db.driver.SqliteDbStatement;
import com.adguard.mobile.multikit.common.storage.p273db.driver.SqliteDriver;
import com.adguard.mobile.multikit.common.storage.p273db.driver.SqliteFunction;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import p016B6.InterfaceC0107a;
import p197V7.Strings2;
import p323h3.StorageValue;
import p323h3.SystemCallConfiguration;
import p363l3.ColumnConstraint;
import p363l3.ColumnInfo2;
import p363l3.ColumnType;
import p373m3.SqliteFunctionType;
import p376m6.NoWhenBranchMatchedException;
import p376m6.Unit;
import p383n3.UpsertQuery;
import p386n6.Iterables2;
import p386n6._Collections;
import p393o3.InterfaceC6790a;
import p393o3.InterfaceC6792c;
import p402p2.ReportedFailures;
import p402p2.SerialWorkExecutor;
import p402p2.Threading;
import p509F2.Logger2;
import p509F2.LoggerFactory;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: k3.b, reason: use source file name */
/* JADX INFO: compiled from: DatabaseAdapterImpl.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\u0098\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0014\u0018\u0000 \\2\u00020\u0001:\u0001]B)\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bB)\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\n\u0010\u000eJ!\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0019\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0019\u0010\u001b\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001d\u001a\u00020\u00162\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0011\u0010 \u001a\u0004\u0018\u00010\u001fH\u0002¢\u0006\u0004\b \u0010!J\u0017\u0010\"\u001a\u00020\u00162\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\"\u0010#J\u0019\u0010$\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b$\u0010%J+\u0010*\u001a\b\u0012\u0004\u0012\u00028\u00000)\"\u0004\b\u0000\u0010&2\u000e\u0010(\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000'H\u0002¢\u0006\u0004\b*\u0010+J/\u0010.\u001a\u00028\u0000\"\b\b\u0000\u0010&*\u00020,2\u0006\u0010-\u001a\u00028\u00002\f\u0010(\u001a\b\u0012\u0004\u0012\u00028\u00000'H\u0002¢\u0006\u0004\b.\u0010/J\u0013\u00101\u001a\u00020\u0011*\u000200H\u0002¢\u0006\u0004\b1\u00102J\u0013\u00104\u001a\u00020\u0011*\u000203H\u0002¢\u0006\u0004\b4\u00105J%\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00130)2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b&\u00106J\u0017\u00109\u001a\u00020\u00162\u0006\u00108\u001a\u000207H\u0016¢\u0006\u0004\b9\u0010:J\u001f\u0010;\u001a\u00020\u00162\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b;\u0010\u0018J\u0017\u0010<\u001a\u00020\u00162\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b<\u0010\u001eJ\u001d\u0010=\u001a\b\u0012\u0004\u0012\u00020\u00160)2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b=\u0010>J\u000f\u0010@\u001a\u00020?H\u0016¢\u0006\u0004\b@\u0010AJ\u0017\u0010B\u001a\u00020\u00162\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\bB\u0010#J\u0017\u0010C\u001a\u00020\u00162\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\bC\u0010\u001eJ=\u0010L\u001a\u00020\u00162\u0006\u0010D\u001a\u00020\u00112\f\u0010G\u001a\b\u0012\u0004\u0012\u00020F0E2\u0006\u0010H\u001a\u00020F2\u0006\u0010I\u001a\u00020\u00162\u0006\u0010K\u001a\u00020JH\u0016¢\u0006\u0004\bL\u0010MJ\u001d\u0010O\u001a\u00020\u00162\f\u0010N\u001a\b\u0012\u0004\u0012\u00020\u00110EH\u0016¢\u0006\u0004\bO\u0010PR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bQ\u0010RR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bS\u0010TR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bU\u0010VR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bW\u0010XR\u0018\u0010[\u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bY\u0010Z¨\u0006^"}, m19802d2 = {"Lk3/b;", "Lk3/a;", "Lk3/c;", "dbInfo", "Lo3/a;", "fsAdapter", "Lh3/f;", "systemCallConfiguration", "Lp2/K;", "serial", "<init>", "(Lk3/c;Lo3/a;Lh3/f;Lp2/K;)V", "Lp2/M;", "threading", "(Lk3/c;Lo3/a;Lh3/f;Lp2/M;)V", "Lk3/d;", "tableInfo", "", "sql", "Lk3/g;", "N0", "(Lk3/d;Ljava/lang/String;)Lk3/g;", "", "v0", "(Lk3/d;Ljava/lang/String;)Z", "o0", "(Lk3/d;)Ljava/lang/String;", "M0", "(Ljava/lang/String;)Lk3/g;", "s0", "(Lk3/d;)Z", "Lcom/adguard/mobile/multikit/common/storage/db/driver/SqliteDriver;", "L0", "()Lcom/adguard/mobile/multikit/common/storage/db/driver/SqliteDriver;", "A0", "(Ljava/lang/String;)Z", "O0", "(Lk3/d;)Ljava/lang/Boolean;", "R", "Lkotlin/Function0;", "block", "Lh3/e;", "D0", "(LB6/a;)Lh3/e;", "", "defaultValue", "H0", "(Ljava/lang/Object;LB6/a;)Ljava/lang/Object;", "Ll3/c;", "Q0", "(Ll3/c;)Ljava/lang/String;", "Ll3/a;", "P0", "(Ll3/a;)Ljava/lang/String;", "(Lk3/d;Ljava/lang/String;)Lh3/e;", "Ln3/a;", "query", "l0", "(Ln3/a;)Z", "K0", "G0", "t", "(Lk3/d;)Lh3/e;", "Lm6/E;", "close", "()V", "F0", "r0", Action.NAME_ATTRIBUTE, "", "Lm3/a;", "parameterTypes", "returnType", "deterministic", "Lcom/adguard/mobile/multikit/common/storage/db/driver/SqliteFunction;", "function", "f0", "(Ljava/lang/String;Ljava/util/List;Lm3/a;ZLcom/adguard/mobile/multikit/common/storage/db/driver/SqliteFunction;)Z", "statements", "y0", "(Ljava/util/List;)Z", "e", "Lk3/c;", IntegerTokenConverter.CONVERTER_KEY, "Lo3/a;", "j", "Lh3/f;", "k", "Lp2/K;", "l", "Lcom/adguard/mobile/multikit/common/storage/db/driver/SqliteDriver;", "driver", "m", "b", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class DatabaseAdapterImpl implements DatabaseAdapter {

    /* JADX INFO: renamed from: n */
    public static final Logger2 f16589n = LoggerFactory.f1319a.m1582b(Reflection.m19809b(DatabaseAdapterImpl.class));

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final DatabaseInfo dbInfo;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final InterfaceC6790a fsAdapter;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final SystemCallConfiguration systemCallConfiguration;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final SerialWorkExecutor serial;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public SqliteDriver driver;

    /* JADX INFO: renamed from: k3.b$a */
    /* JADX INFO: compiled from: DatabaseAdapterImpl.kt */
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
            DatabaseAdapterImpl.this.close();
        }
    }

    /* JADX INFO: renamed from: k3.b$c */
    /* JADX INFO: compiled from: DatabaseAdapterImpl.kt */
    @Metadata(m19801d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class c extends Lambda implements InterfaceC0107a<Boolean> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ List<String> f16597i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(List<String> list) {
            super(0);
            this.f16597i = list;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p016B6.InterfaceC0107a
        public final Boolean invoke() {
            SqliteDriver sqliteDriverM19251L0 = DatabaseAdapterImpl.this.m19251L0();
            return sqliteDriverM19251L0 == null ? Boolean.FALSE : Boolean.valueOf(sqliteDriverM19251L0.m11851b(this.f16597i));
        }
    }

    /* JADX INFO: renamed from: k3.b$d */
    /* JADX INFO: compiled from: DatabaseAdapterImpl.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Ll3/b;", "col", "", "a", "(Ll3/b;)Ljava/lang/CharSequence;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class d extends Lambda implements Function1<ColumnInfo2, CharSequence> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ boolean f16599i;

        /* JADX INFO: renamed from: k3.b$d$a */
        /* JADX INFO: compiled from: DatabaseAdapterImpl.kt */
        @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Ll3/a;", "it", "", "a", "(Ll3/a;)Ljava/lang/CharSequence;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<ColumnConstraint, CharSequence> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DatabaseAdapterImpl f16600e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(DatabaseAdapterImpl databaseAdapterImpl) {
                super(1);
                this.f16600e = databaseAdapterImpl;
            }

            @Override // p522kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final CharSequence invoke(ColumnConstraint it) {
                Intrinsics.m19859f(it, "it");
                return this.f16600e.m19255P0(it);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(boolean z9) {
            super(1);
            this.f16599i = z9;
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final CharSequence invoke(ColumnInfo2 col) {
            Collection collectionM19994b;
            Intrinsics.m19859f(col, "col");
            String strM19256Q0 = DatabaseAdapterImpl.this.m19256Q0(col.getColumnType());
            if (this.f16599i) {
                List<ColumnConstraint> listM19994b = col.m19994b();
                collectionM19994b = new ArrayList();
                for (Object obj : listM19994b) {
                    if (!(((ColumnConstraint) obj) instanceof ColumnConstraint.d)) {
                        collectionM19994b.add(obj);
                    }
                }
            } else {
                collectionM19994b = col.m19994b();
            }
            String strM21932v0 = _Collections.m21932v0(collectionM19994b, " ", " ", null, 0, null, new a(DatabaseAdapterImpl.this), 28, null);
            return Strings2.m7191c1(col.getCh.qos.logback.core.joran.action.Action.NAME_ATTRIBUTE java.lang.String() + " " + strM19256Q0 + strM21932v0).toString();
        }
    }

    /* JADX INFO: renamed from: k3.b$e */
    /* JADX INFO: compiled from: DatabaseAdapterImpl.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class e extends Lambda implements InterfaceC0107a<Unit> {
        public e() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            SqliteDriver sqliteDriver = DatabaseAdapterImpl.this.driver;
            if (sqliteDriver != null) {
                sqliteDriver.m11852c();
            }
            DatabaseAdapterImpl.this.driver = null;
        }
    }

    /* JADX INFO: renamed from: k3.b$f */
    /* JADX INFO: compiled from: DatabaseAdapterImpl.kt */
    @Metadata(m19801d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class f extends Lambda implements InterfaceC0107a<Boolean> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ DatabaseTableInfo f16603i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(DatabaseTableInfo databaseTableInfo) {
            super(0);
            this.f16603i = databaseTableInfo;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p016B6.InterfaceC0107a
        public final Boolean invoke() {
            return Boolean.valueOf(DatabaseAdapterImpl.this.m19258s0(this.f16603i));
        }
    }

    /* JADX INFO: renamed from: k3.b$g */
    /* JADX INFO: compiled from: DatabaseAdapterImpl.kt */
    @Metadata(m19801d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class g extends Lambda implements InterfaceC0107a<Boolean> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ DatabaseTableInfo f16605i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ String f16606j;

        /* JADX INFO: renamed from: k3.b$g$a */
        /* JADX INFO: compiled from: DatabaseAdapterImpl.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m19802d2 = {"<anonymous>", "", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
        public static final class a extends Lambda implements InterfaceC0107a<String> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DatabaseTableInfo f16607e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ String f16608i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(DatabaseTableInfo databaseTableInfo, String str) {
                super(0);
                this.f16607e = databaseTableInfo;
                this.f16608i = str;
            }

            @Override // p016B6.InterfaceC0107a
            public final String invoke() {
                return "delete from " + this.f16607e.getCh.qos.logback.core.joran.action.Action.NAME_ATTRIBUTE java.lang.String() + " sql=" + this.f16608i;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(DatabaseTableInfo databaseTableInfo, String str) {
            super(0);
            this.f16605i = databaseTableInfo;
            this.f16606j = str;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p016B6.InterfaceC0107a
        public final Boolean invoke() {
            DatabaseAdapterImpl.f16589n.mo1493e(new a(this.f16605i, this.f16606j));
            return Boolean.valueOf(DatabaseAdapterImpl.this.m19259v0(this.f16605i, this.f16606j));
        }
    }

    /* JADX INFO: renamed from: k3.b$h */
    /* JADX INFO: compiled from: DatabaseAdapterImpl.kt */
    @Metadata(m19801d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class h extends Lambda implements InterfaceC0107a<Boolean> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ DatabaseTableInfo f16610i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(DatabaseTableInfo databaseTableInfo) {
            super(0);
            this.f16610i = databaseTableInfo;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p016B6.InterfaceC0107a
        public final Boolean invoke() {
            return Boolean.valueOf(DatabaseAdapterImpl.this.m19248A0("DROP TABLE IF EXISTS " + this.f16610i.getCh.qos.logback.core.joran.action.Action.NAME_ATTRIBUTE java.lang.String()));
        }
    }

    /* JADX INFO: renamed from: k3.b$i */
    /* JADX INFO: compiled from: DatabaseAdapterImpl.kt */
    @Metadata(m19801d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class i extends Lambda implements InterfaceC0107a<Boolean> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ String f16612i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(String str) {
            super(0);
            this.f16612i = str;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p016B6.InterfaceC0107a
        public final Boolean invoke() {
            return Boolean.valueOf(DatabaseAdapterImpl.this.m19248A0(this.f16612i));
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* JADX INFO: renamed from: k3.b$j */
    /* JADX INFO: compiled from: DatabaseAdapterImpl.kt */
    @Metadata(m19801d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"R", "Lh3/e;", "a", "()Lh3/e;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class j<R> extends Lambda implements InterfaceC0107a<StorageValue<? extends R>> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ InterfaceC0107a<R> f16614i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public j(InterfaceC0107a<? extends R> interfaceC0107a) {
            super(0);
            this.f16614i = interfaceC0107a;
        }

        @Override // p016B6.InterfaceC0107a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final StorageValue<R> invoke() {
            if (DatabaseAdapterImpl.this.systemCallConfiguration.getUseSystemCalls().m23011a()) {
                return new StorageValue.b(this.f16614i.invoke());
            }
            DatabaseAdapterImpl.f16589n.warn("System calls are disabled, can't execute synchronously the block");
            return StorageValue.a.f13736a;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* JADX INFO: renamed from: k3.b$k */
    /* JADX INFO: compiled from: DatabaseAdapterImpl.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0000\u001a\u0002H\u0001\"\b\b\u0000\u0010\u0001*\u00020\u0002H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"<anonymous>", "R", "", "invoke", "()Ljava/lang/Object;"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class k<R> extends Lambda implements InterfaceC0107a<R> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ R f16616i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ InterfaceC0107a<R> f16617j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public k(R r9, InterfaceC0107a<? extends R> interfaceC0107a) {
            super(0);
            this.f16616i = r9;
            this.f16617j = interfaceC0107a;
        }

        @Override // p016B6.InterfaceC0107a
        public final R invoke() {
            if (DatabaseAdapterImpl.this.systemCallConfiguration.getUseSystemCalls().m23011a()) {
                return this.f16617j.invoke();
            }
            DatabaseAdapterImpl.f16589n.warn("System calls are disabled, can't execute synchronously the block");
            return this.f16616i;
        }
    }

    /* JADX INFO: renamed from: k3.b$l */
    /* JADX INFO: compiled from: DatabaseAdapterImpl.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m19802d2 = {"<anonymous>", "", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class l extends Lambda implements InterfaceC0107a<String> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f16618e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(String str) {
            super(0);
            this.f16618e = str;
        }

        @Override // p016B6.InterfaceC0107a
        public final String invoke() {
            return "Can't open DB at " + this.f16618e;
        }
    }

    /* JADX INFO: renamed from: k3.b$m */
    /* JADX INFO: compiled from: DatabaseAdapterImpl.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m19802d2 = {"<anonymous>", "", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class m extends Lambda implements InterfaceC0107a<String> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f16619e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public m(String str) {
            super(0);
            this.f16619e = str;
        }

        @Override // p016B6.InterfaceC0107a
        public final String invoke() {
            return "Database opened at " + this.f16619e;
        }
    }

    /* JADX INFO: renamed from: k3.b$n */
    /* JADX INFO: compiled from: DatabaseAdapterImpl.kt */
    @Metadata(m19801d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class n extends Lambda implements InterfaceC0107a<Boolean> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ String f16621i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ List<SqliteFunctionType> f16622j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ SqliteFunctionType f16623k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ boolean f16624l;

        /* JADX INFO: renamed from: m */
        public final /* synthetic */ SqliteFunction f16625m;

        /* JADX INFO: renamed from: k3.b$n$a */
        /* JADX INFO: compiled from: DatabaseAdapterImpl.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m19802d2 = {"<anonymous>", "", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
        public static final class a extends Lambda implements InterfaceC0107a<String> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ String f16626e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(String str) {
                super(0);
                this.f16626e = str;
            }

            @Override // p016B6.InterfaceC0107a
            public final String invoke() {
                return "Failed to create function " + this.f16626e;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public n(String str, List<? extends SqliteFunctionType> list, SqliteFunctionType sqliteFunctionType, boolean z9, SqliteFunction sqliteFunction) {
            super(0);
            this.f16621i = str;
            this.f16622j = list;
            this.f16623k = sqliteFunctionType;
            this.f16624l = z9;
            this.f16625m = sqliteFunction;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p016B6.InterfaceC0107a
        public final Boolean invoke() {
            SqliteDriver sqliteDriverM19251L0 = DatabaseAdapterImpl.this.m19251L0();
            if (sqliteDriverM19251L0 == null) {
                return Boolean.FALSE;
            }
            boolean zM11857h = sqliteDriverM19251L0.m11857h(this.f16621i, this.f16622j, this.f16623k, this.f16624l, this.f16625m);
            if (!zM11857h) {
                DatabaseAdapterImpl.f16589n.mo1490b(new a(this.f16621i));
            }
            return Boolean.valueOf(zM11857h);
        }
    }

    /* JADX INFO: renamed from: k3.b$o */
    /* JADX INFO: compiled from: DatabaseAdapterImpl.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lk3/g;", "a", "()Lk3/g;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class o extends Lambda implements InterfaceC0107a<RowIterator> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ DatabaseTableInfo f16628i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ String f16629j;

        /* JADX INFO: renamed from: k3.b$o$a */
        /* JADX INFO: compiled from: DatabaseAdapterImpl.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m19802d2 = {"<anonymous>", "", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
        public static final class a extends Lambda implements InterfaceC0107a<String> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DatabaseTableInfo f16630e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ String f16631i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(DatabaseTableInfo databaseTableInfo, String str) {
                super(0);
                this.f16630e = databaseTableInfo;
                this.f16631i = str;
            }

            @Override // p016B6.InterfaceC0107a
            public final String invoke() {
                return "select(tableInfo=" + this.f16630e.getCh.qos.logback.core.joran.action.Action.NAME_ATTRIBUTE java.lang.String() + ", sql=" + this.f16631i + ")";
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public o(DatabaseTableInfo databaseTableInfo, String str) {
            super(0);
            this.f16628i = databaseTableInfo;
            this.f16629j = str;
        }

        @Override // p016B6.InterfaceC0107a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final RowIterator invoke() {
            DatabaseAdapterImpl.f16589n.mo1493e(new a(this.f16628i, this.f16629j));
            return DatabaseAdapterImpl.this.m19253N0(this.f16628i, this.f16629j);
        }
    }

    /* JADX INFO: renamed from: k3.b$p */
    /* JADX INFO: compiled from: DatabaseAdapterImpl.kt */
    @Metadata(m19801d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class p extends Lambda implements InterfaceC0107a<Boolean> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ DatabaseTableInfo f16633i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public p(DatabaseTableInfo databaseTableInfo) {
            super(0);
            this.f16633i = databaseTableInfo;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p016B6.InterfaceC0107a
        public final Boolean invoke() {
            return DatabaseAdapterImpl.this.m19254O0(this.f16633i);
        }
    }

    /* JADX INFO: renamed from: k3.b$q */
    /* JADX INFO: compiled from: DatabaseAdapterImpl.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m19802d2 = {"<anonymous>", "", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class q extends Lambda implements InterfaceC0107a<String> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ DatabaseTableInfo f16634e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public q(DatabaseTableInfo databaseTableInfo) {
            super(0);
            this.f16634e = databaseTableInfo;
        }

        @Override // p016B6.InterfaceC0107a
        public final String invoke() {
            return "Table " + this.f16634e.getCh.qos.logback.core.joran.action.Action.NAME_ATTRIBUTE java.lang.String() + " does not exist";
        }
    }

    /* JADX INFO: renamed from: k3.b$r */
    /* JADX INFO: compiled from: DatabaseAdapterImpl.kt */
    @Metadata(m19801d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class r extends Lambda implements InterfaceC0107a<Boolean> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ UpsertQuery f16635e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ DatabaseAdapterImpl f16636i;

        /* JADX INFO: renamed from: k3.b$r$a */
        /* JADX INFO: compiled from: DatabaseAdapterImpl.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m19802d2 = {"<anonymous>", "", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
        public static final class a extends Lambda implements InterfaceC0107a<String> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ UpsertQuery f16637e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(UpsertQuery upsertQuery) {
                super(0);
                this.f16637e = upsertQuery;
            }

            @Override // p016B6.InterfaceC0107a
            public final String invoke() {
                return "upsert into " + this.f16637e.getTableInfo().getCh.qos.logback.core.joran.action.Action.NAME_ATTRIBUTE java.lang.String() + " rows=" + this.f16637e.m21841a().size();
            }
        }

        /* JADX INFO: renamed from: k3.b$r$b */
        /* JADX INFO: compiled from: DatabaseAdapterImpl.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m19802d2 = {"<anonymous>", "", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
        public static final class b extends Lambda implements InterfaceC0107a<String> {

            /* JADX INFO: renamed from: e */
            public static final b f16638e = new b();

            public b() {
                super(0);
            }

            @Override // p016B6.InterfaceC0107a
            public final String invoke() {
                return "No data to upsert";
            }
        }

        /* JADX INFO: renamed from: k3.b$r$c */
        /* JADX INFO: compiled from: DatabaseAdapterImpl.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m19802d2 = {"<anonymous>", "", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
        public static final class c extends Lambda implements InterfaceC0107a<String> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DatabaseTableInfo f16639e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(DatabaseTableInfo databaseTableInfo) {
                super(0);
                this.f16639e = databaseTableInfo;
            }

            @Override // p016B6.InterfaceC0107a
            public final String invoke() {
                return "Batch upsert failed for table " + this.f16639e.getCh.qos.logback.core.joran.action.Action.NAME_ATTRIBUTE java.lang.String();
            }
        }

        /* JADX INFO: renamed from: k3.b$r$d */
        /* JADX INFO: compiled from: DatabaseAdapterImpl.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m19802d2 = {"<anonymous>", "", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
        public static final class d extends Lambda implements InterfaceC0107a<String> {

            /* JADX INFO: renamed from: e */
            public static final d f16640e = new d();

            public d() {
                super(0);
            }

            @Override // p016B6.InterfaceC0107a
            public final String invoke() {
                return "No columns to upsert";
            }
        }

        /* JADX INFO: renamed from: k3.b$r$e */
        /* JADX INFO: compiled from: DatabaseAdapterImpl.kt */
        @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\r\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"", "it", "", "a", "(Ljava/lang/String;)Ljava/lang/CharSequence;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class e extends Lambda implements Function1<String, CharSequence> {

            /* JADX INFO: renamed from: e */
            public static final e f16641e = new e();

            public e() {
                super(1);
            }

            @Override // p522kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final CharSequence invoke(String it) {
                Intrinsics.m19859f(it, "it");
                return it + " = excluded." + it;
            }
        }

        /* JADX INFO: renamed from: k3.b$r$f */
        /* JADX INFO: compiled from: DatabaseAdapterImpl.kt */
        @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\r\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"", "it", "", "a", "(Ljava/lang/String;)Ljava/lang/CharSequence;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class f extends Lambda implements Function1<String, CharSequence> {

            /* JADX INFO: renamed from: e */
            public static final f f16642e = new f();

            public f() {
                super(1);
            }

            @Override // p522kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final CharSequence invoke(String it) {
                Intrinsics.m19859f(it, "it");
                return CallerData.f8635NA;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public r(UpsertQuery upsertQuery, DatabaseAdapterImpl databaseAdapterImpl) {
            super(0);
            this.f16635e = upsertQuery;
            this.f16636i = databaseAdapterImpl;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p016B6.InterfaceC0107a
        public final Boolean invoke() {
            Set setKeySet;
            StringBuilder sb;
            DatabaseAdapterImpl.f16589n.mo1493e(new a(this.f16635e));
            if (this.f16635e.m21841a().isEmpty()) {
                DatabaseAdapterImpl.f16589n.mo1490b(b.f16638e);
                return Boolean.FALSE;
            }
            Map map = (Map) _Collections.m21925o0(this.f16635e.m21841a());
            if (map == null || (setKeySet = map.keySet()) == null) {
                DatabaseAdapterImpl.f16589n.mo1490b(d.f16640e);
                return Boolean.FALSE;
            }
            DatabaseTableInfo tableInfo = this.f16635e.getTableInfo();
            this.f16636i.m19258s0(tableInfo);
            List<ColumnInfo2> listM19267a = tableInfo.m19267a();
            ArrayList arrayList = new ArrayList();
            for (Object obj : listM19267a) {
                List<ColumnConstraint> listM19994b = ((ColumnInfo2) obj).m19994b();
                if (!(listM19994b instanceof Collection) || !listM19994b.isEmpty()) {
                    Iterator<T> it = listM19994b.iterator();
                    while (it.hasNext()) {
                        if (((ColumnConstraint) it.next()) instanceof ColumnConstraint.d) {
                            arrayList.add(obj);
                            break;
                        }
                    }
                }
            }
            ArrayList arrayList2 = new ArrayList(Iterables2.m22336x(arrayList, 10));
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                arrayList2.add(((ColumnInfo2) it2.next()).getCh.qos.logback.core.joran.action.Action.NAME_ATTRIBUTE java.lang.String());
            }
            ArrayList arrayList3 = new ArrayList();
            for (Object obj2 : setKeySet) {
                if (!arrayList2.contains((String) obj2)) {
                    arrayList3.add(obj2);
                }
            }
            String strM21932v0 = _Collections.m21932v0(arrayList3, ", ", null, null, 0, null, e.f16641e, 30, null);
            StringBuilder sb2 = new StringBuilder();
            sb2.append("INSERT INTO " + tableInfo.getCh.qos.logback.core.joran.action.Action.NAME_ATTRIBUTE java.lang.String() + " (" + _Collections.m21932v0(setKeySet, ", ", null, null, 0, null, null, 62, null) + ") VALUES (" + _Collections.m21932v0(setKeySet, ", ", null, null, 0, null, f.f16642e, 30, null) + ")");
            if (!arrayList2.isEmpty()) {
                sb = sb2;
                sb.append(" ON CONFLICT(" + _Collections.m21932v0(arrayList2, ", ", null, null, 0, null, null, 62, null) + ") DO UPDATE SET " + strM21932v0);
            } else {
                sb = sb2;
            }
            String string = sb.toString();
            Intrinsics.m19858e(string, "toString(...)");
            SqliteDriver sqliteDriverM19251L0 = this.f16636i.m19251L0();
            if (sqliteDriverM19251L0 != null && !this.f16635e.m21841a().isEmpty()) {
                boolean zM11850a = sqliteDriverM19251L0.m11850a(string, this.f16635e.m21841a(), _Collections.m21902Z0(setKeySet));
                if (!zM11850a) {
                    DatabaseAdapterImpl.f16589n.mo1490b(new c(tableInfo));
                }
                return Boolean.valueOf(zM11850a);
            }
            return Boolean.FALSE;
        }
    }

    public DatabaseAdapterImpl(DatabaseInfo databaseInfo, InterfaceC6790a interfaceC6790a, SystemCallConfiguration systemCallConfiguration, SerialWorkExecutor serialWorkExecutor) {
        this.dbInfo = databaseInfo;
        this.fsAdapter = interfaceC6790a;
        this.systemCallConfiguration = systemCallConfiguration;
        this.serial = serialWorkExecutor;
        systemCallConfiguration.m15361a(new a());
    }

    /* JADX INFO: renamed from: A0 */
    public final boolean m19248A0(String sql) {
        SqliteDriver sqliteDriverM19251L0 = m19251L0();
        if (sqliteDriverM19251L0 == null) {
            return false;
        }
        return sqliteDriverM19251L0.m11853d(sql);
    }

    /* JADX INFO: renamed from: D0 */
    public final <R> StorageValue<R> m19249D0(InterfaceC0107a<? extends R> block) {
        return (StorageValue) ReportedFailures.m22956a(this.serial, new j(block));
    }

    @Override // p353k3.DatabaseAdapter
    /* JADX INFO: renamed from: F0 */
    public boolean mo19227F0(String sql) {
        Intrinsics.m19859f(sql, "sql");
        return ((Boolean) m19250H0(Boolean.FALSE, new i(sql))).booleanValue();
    }

    @Override // p353k3.DatabaseAdapter
    /* JADX INFO: renamed from: G0 */
    public boolean mo19228G0(DatabaseTableInfo tableInfo) {
        Intrinsics.m19859f(tableInfo, "tableInfo");
        return ((Boolean) m19250H0(Boolean.FALSE, new h(tableInfo))).booleanValue();
    }

    /* JADX INFO: renamed from: H0 */
    public final <R> R m19250H0(R defaultValue, InterfaceC0107a<? extends R> block) {
        return (R) ReportedFailures.m22956a(this.serial, new k(defaultValue, block));
    }

    @Override // p353k3.DatabaseAdapter
    /* JADX INFO: renamed from: K0 */
    public boolean mo19229K0(DatabaseTableInfo tableInfo, String sql) {
        Intrinsics.m19859f(tableInfo, "tableInfo");
        Intrinsics.m19859f(sql, "sql");
        return ((Boolean) m19250H0(Boolean.FALSE, new g(tableInfo, sql))).booleanValue();
    }

    /* JADX INFO: renamed from: L0 */
    public final SqliteDriver m19251L0() {
        SqliteDriver sqliteDriver = this.driver;
        if (sqliteDriver != null) {
            return sqliteDriver;
        }
        InterfaceC6792c parent = this.dbInfo.getUrl().getParent();
        if (parent != null) {
            this.fsAdapter.mo18829n(parent);
        }
        SqliteDriver sqliteDriver2 = new SqliteDriver();
        String strMo22545a = this.dbInfo.getUrl().mo22545a();
        if (!sqliteDriver2.m11855f(strMo22545a)) {
            f16589n.mo1490b(new l(strMo22545a));
            return null;
        }
        this.driver = sqliteDriver2;
        f16589n.mo1493e(new m(strMo22545a));
        return sqliteDriver2;
    }

    /* JADX INFO: renamed from: M0 */
    public final RowIterator m19252M0(String sql) {
        SqliteDbStatement sqliteDbStatementM11856g;
        SqliteDriver sqliteDriver = this.driver;
        if (sqliteDriver == null || (sqliteDbStatementM11856g = sqliteDriver.m11856g(sql)) == null) {
            return null;
        }
        return new RowIteratorImpl(sqliteDbStatementM11856g);
    }

    /* JADX INFO: renamed from: N0 */
    public final RowIterator m19253N0(DatabaseTableInfo tableInfo, String sql) {
        m19258s0(tableInfo);
        return m19252M0(sql);
    }

    /* JADX INFO: renamed from: O0 */
    public final Boolean m19254O0(DatabaseTableInfo tableInfo) {
        SqliteDriver sqliteDriverM19251L0 = m19251L0();
        if (sqliteDriverM19251L0 == null) {
            return null;
        }
        SqliteDbStatement sqliteDbStatementM11856g = sqliteDriverM19251L0.m11856g("SELECT name FROM sqlite_master WHERE type='table' AND name='" + tableInfo.getCh.qos.logback.core.joran.action.Action.NAME_ATTRIBUTE java.lang.String() + "'");
        if (sqliteDbStatementM11856g == null) {
            return null;
        }
        boolean zM11849g = sqliteDbStatementM11856g.m11849g();
        sqliteDbStatementM11856g.m11848f();
        if (!zM11849g) {
            f16589n.mo1490b(new q(tableInfo));
        }
        return Boolean.valueOf(zM11849g);
    }

    /* JADX INFO: renamed from: P0 */
    public final String m19255P0(ColumnConstraint columnConstraint) {
        if (columnConstraint instanceof ColumnConstraint.d) {
            return "PRIMARY KEY";
        }
        if (columnConstraint instanceof ColumnConstraint.c) {
            return "NOT NULL";
        }
        if (columnConstraint instanceof ColumnConstraint.a) {
            return "AUTOINCREMENT";
        }
        if (!(columnConstraint instanceof ColumnConstraint.Default)) {
            throw new NoWhenBranchMatchedException();
        }
        return "DEFAULT '" + ((ColumnConstraint.Default) columnConstraint).getValue() + "'";
    }

    /* JADX INFO: renamed from: Q0 */
    public final String m19256Q0(ColumnType columnType) {
        if (columnType instanceof ColumnType.a) {
            return "INTEGER";
        }
        if (columnType instanceof ColumnType.c) {
            return "TEXT";
        }
        if (columnType instanceof ColumnType.b) {
            return "INTEGER";
        }
        throw new NoWhenBranchMatchedException();
    }

    @Override // p353k3.DatabaseAdapter
    /* JADX INFO: renamed from: R */
    public StorageValue<RowIterator> mo19230R(DatabaseTableInfo tableInfo, String sql) {
        Intrinsics.m19859f(tableInfo, "tableInfo");
        Intrinsics.m19859f(sql, "sql");
        return m19249D0(new o(tableInfo, sql));
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        m19250H0(Unit.f18551a, new e());
    }

    @Override // p353k3.DatabaseAdapter
    /* JADX INFO: renamed from: f0 */
    public boolean mo19231f0(String name, List<? extends SqliteFunctionType> parameterTypes, SqliteFunctionType returnType, boolean deterministic, SqliteFunction function) {
        Intrinsics.m19859f(name, "name");
        Intrinsics.m19859f(parameterTypes, "parameterTypes");
        Intrinsics.m19859f(returnType, "returnType");
        Intrinsics.m19859f(function, "function");
        return ((Boolean) m19250H0(Boolean.FALSE, new n(name, parameterTypes, returnType, deterministic, function))).booleanValue();
    }

    @Override // p353k3.DatabaseAdapter
    /* JADX INFO: renamed from: l0 */
    public boolean mo19232l0(UpsertQuery query) {
        Intrinsics.m19859f(query, "query");
        return ((Boolean) m19250H0(Boolean.FALSE, new r(query, this))).booleanValue();
    }

    /* JADX INFO: renamed from: o0 */
    public final String m19257o0(DatabaseTableInfo tableInfo) {
        List<ColumnInfo2> listM19267a = tableInfo.m19267a();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listM19267a) {
            List<ColumnConstraint> listM19994b = ((ColumnInfo2) obj).m19994b();
            if (!(listM19994b instanceof Collection) || !listM19994b.isEmpty()) {
                Iterator<T> it = listM19994b.iterator();
                while (it.hasNext()) {
                    if (((ColumnConstraint) it.next()) instanceof ColumnConstraint.d) {
                        arrayList.add(obj);
                        break;
                    }
                }
            }
        }
        ArrayList arrayList2 = new ArrayList(Iterables2.m22336x(arrayList, 10));
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            arrayList2.add(((ColumnInfo2) it2.next()).getCh.qos.logback.core.joran.action.Action.NAME_ATTRIBUTE java.lang.String());
        }
        boolean z9 = arrayList2.size() > 1;
        return "CREATE TABLE IF NOT EXISTS " + tableInfo.getCh.qos.logback.core.joran.action.Action.NAME_ATTRIBUTE java.lang.String() + " (" + _Collections.m21932v0(tableInfo.m19267a(), ", ", null, null, 0, null, new d(z9), 30, null) + (z9 ? ", PRIMARY KEY (" + _Collections.m21932v0(arrayList2, ", ", null, null, 0, null, null, 62, null) + ")" : "") + ")";
    }

    @Override // p353k3.DatabaseAdapter
    /* JADX INFO: renamed from: r0 */
    public boolean mo19233r0(DatabaseTableInfo tableInfo) {
        Intrinsics.m19859f(tableInfo, "tableInfo");
        return ((Boolean) m19250H0(Boolean.FALSE, new f(tableInfo))).booleanValue();
    }

    /* JADX INFO: renamed from: s0 */
    public final boolean m19258s0(DatabaseTableInfo tableInfo) {
        if (Intrinsics.m19854a(m19254O0(tableInfo), Boolean.TRUE)) {
            return true;
        }
        return m19248A0(m19257o0(tableInfo));
    }

    @Override // p353k3.DatabaseAdapter
    /* JADX INFO: renamed from: t */
    public StorageValue<Boolean> mo19234t(DatabaseTableInfo tableInfo) {
        Intrinsics.m19859f(tableInfo, "tableInfo");
        return m19249D0(new p(tableInfo));
    }

    /* JADX INFO: renamed from: v0 */
    public final boolean m19259v0(DatabaseTableInfo tableInfo, String sql) {
        m19258s0(tableInfo);
        return m19248A0(sql);
    }

    @Override // p353k3.DatabaseAdapter
    /* JADX INFO: renamed from: y0 */
    public boolean mo19235y0(List<String> statements) {
        Intrinsics.m19859f(statements, "statements");
        return ((Boolean) m19250H0(Boolean.FALSE, new c(statements))).booleanValue();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public DatabaseAdapterImpl(DatabaseInfo dbInfo, InterfaceC6790a fsAdapter, SystemCallConfiguration systemCallConfiguration, Threading threading) {
        Intrinsics.m19859f(dbInfo, "dbInfo");
        Intrinsics.m19859f(fsAdapter, "fsAdapter");
        Intrinsics.m19859f(systemCallConfiguration, "systemCallConfiguration");
        Intrinsics.m19859f(threading, "threading");
        String lowerCase = dbInfo.getUrl().mo22547c().toLowerCase(Locale.ROOT);
        Intrinsics.m19858e(lowerCase, "toLowerCase(...)");
        this(dbInfo, fsAdapter, systemCallConfiguration, threading.mo22973b(lowerCase + "-database-adapter"));
    }
}
