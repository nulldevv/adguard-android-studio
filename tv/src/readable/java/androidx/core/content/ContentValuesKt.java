package androidx.core.content;

import android.content.ContentValues;
import m6.n;

/** ContentValues.kt */
@kotlin.Metadata(
    d1 = {"\u0000\u001a\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a=\u0010\u0006\u001a\u00020\u00052.\u0010\u0004\u001a\u0018\u0012\u0014\b\u0001\u0012\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00010\u0000\"\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001\u00a2\u0006\u0004\b\u0006\u0010\u0007\u00a8\u0006\b"},
    d2 = {"", "Lm6/n;", "", "", "pairs", "Landroid/content/ContentValues;", "contentValuesOf", "([Lm6/n;)Landroid/content/ContentValues;", "core-ktx_release"},
    k = 2,
    mv = {1, 8, 0}
)
public final class ContentValuesKt {
    private ContentValuesKt() {}

    public static final ContentValues contentValuesOf(n... pairs) {
        ContentValues contentValues = new ContentValues(pairs.length);

        for (Object elementOfvar5 : pairs) {
            n value = (n) elementOfvar5;
            String text = (String)value.a();
            Object value2 = value.b();
            if (value2 == null) {
                contentValues.putNull(text);
            } else if (value2 instanceof String) {
                contentValues.put(text, (String)value2);
            } else if (value2 instanceof Integer) {
                contentValues.put(text, (Integer)value2);
            } else if (value2 instanceof Long) {
                contentValues.put(text, (Long)value2);
            } else if (value2 instanceof Boolean) {
                contentValues.put(text, (Boolean)value2);
            } else if (value2 instanceof Float) {
                contentValues.put(text, (Float)value2);
            } else if (value2 instanceof Double) {
                contentValues.put(text, (Double)value2);
            } else if (value2 instanceof byte[]) {
                contentValues.put(text, (byte[])value2);
            } else if (value2 instanceof Byte) {
                contentValues.put(text, (Byte)value2);
            } else {
                if (!(value2 instanceof Short)) {
                    String text2 = value2.getClass().getCanonicalName();
                    StringBuilder builder = new StringBuilder();
                    builder.append("Illegal value type ");
                    builder.append(text2);
                    builder.append(" for key \"");
                    builder.append(text);
                    builder.append('"');
                    throw new IllegalArgumentException(builder.toString());
                }

                contentValues.put(text, (Short)value2);
            }
        }

        return contentValues;
    }
}
