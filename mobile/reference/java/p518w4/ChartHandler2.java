package p518w4;

import android.content.Context;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.lang.Number;
import java.util.Collection;
import p363i3.C8495b;
import p409m5.Points;
import p538y3.BooleanExtensions2;
import p538y3.ColorExtensions;
import p538y3.DimensionExtensions;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: w4.d, reason: use source file name */
/* JADX INFO: compiled from: ChartHandler.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0004\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u001e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0003*\u00020\u0001*\u0014\b\u0002\u0010\u0005*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00042\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u0006B\u001d\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fR\u0011\u0010\u0010\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0014\u001a\u00020\u00118F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0016\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u000fR\u0011\u0010\u001a\u001a\u00020\u00178F¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, m34209d2 = {"Lw4/d;", "", "X", "Y", "Lm5/a;", "P", "Lw4/a;", "", "points", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "<init>", "(Ljava/util/Collection;Landroid/content/Context;)V", "", "k", "()F", "curveWidth", "", "h", "()I", "curveColor", "j", "curveShadowBlurRadius", "", IntegerTokenConverter.CONVERTER_KEY, "()Z", "curveRoundedEdges", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class ChartHandler2<X extends Number, Y extends Number, P extends Points<X, Y>> extends ChartHandler<X, Y, P> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChartHandler2(Collection<? extends P> points, Context context) {
        super(points, context);
        Intrinsics3.m34267g(points, "points");
        Intrinsics3.m34267g(context, "context");
    }

    /* JADX INFO: renamed from: h */
    public final int m39540h() {
        Integer color = getColor();
        return color != null ? color.intValue() : ColorExtensions.m40365a(getCh.qos.logback.core.CoreConstants.CONTEXT_SCOPE_VALUE java.lang.String(), C8495b.f33095T0);
    }

    /* JADX INFO: renamed from: i */
    public final boolean m39541i() {
        Boolean roundedEdges = getRoundedEdges();
        return roundedEdges != null ? roundedEdges.booleanValue() : BooleanExtensions2.m40363a(getCh.qos.logback.core.CoreConstants.CONTEXT_SCOPE_VALUE java.lang.String(), C8495b.f33091R0, false);
    }

    /* JADX INFO: renamed from: j */
    public final float m39542j() {
        Float fM1363a = getShadowBlurRadius().m1363a();
        return fM1363a != null ? fM1363a.floatValue() : DimensionExtensions.m40373b(getCh.qos.logback.core.CoreConstants.CONTEXT_SCOPE_VALUE java.lang.String(), C8495b.f33093S0);
    }

    /* JADX INFO: renamed from: k */
    public final float m39543k() {
        Float fM1363a = getStrokeWidth().m1363a();
        return fM1363a != null ? fM1363a.floatValue() : DimensionExtensions.m40373b(getCh.qos.logback.core.CoreConstants.CONTEXT_SCOPE_VALUE java.lang.String(), C8495b.f33097U0);
    }
}
