package androidx.navigation.ui;

import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import androidx.appcompat.graphics.drawable.DrawerArrowDrawable;
import androidx.customview.widget.Openable;
import androidx.navigation.FloatingWindow;
import androidx.navigation.NavController;
import androidx.navigation.NavDestination;
import androidx.navigation.NavController$OnDestinationChangedListener;
import androidx.navigation.ui.R.string;
import e7.n;
import e7.t;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.p;

@kotlin.Metadata(
    d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b \u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0003\u00a2\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000f\u001a\u00020\n2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH$\u00a2\u0006\u0004\b\u000f\u0010\u0010J#\u0010\u0015\u001a\u00020\n2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\b\u0001\u0010\u0014\u001a\u00020\u0013H$\u00a2\u0006\u0004\b\u0015\u0010\u0016J)\u0010\u001d\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u00192\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0016\u00a2\u0006\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\b\u0003\u0010\u001fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\b\u0005\u0010 R$\u0010$\u001a\u0012\u0012\f\u0012\n #*\u0004\u0018\u00010\"0\"\u0018\u00010!8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\b$\u0010%R\u0018\u0010'\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\b'\u0010(R\u0018\u0010*\u001a\u0004\u0018\u00010)8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\b*\u0010+\u00a8\u0006,"},
    d2 = {"Landroidx/navigation/ui/AbstractAppBarOnDestinationChangedListener;", "Landroidx/navigation/NavController$OnDestinationChangedListener;", "Landroid/content/Context;", "context", "Landroidx/navigation/ui/AppBarConfiguration;", "configuration", "<init>", "(Landroid/content/Context;Landroidx/navigation/ui/AppBarConfiguration;)V", "", "showAsDrawerIndicator", "Le7/E;", "setActionBarUpIndicator", "(Z)V", "", "title", "setTitle", "(Ljava/lang/CharSequence;)V", "Landroid/graphics/drawable/Drawable;", "icon", "", "contentDescription", "setNavigationIcon", "(Landroid/graphics/drawable/Drawable;I)V", "Landroidx/navigation/NavController;", "controller", "Landroidx/navigation/NavDestination;", "destination", "Landroid/os/Bundle;", "arguments", "onDestinationChanged", "(Landroidx/navigation/NavController;Landroidx/navigation/NavDestination;Landroid/os/Bundle;)V", "Landroid/content/Context;", "Landroidx/navigation/ui/AppBarConfiguration;", "Ljava/lang/ref/WeakReference;", "Landroidx/customview/widget/Openable;", "kotlin.jvm.PlatformType", "openableLayoutWeakReference", "Ljava/lang/ref/WeakReference;", "Landroidx/appcompat/graphics/drawable/DrawerArrowDrawable;", "arrowDrawable", "Landroidx/appcompat/graphics/drawable/DrawerArrowDrawable;", "Landroid/animation/ValueAnimator;", "animator", "Landroid/animation/ValueAnimator;", "navigation-ui_release"},
    k = 1,
    mv = {1, 8, 0}
)
public abstract class AbstractAppBarOnDestinationChangedListener implements NavController$OnDestinationChangedListener {
    private ValueAnimator animator;
    private DrawerArrowDrawable arrowDrawable;
    private final AppBarConfiguration configuration;
    private final Context context;
    private final WeakReference openableLayoutWeakReference;

    public AbstractAppBarOnDestinationChangedListener(Context context2, AppBarConfiguration configuration2) {
        p.g(context2, "context");
        p.g(configuration2, "configuration");
        this.context = context2;
        this.configuration = configuration2;
        Openable openableLayout = configuration2.getOpenableLayout();
        WeakReference weakReference;
        if (openableLayout != null) {
            weakReference = new WeakReference(openableLayout);
        } else {
            weakReference = null;
        }

        this.openableLayoutWeakReference = weakReference;
    }

    private final void setActionBarUpIndicator(boolean showAsDrawerIndicator) {
        n value;
        label30: {
            DrawerArrowDrawable arrowDrawable = this.arrowDrawable;
            if (arrowDrawable != null) {
                n value2 = t.a(arrowDrawable, Boolean.TRUE);
                value = value2;
                if (value2 != null) {
                    break label30;
                }
            }

            DrawerArrowDrawable drawerArrowDrawable = new DrawerArrowDrawable(this.context);
            this.arrowDrawable = drawerArrowDrawable;
            value = t.a(drawerArrowDrawable, Boolean.FALSE);
        }

        DrawerArrowDrawable drawerArrowDrawable2 = (DrawerArrowDrawable)value.a();
        boolean flag = (Boolean)value.b();
        int number;
        if (showAsDrawerIndicator) {
            number = string.nav_app_bar_open_drawer_description;
        } else {
            number = string.nav_app_bar_navigate_up_description;
        }

        this.setNavigationIcon(drawerArrowDrawable2, number);
        float amount;
        if (showAsDrawerIndicator) {
            amount = 0.0F;
        } else {
            amount = 1.0F;
        }

        if (flag) {
            float progress = drawerArrowDrawable2.getProgress();
            ValueAnimator animator = this.animator;
            if (animator != null) {
                animator.cancel();
            }

            ObjectAnimator objectAnimator = ObjectAnimator.ofFloat(drawerArrowDrawable2, "progress", new float[]{progress, amount});
            this.animator = objectAnimator;
            p.e(objectAnimator, "null cannot be cast to non-null type android.animation.ObjectAnimator");
            objectAnimator.start();
        } else {
            drawerArrowDrawable2.setProgress(amount);
        }
    }

    public void onDestinationChanged(NavController controller, NavDestination destination, Bundle arguments) {
        p.g(controller, "controller");
        p.g(destination, "destination");
        if (!(destination instanceof FloatingWindow)) {
            WeakReference openableLayoutWeakReference = this.openableLayoutWeakReference;
            Openable openable;
            if (openableLayoutWeakReference != null) {
                openable = (Openable)openableLayoutWeakReference.get();
            } else {
                openable = null;
            }

            if (this.openableLayoutWeakReference != null && openable == null) {
                controller.removeOnDestinationChangedListener(this);
            } else {
                String text = destination.fillInLabel(this.context, arguments);
                if (text != null) {
                    this.setTitle(text);
                }

                boolean flag = this.configuration.isTopLevelDestination(destination);
                boolean flag2 = false;
                if (openable == null && flag) {
                    this.setNavigationIcon(null, 0);
                } else {
                    boolean flag3 = flag2;
                    if (openable != null) {
                        flag3 = flag2;
                        if (flag) {
                            flag3 = true;
                        }
                    }

                    this.setActionBarUpIndicator(flag3);
                }
            }
        }
    }

    public abstract void setNavigationIcon(Drawable icon, int contentDescription);

    public abstract void setTitle(CharSequence title);
}
