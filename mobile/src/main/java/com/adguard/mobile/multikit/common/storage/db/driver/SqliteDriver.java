package com.adguard.mobile.multikit.common.storage.db.driver;

import static com.adguard.mobile.multikit.common.storage.db.driver.SqliteDriver.b.typeIndex;

import com.adguard.mobile.multikit.common.utils.CommonNativeJniLoader;
import java.lang.reflect.Method;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.h;
import kotlin.jvm.internal.r;

public final class SqliteDriver {
    private static final int INTEGER = 1;
    private static final int LONG = 2;
    private static final int UTF8 = 3;
    private static final int UTF16 = 4;
    private static final int DOUBLE = 5;

    public static final a b = new a(null);
    public static final C3.n c = C3.q.a.b(kotlin.jvm.internal.H.b(SqliteDriver.class));
    public long a;

    public static final class a extends CommonNativeJniLoader {
        public a() {}

        public a(h marker) {
            this();
        }
    }

    /** Preserve the numbering of the Kotlin enum switch used by the driver. */
    public static final class b {
        public static final int[] a = new int[j4.a.values().length];

        static {
            a[j4.a.Long.ordinal()] = 1;
            a[j4.a.Double.ordinal()] = 2;
            a[j4.a.StringUtf8.ordinal()] = 3;
            a[j4.a.StringUtf16.ordinal()] = 4;
        }

        static int typeIndex(j4.a type) {
            return a[type.ordinal()];
        }
    }

    public static final class c extends r implements t7.a {
        public final String e;
        public final Map<String, ? extends i4.d> i;
        public final String j;

        public c(String column, Map<String, ? extends i4.d> row, String sqlPart) {
            super(0);
            e = column;
            i = row;
            j = sqlPart;
        }

        @Override
        public final String invoke() {
            return "Column " + e + " not found in row " + i + ", sqlPart: " + j;
        }
    }

    public static final class d extends kotlin.jvm.internal.n implements Function1 {
        public d(Object function) {
            super(1, function, SqliteFunction.class, "execute",
                    "execute([Ljava/lang/Object;)Ljava/lang/Object;", 0);
        }

        public final Object b(Object[] arguments) {
            return ((SqliteFunction) receiver).execute(Objects.requireNonNull(arguments, "p0"));
        }

        @Override
        public Object invoke(Object arguments) {
            return b((Object[]) arguments);
        }
    }

    private final native boolean nativeBatchExec(long handle, String sql, Object[] values,
                                                 int[] types, int columnCount, int rowCount);
    private final native boolean nativeBatchExec(long handle, String[] statements);
    private final native void nativeClose(long handle);
    private final native boolean nativeExec(long handle, String sql);
    private final native long nativeOpen(String path);
    private final native long nativeQuery(long handle, String sql);
    private final native boolean nativeRegisterFunctionWithMethod(
            long handle, String name, int[] types, int returnType, boolean deterministic,
            SqliteFunction function, Method method);

    /** Flatten each row in the caller's column order for the native batch API. */
    public final boolean a(String sqlPart, List<? extends Map<String, ? extends i4.d>> data,
                           List<String> columns) {
        Objects.requireNonNull(sqlPart, "sqlPart");
        Objects.requireNonNull(data, "data");
        Objects.requireNonNull(columns, "columns");
        if (a == 0 || data.isEmpty() || columns.isEmpty()) return false;
        int height = data.size();
        int width = columns.size();
        Object[] values = new Object[width * height];
        int[] types = new int[values.length];

        for (int rowIndex = 0; rowIndex < height; rowIndex++) {
            Map<String, ? extends i4.d> row = data.get(rowIndex);
            for (int columnIndex = 0; columnIndex < width; columnIndex++) {
                String column = columns.get(columnIndex);
                i4.d value = row.get(column);
                if (value == null) {
                    c.e(new c(column, row, sqlPart));
                    return false;
                }
                int index = rowIndex * width + columnIndex;
                if (value instanceof i4.d$b) {
                    values[index] = ((i4.d$b) value).a();
                    types[index] = INTEGER;
                } else if (value instanceof i4.d$c) {
                    values[index] = ((i4.d$c) value).a();
                    types[index] = LONG;
                } else if (value instanceof i4.d$a) {
                    values[index] = ((i4.d$a) value).a();
                    types[index] = DOUBLE;
                } else if (value instanceof i4.d$e) {
                    values[index] = ((i4.d$e) value).a();
                    types[index] = UTF8;
                } else if (value instanceof i4.d$d) {
                    values[index] = ((i4.d$d) value).a();
                    types[index] = UTF16;
                }
            }
        }
        return nativeBatchExec(a, sqlPart, values, types, width, height);
    }

    public final boolean b(List<String> statements) {
        Objects.requireNonNull(statements, "statements");
        long handle = a;
        return handle != 0 && nativeBatchExec(handle, statements.toArray(new String[0]));
    }

    public final void c() {
        long handle = a;
        if (handle == 0) return;
        nativeClose(handle);
        a = 0;
    }

    public final boolean d(String sql) {
        Objects.requireNonNull(sql, "sql");
        long handle = a;
        return handle != 0 && nativeExec(handle, sql);
    }

    public final int e(j4.a type) {
        switch (typeIndex(Objects.requireNonNull(type, "type"))) {
            case 1: return LONG;
            case 2: return DOUBLE;
            case 3: return UTF8;
            case 4: return UTF16;
            default: throw new e7.l();
        }
    }

    public final boolean f(String path) {
        a = nativeOpen(Objects.requireNonNull(path, "path"));
        return a != 0;
    }

    public final SqliteDbStatement g(String sql) {
        Objects.requireNonNull(sql, "sql");
        long handle = a;
        if (handle == 0) return null;
        long statement = nativeQuery(handle, sql);
        return statement == 0 ? null : new SqliteDbStatement(statement);
    }

    public final boolean h(String name, List<? extends j4.a> parameterTypes, j4.a returnType,
                           boolean deterministic, SqliteFunction function) {
        Objects.requireNonNull(name, "name");
        Objects.requireNonNull(parameterTypes, "parameterTypes");
        Objects.requireNonNull(returnType, "returnType");
        Objects.requireNonNull(function, "function");
        if (a == 0) return false;
        Method method = C7.c.f(new d(function));
        if (method == null) return false;
        long handle = a;
        int[] types = new int[parameterTypes.size()];
        int index = 0;
        for (j4.a type : parameterTypes) types[index++] = e(type);
        return nativeRegisterFunctionWithMethod(handle, name, types, e(returnType),
                deterministic, function, method);
    }
}
