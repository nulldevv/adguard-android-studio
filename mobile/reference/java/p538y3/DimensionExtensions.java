package p538y3;

import android.content.Context;
import android.content.res.Resources;
import androidx.annotation.AttrRes;
import androidx.annotation.DimenRes;
import androidx.annotation.Px;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: y3.f, reason: use source file name */
/* JADX INFO: compiled from: DimensionExtensions.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\t\u001a\u001d\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\b\b\u0001\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001d\u0010\u0006\u001a\u00020\u0003*\u00020\u00002\b\b\u0001\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0006\u0010\u0005\u001a'\u0010\b\u001a\u00020\u0001*\u00020\u00002\b\b\u0001\u0010\u0002\u001a\u00020\u00012\b\b\u0001\u0010\u0007\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\b\u0010\t\u001a\u001d\u0010\n\u001a\u00020\u0001*\u00020\u00002\b\b\u0001\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m34209d2 = {"Landroid/content/Context;", "", "resourceId", "", "a", "(Landroid/content/Context;I)F", "b", "defaultValue", "c", "(Landroid/content/Context;II)I", DateTokenConverter.CONVERTER_KEY, "(Landroid/content/Context;I)I", "common_release"}, m34210k = 2, m34211mv = {1, 9, 0})
public final class DimensionExtensions {
    @Px
    /* JADX INFO: renamed from: a */
    public static final float m40372a(Context context, @DimenRes int i10) {
        Intrinsics3.m34267g(context, "<this>");
        if (i10 == 0) {
            return 0.0f;
        }
        try {
            return context.getResources().getDimension(i10);
        } catch (Resources.NotFoundException e10) {
            Commons5.m40369a().error("The error occurred while getting dimension by " + i10, e10);
            return 0.0f;
        }
    }

    @Px
    /* JADX INFO: renamed from: b */
    public static final float m40373b(Context context, @AttrRes int i10) {
        int iM40382a;
        Intrinsics3.m34267g(context, "<this>");
        if (i10 == 0 || (iM40382a = ResourceExtensions.m40382a(context, i10)) == 0) {
            return 0.0f;
        }
        return m40372a(context, iM40382a);
    }

    @Px
    /* JADX INFO: renamed from: c */
    public static final int m40374c(Context context, @DimenRes int i10, @Px int i11) {
        Intrinsics3.m34267g(context, "<this>");
        if (i10 == 0) {
            return i11;
        }
        try {
            return context.getResources().getDimensionPixelSize(i10);
        } catch (Resources.NotFoundException e10) {
            Commons5.m40369a().error("The error occurred while getting dimension pixel size by " + i10, e10);
            return i11;
        }
    }

    @Px
    /* JADX INFO: renamed from: d */
    public static final int m40375d(Context context, @AttrRes int i10) {
        int iM40382a;
        Intrinsics3.m34267g(context, "<this>");
        if (i10 == 0 || (iM40382a = ResourceExtensions.m40382a(context, i10)) == 0) {
            return 0;
        }
        return m40374c(context, iM40382a, 0);
    }
}
