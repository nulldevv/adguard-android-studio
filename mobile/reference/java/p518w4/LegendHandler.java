package p518w4;

import android.content.Context;
import android.graphics.Typeface;
import ch.qos.logback.core.CoreConstants;
import p363i3.C8495b;
import p538y3.ColorExtensions;
import p538y3.DimensionExtensions;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: w4.e, reason: use source file name */
/* JADX INFO: compiled from: LegendHandler.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\t\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u000b\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b\n\u0010\bR\u0011\u0010\u000f\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0013\u001a\u00020\u00108F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0015\u001a\u00020\u00108F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0012R\u0011\u0010\u0017\u001a\u00020\u00108F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0012R\u0011\u0010\u001b\u001a\u00020\u00188F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, m34209d2 = {"Lw4/e;", "Lw4/g;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "<init>", "(Landroid/content/Context;)V", "", "l", "()Ljava/lang/String;", "legendStartText", "k", "legendEndText", "", "m", "()I", "legendTextColor", "", "p", "()F", "legendTextSize", "n", "legendTextMarginHorizontal", "o", "legendTextMarginVertical", "Landroid/graphics/Typeface;", "q", "()Landroid/graphics/Typeface;", "legendTextTypeface", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class LegendHandler extends LegendHandler2 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LegendHandler(Context context) {
        super(context);
        Intrinsics3.m34267g(context, "context");
    }

    /* JADX INFO: renamed from: k */
    public final String m39544k() {
        String endText = getEndText();
        return endText == null ? "" : endText;
    }

    /* JADX INFO: renamed from: l */
    public final String m39545l() {
        String startText = getStartText();
        return startText == null ? "" : startText;
    }

    /* JADX INFO: renamed from: m */
    public final int m39546m() {
        Integer textColor = getTextColor();
        return textColor != null ? textColor.intValue() : ColorExtensions.m40365a(getCh.qos.logback.core.CoreConstants.CONTEXT_SCOPE_VALUE java.lang.String(), C8495b.f33083N0);
    }

    /* JADX INFO: renamed from: n */
    public final float m39547n() {
        Float fM1363a = getMarginHorizontal().m1363a();
        return fM1363a != null ? fM1363a.floatValue() : DimensionExtensions.m40373b(getCh.qos.logback.core.CoreConstants.CONTEXT_SCOPE_VALUE java.lang.String(), C8495b.f33085O0);
    }

    /* JADX INFO: renamed from: o */
    public final float m39548o() {
        Float fM1363a = getMarginVertical().m1363a();
        return fM1363a != null ? fM1363a.floatValue() : DimensionExtensions.m40373b(getCh.qos.logback.core.CoreConstants.CONTEXT_SCOPE_VALUE java.lang.String(), C8495b.f33087P0);
    }

    /* JADX INFO: renamed from: p */
    public final float m39549p() {
        Float fM1363a = getTextSize().m1363a();
        return fM1363a != null ? fM1363a.floatValue() : DimensionExtensions.m40373b(getCh.qos.logback.core.CoreConstants.CONTEXT_SCOPE_VALUE java.lang.String(), C8495b.f33089Q0);
    }

    /* JADX INFO: renamed from: q */
    public final Typeface m39550q() {
        Typeface typeface = getTypeface();
        if (typeface != null) {
            return typeface;
        }
        Typeface SANS_SERIF = Typeface.SANS_SERIF;
        Intrinsics3.m34266f(SANS_SERIF, "SANS_SERIF");
        return SANS_SERIF;
    }
}
