package com.adguard.mobile.multikit.common.storage.p273db.driver;

import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p016B6.InterfaceC0107a;
import p097K6.ReflectJvmMapping;
import p363l3.ColumnValue;
import p373m3.SqliteFunctionType;
import p376m6.NoWhenBranchMatchedException;
import p386n6.Iterables2;
import p386n6._Collections;
import p509F2.Logger2;
import p509F2.LoggerFactory;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.FunctionReferenceImpl;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: SqliteDriver.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 72\u00020\u0001:\u00015B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0082 ¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0006H\u0082 ¢\u0006\u0004\b\u000b\u0010\fJ \u0010\u000f\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u0004H\u0082 ¢\u0006\u0004\b\u000f\u0010\u0010J \u0010\u0011\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u0004H\u0082 ¢\u0006\u0004\b\u0011\u0010\u0012JH\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00042\u000e\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00142\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u0018H\u0082 ¢\u0006\u0004\b\u001b\u0010\u001cJ&\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\u00062\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00040\u0014H\u0082 ¢\u0006\u0004\b\u001b\u0010\u001eJH\u0010'\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\u00042\u0006\u0010 \u001a\u00020\u00162\u0006\u0010!\u001a\u00020\u00182\u0006\u0010\"\u001a\u00020\u000e2\u0006\u0010$\u001a\u00020#2\u0006\u0010&\u001a\u00020%H\u0082 ¢\u0006\u0004\b'\u0010(J\u0015\u0010)\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b)\u0010*J\r\u0010+\u001a\u00020\n¢\u0006\u0004\b+\u0010\u0003J\u0015\u0010,\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u0004¢\u0006\u0004\b,\u0010*J\u0017\u0010.\u001a\u0004\u0018\u00010-2\u0006\u0010\r\u001a\u00020\u0004¢\u0006\u0004\b.\u0010/J=\u00105\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u00042\u0018\u00103\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020201002\f\u00104\u001a\b\u0012\u0004\u0012\u00020\u000400¢\u0006\u0004\b5\u00106J\u001b\u00107\u001a\u00020\u000e2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u000400¢\u0006\u0004\b7\u00108J;\u0010;\u001a\u00020\u000e2\u0006\u0010\u001f\u001a\u00020\u00042\f\u0010:\u001a\b\u0012\u0004\u0012\u000209002\u0006\u0010!\u001a\u0002092\u0006\u0010\"\u001a\u00020\u000e2\u0006\u0010$\u001a\u00020#¢\u0006\u0004\b;\u0010<R\u0016\u0010\t\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u0010=R\u0015\u0010@\u001a\u00020\u0018*\u0002098F¢\u0006\u0006\u001a\u0004\b>\u0010?¨\u0006A"}, m19802d2 = {"Lcom/adguard/mobile/multikit/common/storage/db/driver/SqliteDriver;", "", "<init>", "()V", "", "path", "", "nativeOpen", "(Ljava/lang/String;)J", "nativePtr", "Lm6/E;", "nativeClose", "(J)V", "sql", "", "nativeExec", "(JLjava/lang/String;)Z", "nativeQuery", "(JLjava/lang/String;)J", "sqlPart", "", "values", "", "types", "", "columnsCount", "rowsCount", "nativeBatchExec", "(JLjava/lang/String;[Ljava/lang/Object;[III)Z", "statements", "(J[Ljava/lang/String;)Z", Action.NAME_ATTRIBUTE, "argTypes", "returnType", "deterministic", "Lcom/adguard/mobile/multikit/common/storage/db/driver/SqliteFunction;", "function", "Ljava/lang/reflect/Method;", "method", "nativeRegisterFunctionWithMethod", "(JLjava/lang/String;[IIZLcom/adguard/mobile/multikit/common/storage/db/driver/SqliteFunction;Ljava/lang/reflect/Method;)Z", "f", "(Ljava/lang/String;)Z", "c", DateTokenConverter.CONVERTER_KEY, "Lcom/adguard/mobile/multikit/common/storage/db/driver/SqliteDbStatement;", "g", "(Ljava/lang/String;)Lcom/adguard/mobile/multikit/common/storage/db/driver/SqliteDbStatement;", "", "", "Ll3/d;", "data", "columns", "a", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;)Z", "b", "(Ljava/util/List;)Z", "Lm3/a;", "parameterTypes", "h", "(Ljava/lang/String;Ljava/util/List;Lm3/a;ZLcom/adguard/mobile/multikit/common/storage/db/driver/SqliteFunction;)Z", "J", "e", "(Lm3/a;)I", "nativeTypeValue", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class SqliteDriver {

    /* JADX INFO: renamed from: c */
    public static final Logger2 f10757c = LoggerFactory.f1319a.m1582b(Reflection.m19809b(SqliteDriver.class));

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public long nativePtr;

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.storage.db.driver.SqliteDriver$b */
    /* JADX INFO: compiled from: SqliteDriver.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class C4201b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f10759a;

        static {
            int[] iArr = new int[SqliteFunctionType.values().length];
            try {
                iArr[SqliteFunctionType.Long.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SqliteFunctionType.Double.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[SqliteFunctionType.StringUtf8.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[SqliteFunctionType.StringUtf16.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f10759a = iArr;
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.storage.db.driver.SqliteDriver$c */
    /* JADX INFO: compiled from: SqliteDriver.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m19802d2 = {"<anonymous>", "", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class C4202c extends Lambda implements InterfaceC0107a<String> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f10760e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Map<String, ColumnValue> f10761i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ String f10762j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C4202c(String str, Map<String, ? extends ColumnValue> map, String str2) {
            super(0);
            this.f10760e = str;
            this.f10761i = map;
            this.f10762j = str2;
        }

        @Override // p016B6.InterfaceC0107a
        public final String invoke() {
            return "Column " + this.f10760e + " not found in row " + this.f10761i + ", sqlPart: " + this.f10762j;
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.storage.db.driver.SqliteDriver$d */
    /* JADX INFO: compiled from: SqliteDriver.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class C4203d extends FunctionReferenceImpl implements Function1<Object[], Object> {
        public C4203d(Object obj) {
            super(1, obj, SqliteFunction.class, "execute", "execute([Ljava/lang/Object;)Ljava/lang/Object;", 0);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Object[] p9) {
            Intrinsics.m19859f(p9, "p0");
            return ((SqliteFunction) this.receiver).execute(p9);
        }
    }

    private final native boolean nativeBatchExec(long nativePtr, String sqlPart, Object[] values, int[] types, int columnsCount, int rowsCount);

    private final native boolean nativeBatchExec(long nativePtr, String[] statements);

    private final native void nativeClose(long nativePtr);

    private final native boolean nativeExec(long nativePtr, String sql);

    private final native long nativeOpen(String path);

    private final native long nativeQuery(long nativePtr, String sql);

    private final native boolean nativeRegisterFunctionWithMethod(long nativePtr, String name, int[] argTypes, int returnType, boolean deterministic, SqliteFunction function, Method method);

    /* JADX INFO: renamed from: a */
    public final boolean m11850a(String sqlPart, List<? extends Map<String, ? extends ColumnValue>> data, List<String> columns) {
        Intrinsics.m19859f(sqlPart, "sqlPart");
        Intrinsics.m19859f(data, "data");
        Intrinsics.m19859f(columns, "columns");
        if (this.nativePtr == 0 || data.isEmpty() || columns.isEmpty()) {
            return false;
        }
        int size = data.size();
        int size2 = columns.size();
        int i9 = size * size2;
        Object[] objArr = new Object[i9];
        int[] iArr = new int[i9];
        for (int i10 = 0; i10 < size; i10++) {
            Map<String, ? extends ColumnValue> map = data.get(i10);
            for (int i11 = 0; i11 < size2; i11++) {
                String str = columns.get(i11);
                ColumnValue columnValue = map.get(str);
                if (columnValue == null) {
                    f10757c.mo1490b(new C4202c(str, map, sqlPart));
                    return false;
                }
                int i12 = (i10 * size2) + i11;
                if (columnValue instanceof ColumnValue.Int) {
                    objArr[i12] = Integer.valueOf(((ColumnValue.Int) columnValue).getValue());
                    iArr[i12] = 1;
                } else if (columnValue instanceof ColumnValue.Long) {
                    objArr[i12] = Long.valueOf(((ColumnValue.Long) columnValue).getValue());
                    iArr[i12] = 2;
                } else if (columnValue instanceof ColumnValue.Double) {
                    objArr[i12] = Double.valueOf(((ColumnValue.Double) columnValue).getValue());
                    iArr[i12] = 5;
                } else if (columnValue instanceof ColumnValue.StringUtf8) {
                    objArr[i12] = ((ColumnValue.StringUtf8) columnValue).getValue();
                    iArr[i12] = 3;
                } else if (columnValue instanceof ColumnValue.StringUtf16) {
                    objArr[i12] = ((ColumnValue.StringUtf16) columnValue).getValue();
                    iArr[i12] = 4;
                }
            }
        }
        return nativeBatchExec(this.nativePtr, sqlPart, objArr, iArr, size2, size);
    }

    /* JADX INFO: renamed from: b */
    public final boolean m11851b(List<String> statements) {
        Intrinsics.m19859f(statements, "statements");
        long j9 = this.nativePtr;
        if (j9 == 0) {
            return false;
        }
        return nativeBatchExec(j9, (String[]) statements.toArray(new String[0]));
    }

    /* JADX INFO: renamed from: c */
    public final void m11852c() {
        long j9 = this.nativePtr;
        if (j9 == 0) {
            return;
        }
        nativeClose(j9);
        this.nativePtr = 0L;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m11853d(String sql) {
        Intrinsics.m19859f(sql, "sql");
        long j9 = this.nativePtr;
        if (j9 == 0) {
            return false;
        }
        return nativeExec(j9, sql);
    }

    /* JADX INFO: renamed from: e */
    public final int m11854e(SqliteFunctionType sqliteFunctionType) {
        Intrinsics.m19859f(sqliteFunctionType, "<this>");
        int i9 = C4201b.f10759a[sqliteFunctionType.ordinal()];
        if (i9 == 1) {
            return 2;
        }
        if (i9 == 2) {
            return 5;
        }
        if (i9 == 3) {
            return 3;
        }
        if (i9 == 4) {
            return 4;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: renamed from: f */
    public final boolean m11855f(String path) {
        Intrinsics.m19859f(path, "path");
        long jNativeOpen = nativeOpen(path);
        this.nativePtr = jNativeOpen;
        return jNativeOpen != 0;
    }

    /* JADX INFO: renamed from: g */
    public final SqliteDbStatement m11856g(String sql) {
        Intrinsics.m19859f(sql, "sql");
        long j9 = this.nativePtr;
        if (j9 == 0) {
            return null;
        }
        long jNativeQuery = nativeQuery(j9, sql);
        if (jNativeQuery != 0) {
            return new SqliteDbStatement(jNativeQuery);
        }
        return null;
    }

    /* JADX INFO: renamed from: h */
    public final boolean m11857h(String name, List<? extends SqliteFunctionType> parameterTypes, SqliteFunctionType returnType, boolean deterministic, SqliteFunction function) {
        Method methodM3382f;
        Intrinsics.m19859f(name, "name");
        Intrinsics.m19859f(parameterTypes, "parameterTypes");
        Intrinsics.m19859f(returnType, "returnType");
        Intrinsics.m19859f(function, "function");
        if (this.nativePtr == 0 || (methodM3382f = ReflectJvmMapping.m3382f(new C4203d(function))) == null) {
            return false;
        }
        long j9 = this.nativePtr;
        ArrayList arrayList = new ArrayList(Iterables2.m22336x(parameterTypes, 10));
        Iterator<T> it = parameterTypes.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(m11854e((SqliteFunctionType) it.next())));
        }
        return nativeRegisterFunctionWithMethod(j9, name, _Collections.m21900Y0(arrayList), m11854e(returnType), deterministic, function, methodM3382f);
    }
}
