package p518w4;

import android.content.Context;
import ch.qos.logback.core.CoreConstants;
import p365i5.DimenHolder;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: w4.h, reason: use source file name */
/* JADX INFO: compiled from: VerticalOffsetHandler.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\b\u0017\u0018\u00002\u00020\u0001B\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001a\u0010\u0003\u001a\u00020\u00028\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR\"\u0010\u0010\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\"\u0010\u0012\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\u000b\u001a\u0004\b\u0006\u0010\r\"\u0004\b\u0011\u0010\u000f¨\u0006\u0013"}, m34209d2 = {"Lw4/h;", "", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "<init>", "(Landroid/content/Context;)V", "a", "Landroid/content/Context;", "b", "()Landroid/content/Context;", "Li5/b;", "Li5/b;", "c", "()Li5/b;", "setTop", "(Li5/b;)V", "top", "setBottom", "bottom", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public class VerticalOffsetHandler2 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Context context;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public DimenHolder top;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public DimenHolder bottom;

    public VerticalOffsetHandler2(Context context) {
        Intrinsics3.m34267g(context, "context");
        this.context = context;
        this.top = new DimenHolder(context);
        this.bottom = new DimenHolder(context);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final DimenHolder getBottom() {
        return this.bottom;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final Context getContext() {
        return this.context;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final DimenHolder getTop() {
        return this.top;
    }
}
