package p353h4;

import ch.qos.logback.classic.spi.CallerData;
import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.mobile.multikit.common.storage.p299db.driver.SqliteDbStatement;
import com.adguard.mobile.multikit.common.storage.p299db.driver.SqliteDriver;
import com.adguard.mobile.multikit.common.storage.p299db.driver.SqliteFunction;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Logger2;
import kotlin.LoggerFactory;
import p139N8.Strings2;
import p320e4.StorageValue;
import p320e4.SystemCallConfiguration;
import p323e7.NoWhenBranchMatchedException;
import p323e7.Unit;
import p334f7.Iterables2;
import p334f7._Collections;
import p364i4.ColumnConstraint;
import p364i4.ColumnInfo2;
import p364i4.ColumnType;
import p375j4.SqliteFunctionType;
import p386k4.UpsertQuery;
import p397l4.InterfaceC9494c;
import p397l4.InterfaceC9496e;
import p407m3.ReportedFailures;
import p407m3.SerialWorkExecutor;
import p407m3.Threading;
import p488t7.InterfaceC10177a;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: h4.b, reason: use source file name */
/* JADX INFO: compiled from: DatabaseAdapterImpl.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u0098\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0014\u0018\u0000 ]2\u00020\u0001:\u0001^B)\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bB)\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\n\u0010\u000eJ!\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0019\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0019\u0010\u001b\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001d\u001a\u00020\u00162\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0011\u0010 \u001a\u0004\u0018\u00010\u001fH\u0002¢\u0006\u0004\b \u0010!J\u0017\u0010\"\u001a\u00020\u00162\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\"\u0010#J\u0019\u0010$\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b$\u0010%J+\u0010*\u001a\b\u0012\u0004\u0012\u00028\u00000)\"\u0004\b\u0000\u0010&2\u000e\u0010(\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000'H\u0002¢\u0006\u0004\b*\u0010+J/\u0010.\u001a\u00028\u0000\"\b\b\u0000\u0010&*\u00020,2\u0006\u0010-\u001a\u00028\u00002\f\u0010(\u001a\b\u0012\u0004\u0012\u00028\u00000'H\u0002¢\u0006\u0004\b.\u0010/J\u0013\u00101\u001a\u00020\u0011*\u000200H\u0002¢\u0006\u0004\b1\u00102J\u0013\u00104\u001a\u00020\u0011*\u000203H\u0002¢\u0006\u0004\b4\u00105J%\u00106\u001a\b\u0012\u0004\u0012\u00020\u00130)2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b6\u00107J\u0017\u0010:\u001a\u00020\u00162\u0006\u00109\u001a\u000208H\u0016¢\u0006\u0004\b:\u0010;J\u001f\u0010<\u001a\u00020\u00162\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b<\u0010\u0018J\u0017\u0010=\u001a\u00020\u00162\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b=\u0010\u001eJ\u001d\u0010>\u001a\b\u0012\u0004\u0012\u00020\u00160)2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b>\u0010?J\u000f\u0010A\u001a\u00020@H\u0016¢\u0006\u0004\bA\u0010BJ\u0017\u0010C\u001a\u00020\u00162\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\bC\u0010#J\u0017\u0010D\u001a\u00020\u00162\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\bD\u0010\u001eJ=\u0010M\u001a\u00020\u00162\u0006\u0010E\u001a\u00020\u00112\f\u0010H\u001a\b\u0012\u0004\u0012\u00020G0F2\u0006\u0010I\u001a\u00020G2\u0006\u0010J\u001a\u00020\u00162\u0006\u0010L\u001a\u00020KH\u0016¢\u0006\u0004\bM\u0010NJ\u001d\u0010P\u001a\u00020\u00162\f\u0010O\u001a\b\u0012\u0004\u0012\u00020\u00110FH\u0016¢\u0006\u0004\bP\u0010QR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bR\u0010SR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bT\u0010UR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bV\u0010WR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bX\u0010YR\u0018\u0010\\\u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bZ\u0010[¨\u0006_"}, m34209d2 = {"Lh4/b;", "Lh4/a;", "Lh4/c;", "dbInfo", "Ll4/c;", "fsAdapter", "Le4/f;", "systemCallConfiguration", "Lm3/L;", "serial", "<init>", "(Lh4/c;Ll4/c;Le4/f;Lm3/L;)V", "Lm3/N;", "threading", "(Lh4/c;Ll4/c;Le4/f;Lm3/N;)V", "Lh4/d;", "tableInfo", "", "sql", "Lh4/g;", "S0", "(Lh4/d;Ljava/lang/String;)Lh4/g;", "", "x0", "(Lh4/d;Ljava/lang/String;)Z", "p0", "(Lh4/d;)Ljava/lang/String;", "R0", "(Ljava/lang/String;)Lh4/g;", "s0", "(Lh4/d;)Z", "Lcom/adguard/mobile/multikit/common/storage/db/driver/SqliteDriver;", "Q0", "()Lcom/adguard/mobile/multikit/common/storage/db/driver/SqliteDriver;", "E0", "(Ljava/lang/String;)Z", "T0", "(Lh4/d;)Ljava/lang/Boolean;", "R", "Lkotlin/Function0;", "block", "Le4/e;", "I0", "(Lt7/a;)Le4/e;", "", "defaultValue", "P0", "(Ljava/lang/Object;Lt7/a;)Ljava/lang/Object;", "Li4/c;", "V0", "(Li4/c;)Ljava/lang/String;", "Li4/a;", "U0", "(Li4/a;)Ljava/lang/String;", "A", "(Lh4/d;Ljava/lang/String;)Le4/e;", "Lk4/a;", "query", "N0", "(Lk4/a;)Z", "u0", "m0", "k0", "(Lh4/d;)Le4/e;", "Le7/E;", "close", "()V", "M0", "E", Action.NAME_ATTRIBUTE, "", "Lj4/a;", "parameterTypes", "returnType", "deterministic", "Lcom/adguard/mobile/multikit/common/storage/db/driver/SqliteFunction;", "function", "z0", "(Ljava/lang/String;Ljava/util/List;Lj4/a;ZLcom/adguard/mobile/multikit/common/storage/db/driver/SqliteFunction;)Z", "statements", "C0", "(Ljava/util/List;)Z", "e", "Lh4/c;", IntegerTokenConverter.CONVERTER_KEY, "Ll4/c;", "j", "Le4/f;", "k", "Lm3/L;", "l", "Lcom/adguard/mobile/multikit/common/storage/db/driver/SqliteDriver;", "driver", "m", "b", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class DatabaseAdapterImpl implements DatabaseAdapter {

    /* JADX INFO: renamed from: n */
    public static final Logger2 f32747n = LoggerFactory.f756a.m1215b(Reflection.m34216b(DatabaseAdapterImpl.class));

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final DatabaseInfo dbInfo;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final InterfaceC9494c fsAdapter;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final SystemCallConfiguration systemCallConfiguration;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final SerialWorkExecutor serial;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public SqliteDriver driver;

    /* JADX INFO: renamed from: h4.b$a */
    /* JADX INFO: compiled from: DatabaseAdapterImpl.kt */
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
            DatabaseAdapterImpl.this.close();
        }
    }

    /* JADX INFO: renamed from: h4.b$c */
    /* JADX INFO: compiled from: DatabaseAdapterImpl.kt */
    @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class c extends Lambda implements InterfaceC10177a<Boolean> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ List<String> f32755i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(List<String> list) {
            super(0);
            this.f32755i = list;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Boolean invoke() {
            SqliteDriver sqliteDriverM29531Q0 = DatabaseAdapterImpl.this.m29531Q0();
            return sqliteDriverM29531Q0 == null ? Boolean.FALSE : Boolean.valueOf(sqliteDriverM29531Q0.m23774b(this.f32755i));
        }
    }

    /* JADX INFO: renamed from: h4.b$d */
    /* JADX INFO: compiled from: DatabaseAdapterImpl.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Li4/b;", "col", "", "a", "(Li4/b;)Ljava/lang/CharSequence;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class d extends Lambda implements Function1<ColumnInfo2, CharSequence> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ boolean f32757i;

        /* JADX INFO: renamed from: h4.b$d$a */
        /* JADX INFO: compiled from: DatabaseAdapterImpl.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Li4/a;", "it", "", "a", "(Li4/a;)Ljava/lang/CharSequence;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<ColumnConstraint, CharSequence> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DatabaseAdapterImpl f32758e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(DatabaseAdapterImpl databaseAdapterImpl) {
                super(1);
                this.f32758e = databaseAdapterImpl;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final CharSequence invoke(ColumnConstraint it) {
                Intrinsics3.m34267g(it, "it");
                return this.f32758e.m29535U0(it);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(boolean z9) {
            super(1);
            this.f32757i = z9;
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final CharSequence invoke(ColumnInfo2 col) {
            Collection collectionM29793b;
            Intrinsics3.m34267g(col, "col");
            String strM29536V0 = DatabaseAdapterImpl.this.m29536V0(col.getColumnType());
            if (this.f32757i) {
                List<ColumnConstraint> listM29793b = col.m29793b();
                collectionM29793b = new ArrayList();
                for (Object obj : listM29793b) {
                    if (!(((ColumnConstraint) obj) instanceof ColumnConstraint.d)) {
                        collectionM29793b.add(obj);
                    }
                }
            } else {
                collectionM29793b = col.m29793b();
            }
            String strM28223u0 = _Collections.m28223u0(collectionM29793b, " ", " ", null, 0, null, new a(DatabaseAdapterImpl.this), 28, null);
            return Strings2.m9045c1(col.getCh.qos.logback.core.joran.action.Action.NAME_ATTRIBUTE java.lang.String() + " " + strM29536V0 + strM28223u0).toString();
        }
    }

    /* JADX INFO: renamed from: h4.b$e */
    /* JADX INFO: compiled from: DatabaseAdapterImpl.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class e extends Lambda implements InterfaceC10177a<Unit> {
        public e() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            SqliteDriver sqliteDriver = DatabaseAdapterImpl.this.driver;
            if (sqliteDriver != null) {
                sqliteDriver.m23775c();
            }
            DatabaseAdapterImpl.this.driver = null;
        }
    }

    /* JADX INFO: renamed from: h4.b$f */
    /* JADX INFO: compiled from: DatabaseAdapterImpl.kt */
    @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class f extends Lambda implements InterfaceC10177a<Boolean> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ DatabaseTableInfo f32761i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(DatabaseTableInfo databaseTableInfo) {
            super(0);
            this.f32761i = databaseTableInfo;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Boolean invoke() {
            return Boolean.valueOf(DatabaseAdapterImpl.this.m29538s0(this.f32761i));
        }
    }

    /* JADX INFO: renamed from: h4.b$g */
    /* JADX INFO: compiled from: DatabaseAdapterImpl.kt */
    @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class g extends Lambda implements InterfaceC10177a<Boolean> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ DatabaseTableInfo f32763i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ String f32764j;

        /* JADX INFO: renamed from: h4.b$g$a */
        /* JADX INFO: compiled from: DatabaseAdapterImpl.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m34209d2 = {"<anonymous>", "", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public static final class a extends Lambda implements InterfaceC10177a<String> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DatabaseTableInfo f32765e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ String f32766i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(DatabaseTableInfo databaseTableInfo, String str) {
                super(0);
                this.f32765e = databaseTableInfo;
                this.f32766i = str;
            }

            @Override // p488t7.InterfaceC10177a
            public final String invoke() {
                return "delete from " + this.f32765e.getCh.qos.logback.core.joran.action.Action.NAME_ATTRIBUTE java.lang.String() + " sql=" + this.f32766i;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(DatabaseTableInfo databaseTableInfo, String str) {
            super(0);
            this.f32763i = databaseTableInfo;
            this.f32764j = str;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Boolean invoke() {
            DatabaseAdapterImpl.f32747n.mo1123d(new a(this.f32763i, this.f32764j));
            return Boolean.valueOf(DatabaseAdapterImpl.this.m29539x0(this.f32763i, this.f32764j));
        }
    }

    /* JADX INFO: renamed from: h4.b$h */
    /* JADX INFO: compiled from: DatabaseAdapterImpl.kt */
    @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class h extends Lambda implements InterfaceC10177a<Boolean> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ DatabaseTableInfo f32768i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(DatabaseTableInfo databaseTableInfo) {
            super(0);
            this.f32768i = databaseTableInfo;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Boolean invoke() {
            return Boolean.valueOf(DatabaseAdapterImpl.this.m29528E0("DROP TABLE IF EXISTS " + this.f32768i.getCh.qos.logback.core.joran.action.Action.NAME_ATTRIBUTE java.lang.String()));
        }
    }

    /* JADX INFO: renamed from: h4.b$i */
    /* JADX INFO: compiled from: DatabaseAdapterImpl.kt */
    @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class i extends Lambda implements InterfaceC10177a<Boolean> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ String f32770i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(String str) {
            super(0);
            this.f32770i = str;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Boolean invoke() {
            return Boolean.valueOf(DatabaseAdapterImpl.this.m29528E0(this.f32770i));
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* JADX INFO: renamed from: h4.b$j */
    /* JADX INFO: compiled from: DatabaseAdapterImpl.kt */
    @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"R", "Le4/e;", "a", "()Le4/e;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class j<R> extends Lambda implements InterfaceC10177a<StorageValue<? extends R>> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ InterfaceC10177a<R> f32772i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public j(InterfaceC10177a<? extends R> interfaceC10177a) {
            super(0);
            this.f32772i = interfaceC10177a;
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final StorageValue<R> invoke() {
            if (DatabaseAdapterImpl.this.systemCallConfiguration.getUseSystemCalls().m34993a()) {
                return new StorageValue.b(this.f32772i.invoke());
            }
            DatabaseAdapterImpl.f32747n.warn("System calls are disabled, can't execute synchronously the block");
            return StorageValue.a.f31209a;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* JADX INFO: renamed from: h4.b$k */
    /* JADX INFO: compiled from: DatabaseAdapterImpl.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0000\u001a\u0002H\u0001\"\b\b\u0000\u0010\u0001*\u00020\u0002H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"<anonymous>", "R", "", "invoke", "()Ljava/lang/Object;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class k<R> extends Lambda implements InterfaceC10177a<R> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ R f32774i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ InterfaceC10177a<R> f32775j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public k(R r10, InterfaceC10177a<? extends R> interfaceC10177a) {
            super(0);
            this.f32774i = r10;
            this.f32775j = interfaceC10177a;
        }

        @Override // p488t7.InterfaceC10177a
        public final R invoke() {
            if (DatabaseAdapterImpl.this.systemCallConfiguration.getUseSystemCalls().m34993a()) {
                return this.f32775j.invoke();
            }
            DatabaseAdapterImpl.f32747n.warn("System calls are disabled, can't execute synchronously the block");
            return this.f32774i;
        }
    }

    /* JADX INFO: renamed from: h4.b$l */
    /* JADX INFO: compiled from: DatabaseAdapterImpl.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m34209d2 = {"<anonymous>", "", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class l extends Lambda implements InterfaceC10177a<String> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f32776e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(String str) {
            super(0);
            this.f32776e = str;
        }

        @Override // p488t7.InterfaceC10177a
        public final String invoke() {
            return "Can't open DB at " + this.f32776e;
        }
    }

    /* JADX INFO: renamed from: h4.b$m */
    /* JADX INFO: compiled from: DatabaseAdapterImpl.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m34209d2 = {"<anonymous>", "", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class m extends Lambda implements InterfaceC10177a<String> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f32777e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public m(String str) {
            super(0);
            this.f32777e = str;
        }

        @Override // p488t7.InterfaceC10177a
        public final String invoke() {
            return "Database opened at " + this.f32777e;
        }
    }

    /* JADX INFO: renamed from: h4.b$n */
    /* JADX INFO: compiled from: DatabaseAdapterImpl.kt */
    @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class n extends Lambda implements InterfaceC10177a<Boolean> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ String f32779i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ List<SqliteFunctionType> f32780j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ SqliteFunctionType f32781k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ boolean f32782l;

        /* JADX INFO: renamed from: m */
        public final /* synthetic */ SqliteFunction f32783m;

        /* JADX INFO: renamed from: h4.b$n$a */
        /* JADX INFO: compiled from: DatabaseAdapterImpl.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m34209d2 = {"<anonymous>", "", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public static final class a extends Lambda implements InterfaceC10177a<String> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ String f32784e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(String str) {
                super(0);
                this.f32784e = str;
            }

            @Override // p488t7.InterfaceC10177a
            public final String invoke() {
                return "Failed to create function " + this.f32784e;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public n(String str, List<? extends SqliteFunctionType> list, SqliteFunctionType sqliteFunctionType, boolean z9, SqliteFunction sqliteFunction) {
            super(0);
            this.f32779i = str;
            this.f32780j = list;
            this.f32781k = sqliteFunctionType;
            this.f32782l = z9;
            this.f32783m = sqliteFunction;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Boolean invoke() {
            SqliteDriver sqliteDriverM29531Q0 = DatabaseAdapterImpl.this.m29531Q0();
            if (sqliteDriverM29531Q0 == null) {
                return Boolean.FALSE;
            }
            boolean zM23780h = sqliteDriverM29531Q0.m23780h(this.f32779i, this.f32780j, this.f32781k, this.f32782l, this.f32783m);
            if (!zM23780h) {
                DatabaseAdapterImpl.f32747n.mo1124e(new a(this.f32779i));
            }
            return Boolean.valueOf(zM23780h);
        }
    }

    /* JADX INFO: renamed from: h4.b$o */
    /* JADX INFO: compiled from: DatabaseAdapterImpl.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Lh4/g;", "a", "()Lh4/g;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class o extends Lambda implements InterfaceC10177a<RowIterator> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ DatabaseTableInfo f32786i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ String f32787j;

        /* JADX INFO: renamed from: h4.b$o$a */
        /* JADX INFO: compiled from: DatabaseAdapterImpl.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m34209d2 = {"<anonymous>", "", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public static final class a extends Lambda implements InterfaceC10177a<String> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DatabaseTableInfo f32788e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ String f32789i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(DatabaseTableInfo databaseTableInfo, String str) {
                super(0);
                this.f32788e = databaseTableInfo;
                this.f32789i = str;
            }

            @Override // p488t7.InterfaceC10177a
            public final String invoke() {
                return "select(tableInfo=" + this.f32788e.getCh.qos.logback.core.joran.action.Action.NAME_ATTRIBUTE java.lang.String() + ", sql=" + this.f32789i + ")";
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public o(DatabaseTableInfo databaseTableInfo, String str) {
            super(0);
            this.f32786i = databaseTableInfo;
            this.f32787j = str;
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final RowIterator invoke() {
            DatabaseAdapterImpl.f32747n.mo1123d(new a(this.f32786i, this.f32787j));
            return DatabaseAdapterImpl.this.m29533S0(this.f32786i, this.f32787j);
        }
    }

    /* JADX INFO: renamed from: h4.b$p */
    /* JADX INFO: compiled from: DatabaseAdapterImpl.kt */
    @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class p extends Lambda implements InterfaceC10177a<Boolean> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ DatabaseTableInfo f32791i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public p(DatabaseTableInfo databaseTableInfo) {
            super(0);
            this.f32791i = databaseTableInfo;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Boolean invoke() {
            return DatabaseAdapterImpl.this.m29534T0(this.f32791i);
        }
    }

    /* JADX INFO: renamed from: h4.b$q */
    /* JADX INFO: compiled from: DatabaseAdapterImpl.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m34209d2 = {"<anonymous>", "", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class q extends Lambda implements InterfaceC10177a<String> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ DatabaseTableInfo f32792e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public q(DatabaseTableInfo databaseTableInfo) {
            super(0);
            this.f32792e = databaseTableInfo;
        }

        @Override // p488t7.InterfaceC10177a
        public final String invoke() {
            return "Table " + this.f32792e.getCh.qos.logback.core.joran.action.Action.NAME_ATTRIBUTE java.lang.String() + " does not exist";
        }
    }

    /* JADX INFO: renamed from: h4.b$r */
    /* JADX INFO: compiled from: DatabaseAdapterImpl.kt */
    @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class r extends Lambda implements InterfaceC10177a<Boolean> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ UpsertQuery f32793e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ DatabaseAdapterImpl f32794i;

        /* JADX INFO: renamed from: h4.b$r$a */
        /* JADX INFO: compiled from: DatabaseAdapterImpl.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m34209d2 = {"<anonymous>", "", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public static final class a extends Lambda implements InterfaceC10177a<String> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ UpsertQuery f32795e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(UpsertQuery upsertQuery) {
                super(0);
                this.f32795e = upsertQuery;
            }

            @Override // p488t7.InterfaceC10177a
            public final String invoke() {
                return "upsert into " + this.f32795e.getTableInfo().getCh.qos.logback.core.joran.action.Action.NAME_ATTRIBUTE java.lang.String() + " rows=" + this.f32795e.m33758a().size();
            }
        }

        /* JADX INFO: renamed from: h4.b$r$b */
        /* JADX INFO: compiled from: DatabaseAdapterImpl.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m34209d2 = {"<anonymous>", "", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public static final class b extends Lambda implements InterfaceC10177a<String> {

            /* JADX INFO: renamed from: e */
            public static final b f32796e = new b();

            public b() {
                super(0);
            }

            @Override // p488t7.InterfaceC10177a
            public final String invoke() {
                return "No data to upsert";
            }
        }

        /* JADX INFO: renamed from: h4.b$r$c */
        /* JADX INFO: compiled from: DatabaseAdapterImpl.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m34209d2 = {"<anonymous>", "", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public static final class c extends Lambda implements InterfaceC10177a<String> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DatabaseTableInfo f32797e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(DatabaseTableInfo databaseTableInfo) {
                super(0);
                this.f32797e = databaseTableInfo;
            }

            @Override // p488t7.InterfaceC10177a
            public final String invoke() {
                return "Batch upsert failed for table " + this.f32797e.getCh.qos.logback.core.joran.action.Action.NAME_ATTRIBUTE java.lang.String();
            }
        }

        /* JADX INFO: renamed from: h4.b$r$d */
        /* JADX INFO: compiled from: DatabaseAdapterImpl.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m34209d2 = {"<anonymous>", "", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public static final class d extends Lambda implements InterfaceC10177a<String> {

            /* JADX INFO: renamed from: e */
            public static final d f32798e = new d();

            public d() {
                super(0);
            }

            @Override // p488t7.InterfaceC10177a
            public final String invoke() {
                return "No columns to upsert";
            }
        }

        /* JADX INFO: renamed from: h4.b$r$e */
        /* JADX INFO: compiled from: DatabaseAdapterImpl.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\r\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "", "a", "(Ljava/lang/String;)Ljava/lang/CharSequence;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class e extends Lambda implements Function1<String, CharSequence> {

            /* JADX INFO: renamed from: e */
            public static final e f32799e = new e();

            public e() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final CharSequence invoke(String it) {
                Intrinsics3.m34267g(it, "it");
                return it + " = excluded." + it;
            }
        }

        /* JADX INFO: renamed from: h4.b$r$f */
        /* JADX INFO: compiled from: DatabaseAdapterImpl.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\r\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "", "a", "(Ljava/lang/String;)Ljava/lang/CharSequence;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class f extends Lambda implements Function1<String, CharSequence> {

            /* JADX INFO: renamed from: e */
            public static final f f32800e = new f();

            public f() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final CharSequence invoke(String it) {
                Intrinsics3.m34267g(it, "it");
                return CallerData.f14938NA;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public r(UpsertQuery upsertQuery, DatabaseAdapterImpl databaseAdapterImpl) {
            super(0);
            this.f32793e = upsertQuery;
            this.f32794i = databaseAdapterImpl;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Boolean invoke() {
            Set setKeySet;
            StringBuilder sb;
            DatabaseAdapterImpl.f32747n.mo1123d(new a(this.f32793e));
            if (this.f32793e.m33758a().isEmpty()) {
                DatabaseAdapterImpl.f32747n.mo1124e(b.f32796e);
                return Boolean.FALSE;
            }
            Map map = (Map) _Collections.m28216n0(this.f32793e.m33758a());
            if (map == null || (setKeySet = map.keySet()) == null) {
                DatabaseAdapterImpl.f32747n.mo1124e(d.f32798e);
                return Boolean.FALSE;
            }
            DatabaseTableInfo tableInfo = this.f32793e.getTableInfo();
            this.f32794i.m29538s0(tableInfo);
            List<ColumnInfo2> listM29547a = tableInfo.m29547a();
            ArrayList arrayList = new ArrayList();
            for (Object obj : listM29547a) {
                List<ColumnConstraint> listM29793b = ((ColumnInfo2) obj).m29793b();
                if (!(listM29793b instanceof Collection) || !listM29793b.isEmpty()) {
                    Iterator<T> it = listM29793b.iterator();
                    while (it.hasNext()) {
                        if (((ColumnConstraint) it.next()) instanceof ColumnConstraint.d) {
                            arrayList.add(obj);
                            break;
                        }
                    }
                }
            }
            ArrayList arrayList2 = new ArrayList(Iterables2.m28635x(arrayList, 10));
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
            String strM28223u0 = _Collections.m28223u0(arrayList3, ", ", null, null, 0, null, e.f32799e, 30, null);
            StringBuilder sb2 = new StringBuilder();
            sb2.append("INSERT INTO " + tableInfo.getCh.qos.logback.core.joran.action.Action.NAME_ATTRIBUTE java.lang.String() + " (" + _Collections.m28223u0(setKeySet, ", ", null, null, 0, null, null, 62, null) + ") VALUES (" + _Collections.m28223u0(setKeySet, ", ", null, null, 0, null, f.f32800e, 30, null) + ")");
            if (!arrayList2.isEmpty()) {
                sb = sb2;
                sb.append(" ON CONFLICT(" + _Collections.m28223u0(arrayList2, ", ", null, null, 0, null, null, 62, null) + ") DO UPDATE SET " + strM28223u0);
            } else {
                sb = sb2;
            }
            String string = sb.toString();
            Intrinsics3.m34266f(string, "toString(...)");
            SqliteDriver sqliteDriverM29531Q0 = this.f32794i.m29531Q0();
            if (sqliteDriverM29531Q0 != null && !this.f32793e.m33758a().isEmpty()) {
                boolean zM23773a = sqliteDriverM29531Q0.m23773a(string, this.f32793e.m33758a(), _Collections.m28194Z0(setKeySet));
                if (!zM23773a) {
                    DatabaseAdapterImpl.f32747n.mo1124e(new c(tableInfo));
                }
                return Boolean.valueOf(zM23773a);
            }
            return Boolean.FALSE;
        }
    }

    public DatabaseAdapterImpl(DatabaseInfo databaseInfo, InterfaceC9494c interfaceC9494c, SystemCallConfiguration systemCallConfiguration, SerialWorkExecutor serialWorkExecutor) {
        this.dbInfo = databaseInfo;
        this.fsAdapter = interfaceC9494c;
        this.systemCallConfiguration = systemCallConfiguration;
        this.serial = serialWorkExecutor;
        systemCallConfiguration.m27614a(new a());
    }

    @Override // p353h4.DatabaseAdapter
    /* JADX INFO: renamed from: A */
    public StorageValue<RowIterator> mo635A(DatabaseTableInfo tableInfo, String sql) {
        Intrinsics3.m34267g(tableInfo, "tableInfo");
        Intrinsics3.m34267g(sql, "sql");
        return m29529I0(new o(tableInfo, sql));
    }

    @Override // p353h4.DatabaseAdapter
    /* JADX INFO: renamed from: C0 */
    public boolean mo636C0(List<String> statements) {
        Intrinsics3.m34267g(statements, "statements");
        return ((Boolean) m29530P0(Boolean.FALSE, new c(statements))).booleanValue();
    }

    @Override // p353h4.DatabaseAdapter
    /* JADX INFO: renamed from: E */
    public boolean mo637E(DatabaseTableInfo tableInfo) {
        Intrinsics3.m34267g(tableInfo, "tableInfo");
        return ((Boolean) m29530P0(Boolean.FALSE, new f(tableInfo))).booleanValue();
    }

    /* JADX INFO: renamed from: E0 */
    public final boolean m29528E0(String sql) {
        SqliteDriver sqliteDriverM29531Q0 = m29531Q0();
        if (sqliteDriverM29531Q0 == null) {
            return false;
        }
        return sqliteDriverM29531Q0.m23776d(sql);
    }

    /* JADX INFO: renamed from: I0 */
    public final <R> StorageValue<R> m29529I0(InterfaceC10177a<? extends R> block) {
        return (StorageValue) ReportedFailures.m34937a(this.serial, new j(block));
    }

    @Override // p353h4.DatabaseAdapter
    /* JADX INFO: renamed from: M0 */
    public boolean mo639M0(String sql) {
        Intrinsics3.m34267g(sql, "sql");
        return ((Boolean) m29530P0(Boolean.FALSE, new i(sql))).booleanValue();
    }

    @Override // p353h4.DatabaseAdapter
    /* JADX INFO: renamed from: N0 */
    public boolean mo640N0(UpsertQuery query) {
        Intrinsics3.m34267g(query, "query");
        return ((Boolean) m29530P0(Boolean.FALSE, new r(query, this))).booleanValue();
    }

    /* JADX INFO: renamed from: P0 */
    public final <R> R m29530P0(R defaultValue, InterfaceC10177a<? extends R> block) {
        return (R) ReportedFailures.m34937a(this.serial, new k(defaultValue, block));
    }

    /* JADX INFO: renamed from: Q0 */
    public final SqliteDriver m29531Q0() {
        SqliteDriver sqliteDriver = this.driver;
        if (sqliteDriver != null) {
            return sqliteDriver;
        }
        InterfaceC9496e parent = this.dbInfo.getUrl().getParent();
        if (parent != null) {
            this.fsAdapter.mo9409f(parent);
        }
        SqliteDriver sqliteDriver2 = new SqliteDriver();
        String strMo34366a = this.dbInfo.getUrl().mo34366a();
        if (!sqliteDriver2.m23778f(strMo34366a)) {
            f32747n.mo1124e(new l(strMo34366a));
            return null;
        }
        this.driver = sqliteDriver2;
        f32747n.mo1123d(new m(strMo34366a));
        return sqliteDriver2;
    }

    /* JADX INFO: renamed from: R0 */
    public final RowIterator m29532R0(String sql) {
        SqliteDbStatement sqliteDbStatementM23779g;
        SqliteDriver sqliteDriver = this.driver;
        if (sqliteDriver == null || (sqliteDbStatementM23779g = sqliteDriver.m23779g(sql)) == null) {
            return null;
        }
        return new RowIteratorImpl(sqliteDbStatementM23779g);
    }

    /* JADX INFO: renamed from: S0 */
    public final RowIterator m29533S0(DatabaseTableInfo tableInfo, String sql) {
        m29538s0(tableInfo);
        return m29532R0(sql);
    }

    /* JADX INFO: renamed from: T0 */
    public final Boolean m29534T0(DatabaseTableInfo tableInfo) {
        SqliteDriver sqliteDriverM29531Q0 = m29531Q0();
        if (sqliteDriverM29531Q0 == null) {
            return null;
        }
        SqliteDbStatement sqliteDbStatementM23779g = sqliteDriverM29531Q0.m23779g("SELECT name FROM sqlite_master WHERE type='table' AND name='" + tableInfo.getCh.qos.logback.core.joran.action.Action.NAME_ATTRIBUTE java.lang.String() + "'");
        if (sqliteDbStatementM23779g == null) {
            return null;
        }
        boolean zM23772g = sqliteDbStatementM23779g.m23772g();
        sqliteDbStatementM23779g.m23771f();
        if (!zM23772g) {
            f32747n.mo1124e(new q(tableInfo));
        }
        return Boolean.valueOf(zM23772g);
    }

    /* JADX INFO: renamed from: U0 */
    public final String m29535U0(ColumnConstraint columnConstraint) {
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

    /* JADX INFO: renamed from: V0 */
    public final String m29536V0(ColumnType columnType) {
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

    @Override // java.lang.AutoCloseable
    public void close() {
        m29530P0(Unit.f31232a, new e());
    }

    @Override // p353h4.DatabaseAdapter
    /* JADX INFO: renamed from: k0 */
    public StorageValue<Boolean> mo653k0(DatabaseTableInfo tableInfo) {
        Intrinsics3.m34267g(tableInfo, "tableInfo");
        return m29529I0(new p(tableInfo));
    }

    @Override // p353h4.DatabaseAdapter
    /* JADX INFO: renamed from: m0 */
    public boolean mo655m0(DatabaseTableInfo tableInfo) {
        Intrinsics3.m34267g(tableInfo, "tableInfo");
        return ((Boolean) m29530P0(Boolean.FALSE, new h(tableInfo))).booleanValue();
    }

    /* JADX INFO: renamed from: p0 */
    public final String m29537p0(DatabaseTableInfo tableInfo) {
        List<ColumnInfo2> listM29547a = tableInfo.m29547a();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listM29547a) {
            List<ColumnConstraint> listM29793b = ((ColumnInfo2) obj).m29793b();
            if (!(listM29793b instanceof Collection) || !listM29793b.isEmpty()) {
                Iterator<T> it = listM29793b.iterator();
                while (it.hasNext()) {
                    if (((ColumnConstraint) it.next()) instanceof ColumnConstraint.d) {
                        arrayList.add(obj);
                        break;
                    }
                }
            }
        }
        ArrayList arrayList2 = new ArrayList(Iterables2.m28635x(arrayList, 10));
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            arrayList2.add(((ColumnInfo2) it2.next()).getCh.qos.logback.core.joran.action.Action.NAME_ATTRIBUTE java.lang.String());
        }
        boolean z9 = arrayList2.size() > 1;
        return "CREATE TABLE IF NOT EXISTS " + tableInfo.getCh.qos.logback.core.joran.action.Action.NAME_ATTRIBUTE java.lang.String() + " (" + _Collections.m28223u0(tableInfo.m29547a(), ", ", null, null, 0, null, new d(z9), 30, null) + (z9 ? ", PRIMARY KEY (" + _Collections.m28223u0(arrayList2, ", ", null, null, 0, null, null, 62, null) + ")" : "") + ")";
    }

    /* JADX INFO: renamed from: s0 */
    public final boolean m29538s0(DatabaseTableInfo tableInfo) {
        if (Intrinsics3.m34262b(m29534T0(tableInfo), Boolean.TRUE)) {
            return true;
        }
        return m29528E0(m29537p0(tableInfo));
    }

    @Override // p353h4.DatabaseAdapter
    /* JADX INFO: renamed from: u0 */
    public boolean mo657u0(DatabaseTableInfo tableInfo, String sql) {
        Intrinsics3.m34267g(tableInfo, "tableInfo");
        Intrinsics3.m34267g(sql, "sql");
        return ((Boolean) m29530P0(Boolean.FALSE, new g(tableInfo, sql))).booleanValue();
    }

    /* JADX INFO: renamed from: x0 */
    public final boolean m29539x0(DatabaseTableInfo tableInfo, String sql) {
        m29538s0(tableInfo);
        return m29528E0(sql);
    }

    @Override // p353h4.DatabaseAdapter
    /* JADX INFO: renamed from: z0 */
    public boolean mo658z0(String name, List<? extends SqliteFunctionType> parameterTypes, SqliteFunctionType returnType, boolean deterministic, SqliteFunction function) {
        Intrinsics3.m34267g(name, "name");
        Intrinsics3.m34267g(parameterTypes, "parameterTypes");
        Intrinsics3.m34267g(returnType, "returnType");
        Intrinsics3.m34267g(function, "function");
        return ((Boolean) m29530P0(Boolean.FALSE, new n(name, parameterTypes, returnType, deterministic, function))).booleanValue();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public DatabaseAdapterImpl(DatabaseInfo dbInfo, InterfaceC9494c fsAdapter, SystemCallConfiguration systemCallConfiguration, Threading threading) {
        Intrinsics3.m34267g(dbInfo, "dbInfo");
        Intrinsics3.m34267g(fsAdapter, "fsAdapter");
        Intrinsics3.m34267g(systemCallConfiguration, "systemCallConfiguration");
        Intrinsics3.m34267g(threading, "threading");
        String lowerCase = dbInfo.getUrl().mo34368c().toLowerCase(Locale.ROOT);
        Intrinsics3.m34266f(lowerCase, "toLowerCase(...)");
        this(dbInfo, fsAdapter, systemCallConfiguration, threading.mo34954b(lowerCase + "-database-adapter"));
    }
}
