package p518w4;

import android.content.Context;
import androidx.annotation.ColorInt;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.lang.Number;
import java.util.Collection;
import p365i5.DimenHolder;
import p409m5.Points;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: w4.a, reason: use source file name */
/* JADX INFO: compiled from: ChartHandler.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0004\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010\u001e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\t\b\u0017\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0003*\u00020\u0001*\u0014\b\u0002\u0010\u0005*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00042\u00020\u0006B\u001f\b\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fR\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00020\u00078\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\n\u001a\u00020\t8\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013R\"\u0010\u001a\u001a\u00020\u00148\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R$\u0010!\u001a\u0004\u0018\u00010\u001b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\r\u0010\u001e\"\u0004\b\u001f\u0010 R$\u0010(\u001a\u0004\u0018\u00010\"8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b\u001c\u0010%\"\u0004\b&\u0010'R\"\u0010*\u001a\u00020\u00148\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0015\u001a\u0004\b#\u0010\u0017\"\u0004\b)\u0010\u0019¨\u0006+"}, m34209d2 = {"Lw4/a;", "", "X", "Y", "Lm5/a;", "P", "", "", "points", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "<init>", "(Ljava/util/Collection;Landroid/content/Context;)V", "a", "Ljava/util/Collection;", "c", "()Ljava/util/Collection;", "b", "Landroid/content/Context;", "()Landroid/content/Context;", "Li5/b;", "Li5/b;", "f", "()Li5/b;", "setStrokeWidth", "(Li5/b;)V", "strokeWidth", "", DateTokenConverter.CONVERTER_KEY, "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "g", "(Ljava/lang/Integer;)V", TypedValues.Custom.S_COLOR, "", "e", "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", "setRoundedEdges", "(Ljava/lang/Boolean;)V", "roundedEdges", "setShadowBlurRadius", "shadowBlurRadius", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public class ChartHandler<X extends Number, Y extends Number, P extends Points<X, Y>> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Collection<P> points;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Context context;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public DimenHolder strokeWidth;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @ColorInt
    public Integer color;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public Boolean roundedEdges;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public DimenHolder shadowBlurRadius;

    /* JADX WARN: Multi-variable type inference failed */
    public ChartHandler(Collection<? extends P> points, Context context) {
        Intrinsics3.m34267g(points, "points");
        Intrinsics3.m34267g(context, "context");
        this.points = points;
        this.context = context;
        this.strokeWidth = new DimenHolder(context);
        this.shadowBlurRadius = new DimenHolder(context);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Integer getColor() {
        return this.color;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final Context getContext() {
        return this.context;
    }

    /* JADX INFO: renamed from: c */
    public final Collection<P> m39527c() {
        return this.points;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final Boolean getRoundedEdges() {
        return this.roundedEdges;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final DimenHolder getShadowBlurRadius() {
        return this.shadowBlurRadius;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final DimenHolder getStrokeWidth() {
        return this.strokeWidth;
    }

    /* JADX INFO: renamed from: g */
    public final void m39531g(Integer num) {
        this.color = num;
    }
}
