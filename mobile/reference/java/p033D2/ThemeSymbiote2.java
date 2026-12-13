package p033D2;

import android.content.Context;
import androidx.annotation.StyleRes;
import p538y3.ApplicationExtensions;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: D2.k, reason: use source file name */
/* JADX INFO: compiled from: ThemeSymbiote.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001d\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\b\b\u0001\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m34209d2 = {"Landroid/content/Context;", "", "theme", "Le7/E;", "a", "(Landroid/content/Context;I)V", "base_mobileRelease"}, m34210k = 2, m34211mv = {1, 9, 0})
public final class ThemeSymbiote2 {
    /* JADX INFO: renamed from: a */
    public static final void m1691a(Context context, @StyleRes int i10) {
        Intrinsics3.m34267g(context, "<this>");
        Context contextM40362a = ApplicationExtensions.m40362a(context);
        if (contextM40362a != null) {
            contextM40362a.setTheme(i10);
        }
    }
}
