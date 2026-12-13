package androidx.core.content;

import p323e7.Tuples;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: androidx.core.content.ContentValuesKt, reason: use source file name */
/* JADX INFO: compiled from: ContentValues.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000\u001a\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a=\u0010\u0006\u001a\u00020\u00052.\u0010\u0004\u001a\u0018\u0012\u0014\b\u0001\u0012\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00010\u0000\"\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m34209d2 = {"", "Le7/n;", "", "", "pairs", "Landroid/content/ContentValues;", "contentValuesOf", "([Le7/n;)Landroid/content/ContentValues;", "core-ktx_release"}, m34210k = 2, m34211mv = {1, 8, 0})
public final class ContentValues {
    public static final android.content.ContentValues contentValuesOf(Tuples<String, ? extends Object>... tuplesArr) {
        android.content.ContentValues contentValues = new android.content.ContentValues(tuplesArr.length);
        for (Tuples<String, ? extends Object> tuples : tuplesArr) {
            String strM27664a = tuples.m27664a();
            Object objM27665b = tuples.m27665b();
            if (objM27665b == null) {
                contentValues.putNull(strM27664a);
            } else if (objM27665b instanceof String) {
                contentValues.put(strM27664a, (String) objM27665b);
            } else if (objM27665b instanceof Integer) {
                contentValues.put(strM27664a, (Integer) objM27665b);
            } else if (objM27665b instanceof Long) {
                contentValues.put(strM27664a, (Long) objM27665b);
            } else if (objM27665b instanceof Boolean) {
                contentValues.put(strM27664a, (Boolean) objM27665b);
            } else if (objM27665b instanceof Float) {
                contentValues.put(strM27664a, (Float) objM27665b);
            } else if (objM27665b instanceof Double) {
                contentValues.put(strM27664a, (Double) objM27665b);
            } else if (objM27665b instanceof byte[]) {
                contentValues.put(strM27664a, (byte[]) objM27665b);
            } else if (objM27665b instanceof Byte) {
                contentValues.put(strM27664a, (Byte) objM27665b);
            } else {
                if (!(objM27665b instanceof Short)) {
                    throw new IllegalArgumentException("Illegal value type " + objM27665b.getClass().getCanonicalName() + " for key \"" + strM27664a + '\"');
                }
                contentValues.put(strM27664a, (Short) objM27665b);
            }
        }
        return contentValues;
    }
}
