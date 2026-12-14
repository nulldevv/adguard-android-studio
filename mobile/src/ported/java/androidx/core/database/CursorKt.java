package androidx.core.database;

/** Cursor.kt */
public final class CursorKt {
    private CursorKt() {}

    public static final byte[] getBlobOrNull(android.database.Cursor cursor, int value) {
        boolean flag = cursor.isNull(value);
        if (!flag) {
            return cursor.getBlob(value);
        }
        return null;
    }

    public static final Double getDoubleOrNull(android.database.Cursor cursor, int value) {
        boolean flag = cursor.isNull(value);
        if (!flag) {
            double value2 = cursor.getDouble(value);
            return Double.valueOf(value2);
        }
        return null;
    }

    public static final Float getFloatOrNull(android.database.Cursor cursor, int value) {
        boolean flag = cursor.isNull(value);
        if (!flag) {
            float value2 = cursor.getFloat(value);
            return Float.valueOf(value2);
        }
        return null;
    }

    public static final Integer getIntOrNull(android.database.Cursor cursor, int value) {
        boolean flag = cursor.isNull(value);
        if (!flag) {
            int value2 = cursor.getInt(value);
            return Integer.valueOf(value2);
        }
        return null;
    }

    public static final Long getLongOrNull(android.database.Cursor cursor, int value) {
        boolean flag = cursor.isNull(value);
        if (!flag) {
            long value2 = cursor.getLong(value);
            return Long.valueOf(value2);
        }
        return null;
    }

    public static final Short getShortOrNull(android.database.Cursor cursor, int value) {
        boolean flag = cursor.isNull(value);
        if (!flag) {
            short value2 = cursor.getShort(value);
            return Short.valueOf(value2);
        }
        return null;
    }

    public static final String getStringOrNull(android.database.Cursor cursor, int value) {
        boolean flag = cursor.isNull(value);
        if (!flag) {
            return cursor.getString(value);
        }
        return null;
    }
}
