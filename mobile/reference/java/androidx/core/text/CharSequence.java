package androidx.core.text;

import android.text.TextUtils;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: androidx.core.text.CharSequenceKt, reason: use source file name */
/* JADX INFO: compiled from: CharSequence.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u000b\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0000\u001a\r\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0086\b\u001a\r\u0010\u0003\u001a\u00020\u0004*\u00020\u0002H\u0086\b¨\u0006\u0005"}, m34209d2 = {"isDigitsOnly", "", "", "trimmedLength", "", "core-ktx_release"}, m34210k = 2, m34211mv = {1, 8, 0}, m34213xi = 48)
public final class CharSequence {
    public static final boolean isDigitsOnly(java.lang.CharSequence charSequence) {
        return TextUtils.isDigitsOnly(charSequence);
    }

    public static final int trimmedLength(java.lang.CharSequence charSequence) {
        return TextUtils.getTrimmedLength(charSequence);
    }
}
