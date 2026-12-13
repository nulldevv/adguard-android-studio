package p012B2;

import android.content.Context;
import androidx.annotation.PluralsRes;
import androidx.annotation.RawRes;
import androidx.annotation.StringRes;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Arrays;
import p197V7.Charsets;
import p496y6.Closeable;
import p496y6.ReadWrite2;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: B2.k, reason: use source file name */
/* JADX INFO: compiled from: StringExtensions.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0006\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\b\b\u0001\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001aA\u0010\f\u001a\u00020\u0003*\u00020\u00002\b\b\u0001\u0010\u0006\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\u00012\b\b\u0001\u0010\b\u001a\u00020\u00012\u0012\u0010\u000b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\n0\t\"\u00020\n¢\u0006\u0004\b\f\u0010\r\u001a-\u0010\u000e\u001a\u00020\u0003*\u00020\u00002\b\b\u0001\u0010\u0006\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\u00012\b\b\u0001\u0010\b\u001a\u00020\u0001¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m19802d2 = {"Landroid/content/Context;", "", "resourceId", "", "c", "(Landroid/content/Context;I)Ljava/lang/String;", "messageId", "quantity", "zeroSizeStringId", "", "", "arguments", "b", "(Landroid/content/Context;III[Ljava/lang/Object;)Ljava/lang/String;", "a", "(Landroid/content/Context;III)Ljava/lang/String;", "common_release"}, m19803k = 2, m19804mv = {1, 9, 0})
public final class StringExtensions2 {
    /* JADX INFO: renamed from: a */
    public static final String m292a(Context context, @PluralsRes int i9, int i10, @StringRes int i11) {
        Intrinsics.m19859f(context, "<this>");
        try {
            String quantityString = (i10 != 0 || i11 == 0) ? context.getResources().getQuantityString(i9, i10) : context.getString(i11);
            Intrinsics.m19856c(quantityString);
            return quantityString;
        } catch (Exception e9) {
            Commons2.m279a().error("The error occurred while getting plural string with id " + i9, e9);
            return "";
        }
    }

    /* JADX INFO: renamed from: b */
    public static final String m293b(Context context, @PluralsRes int i9, int i10, @StringRes int i11, Object... arguments) {
        Intrinsics.m19859f(context, "<this>");
        Intrinsics.m19859f(arguments, "arguments");
        try {
            String quantityString = (i10 != 0 || i11 == 0) ? context.getResources().getQuantityString(i9, i10, Arrays.copyOf(arguments, arguments.length)) : context.getString(i11);
            Intrinsics.m19856c(quantityString);
            return quantityString;
        } catch (Exception e9) {
            Commons2.m279a().error("The error occurred while getting plural string with id " + i9, e9);
            return "";
        }
    }

    /* JADX INFO: renamed from: c */
    public static final String m294c(Context context, @RawRes int i9) {
        Intrinsics.m19859f(context, "<this>");
        try {
            InputStream inputStreamOpenRawResource = context.getResources().openRawResource(i9);
            try {
                Intrinsics.m19856c(inputStreamOpenRawResource);
                String strM26251f = ReadWrite2.m26251f(new InputStreamReader(inputStreamOpenRawResource, Charsets.UTF_8));
                Closeable.m26207a(inputStreamOpenRawResource, null);
                return strM26251f;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    Closeable.m26207a(inputStreamOpenRawResource, th);
                    throw th2;
                }
            }
        } catch (Exception e9) {
            throw new RuntimeException("Error getting resource " + i9, e9);
        }
    }
}
