package p186U5;

import android.text.Spanned;

/* JADX INFO: renamed from: U5.c, reason: use source file name */
/* JADX INFO: compiled from: LeadingMarginUtils.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class LeadingMarginUtils {
    /* JADX INFO: renamed from: a */
    public static boolean m6591a(int i9, CharSequence charSequence, Object obj) {
        return (charSequence instanceof Spanned) && ((Spanned) charSequence).getSpanEnd(obj) == i9;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m6592b(int i9, CharSequence charSequence, Object obj) {
        return (charSequence instanceof Spanned) && ((Spanned) charSequence).getSpanStart(obj) == i9;
    }
}
