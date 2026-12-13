package p529x4;

import android.content.Context;
import android.graphics.Typeface;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.lang.Number;
import p363i3.C8495b;
import p409m5.Points;
import p538y3.ColorExtensions;
import p538y3.DimensionExtensions;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: x4.c, reason: use source file name */
/* JADX INFO: compiled from: TextHandler.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0004\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0004\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0003*\u00020\u0001*\u0014\b\u0002\u0010\u0005*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00042\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u0006B\u000f\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0010\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0014\u001a\u00020\u00118F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0016\u001a\u00020\u00118F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0013R\u0011\u0010\u001a\u001a\u00020\u00178F¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, m34209d2 = {"Lx4/c;", "", "X", "Y", "Lm5/a;", "P", "Lx4/g;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "<init>", "(Landroid/content/Context;)V", "Landroid/graphics/Typeface;", "g", "Landroid/graphics/Typeface;", "k", "()Landroid/graphics/Typeface;", "textTypeface", "", "j", "()F", "textSize", IntegerTokenConverter.CONVERTER_KEY, "textPadding", "", "h", "()I", "textColor", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class TextHandler<X extends Number, Y extends Number, P extends Points<X, Y>> extends TextHandler2<X, Y, P> {

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final Typeface textTypeface;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TextHandler(Context context) {
        super(context);
        Intrinsics3.m34267g(context, "context");
        Typeface SANS_SERIF = getTypeface();
        if (SANS_SERIF == null) {
            SANS_SERIF = Typeface.SANS_SERIF;
            Intrinsics3.m34266f(SANS_SERIF, "SANS_SERIF");
        }
        this.textTypeface = SANS_SERIF;
    }

    /* JADX INFO: renamed from: h */
    public final int m39852h() {
        Integer num = getAndroidx.constraintlayout.core.motion.utils.TypedValues.Custom.S_COLOR java.lang.String();
        return num != null ? num.intValue() : ColorExtensions.m40365a(getCh.qos.logback.core.CoreConstants.CONTEXT_SCOPE_VALUE java.lang.String(), C8495b.f33077K0);
    }

    /* JADX INFO: renamed from: i */
    public final float m39853i() {
        Float fM1363a = getPadding().m1363a();
        return fM1363a != null ? fM1363a.floatValue() : DimensionExtensions.m40373b(getCh.qos.logback.core.CoreConstants.CONTEXT_SCOPE_VALUE java.lang.String(), C8495b.f33079L0);
    }

    /* JADX INFO: renamed from: j */
    public final float m39854j() {
        Float fM1363a = getSize().m1363a();
        return fM1363a != null ? fM1363a.floatValue() : DimensionExtensions.m40373b(getCh.qos.logback.core.CoreConstants.CONTEXT_SCOPE_VALUE java.lang.String(), C8495b.f33081M0);
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final Typeface getTextTypeface() {
        return this.textTypeface;
    }
}
