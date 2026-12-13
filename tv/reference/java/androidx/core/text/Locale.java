package androidx.core.text;

import android.text.TextUtils;
import p522kotlin.Metadata;

/* JADX INFO: renamed from: androidx.core.text.LocaleKt, reason: use source file name */
/* JADX INFO: compiled from: Locale.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0016\u0010\u0000\u001a\u00020\u0001*\u00020\u00028Æ\u0002¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m19802d2 = {"layoutDirection", "", "Ljava/util/Locale;", "getLayoutDirection", "(Ljava/util/Locale;)I", "core-ktx_release"}, m19803k = 2, m19804mv = {1, 8, 0}, m19806xi = 48)
public final class Locale {
    public static final int getLayoutDirection(java.util.Locale locale) {
        return TextUtils.getLayoutDirectionFromLocale(locale);
    }
}
