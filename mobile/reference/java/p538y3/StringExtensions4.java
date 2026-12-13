package p538y3;

import android.content.Context;
import android.text.Spanned;
import androidx.annotation.PluralsRes;
import androidx.annotation.RawRes;
import androidx.annotation.StringRes;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.core.text.HtmlCompat;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Arrays;
import p139N8.Charsets;
import p455q7.Closeable;
import p455q7.ReadWrite2;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: y3.k, reason: use source file name */
/* JADX INFO: compiled from: StringExtensions.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\r\n\u0002\b\r\u001a-\u0010\u0006\u001a\u00020\u0004*\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0003\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u001b\u0010\t\u001a\u00020\u0001*\u00020\u00002\b\b\u0001\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\n\u001a5\u0010\u0010\u001a\u0004\u0018\u00010\u000f*\u00020\u00002\b\b\u0001\u0010\u000b\u001a\u00020\u00042\u0016\u0010\u000e\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\r0\f\"\u0004\u0018\u00010\r¢\u0006\u0004\b\u0010\u0010\u0011\u001aA\u0010\u0016\u001a\u00020\u0001*\u00020\u00002\b\b\u0001\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00042\b\b\u0001\u0010\u0014\u001a\u00020\u00042\u0012\u0010\u0015\u001a\n\u0012\u0006\b\u0001\u0012\u00020\r0\f\"\u00020\r¢\u0006\u0004\b\u0016\u0010\u0017\u001aC\u0010\u0018\u001a\u0004\u0018\u00010\u000f*\u00020\u00002\b\b\u0001\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00042\b\b\u0001\u0010\u0014\u001a\u00020\u00042\u0012\u0010\u0015\u001a\n\u0012\u0006\b\u0001\u0012\u00020\r0\f\"\u00020\r¢\u0006\u0004\b\u0018\u0010\u0019\u001a-\u0010\u001a\u001a\u00020\u0001*\u00020\u00002\b\b\u0001\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00042\b\b\u0001\u0010\u0014\u001a\u00020\u0004¢\u0006\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, m34209d2 = {"Landroid/content/Context;", "", "prefix", "value", "", "defaultId", "f", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;I)I", "resourceId", "e", "(Landroid/content/Context;I)Ljava/lang/String;", "stringId", "", "", "args", "", "a", "(Landroid/content/Context;I[Ljava/lang/Object;)Ljava/lang/CharSequence;", "messageId", "quantity", "zeroSizeStringId", "arguments", "c", "(Landroid/content/Context;III[Ljava/lang/Object;)Ljava/lang/String;", DateTokenConverter.CONVERTER_KEY, "(Landroid/content/Context;III[Ljava/lang/Object;)Ljava/lang/CharSequence;", "b", "(Landroid/content/Context;III)Ljava/lang/String;", "common_release"}, m34210k = 2, m34211mv = {1, 9, 0})
public final class StringExtensions4 {
    /* JADX INFO: renamed from: a */
    public static final CharSequence m40387a(Context context, @StringRes int i10, Object... args) {
        Intrinsics3.m34267g(context, "<this>");
        Intrinsics3.m34267g(args, "args");
        if (!(!(args.length == 0))) {
            return context.getText(i10);
        }
        Object[] objArrCopyOf = Arrays.copyOf(args, args.length);
        if (i10 == 0) {
            return null;
        }
        return HtmlCompat.fromHtml(context.getString(i10, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length)), 63);
    }

    /* JADX INFO: renamed from: b */
    public static final String m40388b(Context context, @PluralsRes int i10, int i11, @StringRes int i12) {
        Intrinsics3.m34267g(context, "<this>");
        try {
            String quantityString = (i11 != 0 || i12 == 0) ? context.getResources().getQuantityString(i10, i11) : context.getString(i12);
            Intrinsics3.m34264d(quantityString);
            return quantityString;
        } catch (Exception e10) {
            Commons5.m40369a().error("The error occurred while getting plural string with id " + i10, e10);
            return "";
        }
    }

    /* JADX INFO: renamed from: c */
    public static final String m40389c(Context context, @PluralsRes int i10, int i11, @StringRes int i12, Object... arguments) {
        Intrinsics3.m34267g(context, "<this>");
        Intrinsics3.m34267g(arguments, "arguments");
        try {
            String quantityString = (i11 != 0 || i12 == 0) ? context.getResources().getQuantityString(i10, i11, Arrays.copyOf(arguments, arguments.length)) : context.getString(i12);
            Intrinsics3.m34264d(quantityString);
            return quantityString;
        } catch (Exception e10) {
            Commons5.m40369a().error("The error occurred while getting plural string with id " + i10, e10);
            return "";
        }
    }

    /* JADX INFO: renamed from: d */
    public static final CharSequence m40390d(Context context, @PluralsRes int i10, int i11, @StringRes int i12, Object... arguments) {
        Spanned spannedFromHtml;
        Intrinsics3.m34267g(context, "<this>");
        Intrinsics3.m34267g(arguments, "arguments");
        try {
            if (i11 != 0 || i12 == 0) {
                spannedFromHtml = HtmlCompat.fromHtml(context.getResources().getQuantityString(i10, i11, Arrays.copyOf(arguments, arguments.length)), 63);
            } else {
                spannedFromHtml = i12 == 0 ? null : HtmlCompat.fromHtml(context.getString(i12, Arrays.copyOf(new Object[0], 0)), 63);
            }
            return spannedFromHtml;
        } catch (Exception e10) {
            Commons5.m40369a().error("The error occurred while getting HTML plural string with id " + i10, e10);
            return "";
        }
    }

    /* JADX INFO: renamed from: e */
    public static final String m40391e(Context context, @RawRes int i10) {
        Intrinsics3.m34267g(context, "<this>");
        try {
            InputStream inputStreamOpenRawResource = context.getResources().openRawResource(i10);
            try {
                Intrinsics3.m34264d(inputStreamOpenRawResource);
                String strM37626f = ReadWrite2.m37626f(new InputStreamReader(inputStreamOpenRawResource, Charsets.UTF_8));
                Closeable.m37581a(inputStreamOpenRawResource, null);
                return strM37626f;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    Closeable.m37581a(inputStreamOpenRawResource, th);
                    throw th2;
                }
            }
        } catch (Exception e10) {
            throw new RuntimeException("Error getting resource " + i10, e10);
        }
    }

    /* JADX INFO: renamed from: f */
    public static final int m40392f(Context context, String str, String value, int i10) {
        Intrinsics3.m34267g(context, "<this>");
        Intrinsics3.m34267g(value, "value");
        return ResourceExtensions.m40383b(context, Commons5.m40370b(str, value), TypedValues.Custom.S_STRING, i10);
    }
}
