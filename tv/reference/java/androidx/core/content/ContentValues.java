package androidx.core.content;

import p376m6.Tuples;
import p522kotlin.Metadata;

/* JADX INFO: renamed from: androidx.core.content.ContentValuesKt, reason: use source file name */
/* JADX INFO: compiled from: ContentValues.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000\u001a\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a=\u0010\u0006\u001a\u00020\u00052.\u0010\u0004\u001a\u0018\u0012\u0014\b\u0001\u0012\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00010\u0000\"\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m19802d2 = {"", "Lm6/n;", "", "", "pairs", "Landroid/content/ContentValues;", "contentValuesOf", "([Lm6/n;)Landroid/content/ContentValues;", "core-ktx_release"}, m19803k = 2, m19804mv = {1, 8, 0})
public final class ContentValues {
    public static final android.content.ContentValues contentValuesOf(Tuples<String, ? extends Object>... tuplesArr) {
        android.content.ContentValues contentValues = new android.content.ContentValues(tuplesArr.length);
        for (Tuples<String, ? extends Object> tuples : tuplesArr) {
            String strM21608a = tuples.m21608a();
            Object objM21609b = tuples.m21609b();
            if (objM21609b == null) {
                contentValues.putNull(strM21608a);
            } else if (objM21609b instanceof String) {
                contentValues.put(strM21608a, (String) objM21609b);
            } else if (objM21609b instanceof Integer) {
                contentValues.put(strM21608a, (Integer) objM21609b);
            } else if (objM21609b instanceof Long) {
                contentValues.put(strM21608a, (Long) objM21609b);
            } else if (objM21609b instanceof Boolean) {
                contentValues.put(strM21608a, (Boolean) objM21609b);
            } else if (objM21609b instanceof Float) {
                contentValues.put(strM21608a, (Float) objM21609b);
            } else if (objM21609b instanceof Double) {
                contentValues.put(strM21608a, (Double) objM21609b);
            } else if (objM21609b instanceof byte[]) {
                contentValues.put(strM21608a, (byte[]) objM21609b);
            } else if (objM21609b instanceof Byte) {
                contentValues.put(strM21608a, (Byte) objM21609b);
            } else {
                if (!(objM21609b instanceof Short)) {
                    throw new IllegalArgumentException("Illegal value type " + objM21609b.getClass().getCanonicalName() + " for key \"" + strM21608a + '\"');
                }
                contentValues.put(strM21608a, (Short) objM21609b);
            }
        }
        return contentValues;
    }
}
