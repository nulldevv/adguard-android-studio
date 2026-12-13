package p087J5;

import android.content.Context;
import androidx.annotation.DimenRes;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: J5.a, reason: use source file name */
/* JADX INFO: compiled from: ContextExtension.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\u001a\u001d\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\b\b\u0001\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m19802d2 = {"Landroid/content/Context;", "", "dimenRes", "", "a", "(Landroid/content/Context;I)F", "balloon_release"}, m19803k = 2, m19804mv = {1, 4, 2})
public final class ContextExtension {
    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ float m2944a(Context dimen, @DimenRes int i9) {
        Intrinsics.m19859f(dimen, "$this$dimen");
        return dimen.getResources().getDimension(i9);
    }
}
