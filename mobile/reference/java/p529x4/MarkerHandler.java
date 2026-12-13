package p529x4;

import android.content.Context;
import ch.qos.logback.core.CoreConstants;
import p363i3.C8495b;
import p538y3.ColorExtensions;
import p538y3.DimensionExtensions;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: x4.b, reason: use source file name */
/* JADX INFO: compiled from: MarkerHandler.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\t\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\r\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u000f\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\f¨\u0006\u0010"}, m34209d2 = {"Lx4/b;", "Lx4/f;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "<init>", "(Landroid/content/Context;)V", "", "e", "()I", "markerColor", "", "g", "()F", "markerVerticalOffset", "f", "markerRoundRectRadius", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class MarkerHandler extends MarkerHandler2 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MarkerHandler(Context context) {
        super(context);
        Intrinsics3.m34267g(context, "context");
    }

    /* JADX INFO: renamed from: e */
    public final int m39849e() {
        Integer num = getAndroidx.constraintlayout.core.motion.utils.TypedValues.Custom.S_COLOR java.lang.String();
        return num != null ? num.intValue() : ColorExtensions.m40365a(getCh.qos.logback.core.CoreConstants.CONTEXT_SCOPE_VALUE java.lang.String(), C8495b.f33071H0);
    }

    /* JADX INFO: renamed from: f */
    public final float m39850f() {
        Float fM1363a = getRoundRectRadius().m1363a();
        return fM1363a != null ? fM1363a.floatValue() : DimensionExtensions.m40373b(getCh.qos.logback.core.CoreConstants.CONTEXT_SCOPE_VALUE java.lang.String(), C8495b.f33073I0);
    }

    /* JADX INFO: renamed from: g */
    public final float m39851g() {
        Float fM1363a = getAndroidx.constraintlayout.core.motion.utils.TypedValues.Cycle.S_WAVE_OFFSET java.lang.String().m1363a();
        return fM1363a != null ? fM1363a.floatValue() : DimensionExtensions.m40373b(getCh.qos.logback.core.CoreConstants.CONTEXT_SCOPE_VALUE java.lang.String(), C8495b.f33075J0);
    }
}
