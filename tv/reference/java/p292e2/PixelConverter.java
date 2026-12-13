package p292e2;

import android.content.Context;
import ch.qos.logback.core.CoreConstants;
import p034D6.MathJVM;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: e2.b, reason: use source file name */
/* JADX INFO: compiled from: PixelConverter.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m19802d2 = {"Le2/b;", "", "<init>", "()V", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "", "sp", "", "a", "(Landroid/content/Context;F)I", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class PixelConverter {

    /* JADX INFO: renamed from: a */
    public static final PixelConverter f12869a = new PixelConverter();

    /* JADX INFO: renamed from: a */
    public final int m14484a(Context context, float sp) {
        Intrinsics.m19859f(context, "context");
        return MathJVM.m812d(sp * context.getResources().getDisplayMetrics().scaledDensity);
    }
}
