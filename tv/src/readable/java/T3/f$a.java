package T3;

import android.graphics.Outline;
import android.graphics.Rect;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewOutlineProvider;
import kotlin.jvm.internal.p;
import m6.l;

/** MakeRoundedExtensions.kt */
@kotlin.Metadata(
    d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\b\u0007\u0010\b\u00a8\u0006\t"},
    d2 = {"T3/f$a", "Landroid/view/ViewOutlineProvider;", "Landroid/view/View;", "view", "Landroid/graphics/Outline;", "outline", "Lm6/E;", "getOutline", "(Landroid/view/View;Landroid/graphics/Outline;)V", "common_release"},
    k = 1,
    mv = {1, 9, 0}
)
public final class f$a extends ViewOutlineProvider {
    public final float a;
    public final k b;

    public f$a(float amount, k value) {
        this.a = amount;
        this.b = value;
    }

    public void getOutline(View view, Outline outline) {
        p.f(view, "view");
        p.f(outline, "outline");
        int number = (int)TypedValue.applyDimension(0, this.a, view.getContext().getResources().getDisplayMetrics());
        k value = this.b;
        int number2 = f$a$a.a[value.ordinal()];
        Rect rect;
        if (number2 != 1) {
            if (number2 != 2) {
                if (number2 != 3) {
                    throw new l();
                }

                rect = new Rect(0, 0, view.getWidth(), view.getHeight());
            } else {
                rect = new Rect(0, -number, view.getWidth(), view.getHeight());
            }
        } else {
            rect = new Rect(0, 0, view.getWidth(), view.getHeight() + number);
        }

        outline.setRoundRect(rect, number);
    }
}
