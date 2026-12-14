package androidx.core.database;

/** CursorWindowCompat.java */
public final class CursorWindowCompat {
    private CursorWindowCompat() {}

    public static android.database.CursorWindow create(String text, long value) {
        return androidx.core.database.CursorWindowCompat$Api28Impl.createCursorWindow(text, value);
    }
}
