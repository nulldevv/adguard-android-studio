package lowered.com.google.android.material.tabs;

/** TabLayout.java (com.google.android.material.tabs.TabLayout$TabView) */
public final class TabLayout$TabView {
    /** Landroid/view/View; */
    public Object badgeAnchorView;
    /** Lcom/google/android/material/badge/BadgeDrawable; */
    public Object badgeDrawable;
    /** Landroid/graphics/drawable/Drawable; */
    public Object baseBackgroundDrawable;
    /** Landroid/widget/ImageView; */
    public Object customIconView;
    /** Landroid/widget/TextView; */
    public Object customTextView;
    /** Landroid/view/View; */
    public Object customView;
    public int defaultMaxLines;
    /** Landroid/widget/ImageView; */
    public Object iconView;
    /** Lcom/google/android/material/tabs/TabLayout$Tab; */
    public Object tab;
    /** Landroid/widget/TextView; */
    public Object textView;
    /** Lcom/google/android/material/tabs/TabLayout; */
    public Object this$0;

    /** <init>(Lcom/google/android/material/tabs/TabLayout;Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0, iA2 = 0;
        ((api.com.google.android.material.tabs.TabLayout$TabView) self).this$0 = arg1;
        ((api.android.widget.LinearLayout) self).$init(arg2);
        i0 = 2;
        ((api.com.google.android.material.tabs.TabLayout$TabView) self).defaultMaxLines = i0;
        ((api.com.google.android.material.tabs.TabLayout$TabView) self).updateBackgroundDrawable(arg2);
        iA2 = ((api.com.google.android.material.tabs.TabLayout) arg1).tabPaddingStart;
        i0 = ((api.com.google.android.material.tabs.TabLayout) arg1).tabPaddingTop;
        i1 = ((api.com.google.android.material.tabs.TabLayout) arg1).tabPaddingEnd;
        i2 = ((api.com.google.android.material.tabs.TabLayout) arg1).tabPaddingBottom;
        api.androidx.core.view.ViewCompat.setPaddingRelative(self, iA2, i0, i1, i2);
        iA2 = 17;
        ((api.android.widget.LinearLayout) self).setGravity(iA2);
        iA1 = ((api.com.google.android.material.tabs.TabLayout) arg1).inlineLabel;
        iA2 = 1;
        iA1 = iA1 ^ iA2;
        ((api.android.widget.LinearLayout) self).setOrientation(iA1);
        ((api.android.view.View) self).setClickable(iA2);
        arg1 = ((api.android.view.View) self).getContext();
        iA2 = 1002;
        arg1 = api.androidx.core.view.PointerIconCompat.getSystemIcon(arg1, iA2);
        api.androidx.core.view.ViewCompat.setPointerIcon(self, arg1);
        return;
    }

    /** access$1000(Lcom/google/android/material/tabs/TabLayout$TabView;)Lcom/google/android/material/badge/BadgeDrawable; */
    public static Object access$1000(Object arg1) throws Throwable {
        arg1 = ((api.com.google.android.material.tabs.TabLayout$TabView) arg1).getBadge();
        return arg1;
    }

    /** access$1400(Lcom/google/android/material/tabs/TabLayout$TabView;Landroid/view/View;)V */
    public static void access$1400(Object arg1, Object arg2) throws Throwable {
        ((api.com.google.android.material.tabs.TabLayout$TabView) arg1).tryUpdateBadgeDrawableBounds(arg2);
        return;
    }

    /** access$200(Lcom/google/android/material/tabs/TabLayout$TabView;Landroid/content/Context;)V */
    public static void access$200(Object arg1, Object arg2) throws Throwable {
        ((api.com.google.android.material.tabs.TabLayout$TabView) arg1).updateBackgroundDrawable(arg2);
        return;
    }

    /** access$500(Lcom/google/android/material/tabs/TabLayout$TabView;Landroid/graphics/Canvas;)V */
    public static void access$500(Object arg1, Object arg2) throws Throwable {
        ((api.com.google.android.material.tabs.TabLayout$TabView) arg1).drawBackground(arg2);
        return;
    }

