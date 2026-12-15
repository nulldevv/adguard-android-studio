package T3;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.GradientDrawable.Orientation;
import android.view.View;
import android.view.ViewGroup;
import kotlin.jvm.internal.p;

/** ShadowExtensions.kt */
@kotlin.Metadata(
    d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0015\n\u0002\b\b\b\u0002\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\b\u00a2\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\u000e\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\f\u00a2\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0016\u00a2\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0005H\u0016\u00a2\u0006\u0004\b\u0016\u0010\u0017J\u0019\u0010\u001a\u001a\u00020\u00122\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0016\u00a2\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0005H\u0017\u00a2\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001e\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\fH\u0002\u00a2\u0006\u0004\b\u001e\u0010\u000fJ\u000f\u0010\u001f\u001a\u00020\u0005H\u0002\u00a2\u0006\u0004\b\u001f\u0010\u001dJ\u000f\u0010 \u001a\u00020\u0005H\u0002\u00a2\u0006\u0004\b \u0010\u001dR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\b\u001f\u0010!R\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\b\u001e\u0010!R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\b \u0010\"R\u0014\u0010%\u001a\u00020#8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\b\u000e\u0010$R\u0014\u0010(\u001a\u00020\u00058\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\b&\u0010'R\u0014\u0010*\u001a\u00020\u00058\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\b)\u0010'R\u0014\u0010.\u001a\u00020+8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\b,\u0010-R\u0014\u00100\u001a\u00020+8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\b/\u0010-R\u0016\u00102\u001a\u00020\b8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\b1\u0010\"\u00a8\u00063"},
    d2 = {"LT3/l;", "Landroid/graphics/drawable/Drawable;", "Landroid/view/View;", "scrollSource", "host", "", "startColorFromTheme", "shadowHeightFromTheme", "", "fromAbove", "<init>", "(Landroid/view/View;Landroid/view/View;IIZ)V", "Landroid/graphics/Rect;", "seenPartOfHost", "d", "(Landroid/graphics/Rect;)Z", "Landroid/graphics/Canvas;", "canvas", "Lm6/E;", "draw", "(Landroid/graphics/Canvas;)V", "alpha", "setAlpha", "(I)V", "Landroid/graphics/ColorFilter;", "colorFilter", "setColorFilter", "(Landroid/graphics/ColorFilter;)V", "getOpacity", "()I", "b", "a", "c", "Landroid/view/View;", "Z", "Landroid/graphics/drawable/GradientDrawable;", "Landroid/graphics/drawable/GradientDrawable;", "gradient", "shadowHeight", "I", "shadowHeight", "scrollDirection", "scrollDirection", "", "sourceLocation", "[I", "sourceLocation", "hostLocation", "hostLocation", "needed", "needed", "common_release"},
    k = 1,
    mv = {1, 9, 0}
)
public final class l extends Drawable {
    public final View a;
    public final View b;
    public final boolean c;
    public final GradientDrawable d;
    public final int shadowHeight;
    public final int scrollDirection;
    public final int[] sourceLocation;
    public final int[] hostLocation;
    public boolean needed;

    public l(View scrollSource, View host, int startColorFromTheme, int shadowHeightFromTheme, boolean fromAbove) {
        p.f(scrollSource, "scrollSource");
        p.f(host, "host");
        this.a = scrollSource;
        this.b = host;
        this.c = fromAbove;
        Orientation orientation;
        if (fromAbove) {
            orientation = Orientation.TOP_BOTTOM;
        } else {
            orientation = Orientation.BOTTOM_TOP;
        }

        this.d = new GradientDrawable(orientation, new int[]{startColorFromTheme, 16777215 & startColorFromTheme | 268435456, 0});
        this.shadowHeight = (int)(shadowHeightFromTheme * 1.5);
        byte octet;
        if (fromAbove) {
            octet = -1;
        } else {
            octet = 1;
        }

        this.scrollDirection = octet;
        this.sourceLocation = new int[2];
        this.hostLocation = new int[2];
    }

    public final int a() {
        View childAt = this.a;
        ViewGroup viewGroup;
        if (childAt instanceof ViewGroup) {
            viewGroup = (ViewGroup)childAt;
        } else {
            viewGroup = null;
        }

        int number = 0;
        int height = 0;
        if (viewGroup == null) {
            if (!this.c) {
                height = childAt.getHeight();
            }

            return height;
        } else if (viewGroup.getChildCount() == 0) {
            return 0;
        } else {
            if (this.c) {
                height = Integer.MAX_VALUE;
            } else {
                height = Integer.MIN_VALUE;
            }

            for (int childCount = viewGroup.getChildCount(); number < childCount; number++) {
                childAt = viewGroup.getChildAt(number);
                if (this.c) {
                    height = Math.min(height, childAt.getTop());
                } else {
                    height = Math.max(height, childAt.getBottom());
                }
            }

            return height - viewGroup.getScrollY();
        }
    }

    public final boolean b(Rect seenPartOfHost) {
        boolean flag = this.a.canScrollVertically(this.scrollDirection);
        boolean flag2 = this.c;
        int number;
        if (flag) {
            number = 0;
        } else {
            number = this.a() + this.c();
        }

        return n.l(flag2, flag, number, seenPartOfHost.top, seenPartOfHost.bottom);
    }

    public final int c() {
        View view = this.a;
        if (view == this.b) {
            return 0;
        } else {
            view.getLocationInWindow(this.sourceLocation);
            this.b.getLocationInWindow(this.hostLocation);
            return this.sourceLocation[1] - this.hostLocation[1];
        }
    }

    public final boolean d(Rect seenPartOfHost) {
        p.f(seenPartOfHost, "seenPartOfHost");
        boolean needed = this.needed;
        boolean flag = seenPartOfHost.isEmpty();
        boolean flag2 = false;
        flag = !flag && this.b(seenPartOfHost);

        label19: {
            this.needed = flag;
            if (flag == needed) {
                flag = flag2;
                if (p.a(seenPartOfHost, this.getBounds())) {
                    break label19;
                }
            }

            flag = true;
        }

        if (flag) {
            this.setBounds(seenPartOfHost);
        }

        return flag;
    }

    public void draw(Canvas canvas) {
        p.f(canvas, "canvas");
        if (this.needed) {
            int bounds = this.getBounds().left + this.b.getScrollX();
            int number = n.m(this.c, this.getBounds().top, this.getBounds().bottom, this.shadowHeight, this.b.getScrollY());
            this.d.setBounds(bounds, number, this.getBounds().width() + bounds, this.shadowHeight + number);
            this.d.draw(canvas);
        }
    }

    public int getOpacity() {
        return -3;
    }

    public void setAlpha(int alpha) {
        this.d.setAlpha(alpha);
    }

    public void setColorFilter(ColorFilter colorFilter) {
        this.d.setColorFilter(colorFilter);
    }
}
