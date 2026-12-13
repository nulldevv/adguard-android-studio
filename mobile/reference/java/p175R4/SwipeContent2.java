package p175R4;

import android.content.Context;
import android.text.TextPaint;
import androidx.core.content.res.ResourcesCompat;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p363i3.C8495b;
import p538y3.DimensionExtensions;
import p538y3.ResourceExtensions;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: R4.i, reason: use source file name */
/* JADX INFO: compiled from: SwipeContent.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u000b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u0017\u0010\r\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\f\u0010\b\u001a\u0004\b\u0007\u0010\nR\u0017\u0010\u000e\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\t\u0010\b\u001a\u0004\b\f\u0010\nR\u0017\u0010\u0011\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u000f\u0010\b\u001a\u0004\b\u0010\u0010\nR\u0017\u0010\u0014\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0012\u0010\b\u001a\u0004\b\u0013\u0010\nR\u0017\u0010\u001a\u001a\u00020\u00158\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, m34209d2 = {"LR4/i;", "", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "<init>", "(Landroid/content/Context;)V", "", "a", "F", "c", "()F", "marginTop", "b", "marginBottom", "marginHorizontal", DateTokenConverter.CONVERTER_KEY, "getIconAboveTextMarginHorizontal", "iconAboveTextMarginHorizontal", "e", "getIconTextSpacing", "iconTextSpacing", "Landroid/text/TextPaint;", "f", "Landroid/text/TextPaint;", "getTextPaint", "()Landroid/text/TextPaint;", "textPaint", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class SwipeContent2 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final float marginTop;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final float marginBottom;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final float marginHorizontal;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final float iconAboveTextMarginHorizontal;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final float iconTextSpacing;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final TextPaint textPaint;

    public SwipeContent2(Context context) {
        Intrinsics3.m34267g(context, "context");
        this.marginTop = DimensionExtensions.m40373b(context, C8495b.f33119d1);
        this.marginBottom = DimensionExtensions.m40373b(context, C8495b.f33113b1);
        this.marginHorizontal = DimensionExtensions.m40373b(context, C8495b.f33116c1);
        this.iconAboveTextMarginHorizontal = DimensionExtensions.m40373b(context, C8495b.f33122e1);
        this.iconTextSpacing = DimensionExtensions.m40373b(context, C8495b.f33125f1);
        TextPaint textPaint = new TextPaint(1);
        textPaint.setTextSize(DimensionExtensions.m40373b(context, C8495b.f33130h0));
        textPaint.setTypeface(ResourcesCompat.getFont(context, ResourceExtensions.m40382a(context, C8495b.f33127g0)));
        this.textPaint = textPaint;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final float getMarginBottom() {
        return this.marginBottom;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final float getMarginHorizontal() {
        return this.marginHorizontal;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final float getMarginTop() {
        return this.marginTop;
    }
}
