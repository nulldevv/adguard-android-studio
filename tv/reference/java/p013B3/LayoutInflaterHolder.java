package p013B3;

import android.content.Context;
import android.view.LayoutInflater;
import ch.qos.logback.core.CoreConstants;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: B3.p, reason: use source file name */
/* JADX INFO: compiled from: LayoutInflaterHolder.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0016\u0010\n\u001a\u00020\u00068\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0007\u0010\t¨\u0006\u000b"}, m19802d2 = {"LB3/p;", "", "<init>", "()V", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Landroid/view/LayoutInflater;", "a", "(Landroid/content/Context;)Landroid/view/LayoutInflater;", "Landroid/view/LayoutInflater;", "layoutInflater", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class LayoutInflaterHolder {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public LayoutInflater layoutInflater;

    /* JADX INFO: renamed from: a */
    public final LayoutInflater m335a(Context context) {
        Intrinsics.m19859f(context, "context");
        LayoutInflater layoutInflater = this.layoutInflater;
        if (layoutInflater == null) {
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
            Intrinsics.m19856c(layoutInflaterFrom);
            this.layoutInflater = layoutInflaterFrom;
            Intrinsics.m19858e(layoutInflaterFrom, "also(...)");
            return layoutInflaterFrom;
        }
        LayoutInflater layoutInflater2 = null;
        if (layoutInflater == null) {
            Intrinsics.m19876w("layoutInflater");
            layoutInflater = null;
        }
        if (Intrinsics.m19854a(layoutInflater.getContext(), context)) {
            LayoutInflater layoutInflater3 = this.layoutInflater;
            if (layoutInflater3 != null) {
                return layoutInflater3;
            }
            Intrinsics.m19876w("layoutInflater");
            return null;
        }
        LayoutInflater layoutInflater4 = this.layoutInflater;
        if (layoutInflater4 == null) {
            Intrinsics.m19876w("layoutInflater");
        } else {
            layoutInflater2 = layoutInflater4;
        }
        LayoutInflater layoutInflaterCloneInContext = layoutInflater2.cloneInContext(context);
        Intrinsics.m19858e(layoutInflaterCloneInContext, "cloneInContext(...)");
        return layoutInflaterCloneInContext;
    }
}
