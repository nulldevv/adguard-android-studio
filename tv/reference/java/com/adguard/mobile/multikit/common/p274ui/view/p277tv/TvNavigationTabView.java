package com.adguard.mobile.multikit.common.p274ui.view.p277tv;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MenuInflater;
import android.view.View;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.AttrRes;
import androidx.annotation.DimenRes;
import androidx.annotation.IdRes;
import androidx.annotation.MenuRes;
import androidx.annotation.StyleRes;
import androidx.navigation.NavController;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.HashMap;
import p012B2.ResourceExtensions;
import p175T3.ApplyConfigExtensions;
import p175T3.ViewExtensionsForState;
import p362l2.C6505e;
import p362l2.C6506f;
import p362l2.C6509i;
import p376m6.Unit;
import p382n2.AndroidVersion;
import p386n6.Collections5;
import p386n6._Collections;
import p424r4.TvTabMenu;
import p424r4.TvTabMenuItem;
import p434s4.TvTabFocusHandler;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.functions.Function2;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: TvNavigationTabView.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\u009a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0003\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ-\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u00042\b\b\u0001\u0010\u0007\u001a\u00020\u00062\b\b\u0001\u0010\b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\r\u0010\u000eJ-\u0010\u0014\u001a\u00020\f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\b\u0001\u0010\u0013\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J#\u0010\u001a\u001a\u00020\f*\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ+\u0010\u001d\u001a\u00020\f*\u00020\u001c2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u00172\u0006\u0010\u0013\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u001b\u0010!\u001a\u00020\f*\u00020\u001c2\u0006\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b!\u0010\"J!\u0010&\u001a\u00020\u00172\u0006\u0010#\u001a\u00020\u00062\b\u0010%\u001a\u0004\u0018\u00010$H\u0014¢\u0006\u0004\b&\u0010'J!\u0010(\u001a\u00020\u00172\u0006\u0010#\u001a\u00020\u00062\b\u0010%\u001a\u0004\u0018\u00010$H\u0016¢\u0006\u0004\b(\u0010'J\r\u0010)\u001a\u00020\u0017¢\u0006\u0004\b)\u0010*J\u0015\u0010,\u001a\u00020\f2\u0006\u0010+\u001a\u00020\u0006¢\u0006\u0004\b,\u0010-J\u0015\u0010.\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u0006¢\u0006\u0004\b.\u0010-J\u0015\u00101\u001a\u00020\f2\u0006\u00100\u001a\u00020/¢\u0006\u0004\b1\u00102J!\u00105\u001a\u00020\f2\u0012\u00104\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\f03¢\u0006\u0004\b5\u00106R\u0014\u0010:\u001a\u0002078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109R\u0014\u0010>\u001a\u00020;8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=R\u0014\u0010B\u001a\u00020?8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010AR\u0016\u0010F\u001a\u00020C8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010ER\u0018\u0010J\u001a\u0004\u0018\u00010G8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010IR\u0016\u0010M\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010LR\u0016\u0010O\u001a\u00020\u00068\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\bN\u0010LR\u0016\u0010Q\u001a\u00020\u00068\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\bP\u0010LR\u0016\u0010S\u001a\u00020\u00068\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\bR\u0010LR\u0016\u0010U\u001a\u00020\u00068\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\bT\u0010LR\u0016\u0010W\u001a\u00020\u00068\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\bV\u0010LR\u0016\u0010X\u001a\u00020\u00068\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b5\u0010LR\u0016\u0010Y\u001a\u00020\u00068\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010LR\u0016\u0010Z\u001a\u00020\u00068\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010LR\u0016\u0010[\u001a\u00020\u00068\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010LR\u0016\u0010\\\u001a\u00020\u00068\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\r\u0010LR\u0016\u0010]\u001a\u00020\u00068\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b1\u0010LR\u0018\u0010^\u001a\u0004\u0018\u00010G8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010IR8\u0010d\u001a\u001e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00110_j\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0011``8\u0002@\u0002X\u0082\u000e¢\u0006\f\n\u0004\b,\u0010a\u0012\u0004\bb\u0010cR\u0014\u0010f\u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010eR\u0014\u0010g\u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010e¨\u0006h"}, m19802d2 = {"Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView;", "Landroid/widget/HorizontalScrollView;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "defStyleRes", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "set", "Lm6/E;", "w", "(Landroid/util/AttributeSet;II)V", "", "title", "Landroid/graphics/drawable/Drawable;", "icon", "destinationId", "t", "(Ljava/lang/CharSequence;Landroid/graphics/drawable/Drawable;I)V", "Landroid/widget/TextView;", "", "gainFocus", "isEnabled", "v", "(Landroid/widget/TextView;ZZ)V", "Landroid/widget/ImageView;", "u", "(Landroid/widget/ImageView;ZZI)V", "", "intArray", "B", "(Landroid/widget/ImageView;[I)V", "direction", "Landroid/graphics/Rect;", "previouslyFocusedRect", "onRequestFocusInDescendants", "(ILandroid/graphics/Rect;)Z", "requestFocus", "y", "()Z", "index", "z", "(I)V", "A", "Landroidx/navigation/NavController;", "navController", "x", "(Landroidx/navigation/NavController;)V", "Lkotlin/Function1;", "listener", "s", "(Lkotlin/jvm/functions/Function1;)V", "Lcom/adguard/mobile/multikit/common/ui/view/tv/TvFocusDistributingLayout;", "e", "Lcom/adguard/mobile/multikit/common/ui/view/tv/TvFocusDistributingLayout;", "tabsContainer", "Lr4/a;", IntegerTokenConverter.CONVERTER_KEY, "Lr4/a;", "menu", "Ls4/j;", "j", "Ls4/j;", "tabFocusHandler", "", "k", "F", "tabTitleSize", "Landroid/content/res/ColorStateList;", "l", "Landroid/content/res/ColorStateList;", "tabTitleColor", "m", "I", "tabBackground", "n", "tabVerticalMargin", "o", "tabHorizontalMargin", "p", "titleMarginTop", "q", "titleMarginBottom", "r", "titleMarginStart", "titleMarginEnd", "iconMarginTop", "iconMarginBottom", "iconMarginStart", "iconMarginEnd", "menuResId", "titleColorStateList", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "Ljava/util/HashMap;", "getIconImageDrawables$annotations", "()V", "iconImageDrawables", "[I", "stateFocusedAndEnabledArray", "stateFocusedAndDisabledArray", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class TvNavigationTabView extends HorizontalScrollView {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    public final int[] stateFocusedAndEnabledArray;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    public final int[] stateFocusedAndDisabledArray;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final TvFocusDistributingLayout tabsContainer;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final TvTabMenu menu;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final TvTabFocusHandler tabFocusHandler;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public float tabTitleSize;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public ColorStateList tabTitleColor;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public int tabBackground;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    @DimenRes
    public int tabVerticalMargin;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    @DimenRes
    public int tabHorizontalMargin;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    @DimenRes
    public int titleMarginTop;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    @DimenRes
    public int titleMarginBottom;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    @DimenRes
    public int titleMarginStart;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    @DimenRes
    public int titleMarginEnd;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    @DimenRes
    public int iconMarginTop;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    @DimenRes
    public int iconMarginBottom;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    @DimenRes
    public int iconMarginStart;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    @DimenRes
    public int iconMarginEnd;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    @MenuRes
    public int menuResId;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    public ColorStateList titleColorStateList;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    public HashMap<Integer, Drawable> iconImageDrawables;

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationTabView$a */
    /* JADX INFO: compiled from: TvNavigationTabView.kt */
    @Metadata(m19801d1 = {"\u0000\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"", "gainFocus", "enabled", "Lm6/E;", "a", "(ZZ)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C4452a extends Lambda implements Function2<Boolean, Boolean, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ TextView f11249i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ ImageView f11250j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ int f11251k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4452a(TextView textView, ImageView imageView, int i9) {
            super(2);
            this.f11249i = textView;
            this.f11250j = imageView;
            this.f11251k = i9;
        }

        /* JADX INFO: renamed from: a */
        public final void m12460a(boolean z9, boolean z10) {
            TvNavigationTabView tvNavigationTabView = TvNavigationTabView.this;
            TextView titleView = this.f11249i;
            Intrinsics.m19858e(titleView, "$titleView");
            tvNavigationTabView.m12455v(titleView, z9, z10);
            TvNavigationTabView tvNavigationTabView2 = TvNavigationTabView.this;
            ImageView iconView = this.f11250j;
            Intrinsics.m19858e(iconView, "$iconView");
            tvNavigationTabView2.m12454u(iconView, z9, z10, this.f11251k);
        }

        @Override // p522kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo26418invoke(Boolean bool, Boolean bool2) {
            m12460a(bool.booleanValue(), bool2.booleanValue());
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationTabView$b */
    /* JADX INFO: compiled from: TvNavigationTabView.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"Landroid/content/res/TypedArray;", "Lm6/E;", "a", "(Landroid/content/res/TypedArray;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C4453b extends Lambda implements Function1<TypedArray, Unit> {
        public C4453b() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m12461a(TypedArray useStyledAttributes) {
            Intrinsics.m19859f(useStyledAttributes, "$this$useStyledAttributes");
            TvNavigationTabView tvNavigationTabView = TvNavigationTabView.this;
            tvNavigationTabView.tabTitleSize = useStyledAttributes.getDimension(C6509i.f17211M6, tvNavigationTabView.tabTitleSize);
            TvNavigationTabView.this.tabTitleColor = useStyledAttributes.getColorStateList(C6509i.f17171H6);
            TvNavigationTabView.this.tabBackground = useStyledAttributes.getResourceId(C6509i.f17123B6, 0);
            TvNavigationTabView.this.tabVerticalMargin = useStyledAttributes.getResourceId(C6509i.f17219N6, 0);
            TvNavigationTabView.this.tabHorizontalMargin = useStyledAttributes.getResourceId(C6509i.f17131C6, 0);
            TvNavigationTabView.this.menuResId = useStyledAttributes.getResourceId(C6509i.f17115A6, 0);
            TvNavigationTabView.this.titleMarginTop = useStyledAttributes.getResourceId(C6509i.f17203L6, 0);
            TvNavigationTabView.this.titleMarginBottom = useStyledAttributes.getResourceId(C6509i.f17179I6, 0);
            TvNavigationTabView.this.titleMarginStart = useStyledAttributes.getResourceId(C6509i.f17195K6, 0);
            TvNavigationTabView.this.titleMarginEnd = useStyledAttributes.getResourceId(C6509i.f17187J6, 0);
            TvNavigationTabView.this.titleColorStateList = useStyledAttributes.getColorStateList(C6509i.f17171H6);
            TvNavigationTabView.this.iconMarginTop = useStyledAttributes.getResourceId(C6509i.f17163G6, 0);
            TvNavigationTabView.this.iconMarginBottom = useStyledAttributes.getResourceId(C6509i.f17139D6, 0);
            TvNavigationTabView.this.iconMarginStart = useStyledAttributes.getResourceId(C6509i.f17155F6, 0);
            TvNavigationTabView.this.iconMarginEnd = useStyledAttributes.getResourceId(C6509i.f17147E6, 0);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(TypedArray typedArray) {
            m12461a(typedArray);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationTabView$c */
    /* JADX INFO: compiled from: TvNavigationTabView.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"", "destinationId", "Lm6/E;", "a", "(I)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C4454c extends Lambda implements Function1<Integer, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ NavController f11253e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4454c(NavController navController) {
            super(1);
            this.f11253e = navController;
        }

        /* JADX INFO: renamed from: a */
        public final void m12462a(int i9) {
            this.f11253e.popBackStack();
            this.f11253e.navigate(i9);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
            m12462a(num.intValue());
            return Unit.f18551a;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TvNavigationTabView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.m19859f(context, "context");
    }

    /* JADX INFO: renamed from: A */
    public final void m12450A(int destinationId) {
        this.tabFocusHandler.m23888j(destinationId);
    }

    /* JADX INFO: renamed from: B */
    public final void m12451B(ImageView imageView, int[] iArr) {
        Drawable stateDrawable;
        if (AndroidVersion.f18740a.m21832e()) {
            Drawable drawable = imageView.getDrawable();
            StateListDrawable stateListDrawable = drawable instanceof StateListDrawable ? (StateListDrawable) drawable : null;
            if (stateListDrawable == null) {
                return;
            }
            Integer numValueOf = Integer.valueOf(stateListDrawable.findStateDrawableIndex(iArr));
            Integer num = numValueOf.intValue() != -1 ? numValueOf : null;
            if (num == null || (stateDrawable = stateListDrawable.getStateDrawable(num.intValue())) == null) {
                return;
            }
            imageView.setImageDrawable(stateDrawable);
        }
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public boolean onRequestFocusInDescendants(int direction, Rect previouslyFocusedRect) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean requestFocus(int direction, Rect previouslyFocusedRect) {
        return this.tabsContainer.requestFocus();
    }

    /* JADX INFO: renamed from: s */
    public final void m12452s(Function1<? super Integer, Unit> listener) {
        Intrinsics.m19859f(listener, "listener");
        this.tabFocusHandler.m23881b(listener);
    }

    /* JADX INFO: renamed from: t */
    public final void m12453t(CharSequence title, Drawable icon, @IdRes int destinationId) {
        View viewInflate = View.inflate(getContext(), C6506f.f17088p, null);
        TransparentFocusRequestView transparentFocusRequestView = viewInflate instanceof TransparentFocusRequestView ? (TransparentFocusRequestView) viewInflate : null;
        if (transparentFocusRequestView == null) {
            return;
        }
        transparentFocusRequestView.setId(destinationId);
        transparentFocusRequestView.setFocusableInTouchMode(true);
        transparentFocusRequestView.setClickable(true);
        transparentFocusRequestView.setTabFocusHandler(this.tabFocusHandler);
        TextView textView = (TextView) transparentFocusRequestView.findViewById(C6505e.f17032a0);
        textView.setText(title);
        int i9 = this.titleMarginTop;
        int i10 = this.titleMarginBottom;
        int i11 = this.titleMarginStart;
        int i12 = this.titleMarginEnd;
        Intrinsics.m19856c(textView);
        ApplyConfigExtensions.m6293e(textView, i11, i9, i12, i10, 0, 0, 0, 0, 240, null);
        ImageView imageView = (ImageView) transparentFocusRequestView.findViewById(C6505e.f17056v);
        if (icon != null) {
            imageView.setImageDrawable(icon);
            int i13 = this.iconMarginTop;
            int i14 = this.iconMarginBottom;
            int i15 = this.iconMarginStart;
            int i16 = this.iconMarginEnd;
            Intrinsics.m19856c(imageView);
            ApplyConfigExtensions.m6293e(imageView, i15, i13, i16, i14, 0, 0, 0, 0, 240, null);
            this.iconImageDrawables.put(Integer.valueOf(destinationId), icon);
        } else {
            imageView.setVisibility(8);
        }
        transparentFocusRequestView.setBackgroundResource(this.tabBackground);
        this.tabsContainer.addView(transparentFocusRequestView);
        this.tabsContainer.invalidate();
        int i17 = this.tabHorizontalMargin;
        int i18 = this.tabVerticalMargin;
        ApplyConfigExtensions.m6293e(transparentFocusRequestView, i17, i18, i17, i18, 0, 0, 0, 0, 240, null);
        transparentFocusRequestView.m12379a(new C4452a(textView, imageView, destinationId));
    }

    /* JADX INFO: renamed from: u */
    public final void m12454u(ImageView imageView, boolean z9, boolean z10, int i9) {
        Drawable drawable = this.iconImageDrawables.get(Integer.valueOf(i9));
        if (drawable == null) {
            return;
        }
        if (z9 && z10) {
            m12451B(imageView, this.stateFocusedAndEnabledArray);
        } else if (!z9 || z10) {
            imageView.setImageDrawable(drawable);
        } else {
            m12451B(imageView, this.stateFocusedAndDisabledArray);
        }
    }

    /* JADX INFO: renamed from: v */
    public final void m12455v(TextView textView, boolean z9, boolean z10) {
        ColorStateList colorStateList = this.titleColorStateList;
        if (colorStateList == null) {
            return;
        }
        if (z9 && z10) {
            ViewExtensionsForState.m6343a(textView, colorStateList, this.stateFocusedAndEnabledArray);
        } else if (!z9 || z10) {
            textView.setTextColor(colorStateList);
        } else {
            ViewExtensionsForState.m6343a(textView, colorStateList, this.stateFocusedAndDisabledArray);
        }
    }

    /* JADX INFO: renamed from: w */
    public final void m12456w(AttributeSet set, @AttrRes int defStyleAttr, @StyleRes int defStyleRes) throws Throwable {
        Context context = getContext();
        Intrinsics.m19858e(context, "getContext(...)");
        int[] TvNavigationTabView = C6509i.f17522z6;
        Intrinsics.m19858e(TvNavigationTabView, "TvNavigationTabView");
        ResourceExtensions.m290c(context, set, TvNavigationTabView, defStyleAttr, defStyleRes, new C4453b());
    }

    /* JADX INFO: renamed from: x */
    public final void m12457x(NavController navController) {
        Intrinsics.m19859f(navController, "navController");
        this.tabFocusHandler.m23881b(new C4454c(navController));
    }

    /* JADX INFO: renamed from: y */
    public final boolean m12458y() {
        return this.tabFocusHandler.m23886h();
    }

    /* JADX INFO: renamed from: z */
    public final void m12459z(int index) {
        this.tabFocusHandler.m23887i(index);
    }

    public /* synthetic */ TvNavigationTabView(Context context, AttributeSet attributeSet, int i9, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i9, (i11 & 8) != 0 ? 0 : i10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TvNavigationTabView(Context context, AttributeSet attributeSet, int i9, @StyleRes int i10) throws Throwable {
        super(context, attributeSet, i9, i10);
        Intrinsics.m19859f(context, "context");
        TvTabMenu tvTabMenu = new TvTabMenu(context);
        this.menu = tvTabMenu;
        this.iconImageDrawables = new HashMap<>();
        Integer numValueOf = Integer.valueOf(R.attr.state_focused);
        this.stateFocusedAndEnabledArray = _Collections.m21900Y0(Collections5.m22328p(numValueOf, Integer.valueOf(R.attr.state_enabled)));
        this.stateFocusedAndDisabledArray = _Collections.m21900Y0(Collections5.m22328p(numValueOf, -16842910));
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        MenuInflater menuInflater = new MenuInflater(context);
        m12456w(attributeSet, i9, i10);
        menuInflater.inflate(this.menuResId, tvTabMenu);
        layoutInflaterFrom.inflate(C6506f.f17089q, this);
        View viewFindViewById = findViewById(C6505e.f17029Y);
        Intrinsics.m19858e(viewFindViewById, "findViewById(...)");
        TvFocusDistributingLayout tvFocusDistributingLayout = (TvFocusDistributingLayout) viewFindViewById;
        this.tabsContainer = tvFocusDistributingLayout;
        this.tabFocusHandler = new TvTabFocusHandler(tvFocusDistributingLayout);
        for (TvTabMenuItem tvTabMenuItem : tvTabMenu.m23732a()) {
            m12453t(tvTabMenuItem.getTitle(), tvTabMenuItem.getIcon(), tvTabMenuItem.getItemId());
        }
        this.tabFocusHandler.m23885f();
    }

    private static /* synthetic */ void getIconImageDrawables$annotations() {
    }
}
