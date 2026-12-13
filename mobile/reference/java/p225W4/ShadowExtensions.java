package p225W4;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.ColorInt;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: W4.m, reason: use source file name */
/* JADX INFO: compiled from: ShadowExtensions.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0015\n\u0002\b\b\b\u0002\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\u000e\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0019\u0010\u001a\u001a\u00020\u00122\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0005H\u0017¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001e\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001e\u0010\u000fJ\u000f\u0010\u001f\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u001f\u0010\u001dJ\u000f\u0010 \u001a\u00020\u0005H\u0002¢\u0006\u0004\b \u0010\u001dR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010!R\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010!R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010\"R\u0014\u0010%\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010$R\u0014\u0010(\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u0014\u0010*\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010'R\u0014\u0010.\u001a\u00020+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u0014\u00100\u001a\u00020+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u0010-R\u0016\u00102\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u0010\"¨\u00063"}, m34209d2 = {"LW4/m;", "Landroid/graphics/drawable/Drawable;", "Landroid/view/View;", "scrollSource", "host", "", "startColorFromTheme", "shadowHeightFromTheme", "", "fromAbove", "<init>", "(Landroid/view/View;Landroid/view/View;IIZ)V", "Landroid/graphics/Rect;", "seenPartOfHost", DateTokenConverter.CONVERTER_KEY, "(Landroid/graphics/Rect;)Z", "Landroid/graphics/Canvas;", "canvas", "Le7/E;", "draw", "(Landroid/graphics/Canvas;)V", "alpha", "setAlpha", "(I)V", "Landroid/graphics/ColorFilter;", "colorFilter", "setColorFilter", "(Landroid/graphics/ColorFilter;)V", "getOpacity", "()I", "b", "a", "c", "Landroid/view/View;", "Z", "Landroid/graphics/drawable/GradientDrawable;", "Landroid/graphics/drawable/GradientDrawable;", "gradient", "e", "I", "shadowHeight", "f", "scrollDirection", "", "g", "[I", "sourceLocation", "h", "hostLocation", IntegerTokenConverter.CONVERTER_KEY, "needed", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class ShadowExtensions extends Drawable {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final View scrollSource;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final View host;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final boolean fromAbove;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final GradientDrawable gradient;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final int shadowHeight;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final int scrollDirection;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final int[] sourceLocation;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final int[] hostLocation;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public boolean needed;

    public ShadowExtensions(View scrollSource, View host, @ColorInt int i10, int i11, boolean z9) {
        Intrinsics3.m34267g(scrollSource, "scrollSource");
        Intrinsics3.m34267g(host, "host");
        this.scrollSource = scrollSource;
        this.host = host;
        this.fromAbove = z9;
        this.gradient = new GradientDrawable(z9 ? GradientDrawable.Orientation.TOP_BOTTOM : GradientDrawable.Orientation.BOTTOM_TOP, new int[]{i10, (16777215 & i10) | 268435456, 0});
        this.shadowHeight = (int) (((double) i11) * 1.5d);
        this.scrollDirection = z9 ? -1 : 1;
        this.sourceLocation = new int[2];
        this.hostLocation = new int[2];
    }

    /* JADX INFO: renamed from: a */
    public final int m13014a() {
        View view = this.scrollSource;
        ViewGroup viewGroup = view instanceof ViewGroup ? (ViewGroup) view : null;
        if (viewGroup == null) {
            if (this.fromAbove) {
                return 0;
            }
            return view.getHeight();
        }
        if (viewGroup.getChildCount() == 0) {
            return 0;
        }
        int iMin = this.fromAbove ? Integer.MAX_VALUE : Integer.MIN_VALUE;
        int childCount = viewGroup.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = viewGroup.getChildAt(i10);
            iMin = this.fromAbove ? Math.min(iMin, childAt.getTop()) : Math.max(iMin, childAt.getBottom());
        }
        return iMin - viewGroup.getScrollY();
    }

    /* JADX INFO: renamed from: b */
    public final boolean m13015b(Rect seenPartOfHost) {
        boolean zCanScrollVertically = this.scrollSource.canScrollVertically(this.scrollDirection);
        return ShadowExtensions2.m13029l(this.fromAbove, zCanScrollVertically, zCanScrollVertically ? 0 : m13014a() + m13016c(), seenPartOfHost.top, seenPartOfHost.bottom);
    }

    /* JADX INFO: renamed from: c */
    public final int m13016c() {
        View view = this.scrollSource;
        if (view == this.host) {
            return 0;
        }
        view.getLocationInWindow(this.sourceLocation);
        this.host.getLocationInWindow(this.hostLocation);
        return this.sourceLocation[1] - this.hostLocation[1];
    }

    /* JADX INFO: renamed from: d */
    public final boolean m13017d(Rect seenPartOfHost) {
        Intrinsics3.m34267g(seenPartOfHost, "seenPartOfHost");
        boolean z9 = this.needed;
        boolean z10 = !seenPartOfHost.isEmpty() && m13015b(seenPartOfHost);
        this.needed = z10;
        boolean z11 = (z10 == z9 && Intrinsics3.m34262b(seenPartOfHost, getBounds())) ? false : true;
        if (z11) {
            setBounds(seenPartOfHost);
        }
        return z11;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Intrinsics3.m34267g(canvas, "canvas");
        if (this.needed) {
            int scrollX = getBounds().left + this.host.getScrollX();
            int iM13030m = ShadowExtensions2.m13030m(this.fromAbove, getBounds().top, getBounds().bottom, this.shadowHeight, this.host.getScrollY());
            this.gradient.setBounds(scrollX, iM13030m, getBounds().width() + scrollX, this.shadowHeight + iM13030m);
            this.gradient.draw(canvas);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int alpha) {
        this.gradient.setAlpha(alpha);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.gradient.setColorFilter(colorFilter);
    }
}
