package p005A4;

import android.content.Context;
import android.view.LayoutInflater;
import ch.qos.logback.core.CoreConstants;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: A4.w, reason: use source file name */
/* JADX INFO: compiled from: LayoutInflaterHolder.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0016\u0010\n\u001a\u00020\u00068\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0007\u0010\t¨\u0006\u000b"}, m34209d2 = {"LA4/w;", "", "<init>", "()V", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Landroid/view/LayoutInflater;", "a", "(Landroid/content/Context;)Landroid/view/LayoutInflater;", "Landroid/view/LayoutInflater;", "layoutInflater", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class LayoutInflaterHolder {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public LayoutInflater layoutInflater;

    /* JADX INFO: renamed from: a */
    public final LayoutInflater m207a(Context context) {
        Intrinsics3.m34267g(context, "context");
        LayoutInflater layoutInflater = this.layoutInflater;
        if (layoutInflater == null) {
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
            Intrinsics3.m34264d(layoutInflaterFrom);
            this.layoutInflater = layoutInflaterFrom;
            Intrinsics3.m34266f(layoutInflaterFrom, "also(...)");
            return layoutInflaterFrom;
        }
        LayoutInflater layoutInflater2 = null;
        if (layoutInflater == null) {
            Intrinsics3.m34284x("layoutInflater");
            layoutInflater = null;
        }
        if (Intrinsics3.m34262b(layoutInflater.getContext(), context)) {
            LayoutInflater layoutInflater3 = this.layoutInflater;
            if (layoutInflater3 != null) {
                return layoutInflater3;
            }
            Intrinsics3.m34284x("layoutInflater");
            return null;
        }
        LayoutInflater layoutInflater4 = this.layoutInflater;
        if (layoutInflater4 == null) {
            Intrinsics3.m34284x("layoutInflater");
        } else {
            layoutInflater2 = layoutInflater4;
        }
        LayoutInflater layoutInflaterCloneInContext = layoutInflater2.cloneInContext(context);
        Intrinsics3.m34266f(layoutInflaterCloneInContext, "cloneInContext(...)");
        return layoutInflaterCloneInContext;
    }
}
