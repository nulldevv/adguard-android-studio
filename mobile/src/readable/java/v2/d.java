package v2;

import android.view.View;
import android.view.ViewParent;
import android.view.ViewGroup.LayoutParams;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import kotlin.jvm.internal.p;

/** CoordinatorLayoutChildHelper.kt */
@kotlin.Metadata(
    d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t\u00a2\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\u0006\u00a2\u0006\u0004\b\r\u0010\u0003J\u000f\u0010\u000e\u001a\u00020\u0006H\u0002\u00a2\u0006\u0004\b\u000e\u0010\u0003R\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\b\r\u0010\u0010R\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\b\u0007\u0010\u0012R\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\b\u000e\u0010\u0015R\u0016\u0010\u0018\u001a\u00020\t8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\b\u000b\u0010\u0017\u00a8\u0006\u0019"},
    d2 = {"Lv2/d;", "", "<init>", "()V", "Landroid/view/View;", "view", "Le7/E;", "b", "(Landroid/view/View;)V", "", "enabled", "d", "(Z)V", "a", "c", "", "Ljava/lang/Integer;", "lastYPosition", "Landroid/view/View;", "coordinatorChildView", "Landroidx/coordinatorlayout/widget/CoordinatorLayout;", "Landroidx/coordinatorlayout/widget/CoordinatorLayout;", "coordinatorParentView", "Z", "isBottomMatchingBehaviourEnabled", "base_mobileRelease"},
    k = 1,
    mv = {1, 9, 0}
)
public final class d {
    public Integer a;
    public View b;
    public CoordinatorLayout c;
    public boolean d;

    public final void a() {
        if (this.d) {
            View view = this.b;
            if (view != null) {
                CoordinatorLayout coordinatorLayout = this.c;
                if (coordinatorLayout != null) {
                    int[] indices = new int[2];
                    view.getLocationOnScreen(indices);
                    int number = indices[1];
                    Integer integer = this.a;
                    if (integer == null || number != integer) {
                        number = indices[1];
                        int height = view.getHeight();
                        this.a = indices[1];
                        int[] indices2 = new int[2];
                        coordinatorLayout.getLocationOnScreen(indices2);
                        number = number + height - (indices2[1] + coordinatorLayout.getHeight());
                        if (number != 0) {
                            LayoutParams layoutParams = view.getLayoutParams();
                            androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams layoutParams2;
                            if (layoutParams instanceof androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) {
                                layoutParams2 = (androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams)layoutParams;
                            } else {
                                layoutParams2 = null;
                            }

                            if (layoutParams2 != null) {
                                layoutParams2.bottomMargin += number;
                                view.setLayoutParams(layoutParams2);
                            }
                        }
                    }
                }
            }
        }
    }

    public final void b(View view) {
        p.g(view, "view");
        this.a = null;
        this.b = null;
        this.c = null;

        while (true) {
            ViewParent parent;
            if (view != null) {
                parent = view.getParent();
            } else {
                parent = null;
            }

            if (!(parent instanceof View) || this.c != null) {
                return;
            }

            parent = view.getParent();
            p.f(parent, "getParent(...)");
            if (parent instanceof CoordinatorLayout) {
                this.c = (CoordinatorLayout)parent;
                this.b = view;
            } else if (parent instanceof View) {
                view = (View)parent;
            } else {
                view = null;
            }
        }
    }

    public final void c() {
        View view = this.b;
        if (view != null) {
            androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams layoutParams = (androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams)view.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.bottomMargin = 0;
                view.setLayoutParams(layoutParams);
            }
        }
    }

    public final void d(boolean flag) {
        if (this.d && !flag) {
            this.a = null;
            this.c();
        }

        this.d = flag;
        this.a();
    }
}
