package p127M6;

import android.text.Spanned;

/* JADX INFO: renamed from: M6.c, reason: use source file name */
/* JADX INFO: compiled from: LeadingMarginUtils.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class LeadingMarginUtils {
    /* JADX INFO: renamed from: a */
    public static boolean m7892a(int i10, CharSequence charSequence, Object obj) {
        return (charSequence instanceof Spanned) && ((Spanned) charSequence).getSpanEnd(obj) == i10;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m7893b(int i10, CharSequence charSequence, Object obj) {
        return (charSequence instanceof Spanned) && ((Spanned) charSequence).getSpanStart(obj) == i10;
    }
}
