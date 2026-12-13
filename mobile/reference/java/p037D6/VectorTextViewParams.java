package p037D6;

import android.graphics.drawable.Drawable;
import androidx.annotation.ColorInt;
import androidx.annotation.DimenRes;
import androidx.annotation.Px;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: D6.a, reason: use source file name and from toString */
/* JADX INFO: compiled from: VectorTextViewParams.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b0\b\u0086\b\u0018\u00002\u00020\u0001BÑ\u0001\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\n\b\u0003\u0010\u000e\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\u000f\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\u0010\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\u0011\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\u0012\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\u0013\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\u0014\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\u0015\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010\u001e\u001a\u00020\f2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b&\u0010!\u001a\u0004\b'\u0010#\"\u0004\b(\u0010%R$\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b)\u0010!\u001a\u0004\b*\u0010#\"\u0004\b+\u0010%R$\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b*\u0010!\u001a\u0004\b,\u0010#\"\u0004\b-\u0010%R$\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R$\u0010\t\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b'\u0010/\u001a\u0004\b.\u00101\"\u0004\b4\u00103R$\u0010\n\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b0\u0010/\u001a\u0004\b)\u00101\"\u0004\b5\u00103R$\u0010\u000b\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010/\u001a\u0004\b6\u00101\"\u0004\b7\u00103R\"\u0010\r\u001a\u00020\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b6\u00108\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b,\u0010!\u001a\u0004\b \u0010#R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b=\u0010!\u001a\u0004\b>\u0010#R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b?\u0010!\u001a\u0004\b?\u0010#R$\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b>\u0010!\u001a\u0004\b&\u0010#\"\u0004\b@\u0010%R$\u0010\u0012\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bA\u0010!\u001a\u0004\bB\u0010#\"\u0004\bC\u0010%R$\u0010\u0013\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bB\u0010!\u001a\u0004\bD\u0010#\"\u0004\bE\u0010%R$\u0010\u0014\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bD\u0010!\u001a\u0004\b=\u0010#\"\u0004\bF\u0010%R$\u0010\u0015\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b9\u0010!\u001a\u0004\bA\u0010#\"\u0004\bG\u0010%¨\u0006H"}, m34209d2 = {"LD6/a;", "", "", "drawableStartRes", "drawableEndRes", "drawableBottomRes", "drawableTopRes", "Landroid/graphics/drawable/Drawable;", "drawableStart", "drawableEnd", "drawableBottom", "drawableTop", "", "isRtlLayout", "compoundDrawablePadding", "iconWidth", "iconHeight", "compoundDrawablePaddingRes", "tintColor", "widthRes", "heightRes", "squareSizeRes", "<init>", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;ZLjava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/Integer;", "h", "()Ljava/lang/Integer;", "w", "(Ljava/lang/Integer;)V", "b", "f", "u", "c", DateTokenConverter.CONVERTER_KEY, "s", "j", "y", "e", "Landroid/graphics/drawable/Drawable;", "g", "()Landroid/graphics/drawable/Drawable;", "v", "(Landroid/graphics/drawable/Drawable;)V", "t", "r", IntegerTokenConverter.CONVERTER_KEY, "x", "Z", "q", "()Z", "z", "(Z)V", "k", "m", "l", "setCompoundDrawablePaddingRes", "n", "o", "setTintColor", "p", "setWidthRes", "setHeightRes", "setSquareSizeRes", "balloon_release"}, m34210k = 1, m34211mv = {1, 4, 2})
public final /* data */ class VectorTextViewParams {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public Integer drawableStartRes;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public Integer drawableEndRes;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public Integer drawableBottomRes;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public Integer drawableTopRes;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public Drawable drawableStart;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    public Drawable drawableEnd;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
    public Drawable drawableBottom;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
    public Drawable drawableTop;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
    public boolean isRtlLayout;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
    public final Integer compoundDrawablePadding;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata and from toString */
    public final Integer iconWidth;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata and from toString */
    public final Integer iconHeight;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata and from toString */
    public Integer compoundDrawablePaddingRes;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata and from toString */
    public Integer tintColor;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata and from toString */
    public Integer widthRes;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata and from toString */
    public Integer heightRes;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata and from toString */
    public Integer squareSizeRes;

    public VectorTextViewParams() {
        this(null, null, null, null, null, null, null, null, false, null, null, null, null, null, null, null, null, 131071, null);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Integer getCompoundDrawablePadding() {
        return this.compoundDrawablePadding;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final Integer getCompoundDrawablePaddingRes() {
        return this.compoundDrawablePaddingRes;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final Drawable getDrawableBottom() {
        return this.drawableBottom;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final Integer getDrawableBottomRes() {
        return this.drawableBottomRes;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final Drawable getDrawableEnd() {
        return this.drawableEnd;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VectorTextViewParams)) {
            return false;
        }
        VectorTextViewParams vectorTextViewParams = (VectorTextViewParams) other;
        return Intrinsics3.m34262b(this.drawableStartRes, vectorTextViewParams.drawableStartRes) && Intrinsics3.m34262b(this.drawableEndRes, vectorTextViewParams.drawableEndRes) && Intrinsics3.m34262b(this.drawableBottomRes, vectorTextViewParams.drawableBottomRes) && Intrinsics3.m34262b(this.drawableTopRes, vectorTextViewParams.drawableTopRes) && Intrinsics3.m34262b(this.drawableStart, vectorTextViewParams.drawableStart) && Intrinsics3.m34262b(this.drawableEnd, vectorTextViewParams.drawableEnd) && Intrinsics3.m34262b(this.drawableBottom, vectorTextViewParams.drawableBottom) && Intrinsics3.m34262b(this.drawableTop, vectorTextViewParams.drawableTop) && this.isRtlLayout == vectorTextViewParams.isRtlLayout && Intrinsics3.m34262b(this.compoundDrawablePadding, vectorTextViewParams.compoundDrawablePadding) && Intrinsics3.m34262b(this.iconWidth, vectorTextViewParams.iconWidth) && Intrinsics3.m34262b(this.iconHeight, vectorTextViewParams.iconHeight) && Intrinsics3.m34262b(this.compoundDrawablePaddingRes, vectorTextViewParams.compoundDrawablePaddingRes) && Intrinsics3.m34262b(this.tintColor, vectorTextViewParams.tintColor) && Intrinsics3.m34262b(this.widthRes, vectorTextViewParams.widthRes) && Intrinsics3.m34262b(this.heightRes, vectorTextViewParams.heightRes) && Intrinsics3.m34262b(this.squareSizeRes, vectorTextViewParams.squareSizeRes);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final Integer getDrawableEndRes() {
        return this.drawableEndRes;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final Drawable getDrawableStart() {
        return this.drawableStart;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final Integer getDrawableStartRes() {
        return this.drawableStartRes;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v18, types: [int] */
    /* JADX WARN: Type inference failed for: r2v22, types: [int] */
    /* JADX WARN: Type inference failed for: r2v52 */
    /* JADX WARN: Type inference failed for: r2v60 */
    public int hashCode() {
        Integer num = this.drawableStartRes;
        int iHashCode = (num != null ? num.hashCode() : 0) * 31;
        Integer num2 = this.drawableEndRes;
        int iHashCode2 = (iHashCode + (num2 != null ? num2.hashCode() : 0)) * 31;
        Integer num3 = this.drawableBottomRes;
        int iHashCode3 = (iHashCode2 + (num3 != null ? num3.hashCode() : 0)) * 31;
        Integer num4 = this.drawableTopRes;
        int iHashCode4 = (iHashCode3 + (num4 != null ? num4.hashCode() : 0)) * 31;
        Drawable drawable = this.drawableStart;
        int iHashCode5 = (iHashCode4 + (drawable != null ? drawable.hashCode() : 0)) * 31;
        Drawable drawable2 = this.drawableEnd;
        int iHashCode6 = (iHashCode5 + (drawable2 != null ? drawable2.hashCode() : 0)) * 31;
        Drawable drawable3 = this.drawableBottom;
        int iHashCode7 = (iHashCode6 + (drawable3 != null ? drawable3.hashCode() : 0)) * 31;
        Drawable drawable4 = this.drawableTop;
        int iHashCode8 = (iHashCode7 + (drawable4 != null ? drawable4.hashCode() : 0)) * 31;
        boolean z9 = this.isRtlLayout;
        ?? r10 = z9;
        if (z9) {
            r10 = 1;
        }
        int i10 = (iHashCode8 + r10) * 31;
        Integer num5 = this.compoundDrawablePadding;
        int iHashCode9 = (i10 + (num5 != null ? num5.hashCode() : 0)) * 31;
        Integer num6 = this.iconWidth;
        int iHashCode10 = (iHashCode9 + (num6 != null ? num6.hashCode() : 0)) * 31;
        Integer num7 = this.iconHeight;
        int iHashCode11 = (iHashCode10 + (num7 != null ? num7.hashCode() : 0)) * 31;
        Integer num8 = this.compoundDrawablePaddingRes;
        int iHashCode12 = (iHashCode11 + (num8 != null ? num8.hashCode() : 0)) * 31;
        Integer num9 = this.tintColor;
        int iHashCode13 = (iHashCode12 + (num9 != null ? num9.hashCode() : 0)) * 31;
        Integer num10 = this.widthRes;
        int iHashCode14 = (iHashCode13 + (num10 != null ? num10.hashCode() : 0)) * 31;
        Integer num11 = this.heightRes;
        int iHashCode15 = (iHashCode14 + (num11 != null ? num11.hashCode() : 0)) * 31;
        Integer num12 = this.squareSizeRes;
        return iHashCode15 + (num12 != null ? num12.hashCode() : 0);
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final Drawable getDrawableTop() {
        return this.drawableTop;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final Integer getDrawableTopRes() {
        return this.drawableTopRes;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final Integer getHeightRes() {
        return this.heightRes;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final Integer getIconHeight() {
        return this.iconHeight;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final Integer getIconWidth() {
        return this.iconWidth;
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public final Integer getSquareSizeRes() {
        return this.squareSizeRes;
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final Integer getTintColor() {
        return this.tintColor;
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public final Integer getWidthRes() {
        return this.widthRes;
    }

    /* JADX INFO: renamed from: q, reason: from getter */
    public final boolean getIsRtlLayout() {
        return this.isRtlLayout;
    }

    /* JADX INFO: renamed from: r */
    public final void m1830r(Drawable drawable) {
        this.drawableBottom = drawable;
    }

    /* JADX INFO: renamed from: s */
    public final void m1831s(Integer num) {
        this.drawableBottomRes = num;
    }

    /* JADX INFO: renamed from: t */
    public final void m1832t(Drawable drawable) {
        this.drawableEnd = drawable;
    }

    public String toString() {
        return "VectorTextViewParams(drawableStartRes=" + this.drawableStartRes + ", drawableEndRes=" + this.drawableEndRes + ", drawableBottomRes=" + this.drawableBottomRes + ", drawableTopRes=" + this.drawableTopRes + ", drawableStart=" + this.drawableStart + ", drawableEnd=" + this.drawableEnd + ", drawableBottom=" + this.drawableBottom + ", drawableTop=" + this.drawableTop + ", isRtlLayout=" + this.isRtlLayout + ", compoundDrawablePadding=" + this.compoundDrawablePadding + ", iconWidth=" + this.iconWidth + ", iconHeight=" + this.iconHeight + ", compoundDrawablePaddingRes=" + this.compoundDrawablePaddingRes + ", tintColor=" + this.tintColor + ", widthRes=" + this.widthRes + ", heightRes=" + this.heightRes + ", squareSizeRes=" + this.squareSizeRes + ")";
    }

    /* JADX INFO: renamed from: u */
    public final void m1833u(Integer num) {
        this.drawableEndRes = num;
    }

    /* JADX INFO: renamed from: v */
    public final void m1834v(Drawable drawable) {
        this.drawableStart = drawable;
    }

    /* JADX INFO: renamed from: w */
    public final void m1835w(Integer num) {
        this.drawableStartRes = num;
    }

    /* JADX INFO: renamed from: x */
    public final void m1836x(Drawable drawable) {
        this.drawableTop = drawable;
    }

    /* JADX INFO: renamed from: y */
    public final void m1837y(Integer num) {
        this.drawableTopRes = num;
    }

    /* JADX INFO: renamed from: z */
    public final void m1838z(boolean z9) {
        this.isRtlLayout = z9;
    }

    public VectorTextViewParams(Integer num, Integer num2, Integer num3, Integer num4, Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4, boolean z9, @Px Integer num5, @Px Integer num6, @Px Integer num7, @DimenRes Integer num8, @ColorInt Integer num9, @DimenRes Integer num10, @DimenRes Integer num11, @DimenRes Integer num12) {
        this.drawableStartRes = num;
        this.drawableEndRes = num2;
        this.drawableBottomRes = num3;
        this.drawableTopRes = num4;
        this.drawableStart = drawable;
        this.drawableEnd = drawable2;
        this.drawableBottom = drawable3;
        this.drawableTop = drawable4;
        this.isRtlLayout = z9;
        this.compoundDrawablePadding = num5;
        this.iconWidth = num6;
        this.iconHeight = num7;
        this.compoundDrawablePaddingRes = num8;
        this.tintColor = num9;
        this.widthRes = num10;
        this.heightRes = num11;
        this.squareSizeRes = num12;
    }

    public /* synthetic */ VectorTextViewParams(Integer num, Integer num2, Integer num3, Integer num4, Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4, boolean z9, Integer num5, Integer num6, Integer num7, Integer num8, Integer num9, Integer num10, Integer num11, Integer num12, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : num, (i10 & 2) != 0 ? null : num2, (i10 & 4) != 0 ? null : num3, (i10 & 8) != 0 ? null : num4, (i10 & 16) != 0 ? null : drawable, (i10 & 32) != 0 ? null : drawable2, (i10 & 64) != 0 ? null : drawable3, (i10 & 128) != 0 ? null : drawable4, (i10 & 256) != 0 ? false : z9, (i10 & 512) != 0 ? null : num5, (i10 & 1024) != 0 ? null : num6, (i10 & 2048) != 0 ? null : num7, (i10 & 4096) != 0 ? null : num8, (i10 & 8192) != 0 ? null : num9, (i10 & 16384) != 0 ? null : num10, (i10 & 32768) != 0 ? null : num11, (i10 & 65536) != 0 ? null : num12);
    }
}
