package p164S1;

import android.content.Context;
import androidx.annotation.StyleRes;
import p012B2.ApplicationExtensions;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: S1.g, reason: use source file name */
/* JADX INFO: compiled from: ThemeSymbiote.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001d\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\b\b\u0001\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m19802d2 = {"Landroid/content/Context;", "", "theme", "Lm6/E;", "a", "(Landroid/content/Context;I)V", "base_tvRelease"}, m19803k = 2, m19804mv = {1, 9, 0})
public final class ThemeSymbiote2 {
    /* JADX INFO: renamed from: a */
    public static final void m5971a(Context context, @StyleRes int i9) {
        Intrinsics.m19859f(context, "<this>");
        Context contextM272a = ApplicationExtensions.m272a(context);
        if (contextM272a != null) {
            contextM272a.setTheme(i9);
        }
    }
}
