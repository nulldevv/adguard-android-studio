package com.adguard.mobile.multikit.common.storage.db.driver;

import java.util.Objects;

/** Cursor over a statement prepared by the native SQLite driver. */
public final class SqliteDbStatement {
    public final long a;

    public SqliteDbStatement(long handle) {
        this.a = handle;
    }

    private final native Integer nativeColumnIntByName(long handle, String name);
    private final native Long nativeColumnLong(long handle, int index);
    private final native Long nativeColumnLongByName(long handle, String name);
    private final native String nativeColumnStringUtf8(long handle, int index);
    private final native String nativeColumnStringUtf8ByName(long handle, String name);
    private final native void nativeFinalize(long handle);
    private final native boolean nativeStep(long handle);

    public final Integer a(String columnName) {
        return nativeColumnIntByName(a, Objects.requireNonNull(columnName, "columnName"));
    }

    public final Long b(int index) {
        return nativeColumnLong(a, index);
    }

    public final Long c(String columnName) {
        return nativeColumnLongByName(a, Objects.requireNonNull(columnName, "columnName"));
    }

    public final String d(int index) {
        return nativeColumnStringUtf8(a, index);
    }

    public final String e(String columnName) {
        return nativeColumnStringUtf8ByName(a, Objects.requireNonNull(columnName, "columnName"));
    }

    public final void f() {
        nativeFinalize(a);
    }

    public final boolean g() {
        return nativeStep(a);
    }
}
