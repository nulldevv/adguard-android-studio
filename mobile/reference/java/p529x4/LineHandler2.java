package p529x4;

import android.content.Context;
import androidx.annotation.ColorInt;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import ch.qos.logback.core.CoreConstants;
import p365i5.DimenHolder;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: x4.e, reason: use source file name */
/* JADX INFO: compiled from: LineHandler.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0017\u0018\u00002\u00020\u0001B\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001a\u0010\u0003\u001a\u00020\u00028\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR$\u0010\u000f\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\b\u0010\u000b\u001a\u0004\b\u0006\u0010\f\"\u0004\b\r\u0010\u000eR\"\u0010\u0016\u001a\u00020\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m34209d2 = {"Lx4/e;", "", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "<init>", "(Landroid/content/Context;)V", "a", "Landroid/content/Context;", "b", "()Landroid/content/Context;", "", "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "setColor", "(Ljava/lang/Integer;)V", TypedValues.Custom.S_COLOR, "Li5/b;", "c", "Li5/b;", "()Li5/b;", "setStrokeWidth", "(Li5/b;)V", "strokeWidth", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public class LineHandler2 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Context context;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @ColorInt
    public Integer color;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public DimenHolder strokeWidth;

    public LineHandler2(Context context) {
        Intrinsics3.m34267g(context, "context");
        this.context = context;
        this.strokeWidth = new DimenHolder(context);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Integer getColor() {
        return this.color;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final Context getContext() {
        return this.context;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final DimenHolder getStrokeWidth() {
        return this.strokeWidth;
    }
}
