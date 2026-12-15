package T4;

import android.view.View;
import androidx.core.graphics.Insets;
import androidx.core.view.WindowInsetsAnimationCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.WindowInsetsAnimationCompat$Callback;
import androidx.core.view.WindowInsetsCompat$Type;
import java.util.List;
import kotlin.jvm.internal.D;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.p;

/** SymbioticActivity.kt */
@kotlin.Metadata(
    d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\b\u0005\u0010\u0006J%\u0010\u000b\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00020\tH\u0016\u00a2\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\b\r\u0010\u0006\u00a8\u0006\u000e"},
    d2 = {"T4/d$b", "Landroidx/core/view/WindowInsetsAnimationCompat$Callback;", "Landroidx/core/view/WindowInsetsAnimationCompat;", "animation", "Le7/E;", "onPrepare", "(Landroidx/core/view/WindowInsetsAnimationCompat;)V", "Landroidx/core/view/WindowInsetsCompat;", "insets", "", "runningAnimations", "onProgress", "(Landroidx/core/view/WindowInsetsCompat;Ljava/util/List;)Landroidx/core/view/WindowInsetsCompat;", "onEnd", "common_release"},
    k = 1,
    mv = {1, 9, 0}
)
public final class d$b extends WindowInsetsAnimationCompat$Callback {
    public final D a;
    public final View b;
    public final d c;
    public final G d;

    public d$b(D value, View view, d value2, G value3) {
        super(0);
        this.a = value;
        this.b = view;
        this.c = value2;
        this.d = value3;
    }

    public void onEnd(WindowInsetsAnimationCompat animation) {
        p.g(animation, "animation");
        if ((animation.getTypeMask() & WindowInsetsCompat$Type.ime()) != 0) {
            this.a.e = false;
        }
    }

    public void onPrepare(WindowInsetsAnimationCompat animation) {
        p.g(animation, "animation");
        if ((animation.getTypeMask() & WindowInsetsCompat$Type.ime()) != 0) {
            this.a.e = true;
        }
    }

    public WindowInsetsCompat onProgress(WindowInsetsCompat insets, List runningAnimations) {
        p.g(insets, "insets");
        p.g(runningAnimations, "runningAnimations");
        Insets insets2 = insets.getInsets(WindowInsetsCompat$Type.ime());
        p.f(insets2, "getInsets(...)");
        View view = this.b;
        boolean flag = this.c.C().b();
        int number = 0;
        int number2;
        if (flag) {
            number2 = ((Insets)this.d.e).left;
        } else {
            number2 = 0;
        }

        int number3;
        if (this.c.C().d()) {
            number3 = ((Insets)this.d.e).top;
        } else {
            number3 = 0;
        }

        int number4;
        if (this.c.C().c()) {
            number4 = ((Insets)this.d.e).right;
        } else {
            number4 = 0;
        }

        if (this.c.C().a()) {
            number = Math.max(((Insets)this.d.e).bottom, insets2.bottom);
        }

        view.setPadding(number2, number3, number4, number);
        return insets;
    }
}
