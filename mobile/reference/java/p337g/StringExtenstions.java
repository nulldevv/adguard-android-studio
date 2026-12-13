package p337g;

import android.content.Context;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import androidx.annotation.AttrRes;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p139N8.Char;
import p538y3.ColorExtensions;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: g.o, reason: use source file name */
/* JADX INFO: compiled from: StringExtenstions.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000\u001a\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a%\u0010\b\u001a\u00020\u0001*\u00020\u00002\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0001\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\t\u001a%\u0010\n\u001a\u00020\u0001*\u00020\u00002\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0001\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\t\u001a\u0011\u0010\u000b\u001a\u00020\u0000*\u00020\u0000¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m34209d2 = {"", "Landroid/text/SpannableString;", "a", "(Ljava/lang/String;)Landroid/text/SpannableString;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "", "textColorId", "b", "(Ljava/lang/String;Landroid/content/Context;I)Landroid/text/SpannableString;", "c", DateTokenConverter.CONVERTER_KEY, "(Ljava/lang/String;)Ljava/lang/String;", "base_mobileRelease"}, m34210k = 2, m34211mv = {1, 9, 0})
public final class StringExtenstions {
    /* JADX INFO: renamed from: a */
    public static final SpannableString m28752a(String str) {
        Intrinsics3.m34267g(str, "<this>");
        SpannableString spannableString = new SpannableString(str);
        spannableString.setSpan(new StyleSpan(1), 0, spannableString.length(), 33);
        return spannableString;
    }

    /* JADX INFO: renamed from: b */
    public static final SpannableString m28753b(String str, Context context, @AttrRes int i10) {
        Intrinsics3.m34267g(str, "<this>");
        SpannableString spannableString = new SpannableString(str);
        spannableString.setSpan(new StyleSpan(1), 0, spannableString.length(), 33);
        if (context != null) {
            Integer numValueOf = Integer.valueOf(ColorExtensions.m40365a(context, i10));
            if (numValueOf.intValue() == 0) {
                numValueOf = null;
            }
            if (numValueOf != null) {
                spannableString.setSpan(new ForegroundColorSpan(numValueOf.intValue()), 0, spannableString.length(), 33);
            }
        }
        return spannableString;
    }

    /* JADX INFO: renamed from: c */
    public static final SpannableString m28754c(String str, Context context, @AttrRes int i10) {
        Intrinsics3.m34267g(str, "<this>");
        SpannableString spannableString = new SpannableString(str);
        if (context != null) {
            Integer numValueOf = Integer.valueOf(ColorExtensions.m40365a(context, i10));
            if (numValueOf.intValue() == 0) {
                numValueOf = null;
            }
            if (numValueOf != null) {
                spannableString.setSpan(new ForegroundColorSpan(numValueOf.intValue()), 0, spannableString.length(), 33);
            }
        }
        return spannableString;
    }

    /* JADX INFO: renamed from: d */
    public static final String m28755d(String str) {
        Intrinsics3.m34267g(str, "<this>");
        if (str.length() <= 0) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        char cCharAt = str.charAt(0);
        sb.append((Object) (Character.isLowerCase(cCharAt) ? Char.m8846e(cCharAt) : String.valueOf(cCharAt)));
        String strSubstring = str.substring(1);
        Intrinsics3.m34266f(strSubstring, "substring(...)");
        sb.append(strSubstring);
        return sb.toString();
    }
}
