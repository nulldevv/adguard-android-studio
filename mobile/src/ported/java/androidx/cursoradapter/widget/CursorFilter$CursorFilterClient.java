package androidx.cursoradapter.widget;

/** CursorFilter.java */
interface CursorFilter$CursorFilterClient {
    void changeCursor(android.database.Cursor cursor);

    CharSequence convertToString(android.database.Cursor cursor);

    android.database.Cursor getCursor();

    android.database.Cursor runQueryOnBackgroundThread(CharSequence charSequence);
}