    /** access$600(Lcom/google/android/material/tabs/TabLayout$TabView;)Z */
    public static int access$600(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.com.google.android.material.tabs.TabLayout$TabView) arg1).hasBadgeDrawable();
        return iA0;
    }

    /** access$700(Lcom/google/android/material/tabs/TabLayout$TabView;)Lcom/google/android/material/badge/BadgeDrawable; */
    public static Object access$700(Object arg1) throws Throwable {
        arg1 = ((api.com.google.android.material.tabs.TabLayout$TabView) arg1).badgeDrawable;
        return arg1;
    }

    /** access$800(Lcom/google/android/material/tabs/TabLayout$TabView;)Lcom/google/android/material/badge/BadgeDrawable; */
    public static Object access$800(Object arg1) throws Throwable {
        arg1 = ((api.com.google.android.material.tabs.TabLayout$TabView) arg1).getOrCreateBadge();
        return arg1;
    }

    /** access$900(Lcom/google/android/material/tabs/TabLayout$TabView;)V */
    public static void access$900(Object arg1) throws Throwable {
        ((api.com.google.android.material.tabs.TabLayout$TabView) arg1).removeBadge();
        return;
    }

    /** addOnLayoutChangeListener(Landroid/view/View;)V */
    public static void addOnLayoutChangeListener(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = api.com.google.android.material.tabs.TabLayout$TabView$1.$allocate();
                    ((api.com.google.android.material.tabs.TabLayout$TabView$1) o0).$init(self, arg1);
                    ((api.android.view.View) arg1).addOnLayoutChangeListener(o0);
                    return;
            }
        }
    }

    /** approximateLineWidth(Landroid/text/Layout;IF)F */
    public static float approximateLineWidth(Object self, Object arg1, int arg2, float arg3) throws Throwable {
        int bits3 = Float.floatToRawIntBits(arg3);
        int iA1 = 0;
        arg2 = Float.floatToRawIntBits(((api.android.text.Layout) arg1).getLineWidth(arg2));
        arg1 = ((api.android.text.Layout) arg1).getPaint();
        iA1 = Float.floatToRawIntBits(((api.android.graphics.Paint) arg1).getTextSize());
        bits3 = Float.floatToRawIntBits(Float.intBitsToFloat(bits3) / Float.intBitsToFloat(iA1));
        arg2 = Float.floatToRawIntBits(Float.intBitsToFloat(arg2) * Float.intBitsToFloat(bits3));
        return Float.intBitsToFloat(arg2);
    }

    /** clipViewToPaddingForBadge(Z)V */
    public static void clipViewToPaddingForBadge(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.view.ViewGroup) self).setClipChildren(arg1);
                    ((api.android.view.ViewGroup) self).setClipToPadding(arg1);
                    o0 = ((api.android.view.View) self).getParent();
                    o0 = bridge.Runtime.cast(o0, api.android.view.ViewGroup.class);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.android.view.ViewGroup) o0).setClipChildren(arg1);
                    ((api.android.view.ViewGroup) o0).setClipToPadding(arg1);
                case 2:
                    return;
            }
        }
    }

    /** createPreApi18BadgeAnchorRoot()Landroid/widget/FrameLayout; */
    public static Object createPreApi18BadgeAnchorRoot(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i2 = 0;
        o0 = api.android.widget.FrameLayout.$allocate();
        o1 = ((api.android.view.View) self).getContext();
        ((api.android.widget.FrameLayout) o0).$init(o1);
        o1 = api.android.widget.FrameLayout$LayoutParams.$allocate();
        i2 = -2;
        ((api.android.widget.FrameLayout$LayoutParams) o1).$init(i2, i2);
        ((api.android.view.View) o0).setLayoutParams(o1);
        return o0;
    }

    /** drawBackground(Landroid/graphics/Canvas;)V */
    public static void drawBackground(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.tabs.TabLayout$TabView) self).baseBackgroundDrawable;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i1 = ((api.android.view.View) self).getLeft();
                    i2 = ((api.android.view.View) self).getTop();
                    i3 = ((api.android.view.View) self).getRight();
                    i4 = ((api.android.view.View) self).getBottom();
                    ((api.android.graphics.drawable.Drawable) o0).setBounds(i1, i2, i3, i4);
                    o0 = ((api.com.google.android.material.tabs.TabLayout$TabView) self).baseBackgroundDrawable;
                    ((api.android.graphics.drawable.Drawable) o0).draw(arg1);
                case 2:
                    return;
            }
        }
    }

    /** getBadge()Lcom/google/android/material/badge/BadgeDrawable; */
    public static Object getBadge(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.tabs.TabLayout$TabView) self).badgeDrawable;
        return o0;
    }

    /** getCustomParentForBadge(Landroid/view/View;)Landroid/widget/FrameLayout; */
    public static Object getCustomParentForBadge(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.tabs.TabLayout$TabView) self).iconView;
                    i1 = 0;
                    o1 = null;
                    if (arg1 == o0) { block = 3; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.tabs.TabLayout$TabView) self).textView;
                    if (arg1 == o0) { block = 3; continue; }
                case 2:
                    return o1;
                case 3:
                    i0 = api.com.google.android.material.badge.BadgeUtils.USE_COMPAT_PARENT;
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    arg1 = ((api.android.view.View) arg1).getParent();
                    o1 = arg1;
                    o1 = bridge.Runtime.cast(o1, api.android.widget.FrameLayout.class);
                case 5:
                    return o1;
            }
        }
    }

    /** getOrCreateBadge()Lcom/google/android/material/badge/BadgeDrawable; */
    public static Object getOrCreateBadge(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.tabs.TabLayout$TabView) self).badgeDrawable;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.android.view.View) self).getContext();
                    o0 = api.com.google.android.material.badge.BadgeDrawable.create(o0);
                    ((api.com.google.android.material.tabs.TabLayout$TabView) self).badgeDrawable = o0;
                case 2:
                    ((api.com.google.android.material.tabs.TabLayout$TabView) self).tryUpdateBadgeAnchor();
                    o0 = ((api.com.google.android.material.tabs.TabLayout$TabView) self).badgeDrawable;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    return o0;
                case 4:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = "Unable to create badge";
                    ((api.java.lang.IllegalStateException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** hasBadgeDrawable()Z */
    public static int hasBadgeDrawable(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.tabs.TabLayout$TabView) self).badgeDrawable;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** inflateAndAddDefaultIconView()V */
    public static void inflateAndAddDefaultIconView(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.com.google.android.material.badge.BadgeUtils.USE_COMPAT_PARENT;
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.tabs.TabLayout$TabView) self).createPreApi18BadgeAnchorRoot();
                    ((api.android.view.ViewGroup) self).addView(o0, i1);
                    block = 3; continue;
                case 2:
                    o0 = self;
                case 3:
                    o2 = ((api.android.view.View) self).getContext();
                    o2 = api.android.view.LayoutInflater.from(o2);
                    i3 = api.com.google.android.material.R$layout.design_layout_tab_icon;
                    o2 = ((api.android.view.LayoutInflater) o2).inflate(i3, o0, i1);
                    o2 = bridge.Runtime.cast(o2, api.android.widget.ImageView.class);
                    ((api.com.google.android.material.tabs.TabLayout$TabView) self).iconView = o2;
                    ((api.android.view.ViewGroup) o0).addView(o2, i1);
                    return;
            }
        }
    }

    /** inflateAndAddDefaultTextView()V */
    public static void inflateAndAddDefaultTextView(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i0 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.com.google.android.material.badge.BadgeUtils.USE_COMPAT_PARENT;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.tabs.TabLayout$TabView) self).createPreApi18BadgeAnchorRoot();
                    ((api.android.view.ViewGroup) self).addView(o0);
                    block = 3; continue;
                case 2:
                    o0 = self;
                case 3:
                    o1 = ((api.android.view.View) self).getContext();
                    o1 = api.android.view.LayoutInflater.from(o1);
                    i2 = api.com.google.android.material.R$layout.design_layout_tab_text;
                    i3 = 0;
                    o3 = null;
                    o1 = ((api.android.view.LayoutInflater) o1).inflate(i2, o0, i3);
                    o1 = bridge.Runtime.cast(o1, api.android.widget.TextView.class);
                    ((api.com.google.android.material.tabs.TabLayout$TabView) self).textView = o1;
                    ((api.android.view.ViewGroup) o0).addView(o1);
                    return;
            }
        }
    }

    /** removeBadge()V */
    public static void removeBadge(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.tabs.TabLayout$TabView) self).badgeAnchorView;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.tabs.TabLayout$TabView) self).tryRemoveBadgeFromAnchor();
                case 2:
                    i0 = 0;
                    o0 = null;
                    ((api.com.google.android.material.tabs.TabLayout$TabView) self).badgeDrawable = o0;
                    return;
            }
        }
    }

    /** tryAttachBadgeToAnchor(Landroid/view/View;)V */
    public static void tryAttachBadgeToAnchor(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.tabs.TabLayout$TabView) self).hasBadgeDrawable();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    if (arg1 == null) { block = 4; continue; }
                case 3:
                    i0 = 0;
                    o0 = null;
                    ((api.com.google.android.material.tabs.TabLayout$TabView) self).clipViewToPaddingForBadge(i0);
                    o0 = ((api.com.google.android.material.tabs.TabLayout$TabView) self).badgeDrawable;
                    o1 = ((api.com.google.android.material.tabs.TabLayout$TabView) self).getCustomParentForBadge(arg1);
                    api.com.google.android.material.badge.BadgeUtils.attachBadgeDrawable(o0, arg1, o1);
                    ((api.com.google.android.material.tabs.TabLayout$TabView) self).badgeAnchorView = arg1;
                case 4:
                    return;
            }
        }
    }

    /** tryRemoveBadgeFromAnchor()V */
    public static void tryRemoveBadgeFromAnchor(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.tabs.TabLayout$TabView) self).hasBadgeDrawable();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i0 = 1;
                    ((api.com.google.android.material.tabs.TabLayout$TabView) self).clipViewToPaddingForBadge(i0);
                    o0 = ((api.com.google.android.material.tabs.TabLayout$TabView) self).badgeAnchorView;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    o1 = ((api.com.google.android.material.tabs.TabLayout$TabView) self).badgeDrawable;
                    api.com.google.android.material.badge.BadgeUtils.detachBadgeDrawable(o1, o0);
                    i0 = 0;
                    o0 = null;
                    ((api.com.google.android.material.tabs.TabLayout$TabView) self).badgeAnchorView = o0;
                case 4:
                    return;
            }
        }
    }

    /** tryUpdateBadgeAnchor()V */
    public static void tryUpdateBadgeAnchor(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.tabs.TabLayout$TabView) self).hasBadgeDrawable();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.com.google.android.material.tabs.TabLayout$TabView) self).customView;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    ((api.com.google.android.material.tabs.TabLayout$TabView) self).tryRemoveBadgeFromAnchor();
                    block = 17; continue;
                case 4:
                    o0 = ((api.com.google.android.material.tabs.TabLayout$TabView) self).iconView;
                    if (o0 == null) { block = 10; continue; }
                case 5:
                    o0 = ((api.com.google.android.material.tabs.TabLayout$TabView) self).tab;
                    if (o0 == null) { block = 10; continue; }
                case 6:
                    o0 = ((api.com.google.android.material.tabs.TabLayout$Tab) o0).getIcon();
                    if (o0 == null) { block = 10; continue; }
                case 7:
                    o0 = ((api.com.google.android.material.tabs.TabLayout$TabView) self).badgeAnchorView;
                    o1 = ((api.com.google.android.material.tabs.TabLayout$TabView) self).iconView;
                    if (o0 == o1) { block = 9; continue; }
                case 8:
                    ((api.com.google.android.material.tabs.TabLayout$TabView) self).tryRemoveBadgeFromAnchor();
                    o0 = ((api.com.google.android.material.tabs.TabLayout$TabView) self).iconView;
                    ((api.com.google.android.material.tabs.TabLayout$TabView) self).tryAttachBadgeToAnchor(o0);
                    block = 17; continue;
                case 9:
                    ((api.com.google.android.material.tabs.TabLayout$TabView) self).tryUpdateBadgeDrawableBounds(o1);
                    block = 17; continue;
                case 10:
                    o0 = ((api.com.google.android.material.tabs.TabLayout$TabView) self).textView;
                    if (o0 == null) { block = 16; continue; }
                case 11:
                    o0 = ((api.com.google.android.material.tabs.TabLayout$TabView) self).tab;
                    if (o0 == null) { block = 16; continue; }
                case 12:
                    i0 = ((api.com.google.android.material.tabs.TabLayout$Tab) o0).getTabLabelVisibility();
                    i1 = 1;
                    if (i0 != i1) { block = 16; continue; }
                case 13:
                    o0 = ((api.com.google.android.material.tabs.TabLayout$TabView) self).badgeAnchorView;
                    o1 = ((api.com.google.android.material.tabs.TabLayout$TabView) self).textView;
                    if (o0 == o1) { block = 15; continue; }
                case 14:
                    ((api.com.google.android.material.tabs.TabLayout$TabView) self).tryRemoveBadgeFromAnchor();
                    o0 = ((api.com.google.android.material.tabs.TabLayout$TabView) self).textView;
                    ((api.com.google.android.material.tabs.TabLayout$TabView) self).tryAttachBadgeToAnchor(o0);
                    block = 17; continue;
                case 15:
                    ((api.com.google.android.material.tabs.TabLayout$TabView) self).tryUpdateBadgeDrawableBounds(o1);
                    block = 17; continue;
                case 16:
                    ((api.com.google.android.material.tabs.TabLayout$TabView) self).tryRemoveBadgeFromAnchor();
                case 17:
                    return;
            }
        }
    }

    /** tryUpdateBadgeDrawableBounds(Landroid/view/View;)V */
    public static void tryUpdateBadgeDrawableBounds(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.tabs.TabLayout$TabView) self).hasBadgeDrawable();
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.tabs.TabLayout$TabView) self).badgeAnchorView;
                    if (arg1 != o0) { block = 3; continue; }
                case 2:
                    o0 = ((api.com.google.android.material.tabs.TabLayout$TabView) self).badgeDrawable;
                    o1 = ((api.com.google.android.material.tabs.TabLayout$TabView) self).getCustomParentForBadge(arg1);
                    api.com.google.android.material.badge.BadgeUtils.setBadgeDrawableBounds(o0, arg1, o1);
                case 3:
                    return;
            }
        }
    }

    /** updateBackgroundDrawable(Landroid/content/Context;)V */
    public static void updateBackgroundDrawable(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.tabs.TabLayout$TabView) self).this$0;
                    i0 = ((api.com.google.android.material.tabs.TabLayout) o0).tabBackgroundResId;
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    arg1 = api.androidx.appcompat.content.res.AppCompatResources.getDrawable(arg1, i0);
                    ((api.com.google.android.material.tabs.TabLayout$TabView) self).baseBackgroundDrawable = arg1;
                    if (arg1 == null) { block = 5; continue; }
                case 2:
                    iA1 = ((api.android.graphics.drawable.Drawable) arg1).isStateful();
                    if (iA1 == 0) { block = 5; continue; }
                case 3:
                    arg1 = ((api.com.google.android.material.tabs.TabLayout$TabView) self).baseBackgroundDrawable;
                    o0 = ((api.android.view.View) self).getDrawableState();
                    ((api.android.graphics.drawable.Drawable) arg1).setState(o0);
                    block = 5; continue;
                case 4:
                    ((api.com.google.android.material.tabs.TabLayout$TabView) self).baseBackgroundDrawable = o1;
                case 5:
                    arg1 = api.android.graphics.drawable.GradientDrawable.$allocate();
                    ((api.android.graphics.drawable.GradientDrawable) arg1).$init();
                    i0 = 0;
                    o0 = null;
                    ((api.android.graphics.drawable.GradientDrawable) arg1).setColor(i0);
                    o0 = ((api.com.google.android.material.tabs.TabLayout$TabView) self).this$0;
                    o0 = ((api.com.google.android.material.tabs.TabLayout) o0).tabRippleColorStateList;
                    if (o0 == null) { block = 12; continue; }
                case 6:
                    o0 = api.android.graphics.drawable.GradientDrawable.$allocate();
                    ((api.android.graphics.drawable.GradientDrawable) o0).$init();
                    i2 = 0x3727c5ac;
                    ((api.android.graphics.drawable.GradientDrawable) o0).setCornerRadius(Float.intBitsToFloat(i2));
                    i2 = -1;
                    ((api.android.graphics.drawable.GradientDrawable) o0).setColor(i2);
                    o2 = ((api.com.google.android.material.tabs.TabLayout$TabView) self).this$0;
                    o2 = ((api.com.google.android.material.tabs.TabLayout) o2).tabRippleColorStateList;
                    o2 = api.com.google.android.material.ripple.RippleUtils.convertToRippleDrawableColor(o2);
                    o3 = api.android.graphics.drawable.RippleDrawable.$allocate();
                    o4 = ((api.com.google.android.material.tabs.TabLayout$TabView) self).this$0;
                    i4 = ((api.com.google.android.material.tabs.TabLayout) o4).unboundedRipple;
                    if (i4 == 0) { block = 8; continue; }
                case 7:
                    arg1 = o1;
                case 8:
                    if (i4 == 0) { block = 10; continue; }
                case 9:
                    block = 11; continue;
                case 10:
                    o1 = o0;
                case 11:
                    ((api.android.graphics.drawable.RippleDrawable) o3).$init(o2, arg1, o1);
                    arg1 = o3;
                case 12:
                    api.androidx.core.view.ViewCompat.setBackground(self, arg1);
                    arg1 = ((api.com.google.android.material.tabs.TabLayout$TabView) self).this$0;
                    ((api.android.view.View) arg1).invalidate();
                    return;
            }
        }
    }

    /** updateTextAndIcon(Landroid/widget/TextView;Landroid/widget/ImageView;Z)V */
    public static void updateTextAndIcon(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null, oA3 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.tabs.TabLayout$TabView) self).tab;
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.tabs.TabLayout$Tab) o0).getIcon();
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    o0 = ((api.com.google.android.material.tabs.TabLayout$TabView) self).tab;
                    o0 = ((api.com.google.android.material.tabs.TabLayout$Tab) o0).getIcon();
                    o0 = api.androidx.core.graphics.drawable.DrawableCompat.wrap(o0);
                    o0 = ((api.android.graphics.drawable.Drawable) o0).mutate();
                    block = 4; continue;
                case 3:
                    o0 = o1;
                case 4:
                    if (o0 == null) { block = 7; continue; }
                case 5:
                    o2 = ((api.com.google.android.material.tabs.TabLayout$TabView) self).this$0;
                    o2 = ((api.com.google.android.material.tabs.TabLayout) o2).tabIconTint;
                    api.androidx.core.graphics.drawable.DrawableCompat.setTintList(o0, o2);
                    o2 = ((api.com.google.android.material.tabs.TabLayout$TabView) self).this$0;
                    o2 = ((api.com.google.android.material.tabs.TabLayout) o2).tabIconTintMode;
                    if (o2 == null) { block = 7; continue; }
                case 6:
                    api.androidx.core.graphics.drawable.DrawableCompat.setTintMode(o0, o2);
                case 7:
                    o2 = ((api.com.google.android.material.tabs.TabLayout$TabView) self).tab;
                    if (o2 == null) { block = 9; continue; }
                case 8:
                    o2 = ((api.com.google.android.material.tabs.TabLayout$Tab) o2).getText();
                    block = 10; continue;
                case 9:
                    o2 = o1;
                case 10:
                    i3 = 8;
                    i4 = 0;
                    o4 = null;
                    if (arg2 == null) { block = 14; continue; }
                case 11:
                    if (o0 == null) { block = 13; continue; }
                case 12:
                    ((api.android.widget.ImageView) arg2).setImageDrawable(o0);
                    ((api.android.widget.ImageView) arg2).setVisibility(i4);
                    ((api.android.view.View) self).setVisibility(i4);
                    block = 14; continue;
                case 13:
                    ((api.android.widget.ImageView) arg2).setVisibility(i3);
                    ((api.android.widget.ImageView) arg2).setImageDrawable(o1);
                case 14:
                    i0 = api.android.text.TextUtils.isEmpty(o2);
                    i5 = 1;
                    i0 = i0 ^ i5;
                    if (arg1 == null) { block = 27; continue; }
                case 15:
                    if (i0 == 0) { block = 18; continue; }
                case 16:
                    o6 = ((api.com.google.android.material.tabs.TabLayout$TabView) self).tab;
                    i6 = api.com.google.android.material.tabs.TabLayout$Tab.access$1500(o6);
                    if (i6 != i5) { block = 18; continue; }
                case 17:
                    block = 19; continue;
                case 18:
                    i5 = i4;
                case 19:
                    if (i0 == 0) { block = 21; continue; }
                case 20:
                    o6 = o2;
                    block = 22; continue;
                case 21:
                    o6 = o1;
                case 22:
                    ((api.android.widget.TextView) arg1).setText(o6);
                    if (i5 == 0) { block = 24; continue; }
                case 23:
                    i6 = i4;
                    block = 25; continue;
                case 24:
                    i6 = i3;
                case 25:
                    ((api.android.view.View) arg1).setVisibility(i6);
                    if (i0 == 0) { block = 28; continue; }
                case 26:
                    ((api.android.view.View) self).setVisibility(i4);
                    block = 28; continue;
                case 27:
                    i5 = i4;
                case 28:
                    if (arg3 == 0) { block = 39; continue; }
                case 29:
                    if (arg2 == null) { block = 39; continue; }
                case 30:
                    arg1 = ((api.android.view.View) arg2).getLayoutParams();
                    arg1 = bridge.Runtime.cast(arg1, api.android.view.ViewGroup$MarginLayoutParams.class);
                    if (i5 == 0) { block = 33; continue; }
                case 31:
                    arg3 = ((api.android.view.View) arg2).getVisibility();
                    if (arg3 != 0) { block = 33; continue; }
                case 32:
                    oA3 = ((api.android.view.View) self).getContext();
                    arg3 = Float.floatToRawIntBits(api.com.google.android.material.internal.ViewUtils.dpToPx(oA3, i3));
                    arg3 = (int) Float.intBitsToFloat(arg3);
                    block = 34; continue;
                case 33:
                    arg3 = i4;
                case 34:
                    o3 = ((api.com.google.android.material.tabs.TabLayout$TabView) self).this$0;
                    i3 = ((api.com.google.android.material.tabs.TabLayout) o3).inlineLabel;
                    if (i3 == 0) { block = 37; continue; }
                case 35:
                    i3 = api.androidx.core.view.MarginLayoutParamsCompat.getMarginEnd(arg1);
                    if (arg3 == i3) { block = 39; continue; }
                case 36:
                    api.androidx.core.view.MarginLayoutParamsCompat.setMarginEnd(arg1, arg3);
                    ((api.android.view.ViewGroup$MarginLayoutParams) arg1).bottomMargin = i4;
                    ((api.android.view.View) arg2).setLayoutParams(arg1);
                    ((api.android.view.View) arg2).requestLayout();
                    block = 39; continue;
                case 37:
                    i3 = ((api.android.view.ViewGroup$MarginLayoutParams) arg1).bottomMargin;
                    if (arg3 == i3) { block = 39; continue; }
                case 38:
                    ((api.android.view.ViewGroup$MarginLayoutParams) arg1).bottomMargin = arg3;
                    api.androidx.core.view.MarginLayoutParamsCompat.setMarginEnd(arg1, i4);
                    ((api.android.view.View) arg2).setLayoutParams(arg1);
                    ((api.android.view.View) arg2).requestLayout();
                case 39:
                    arg1 = ((api.com.google.android.material.tabs.TabLayout$TabView) self).tab;
                    if (arg1 == null) { block = 41; continue; }
                case 40:
                    o1 = api.com.google.android.material.tabs.TabLayout$Tab.access$300(arg1);
                case 41:
                    if (i0 == 0) { block = 43; continue; }
                case 42:
                    block = 44; continue;
                case 43:
                    o2 = o1;
                case 44:
                    api.androidx.appcompat.widget.TooltipCompat.setTooltipText(self, o2);
                    return;
            }
        }
    }

    /** drawableStateChanged()V */
    public static void drawableStateChanged(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.view.View) self).$parent$drawableStateChanged();
                    o0 = ((api.android.view.View) self).getDrawableState();
                    o1 = ((api.com.google.android.material.tabs.TabLayout$TabView) self).baseBackgroundDrawable;
                    if (o1 == null) { block = 4; continue; }
                case 1:
                    i1 = ((api.android.graphics.drawable.Drawable) o1).isStateful();
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    o1 = ((api.com.google.android.material.tabs.TabLayout$TabView) self).baseBackgroundDrawable;
                    i0 = ((api.android.graphics.drawable.Drawable) o1).setState(o0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    ((api.android.view.View) self).invalidate();
                    o0 = ((api.com.google.android.material.tabs.TabLayout$TabView) self).this$0;
                    ((api.android.view.View) o0).invalidate();
                case 4:
                    return;
            }
        }
    }

    /** getContentHeight()I */
    public static int getContentHeight(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null, o7 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i5 = 0, i6 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.tabs.TabLayout$TabView) self).textView;
                    o1 = ((api.com.google.android.material.tabs.TabLayout$TabView) self).iconView;
                    o2 = ((api.com.google.android.material.tabs.TabLayout$TabView) self).customView;
                    i3 = 3;
                    o4 = new api.android.view.View[i3];
                    i5 = 0;
                    o5 = null;
                    ((Object[]) o4)[i5] = o0;
                    i0 = 1;
                    ((Object[]) o4)[i0] = o1;
                    i1 = 2;
                    ((Object[]) o4)[i1] = o2;
                    i1 = i5;
                    i2 = i1;
                    i6 = i2;
                case 1:
                    if (i5 >= i3) { block = 12; continue; }
                case 2:
                    o7 = ((Object[]) o4)[i5];
                    if (o7 == null) { block = 11; continue; }
                case 3:
                    i8 = ((api.android.view.View) o7).getVisibility();
                    if (i8 != 0) { block = 11; continue; }
                case 4:
                    if (i6 == 0) { block = 6; continue; }
                case 5:
                    i8 = ((api.android.view.View) o7).getTop();
                    i2 = api.java.lang.Math.min(i2, i8);
                    block = 7; continue;
                case 6:
                    i2 = ((api.android.view.View) o7).getTop();
                case 7:
                    if (i6 == 0) { block = 9; continue; }
                case 8:
                    i6 = ((api.android.view.View) o7).getBottom();
                    i1 = api.java.lang.Math.max(i1, i6);
                    block = 10; continue;
                case 9:
                    i1 = ((api.android.view.View) o7).getBottom();
                case 10:
                    i6 = i0;
                case 11:
                    i5 = i5 + i0;
                    block = 1; continue;
                case 12:
                    i1 = i1 - i2;
                    return i1;
            }
        }
    }

    /** getContentWidth()I */
    public static int getContentWidth(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null, o7 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i5 = 0, i6 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.tabs.TabLayout$TabView) self).textView;
                    o1 = ((api.com.google.android.material.tabs.TabLayout$TabView) self).iconView;
                    o2 = ((api.com.google.android.material.tabs.TabLayout$TabView) self).customView;
                    i3 = 3;
                    o4 = new api.android.view.View[i3];
                    i5 = 0;
                    o5 = null;
                    ((Object[]) o4)[i5] = o0;
                    i0 = 1;
                    ((Object[]) o4)[i0] = o1;
                    i1 = 2;
                    ((Object[]) o4)[i1] = o2;
                    i1 = i5;
                    i2 = i1;
                    i6 = i2;
                case 1:
                    if (i5 >= i3) { block = 12; continue; }
                case 2:
                    o7 = ((Object[]) o4)[i5];
                    if (o7 == null) { block = 11; continue; }
                case 3:
                    i8 = ((api.android.view.View) o7).getVisibility();
                    if (i8 != 0) { block = 11; continue; }
                case 4:
                    if (i6 == 0) { block = 6; continue; }
                case 5:
                    i8 = ((api.android.view.View) o7).getLeft();
                    i2 = api.java.lang.Math.min(i2, i8);
                    block = 7; continue;
                case 6:
                    i2 = ((api.android.view.View) o7).getLeft();
                case 7:
                    if (i6 == 0) { block = 9; continue; }
                case 8:
                    i6 = ((api.android.view.View) o7).getRight();
                    i1 = api.java.lang.Math.max(i1, i6);
                    block = 10; continue;
                case 9:
                    i1 = ((api.android.view.View) o7).getRight();
                case 10:
                    i6 = i0;
                case 11:
                    i5 = i5 + i0;
                    block = 1; continue;
                case 12:
                    i1 = i1 - i2;
                    return i1;
            }
        }
    }

    /** getTab()Lcom/google/android/material/tabs/TabLayout$Tab; */
    public static Object getTab(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.tabs.TabLayout$TabView) self).tab;
        return o0;
    }

    /** onInitializeAccessibilityNodeInfo(Landroid/view/accessibility/AccessibilityNodeInfo;)V */
    public static void onInitializeAccessibilityNodeInfo(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.view.View) self).$parent$onInitializeAccessibilityNodeInfo(arg1);
                    o0 = ((api.com.google.android.material.tabs.TabLayout$TabView) self).badgeDrawable;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    i0 = ((api.android.graphics.drawable.Drawable) o0).isVisible();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.android.view.View) self).getContentDescription();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    ((api.java.lang.StringBuilder) o1).append$2(o0);
                    o0 = ", ";
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o0 = ((api.com.google.android.material.tabs.TabLayout$TabView) self).badgeDrawable;
                    o0 = ((api.com.google.android.material.badge.BadgeDrawable) o0).getContentDescription();
                    ((api.java.lang.StringBuilder) o1).append$2(o0);
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.android.view.accessibility.AccessibilityNodeInfo) arg1).setContentDescription(o0);
                case 3:
                    arg1 = api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat.wrap(arg1);
                    o0 = ((api.com.google.android.material.tabs.TabLayout$TabView) self).tab;
                    i3 = ((api.com.google.android.material.tabs.TabLayout$Tab) o0).getPosition();
                    i5 = 0;
                    o5 = null;
                    i6 = ((api.android.view.View) self).isSelected();
                    i1 = 0;
                    o1 = null;
                    i2 = 1;
                    i4 = 1;
                    o0 = api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat$CollectionItemInfoCompat.obtain(i1, i2, i3, i4, i5, i6);
                    ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) arg1).setCollectionItemInfo(o0);
                    i0 = ((api.android.view.View) self).isSelected();
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) arg1).setClickable(i0);
                    o0 = api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat$AccessibilityActionCompat.ACTION_CLICK;
                    ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) arg1).removeAction(o0);
                case 5:
                    o0 = ((api.android.view.View) self).getResources();
                    i1 = api.com.google.android.material.R$string.item_view_role_description;
                    o0 = ((api.android.content.res.Resources) o0).getString(i1);
                    ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) arg1).setRoleDescription(o0);
                    return;
            }
        }
    }

    /** onMeasure(II)V */
    public static void onMeasure(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o2 = null, o4 = null, o5 = null, o6 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.android.view.View$MeasureSpec.getSize(arg1);
                    i1 = api.android.view.View$MeasureSpec.getMode(arg1);
                    o2 = ((api.com.google.android.material.tabs.TabLayout$TabView) self).this$0;
                    i2 = ((api.com.google.android.material.tabs.TabLayout) o2).getTabMaxWidth();
                    if (i2 <= 0) { block = 4; continue; }
                case 1:
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    if (i0 <= i2) { block = 4; continue; }
                case 3:
                    oA1 = ((api.com.google.android.material.tabs.TabLayout$TabView) self).this$0;
                    arg1 = ((api.com.google.android.material.tabs.TabLayout) oA1).tabMaxWidth;
                    i0 = -2147483648;
                    arg1 = api.android.view.View$MeasureSpec.makeMeasureSpec(arg1, i0);
                case 4:
                    ((api.android.widget.LinearLayout) self).$parent$onMeasure(arg1, arg2);
                    o0 = ((api.com.google.android.material.tabs.TabLayout$TabView) self).textView;
                    if (o0 == null) { block = 21; continue; }
                case 5:
                    o0 = ((api.com.google.android.material.tabs.TabLayout$TabView) self).this$0;
                    i0 = Float.floatToRawIntBits(((api.com.google.android.material.tabs.TabLayout) o0).tabTextSize);
                    i1 = ((api.com.google.android.material.tabs.TabLayout$TabView) self).defaultMaxLines;
                    o2 = ((api.com.google.android.material.tabs.TabLayout$TabView) self).iconView;
                    i3 = 1;
                    if (o2 == null) { block = 8; continue; }
                case 6:
                    i2 = ((api.android.view.View) o2).getVisibility();
                    if (i2 != 0) { block = 8; continue; }
                case 7:
                    i1 = i3;
                    block = 11; continue;
                case 8:
                    o2 = ((api.com.google.android.material.tabs.TabLayout$TabView) self).textView;
                    if (o2 == null) { block = 11; continue; }
                case 9:
                    i2 = ((api.android.widget.TextView) o2).getLineCount();
                    if (i2 <= i3) { block = 11; continue; }
                case 10:
                    o0 = ((api.com.google.android.material.tabs.TabLayout$TabView) self).this$0;
                    i0 = Float.floatToRawIntBits(((api.com.google.android.material.tabs.TabLayout) o0).tabTextMultiLineSize);
                case 11:
                    o2 = ((api.com.google.android.material.tabs.TabLayout$TabView) self).textView;
                    i2 = Float.floatToRawIntBits(((api.android.widget.TextView) o2).getTextSize());
                    o4 = ((api.com.google.android.material.tabs.TabLayout$TabView) self).textView;
                    i4 = ((api.android.widget.TextView) o4).getLineCount();
                    o5 = ((api.com.google.android.material.tabs.TabLayout$TabView) self).textView;
                    i5 = api.androidx.core.widget.TextViewCompat.getMaxLines(o5);
                    i2 = bridge.Runtime.cmpl(Float.intBitsToFloat(i0), Float.intBitsToFloat(i2));
                    if (i2 != 0) { block = 14; continue; }
                case 12:
                    if (i5 < 0) { block = 21; continue; }
                case 13:
                    if (i1 == i5) { block = 21; continue; }
                case 14:
                    o5 = ((api.com.google.android.material.tabs.TabLayout$TabView) self).this$0;
                    i5 = ((api.com.google.android.material.tabs.TabLayout) o5).mode;
                    i6 = 0;
                    o6 = null;
                    if (i5 != i3) { block = 20; continue; }
                case 15:
                    if (i2 <= 0) { block = 20; continue; }
                case 16:
                    if (i4 != i3) { block = 20; continue; }
                case 17:
                    o2 = ((api.com.google.android.material.tabs.TabLayout$TabView) self).textView;
                    o2 = ((api.android.widget.TextView) o2).getLayout();
                    if (o2 == null) { block = 21; continue; }
                case 18:
                    i2 = Float.floatToRawIntBits(((api.com.google.android.material.tabs.TabLayout$TabView) self).approximateLineWidth(o2, i6, Float.intBitsToFloat(i0)));
                    i3 = ((api.android.view.View) self).getMeasuredWidth();
                    i4 = ((api.android.view.View) self).getPaddingLeft();
                    i3 = i3 - i4;
                    i4 = ((api.android.view.View) self).getPaddingRight();
                    i3 = i3 - i4;
                    i3 = Float.floatToRawIntBits((float) i3);
                    i2 = bridge.Runtime.cmpl(Float.intBitsToFloat(i2), Float.intBitsToFloat(i3));
                    if (i2 <= 0) { block = 20; continue; }
                case 19:
                    block = 21; continue;
                case 20:
                    o2 = ((api.com.google.android.material.tabs.TabLayout$TabView) self).textView;
                    ((api.android.widget.TextView) o2).setTextSize(i6, Float.intBitsToFloat(i0));
                    o0 = ((api.com.google.android.material.tabs.TabLayout$TabView) self).textView;
                    ((api.android.widget.TextView) o0).setMaxLines(i1);
                    ((api.android.widget.LinearLayout) self).$parent$onMeasure(arg1, arg2);
                case 21:
                    return;
            }
        }
    }

    /** performClick()Z */
    public static int performClick(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.view.View) self).$parent$performClick();
                    o1 = ((api.com.google.android.material.tabs.TabLayout$TabView) self).tab;
                    if (o1 == null) { block = 4; continue; }
                case 1:
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    i0 = 0;
                    o0 = null;
                    ((api.android.view.View) self).playSoundEffect(i0);
                case 3:
                    o0 = ((api.com.google.android.material.tabs.TabLayout$TabView) self).tab;
                    ((api.com.google.android.material.tabs.TabLayout$Tab) o0).select();
                    i0 = 1;
                case 4:
                    return i0;
            }
        }
    }

    /** reset()V */
    public static void reset(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.com.google.android.material.tabs.TabLayout$TabView) self).setTab(o0);
        i0 = 0;
        o0 = null;
        ((api.com.google.android.material.tabs.TabLayout$TabView) self).setSelected(i0);
        return;
    }

    /** setSelected(Z)V */
    public static void setSelected(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.view.View) self).isSelected();
                    ((api.android.view.View) self).$parent$setSelected(arg1);
                    o0 = ((api.com.google.android.material.tabs.TabLayout$TabView) self).textView;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.android.widget.TextView) o0).setSelected(arg1);
                case 2:
                    o0 = ((api.com.google.android.material.tabs.TabLayout$TabView) self).iconView;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    ((api.android.widget.ImageView) o0).setSelected(arg1);
                case 4:
                    o0 = ((api.com.google.android.material.tabs.TabLayout$TabView) self).customView;
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    ((api.android.view.View) o0).setSelected(arg1);
                case 6:
                    return;
            }
        }
    }

    /** setTab(Lcom/google/android/material/tabs/TabLayout$Tab;)V */
    public static void setTab(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.tabs.TabLayout$TabView) self).tab;
                    if (arg1 == o0) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.tabs.TabLayout$TabView) self).tab = arg1;
                    ((api.com.google.android.material.tabs.TabLayout$TabView) self).update();
                case 2:
                    return;
            }
        }
    }

    /** update()V */
    public static void update(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.google.android.material.tabs.TabLayout$TabView) self).updateTab();
                    o0 = ((api.com.google.android.material.tabs.TabLayout$TabView) self).tab;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    i0 = ((api.com.google.android.material.tabs.TabLayout$Tab) o0).isSelected();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    i0 = 1;
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                case 4:
                    ((api.com.google.android.material.tabs.TabLayout$TabView) self).setSelected(i0);
                    return;
            }
        }
    }

    /** updateOrientation()V */
    public static void updateOrientation(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.tabs.TabLayout$TabView) self).this$0;
                    i0 = ((api.com.google.android.material.tabs.TabLayout) o0).inlineLabel;
                    i1 = 1;
                    i0 = i0 ^ i1;
                    ((api.android.widget.LinearLayout) self).setOrientation(i0);
                    o0 = ((api.com.google.android.material.tabs.TabLayout$TabView) self).customTextView;
                    if (o0 != null) { block = 4; continue; }
                case 1:
                    o2 = ((api.com.google.android.material.tabs.TabLayout$TabView) self).customIconView;
                    if (o2 == null) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    o0 = ((api.com.google.android.material.tabs.TabLayout$TabView) self).textView;
                    o2 = ((api.com.google.android.material.tabs.TabLayout$TabView) self).iconView;
                    ((api.com.google.android.material.tabs.TabLayout$TabView) self).updateTextAndIcon(o0, o2, i1);
                    block = 5; continue;
                case 4:
                    o1 = ((api.com.google.android.material.tabs.TabLayout$TabView) self).customIconView;
                    i2 = 0;
                    o2 = null;
                    ((api.com.google.android.material.tabs.TabLayout$TabView) self).updateTextAndIcon(o0, o1, i2);
                case 5:
                    return;
            }
        }
    }

    /** updateTab()V */
    public static void updateTab(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.tabs.TabLayout$TabView) self).tab;
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o2 = ((api.com.google.android.material.tabs.TabLayout$Tab) o0).getCustomView();
                    block = 3; continue;
                case 2:
                    o2 = o1;
                case 3:
                    if (o2 == null) { block = 18; continue; }
                case 4:
                    o3 = ((api.android.view.View) o2).getParent();
                    if (o3 == self) { block = 11; continue; }
                case 5:
                    if (o3 == null) { block = 7; continue; }
                case 6:
                    o3 = bridge.Runtime.cast(o3, api.android.view.ViewGroup.class);
                    ((api.android.view.ViewGroup) o3).removeView(o2);
                case 7:
                    o3 = ((api.com.google.android.material.tabs.TabLayout$TabView) self).customView;
                    if (o3 == null) { block = 10; continue; }
                case 8:
                    o3 = ((api.android.view.View) o3).getParent();
                    if (o3 == null) { block = 10; continue; }
                case 9:
                    o3 = bridge.Runtime.cast(o3, api.android.view.ViewGroup.class);
                    o4 = ((api.com.google.android.material.tabs.TabLayout$TabView) self).customView;
                    ((api.android.view.ViewGroup) o3).removeView(o4);
                case 10:
                    ((api.android.view.ViewGroup) self).addView(o2);
                case 11:
                    ((api.com.google.android.material.tabs.TabLayout$TabView) self).customView = o2;
                    o3 = ((api.com.google.android.material.tabs.TabLayout$TabView) self).textView;
                    i4 = 8;
                    if (o3 == null) { block = 13; continue; }
                case 12:
                    ((api.android.view.View) o3).setVisibility(i4);
                case 13:
                    o3 = ((api.com.google.android.material.tabs.TabLayout$TabView) self).iconView;
                    if (o3 == null) { block = 15; continue; }
                case 14:
                    ((api.android.widget.ImageView) o3).setVisibility(i4);
                    o3 = ((api.com.google.android.material.tabs.TabLayout$TabView) self).iconView;
                    ((api.android.widget.ImageView) o3).setImageDrawable(o1);
                case 15:
                    i1 = 0x1020014;
                    o1 = ((api.android.view.View) o2).findViewById(i1);
                    o1 = bridge.Runtime.cast(o1, api.android.widget.TextView.class);
                    ((api.com.google.android.material.tabs.TabLayout$TabView) self).customTextView = o1;
                    if (o1 == null) { block = 17; continue; }
                case 16:
                    i1 = api.androidx.core.widget.TextViewCompat.getMaxLines(o1);
                    ((api.com.google.android.material.tabs.TabLayout$TabView) self).defaultMaxLines = i1;
                case 17:
                    i1 = 0x1020006;
                    o1 = ((api.android.view.View) o2).findViewById(i1);
                    o1 = bridge.Runtime.cast(o1, api.android.widget.ImageView.class);
                    ((api.com.google.android.material.tabs.TabLayout$TabView) self).customIconView = o1;
                    block = 21; continue;
                case 18:
                    o2 = ((api.com.google.android.material.tabs.TabLayout$TabView) self).customView;
                    if (o2 == null) { block = 20; continue; }
                case 19:
                    ((api.android.view.ViewGroup) self).removeView(o2);
                    ((api.com.google.android.material.tabs.TabLayout$TabView) self).customView = o1;
                case 20:
                    ((api.com.google.android.material.tabs.TabLayout$TabView) self).customTextView = o1;
                    ((api.com.google.android.material.tabs.TabLayout$TabView) self).customIconView = o1;
                case 21:
                    o1 = ((api.com.google.android.material.tabs.TabLayout$TabView) self).customView;
                    if (o1 != null) { block = 33; continue; }
                case 22:
                    o1 = ((api.com.google.android.material.tabs.TabLayout$TabView) self).iconView;
                    if (o1 != null) { block = 24; continue; }
                case 23:
                    ((api.com.google.android.material.tabs.TabLayout$TabView) self).inflateAndAddDefaultIconView();
                case 24:
                    o1 = ((api.com.google.android.material.tabs.TabLayout$TabView) self).textView;
                    if (o1 != null) { block = 26; continue; }
                case 25:
                    ((api.com.google.android.material.tabs.TabLayout$TabView) self).inflateAndAddDefaultTextView();
                    o1 = ((api.com.google.android.material.tabs.TabLayout$TabView) self).textView;
                    i1 = api.androidx.core.widget.TextViewCompat.getMaxLines(o1);
                    ((api.com.google.android.material.tabs.TabLayout$TabView) self).defaultMaxLines = i1;
                case 26:
                    o1 = ((api.com.google.android.material.tabs.TabLayout$TabView) self).textView;
                    o2 = ((api.com.google.android.material.tabs.TabLayout$TabView) self).this$0;
                    i2 = api.com.google.android.material.tabs.TabLayout.access$1100(o2);
                    api.androidx.core.widget.TextViewCompat.setTextAppearance(o1, i2);
                    i1 = ((api.android.view.View) self).isSelected();
                    if (i1 == 0) { block = 29; continue; }
                case 27:
                    o1 = ((api.com.google.android.material.tabs.TabLayout$TabView) self).this$0;
                    i1 = api.com.google.android.material.tabs.TabLayout.access$1200(o1);
                    i2 = -1;
                    if (i1 == i2) { block = 29; continue; }
                case 28:
                    o1 = ((api.com.google.android.material.tabs.TabLayout$TabView) self).textView;
                    o2 = ((api.com.google.android.material.tabs.TabLayout$TabView) self).this$0;
                    i2 = api.com.google.android.material.tabs.TabLayout.access$1200(o2);
                    api.androidx.core.widget.TextViewCompat.setTextAppearance(o1, i2);
                    block = 30; continue;
                case 29:
                    o1 = ((api.com.google.android.material.tabs.TabLayout$TabView) self).textView;
                    o2 = ((api.com.google.android.material.tabs.TabLayout$TabView) self).this$0;
                    i2 = api.com.google.android.material.tabs.TabLayout.access$1300(o2);
                    api.androidx.core.widget.TextViewCompat.setTextAppearance(o1, i2);
                case 30:
                    o1 = ((api.com.google.android.material.tabs.TabLayout$TabView) self).this$0;
                    o1 = ((api.com.google.android.material.tabs.TabLayout) o1).tabTextColors;
                    if (o1 == null) { block = 32; continue; }
                case 31:
                    o2 = ((api.com.google.android.material.tabs.TabLayout$TabView) self).textView;
                    ((api.android.widget.TextView) o2).setTextColor(o1);
                case 32:
                    o1 = ((api.com.google.android.material.tabs.TabLayout$TabView) self).textView;
                    o2 = ((api.com.google.android.material.tabs.TabLayout$TabView) self).iconView;
                    i3 = 1;
                    ((api.com.google.android.material.tabs.TabLayout$TabView) self).updateTextAndIcon(o1, o2, i3);
                    ((api.com.google.android.material.tabs.TabLayout$TabView) self).tryUpdateBadgeAnchor();
                    o1 = ((api.com.google.android.material.tabs.TabLayout$TabView) self).iconView;
                    ((api.com.google.android.material.tabs.TabLayout$TabView) self).addOnLayoutChangeListener(o1);
                    o1 = ((api.com.google.android.material.tabs.TabLayout$TabView) self).textView;
                    ((api.com.google.android.material.tabs.TabLayout$TabView) self).addOnLayoutChangeListener(o1);
                    block = 36; continue;
                case 33:
                    o1 = ((api.com.google.android.material.tabs.TabLayout$TabView) self).customTextView;
                    if (o1 != null) { block = 35; continue; }
                case 34:
                    o2 = ((api.com.google.android.material.tabs.TabLayout$TabView) self).customIconView;
                    if (o2 == null) { block = 36; continue; }
                case 35:
                    o2 = ((api.com.google.android.material.tabs.TabLayout$TabView) self).customIconView;
                    i3 = 0;
                    o3 = null;
                    ((api.com.google.android.material.tabs.TabLayout$TabView) self).updateTextAndIcon(o1, o2, i3);
                case 36:
                    if (o0 == null) { block = 39; continue; }
                case 37:
                    o1 = api.com.google.android.material.tabs.TabLayout$Tab.access$300(o0);
                    i1 = api.android.text.TextUtils.isEmpty(o1);
                    if (i1 != 0) { block = 39; continue; }
                case 38:
                    o0 = api.com.google.android.material.tabs.TabLayout$Tab.access$300(o0);
                    ((api.android.view.View) self).setContentDescription(o0);
                case 39:
                    return;
            }
        }
    }
}
