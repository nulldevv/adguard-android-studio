package p012B2;

import android.content.Context;
import android.content.res.Resources;
import androidx.annotation.AttrRes;
import androidx.annotation.DimenRes;
import androidx.annotation.Px;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: B2.f, reason: use source file name */
/* JADX INFO: compiled from: DimensionExtensions.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0007\u001a\u001d\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\b\b\u0001\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001d\u0010\u0006\u001a\u00020\u0003*\u00020\u00002\b\b\u0001\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0006\u0010\u0005\u001a'\u0010\b\u001a\u00020\u0001*\u00020\u00002\b\b\u0001\u0010\u0002\u001a\u00020\u00012\b\b\u0001\u0010\u0007\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m19802d2 = {"Landroid/content/Context;", "", "resourceId", "", "a", "(Landroid/content/Context;I)F", "b", "defaultValue", "c", "(Landroid/content/Context;II)I", "common_release"}, m19803k = 2, m19804mv = {1, 9, 0})
public final class DimensionExtensions {
    @Px
    /* JADX INFO: renamed from: a */
    public static final float m281a(Context context, @DimenRes int i9) {
        Intrinsics.m19859f(context, "<this>");
        if (i9 == 0) {
            return 0.0f;
        }
        try {
            return context.getResources().getDimension(i9);
        } catch (Resources.NotFoundException e9) {
            Commons2.m279a().error("The error occurred while getting dimension by " + i9, e9);
            return 0.0f;
        }
    }

    @Px
    /* JADX INFO: renamed from: b */
    public static final float m282b(Context context, @AttrRes int i9) {
        int iM288a;
        Intrinsics.m19859f(context, "<this>");
        if (i9 == 0 || (iM288a = ResourceExtensions.m288a(context, i9)) == 0) {
            return 0.0f;
        }
        return m281a(context, iM288a);
    }

    @Px
    /* JADX INFO: renamed from: c */
    public static final int m283c(Context context, @DimenRes int i9, @Px int i10) {
        Intrinsics.m19859f(context, "<this>");
        if (i9 == 0) {
            return i10;
        }
        try {
            return context.getResources().getDimensionPixelSize(i9);
        } catch (Resources.NotFoundException e9) {
            Commons2.m279a().error("The error occurred while getting dimension pixel size by " + i9, e9);
            return i10;
        }
    }
}
