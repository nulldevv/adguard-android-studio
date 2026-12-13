package p496u4;

import android.content.Context;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.ViewCompat;
import androidx.interpolator.view.animation.FastOutSlowInInterpolator;
import androidx.navigation.NavController;
import androidx.navigation.NavDestination;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import com.adguard.mobile.multikit.common.p300ui.extension.NavControllerExtensions;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import p225W4.NavigationExtensions2;
import p363i3.C8495b;
import p488t7.InterfaceC10177a;
import p538y3.DimensionExtensions;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: u4.b, reason: use source file name */
/* JADX INFO: compiled from: BottomSelectionIndicatorListener.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ)\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0018\u001a\u00020\u00102\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J!\u0010\u001e\u001a\u00020\u00102\u0006\u0010\u001b\u001a\u00020\u001a2\b\b\u0002\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0010H\u0002¢\u0006\u0004\b \u0010!R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010$R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010%R\u0016\u0010)\u001a\u00020&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u001a\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00160*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010+R\u001a\u0010-\u001a\b\u0012\u0004\u0012\u00020\u001a0*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010+¨\u0006."}, m34209d2 = {"Lu4/b;", "Landroidx/navigation/NavController$OnDestinationChangedListener;", "Landroid/view/View;", "selectionIndicator", "Lcom/google/android/material/bottomnavigation/BottomNavigationView;", "navigationView", "Lu4/a;", "indicatorViewModel", "<init>", "(Landroid/view/View;Lcom/google/android/material/bottomnavigation/BottomNavigationView;Lu4/a;)V", "Landroidx/navigation/NavController;", "controller", "Landroidx/navigation/NavDestination;", "destination", "Landroid/os/Bundle;", "arguments", "Le7/E;", "onDestinationChanged", "(Landroidx/navigation/NavController;Landroidx/navigation/NavDestination;Landroid/os/Bundle;)V", "navController", "e", "(Landroidx/navigation/NavController;)V", "", "destId", "b", "(Ljava/lang/Integer;)V", "", "translationX", "", "withAnimation", "c", "(FZ)V", "f", "()V", "a", "Landroid/view/View;", "Lcom/google/android/material/bottomnavigation/BottomNavigationView;", "Lu4/a;", "Landroid/view/ViewGroup;", DateTokenConverter.CONVERTER_KEY, "Landroid/view/ViewGroup;", "wrapper", "Lkotlin/Function0;", "Lt7/a;", "getCount", "getXShift", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class BottomSelectionIndicatorListener implements NavController.OnDestinationChangedListener {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final View selectionIndicator;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final BottomNavigationView navigationView;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final BottomNavigationViewModel indicatorViewModel;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public ViewGroup wrapper;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final InterfaceC10177a<Integer> getCount;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final InterfaceC10177a<Float> getXShift;

    /* JADX INFO: renamed from: u4.b$a */
    /* JADX INFO: compiled from: BottomSelectionIndicatorListener.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"", "a", "()Ljava/lang/Integer;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class a extends Lambda implements InterfaceC10177a<Integer> {
        public a() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Integer invoke() {
            return Integer.valueOf(BottomSelectionIndicatorListener.this.wrapper.getChildCount());
        }
    }

    /* JADX INFO: renamed from: u4.b$b */
    /* JADX INFO: compiled from: BottomSelectionIndicatorListener.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0010\u0007\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"", "a", "()Ljava/lang/Float;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class b extends Lambda implements InterfaceC10177a<Float> {
        public b() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Float invoke() {
            return Float.valueOf(BottomSelectionIndicatorListener.this.wrapper.getX());
        }
    }

    public BottomSelectionIndicatorListener(View selectionIndicator, BottomNavigationView navigationView, BottomNavigationViewModel bottomNavigationViewModel) {
        Intrinsics3.m34267g(selectionIndicator, "selectionIndicator");
        Intrinsics3.m34267g(navigationView, "navigationView");
        this.selectionIndicator = selectionIndicator;
        this.navigationView = navigationView;
        this.indicatorViewModel = bottomNavigationViewModel;
        this.wrapper = NavigationExtensions2.m13004a(navigationView);
        this.getCount = new a();
        this.getXShift = new b();
        if (bottomNavigationViewModel == null || bottomNavigationViewModel.getSelectionIndicatorTranslationX() <= 0.0f) {
            return;
        }
        m38336c(bottomNavigationViewModel.getSelectionIndicatorTranslationX(), false);
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ void m38334d(BottomSelectionIndicatorListener bottomSelectionIndicatorListener, float f10, boolean z9, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z9 = true;
        }
        bottomSelectionIndicatorListener.m38336c(f10, z9);
    }

    /* JADX INFO: renamed from: b */
    public final void m38335b(Integer destId) {
        Integer numInvoke = this.getCount.invoke();
        if (numInvoke.intValue() <= 0) {
            numInvoke = null;
        }
        Integer num = numInvoke;
        if (num != null) {
            int iIntValue = num.intValue();
            Integer numValueOf = Integer.valueOf(this.selectionIndicator.getLayoutParams().width);
            if (numValueOf.intValue() <= 0) {
                numValueOf = null;
            }
            if (numValueOf != null) {
                int iIntValue2 = numValueOf.intValue();
                float fFloatValue = this.getXShift.invoke().floatValue();
                for (int i10 = 0; i10 < iIntValue; i10++) {
                    View childAt = this.wrapper.getChildAt(i10);
                    int id = childAt.getId();
                    if (destId != null && destId.intValue() == id) {
                        float left = (((fFloatValue + childAt.getLeft()) + (childAt.getWidth() / 2.0f)) - this.selectionIndicator.getLeft()) - (iIntValue2 / 2.0f);
                        BottomNavigationViewModel bottomNavigationViewModel = this.indicatorViewModel;
                        if (bottomNavigationViewModel != null) {
                            bottomNavigationViewModel.m38332d(left);
                        }
                        m38334d(this, left, false, 2, null);
                        return;
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m38336c(float translationX, boolean withAnimation) {
        if (withAnimation) {
            ViewCompat.animate(this.selectionIndicator).alpha(1.0f).translationX(translationX).setInterpolator(new FastOutSlowInInterpolator()).setDuration(200L).start();
        } else {
            this.selectionIndicator.setTranslationX(translationX);
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001f  */
    /* JADX INFO: renamed from: e */
    public final void m38337e(NavController navController) {
        int iIntValue;
        if (navController == null) {
            iIntValue = 0;
        } else {
            NavDestination currentDestination = navController.getCurrentDestination();
            Integer numM24003b = NavControllerExtensions.m24003b(navController, currentDestination != null ? Integer.valueOf(currentDestination.getId()) : null, this.wrapper);
            if (numM24003b != null) {
                iIntValue = numM24003b.intValue();
            } else {
                iIntValue = 0;
            }
        }
        m38338f();
        m38335b(Integer.valueOf(iIntValue));
    }

    /* JADX INFO: renamed from: f */
    public final void m38338f() {
        Context context = this.wrapper.getContext();
        Intrinsics3.m34264d(context);
        int iM40375d = DimensionExtensions.m40375d(context, C8495b.f33114c);
        int iM40375d2 = DimensionExtensions.m40375d(context, C8495b.f33111b);
        this.selectionIndicator.getLayoutParams().width = Math.max(iM40375d, (this.navigationView.getMenu().size() > 0 ? this.wrapper.getChildAt(0).getWidth() : 0) - iM40375d2);
        this.selectionIndicator.requestLayout();
    }

    @Override // androidx.navigation.NavController.OnDestinationChangedListener
    public void onDestinationChanged(NavController controller, NavDestination destination, Bundle arguments) {
        MenuItem menuItemFindItem;
        Intrinsics3.m34267g(controller, "controller");
        Intrinsics3.m34267g(destination, "destination");
        m38338f();
        Integer numM24003b = NavControllerExtensions.m24003b(controller, Integer.valueOf(destination.getId()), this.wrapper);
        if (numM24003b != null && this.navigationView.getSelectedItemId() != numM24003b.intValue() && (menuItemFindItem = this.navigationView.getMenu().findItem(numM24003b.intValue())) != null) {
            menuItemFindItem.setChecked(true);
        }
        m38335b(Integer.valueOf(numM24003b != null ? numM24003b.intValue() : destination.getId()));
    }
}
