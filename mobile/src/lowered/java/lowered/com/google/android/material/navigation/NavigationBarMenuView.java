package lowered.com.google.android.material.navigation;

/** NavigationBarMenuView.java (com.google.android.material.navigation.NavigationBarMenuView) */
public abstract class NavigationBarMenuView {
    /** [I */
    public static int[] CHECKED_STATE_SET;
    /** [I */
    public static int[] DISABLED_STATE_SET;
    public static final int ITEM_POOL_SIZE = 5;
    public static final int NO_PADDING = -1;
    /** Landroid/util/SparseArray; */
    public Object badgeDrawables;
    /** [Lcom/google/android/material/navigation/NavigationBarItemView; */
    public Object[] buttons;
    /** Landroid/content/res/ColorStateList; */
    public Object itemActiveIndicatorColor;
    public boolean itemActiveIndicatorEnabled;
    public int itemActiveIndicatorHeight;
    public int itemActiveIndicatorMarginHorizontal;
    public boolean itemActiveIndicatorResizeable;
    /** Lcom/google/android/material/shape/ShapeAppearanceModel; */
    public Object itemActiveIndicatorShapeAppearance;
    public int itemActiveIndicatorWidth;
    /** Landroid/graphics/drawable/Drawable; */
    public Object itemBackground;
    public int itemBackgroundRes;
    public int itemIconSize;
    /** Landroid/content/res/ColorStateList; */
    public Object itemIconTint;
    public int itemPaddingBottom;
    public int itemPaddingTop;
    /** Landroidx/core/util/Pools$Pool; */
    public Object itemPool;
    /** Landroid/content/res/ColorStateList; */
    public Object itemRippleColor;
    public int itemTextAppearanceActive;
    public int itemTextAppearanceInactive;
    /** Landroid/content/res/ColorStateList; */
    public Object itemTextColorDefault;
    /** Landroid/content/res/ColorStateList; */
    public Object itemTextColorFromUser;
    public int labelVisibilityMode;
    /** Landroidx/appcompat/view/menu/MenuBuilder; */
    public Object menu;
    /** Landroid/view/View$OnClickListener; */
    public Object onClickListener;
    /** Landroid/util/SparseArray; */
    public Object onTouchListeners;
    /** Lcom/google/android/material/navigation/NavigationBarPresenter; */
    public Object presenter;
    public int selectedItemId;
    public int selectedItemPosition;
    /** Landroidx/transition/TransitionSet; */
    public Object set;

    /** createNavigationBarItemView(Landroid/content/Context;)Lcom/google/android/material/navigation/NavigationBarItemView; */
    public abstract Object createNavigationBarItemView(Object arg1);

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0x10100a0;
        o0 = new int[] {i0};
        api.com.google.android.material.navigation.NavigationBarMenuView.CHECKED_STATE_SET = o0;
        i0 = -16842910;
        o0 = new int[] {i0};
        api.com.google.android.material.navigation.NavigationBarMenuView.DISABLED_STATE_SET = o0;
        return;
    }

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        long l1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.view.ViewGroup) self).$init(arg1);
                    arg1 = api.androidx.core.util.Pools$SynchronizedPool.$allocate();
                    i0 = 5;
                    ((api.androidx.core.util.Pools$SynchronizedPool) arg1).$init(i0);
                    ((api.com.google.android.material.navigation.NavigationBarMenuView) self).itemPool = arg1;
                    arg1 = api.android.util.SparseArray.$allocate();
                    ((api.android.util.SparseArray) arg1).$init(i0);
                    ((api.com.google.android.material.navigation.NavigationBarMenuView) self).onTouchListeners = arg1;
                    iA1 = 0;
                    arg1 = null;
                    ((api.com.google.android.material.navigation.NavigationBarMenuView) self).selectedItemId = iA1;
                    ((api.com.google.android.material.navigation.NavigationBarMenuView) self).selectedItemPosition = iA1;
                    o1 = api.android.util.SparseArray.$allocate();
                    ((api.android.util.SparseArray) o1).$init(i0);
                    ((api.com.google.android.material.navigation.NavigationBarMenuView) self).badgeDrawables = o1;
                    i0 = -1;
                    ((api.com.google.android.material.navigation.NavigationBarMenuView) self).itemPaddingTop = i0;
                    ((api.com.google.android.material.navigation.NavigationBarMenuView) self).itemPaddingBottom = i0;
                    ((api.com.google.android.material.navigation.NavigationBarMenuView) self).itemActiveIndicatorResizeable = iA1;
                    i0 = 0x1010038;
                    o0 = ((api.com.google.android.material.navigation.NavigationBarMenuView) self).createDefaultColorStateList(i0);
                    ((api.com.google.android.material.navigation.NavigationBarMenuView) self).itemTextColorDefault = o0;
                    i0 = ((api.android.view.View) self).isInEditMode();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    ((api.com.google.android.material.navigation.NavigationBarMenuView) self).set = arg1;
                    block = 3; continue;
                case 2:
                    o0 = api.androidx.transition.AutoTransition.$allocate();
                    ((api.androidx.transition.AutoTransition) o0).$init();
                    ((api.com.google.android.material.navigation.NavigationBarMenuView) self).set = o0;
                    ((api.androidx.transition.TransitionSet) o0).setOrdering(iA1);
                    arg1 = ((api.android.view.View) self).getContext();
                    i1 = api.com.google.android.material.R$attr.motionDurationMedium4;
                    o2 = ((api.android.view.View) self).getResources();
                    i3 = api.com.google.android.material.R$integer.material_motion_duration_long_1;
                    i2 = ((api.android.content.res.Resources) o2).getInteger(i3);
                    iA1 = api.com.google.android.material.motion.MotionUtils.resolveThemeDuration(arg1, i1, i2);
                    l1 = (long) iA1;
                    ((api.androidx.transition.TransitionSet) o0).setDuration(l1);
                    arg1 = ((api.android.view.View) self).getContext();
                    i1 = api.com.google.android.material.R$attr.motionEasingStandard;
                    o2 = api.com.google.android.material.animation.AnimationUtils.FAST_OUT_SLOW_IN_INTERPOLATOR;
                    arg1 = api.com.google.android.material.motion.MotionUtils.resolveThemeInterpolator(arg1, i1, o2);
                    ((api.androidx.transition.TransitionSet) o0).setInterpolator(arg1);
                    arg1 = api.com.google.android.material.internal.TextScale.$allocate();
                    ((api.com.google.android.material.internal.TextScale) arg1).$init();
                    ((api.androidx.transition.TransitionSet) o0).addTransition(arg1);
                case 3:
                    arg1 = api.com.google.android.material.navigation.NavigationBarMenuView$1.$allocate();
                    ((api.com.google.android.material.navigation.NavigationBarMenuView$1) arg1).$init(self);
                    ((api.com.google.android.material.navigation.NavigationBarMenuView) self).onClickListener = arg1;
                    iA1 = 1;
                    api.androidx.core.view.ViewCompat.setImportantForAccessibility(self, iA1);
                    return;
            }
        }
    }

    /** access$000(Lcom/google/android/material/navigation/NavigationBarMenuView;)Lcom/google/android/material/navigation/NavigationBarPresenter; */
    public static Object access$000(Object arg1) throws Throwable {
        arg1 = ((api.com.google.android.material.navigation.NavigationBarMenuView) arg1).presenter;
        return arg1;
    }

    /** access$100(Lcom/google/android/material/navigation/NavigationBarMenuView;)Landroidx/appcompat/view/menu/MenuBuilder; */
    public static Object access$100(Object arg1) throws Throwable {
        arg1 = ((api.com.google.android.material.navigation.NavigationBarMenuView) arg1).menu;
        return arg1;
    }

    /** createItemActiveIndicatorDrawable()Landroid/graphics/drawable/Drawable; */
    public static Object createItemActiveIndicatorDrawable(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.navigation.NavigationBarMenuView) self).itemActiveIndicatorShapeAppearance;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.navigation.NavigationBarMenuView) self).itemActiveIndicatorColor;
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    o0 = api.com.google.android.material.shape.MaterialShapeDrawable.$allocate();
                    o1 = ((api.com.google.android.material.navigation.NavigationBarMenuView) self).itemActiveIndicatorShapeAppearance;
                    ((api.com.google.android.material.shape.MaterialShapeDrawable) o0).$init(o1);
                    o1 = ((api.com.google.android.material.navigation.NavigationBarMenuView) self).itemActiveIndicatorColor;
                    ((api.com.google.android.material.shape.MaterialShapeDrawable) o0).setFillColor(o1);
                    return o0;
                case 3:
                    i0 = 0;
                    o0 = null;
                    return o0;
            }
        }
    }

    /** getNewItem()Lcom/google/android/material/navigation/NavigationBarItemView; */
    public static Object getNewItem(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.navigation.NavigationBarMenuView) self).itemPool;
                    o0 = ((api.androidx.core.util.Pools$Pool) o0).acquire();
                    o0 = bridge.Runtime.cast(o0, api.com.google.android.material.navigation.NavigationBarItemView.class);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.android.view.View) self).getContext();
                    o0 = ((api.com.google.android.material.navigation.NavigationBarMenuView) self).createNavigationBarItemView(o0);
                case 2:
                    return o0;
            }
        }
    }

    /** isValidId(I)Z */
    public static int isValidId(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = -1;
                    if (arg1 == i0) { block = 2; continue; }
                case 1:
                    arg1 = 1;
                    block = 3; continue;
                case 2:
                    arg1 = 0;
                    oA1 = null;
                case 3:
                    return arg1;
            }
        }
    }

    /** removeUnusedBadges()V */
    public static void removeUnusedBadges(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.HashSet.$allocate();
                    ((api.java.util.HashSet) o0).$init();
                    i1 = 0;
                    o1 = null;
                    i2 = i1;
                case 1:
                    o3 = ((api.com.google.android.material.navigation.NavigationBarMenuView) self).menu;
                    i3 = ((api.androidx.appcompat.view.menu.MenuBuilder) o3).size();
                    if (i2 >= i3) { block = 3; continue; }
                case 2:
                    o3 = ((api.com.google.android.material.navigation.NavigationBarMenuView) self).menu;
                    o3 = ((api.androidx.appcompat.view.menu.MenuBuilder) o3).getItem(i2);
                    i3 = ((api.android.view.MenuItem) o3).getItemId();
                    o3 = api.java.lang.Integer.valueOf(i3);
                    ((api.java.util.HashSet) o0).add(o3);
                    i2 = i2 + 1;
                    block = 1; continue;
                case 3:
                    o2 = ((api.com.google.android.material.navigation.NavigationBarMenuView) self).badgeDrawables;
                    i2 = ((api.android.util.SparseArray) o2).size();
                    if (i1 >= i2) { block = 7; continue; }
                case 4:
                    o2 = ((api.com.google.android.material.navigation.NavigationBarMenuView) self).badgeDrawables;
                    i2 = ((api.android.util.SparseArray) o2).keyAt(i1);
                    o3 = api.java.lang.Integer.valueOf(i2);
                    i3 = ((api.java.util.HashSet) o0).contains(o3);
                    if (i3 != 0) { block = 6; continue; }
                case 5:
                    o3 = ((api.com.google.android.material.navigation.NavigationBarMenuView) self).badgeDrawables;
                    ((api.android.util.SparseArray) o3).delete(i2);
                case 6:
                    i1 = i1 + 1;
                    block = 3; continue;
                case 7:
                    return;
            }
        }
    }

    /** setBadgeIfNeeded(Lcom/google/android/material/navigation/NavigationBarItemView;)V */
    public static void setBadgeIfNeeded(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.view.View) arg1).getId();
                    i1 = ((api.com.google.android.material.navigation.NavigationBarMenuView) self).isValidId(i0);
                    if (i1 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o1 = ((api.com.google.android.material.navigation.NavigationBarMenuView) self).badgeDrawables;
                    o0 = ((api.android.util.SparseArray) o1).get(i0);
                    o0 = bridge.Runtime.cast(o0, api.com.google.android.material.badge.BadgeDrawable.class);
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    ((api.com.google.android.material.navigation.NavigationBarItemView) arg1).setBadge(o0);
                case 4:
                    return;
            }
        }
    }

    /** validateMenuItemId(I)V */
    public static void validateMenuItemId(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.navigation.NavigationBarMenuView) self).isValidId(arg1);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    oA1 = " is not a valid view id";
                    ((api.java.lang.StringBuilder) o1).append(oA1);
                    oA1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(oA1);
                    throw (Throwable) o0;
            }
        }
    }

    /** buildMenuView()V */
    public static void buildMenuView(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.view.ViewGroup) self).removeAllViews();
                    o0 = ((api.com.google.android.material.navigation.NavigationBarMenuView) self).buttons;
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 6; continue; }
                case 1:
                    i2 = java.lang.reflect.Array.getLength(o0);
                    i3 = i1;
                case 2:
                    if (i3 >= i2) { block = 6; continue; }
                case 3:
                    o4 = ((Object[]) o0)[i3];
                    if (o4 == null) { block = 5; continue; }
                case 4:
                    o5 = ((api.com.google.android.material.navigation.NavigationBarMenuView) self).itemPool;
                    ((api.androidx.core.util.Pools$Pool) o5).release(o4);
                    ((api.com.google.android.material.navigation.NavigationBarItemView) o4).clear();
                case 5:
                    i3 = i3 + 1;
                    block = 2; continue;
                case 6:
                    o0 = ((api.com.google.android.material.navigation.NavigationBarMenuView) self).menu;
                    i0 = ((api.androidx.appcompat.view.menu.MenuBuilder) o0).size();
                    if (i0 != 0) { block = 8; continue; }
                case 7:
                    ((api.com.google.android.material.navigation.NavigationBarMenuView) self).selectedItemId = i1;
                    ((api.com.google.android.material.navigation.NavigationBarMenuView) self).selectedItemPosition = i1;
                    i0 = 0;
                    o0 = null;
                    ((api.com.google.android.material.navigation.NavigationBarMenuView) self).buttons = o0;
                    return;
                case 8:
                    ((api.com.google.android.material.navigation.NavigationBarMenuView) self).removeUnusedBadges();
                    o0 = ((api.com.google.android.material.navigation.NavigationBarMenuView) self).menu;
                    i0 = ((api.androidx.appcompat.view.menu.MenuBuilder) o0).size();
                    o0 = new api.com.google.android.material.navigation.NavigationBarItemView[i0];
                    ((api.com.google.android.material.navigation.NavigationBarMenuView) self).buttons = o0;
                    i0 = ((api.com.google.android.material.navigation.NavigationBarMenuView) self).labelVisibilityMode;
                    o2 = ((api.com.google.android.material.navigation.NavigationBarMenuView) self).menu;
                    o2 = ((api.androidx.appcompat.view.menu.MenuBuilder) o2).getVisibleItems();
                    i2 = ((api.java.util.ArrayList) o2).size();
                    i0 = ((api.com.google.android.material.navigation.NavigationBarMenuView) self).isShifting(i0, i2);
                    i2 = i1;
                case 9:
                    o3 = ((api.com.google.android.material.navigation.NavigationBarMenuView) self).menu;
                    i3 = ((api.androidx.appcompat.view.menu.MenuBuilder) o3).size();
                    i4 = 1;
                    if (i2 >= i3) { block = 21; continue; }
                case 10:
                    o3 = ((api.com.google.android.material.navigation.NavigationBarMenuView) self).presenter;
                    ((api.com.google.android.material.navigation.NavigationBarPresenter) o3).setUpdateSuspended(i4);
                    o3 = ((api.com.google.android.material.navigation.NavigationBarMenuView) self).menu;
                    o3 = ((api.androidx.appcompat.view.menu.MenuBuilder) o3).getItem(i2);
                    ((api.android.view.MenuItem) o3).setCheckable(i4);
                    o3 = ((api.com.google.android.material.navigation.NavigationBarMenuView) self).presenter;
                    ((api.com.google.android.material.navigation.NavigationBarPresenter) o3).setUpdateSuspended(i1);
                    o3 = ((api.com.google.android.material.navigation.NavigationBarMenuView) self).getNewItem();
                    o4 = ((api.com.google.android.material.navigation.NavigationBarMenuView) self).buttons;
                    ((Object[]) o4)[i2] = o3;
                    o4 = ((api.com.google.android.material.navigation.NavigationBarMenuView) self).itemIconTint;
                    ((api.com.google.android.material.navigation.NavigationBarItemView) o3).setIconTintList(o4);
                    i4 = ((api.com.google.android.material.navigation.NavigationBarMenuView) self).itemIconSize;
                    ((api.com.google.android.material.navigation.NavigationBarItemView) o3).setIconSize(i4);
                    o4 = ((api.com.google.android.material.navigation.NavigationBarMenuView) self).itemTextColorDefault;
                    ((api.com.google.android.material.navigation.NavigationBarItemView) o3).setTextColor(o4);
                    i4 = ((api.com.google.android.material.navigation.NavigationBarMenuView) self).itemTextAppearanceInactive;
                    ((api.com.google.android.material.navigation.NavigationBarItemView) o3).setTextAppearanceInactive(i4);
                    i4 = ((api.com.google.android.material.navigation.NavigationBarMenuView) self).itemTextAppearanceActive;
                    ((api.com.google.android.material.navigation.NavigationBarItemView) o3).setTextAppearanceActive(i4);
                    o4 = ((api.com.google.android.material.navigation.NavigationBarMenuView) self).itemTextColorFromUser;
                    ((api.com.google.android.material.navigation.NavigationBarItemView) o3).setTextColor(o4);
                    i4 = ((api.com.google.android.material.navigation.NavigationBarMenuView) self).itemPaddingTop;
                    i5 = -1;
                    if (i4 == i5) { block = 12; continue; }
                case 11:
                    ((api.com.google.android.material.navigation.NavigationBarItemView) o3).setItemPaddingTop(i4);
                case 12:
                    i4 = ((api.com.google.android.material.navigation.NavigationBarMenuView) self).itemPaddingBottom;
                    if (i4 == i5) { block = 14; continue; }
                case 13:
                    ((api.com.google.android.material.navigation.NavigationBarItemView) o3).setItemPaddingBottom(i4);
                case 14:
                    i4 = ((api.com.google.android.material.navigation.NavigationBarMenuView) self).itemActiveIndicatorWidth;
                    ((api.com.google.android.material.navigation.NavigationBarItemView) o3).setActiveIndicatorWidth(i4);
                    i4 = ((api.com.google.android.material.navigation.NavigationBarMenuView) self).itemActiveIndicatorHeight;
                    ((api.com.google.android.material.navigation.NavigationBarItemView) o3).setActiveIndicatorHeight(i4);
                    i4 = ((api.com.google.android.material.navigation.NavigationBarMenuView) self).itemActiveIndicatorMarginHorizontal;
                    ((api.com.google.android.material.navigation.NavigationBarItemView) o3).setActiveIndicatorMarginHorizontal(i4);
                    o4 = ((api.com.google.android.material.navigation.NavigationBarMenuView) self).createItemActiveIndicatorDrawable();
                    ((api.com.google.android.material.navigation.NavigationBarItemView) o3).setActiveIndicatorDrawable(o4);
                    i4 = ((api.com.google.android.material.navigation.NavigationBarMenuView) self).itemActiveIndicatorResizeable;
                    ((api.com.google.android.material.navigation.NavigationBarItemView) o3).setActiveIndicatorResizeable(i4);
                    i4 = ((api.com.google.android.material.navigation.NavigationBarMenuView) self).itemActiveIndicatorEnabled;
                    ((api.com.google.android.material.navigation.NavigationBarItemView) o3).setActiveIndicatorEnabled(i4);
                    o4 = ((api.com.google.android.material.navigation.NavigationBarMenuView) self).itemBackground;
                    if (o4 == null) { block = 16; continue; }
                case 15:
                    ((api.com.google.android.material.navigation.NavigationBarItemView) o3).setItemBackground(o4);
                    block = 17; continue;
                case 16:
                    i4 = ((api.com.google.android.material.navigation.NavigationBarMenuView) self).itemBackgroundRes;
                    ((api.com.google.android.material.navigation.NavigationBarItemView) o3).setItemBackground(i4);
                case 17:
                    o4 = ((api.com.google.android.material.navigation.NavigationBarMenuView) self).itemRippleColor;
                    ((api.com.google.android.material.navigation.NavigationBarItemView) o3).setItemRippleColor(o4);
                    ((api.com.google.android.material.navigation.NavigationBarItemView) o3).setShifting(i0);
                    i4 = ((api.com.google.android.material.navigation.NavigationBarMenuView) self).labelVisibilityMode;
                    ((api.com.google.android.material.navigation.NavigationBarItemView) o3).setLabelVisibilityMode(i4);
                    o4 = ((api.com.google.android.material.navigation.NavigationBarMenuView) self).menu;
                    o4 = ((api.androidx.appcompat.view.menu.MenuBuilder) o4).getItem(i2);
                    o4 = bridge.Runtime.cast(o4, api.androidx.appcompat.view.menu.MenuItemImpl.class);
                    ((api.com.google.android.material.navigation.NavigationBarItemView) o3).initialize(o4, i1);
                    ((api.com.google.android.material.navigation.NavigationBarItemView) o3).setItemPosition(i2);
                    i4 = ((api.androidx.appcompat.view.menu.MenuItemImpl) o4).getItemId();
                    o5 = ((api.com.google.android.material.navigation.NavigationBarMenuView) self).onTouchListeners;
                    o5 = ((api.android.util.SparseArray) o5).get(i4);
                    o5 = bridge.Runtime.cast(o5, api.android.view.View$OnTouchListener.class);
                    ((api.android.view.View) o3).setOnTouchListener(o5);
                    o5 = ((api.com.google.android.material.navigation.NavigationBarMenuView) self).onClickListener;
                    ((api.android.view.View) o3).setOnClickListener(o5);
                    i5 = ((api.com.google.android.material.navigation.NavigationBarMenuView) self).selectedItemId;
                    if (i5 == 0) { block = 20; continue; }
                case 18:
                    if (i4 != i5) { block = 20; continue; }
                case 19:
                    ((api.com.google.android.material.navigation.NavigationBarMenuView) self).selectedItemPosition = i2;
                case 20:
                    ((api.com.google.android.material.navigation.NavigationBarMenuView) self).setBadgeIfNeeded(o3);
                    ((api.android.view.ViewGroup) self).addView(o3);
                    i2 = i2 + 1;
                    block = 9; continue;
                case 21:
                    o0 = ((api.com.google.android.material.navigation.NavigationBarMenuView) self).menu;
                    i0 = ((api.androidx.appcompat.view.menu.MenuBuilder) o0).size();
                    i0 = i0 - i4;
                    i1 = ((api.com.google.android.material.navigation.NavigationBarMenuView) self).selectedItemPosition;
                    i0 = api.java.lang.Math.min(i0, i1);
                    ((api.com.google.android.material.navigation.NavigationBarMenuView) self).selectedItemPosition = i0;
                    o1 = ((api.com.google.android.material.navigation.NavigationBarMenuView) self).menu;
                    o0 = ((api.androidx.appcompat.view.menu.MenuBuilder) o1).getItem(i0);
                    ((api.android.view.MenuItem) o0).setChecked(i4);
                    return;
            }
        }
    }

    /** createDefaultColorStateList(I)Landroid/content/res/ColorStateList; */
    public static Object createDefaultColorStateList(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.android.util.TypedValue.$allocate();
                    ((api.android.util.TypedValue) o0).$init();
                    o1 = ((api.android.view.View) self).getContext();
                    o1 = ((api.android.content.Context) o1).getTheme();
                    i2 = 1;
                    arg1 = ((api.android.content.res.Resources$Theme) o1).resolveAttribute(arg1, o0, i2);
                    i1 = 0;
                    o1 = null;
                    if (arg1 != 0) { block = 2; continue; }
                case 1:
                    return o1;
                case 2:
                    oA1 = ((api.android.view.View) self).getContext();
                    i3 = ((api.android.util.TypedValue) o0).resourceId;
                    oA1 = api.androidx.appcompat.content.res.AppCompatResources.getColorStateList(oA1, i3);
                    o3 = ((api.android.view.View) self).getContext();
                    o3 = ((api.android.content.Context) o3).getTheme();
                    i4 = api.androidx.appcompat.R$attr.colorPrimary;
                    i2 = ((api.android.content.res.Resources$Theme) o3).resolveAttribute(i4, o0, i2);
                    if (i2 != 0) { block = 4; continue; }
                case 3:
                    return o1;
                case 4:
                    i0 = ((api.android.util.TypedValue) o0).data;
                    i1 = ((api.android.content.res.ColorStateList) oA1).getDefaultColor();
                    o2 = api.android.content.res.ColorStateList.$allocate();
                    o3 = api.com.google.android.material.navigation.NavigationBarMenuView.DISABLED_STATE_SET;
                    o4 = api.com.google.android.material.navigation.NavigationBarMenuView.CHECKED_STATE_SET;
                    o5 = api.android.view.ViewGroup.EMPTY_STATE_SET;
                    o4 = new int[][] {(int[]) o3, (int[]) o4, (int[]) o5};
                    arg1 = ((api.android.content.res.ColorStateList) oA1).getColorForState(o3, i1);
                    oA1 = new int[] {arg1, i0, i1};
                    ((api.android.content.res.ColorStateList) o2).$init(o4, oA1);
                    return o2;
            }
        }
    }

    /** findItemView(I)Lcom/google/android/material/navigation/NavigationBarItemView; */
    public static Object findItemView(Object self, int arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, oA1 = null;
        int i1 = 0, i2 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.google.android.material.navigation.NavigationBarMenuView) self).validateMenuItemId(arg1);
                    o0 = ((api.com.google.android.material.navigation.NavigationBarMenuView) self).buttons;
                    if (o0 == null) { block = 6; continue; }
                case 1:
                    i1 = java.lang.reflect.Array.getLength(o0);
                    i2 = 0;
                    o2 = null;
                case 2:
                    if (i2 >= i1) { block = 6; continue; }
                case 3:
                    o3 = ((Object[]) o0)[i2];
                    i4 = ((api.android.view.View) o3).getId();
                    if (i4 != arg1) { block = 5; continue; }
                case 4:
                    return o3;
                case 5:
                    i2 = i2 + 1;
                    block = 2; continue;
                case 6:
                    arg1 = 0;
                    oA1 = null;
                    return oA1;
            }
        }
    }

    /** getBadge(I)Lcom/google/android/material/badge/BadgeDrawable; */
    public static Object getBadge(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.com.google.android.material.navigation.NavigationBarMenuView) self).badgeDrawables;
        oA1 = ((api.android.util.SparseArray) o0).get(arg1);
        oA1 = bridge.Runtime.cast(oA1, api.com.google.android.material.badge.BadgeDrawable.class);
        return oA1;
    }

    /** getBadgeDrawables()Landroid/util/SparseArray; */
    public static Object getBadgeDrawables(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.navigation.NavigationBarMenuView) self).badgeDrawables;
        return o0;
    }

    /** getIconTintList()Landroid/content/res/ColorStateList; */
    public static Object getIconTintList(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.navigation.NavigationBarMenuView) self).itemIconTint;
        return o0;
    }

    /** getItemActiveIndicatorColor()Landroid/content/res/ColorStateList; */
    public static Object getItemActiveIndicatorColor(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.navigation.NavigationBarMenuView) self).itemActiveIndicatorColor;
        return o0;
    }

    /** getItemActiveIndicatorEnabled()Z */
    public static int getItemActiveIndicatorEnabled(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.navigation.NavigationBarMenuView) self).itemActiveIndicatorEnabled;
        return i0;
    }

    /** getItemActiveIndicatorHeight()I */
    public static int getItemActiveIndicatorHeight(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.navigation.NavigationBarMenuView) self).itemActiveIndicatorHeight;
        return i0;
    }

    /** getItemActiveIndicatorMarginHorizontal()I */
    public static int getItemActiveIndicatorMarginHorizontal(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.navigation.NavigationBarMenuView) self).itemActiveIndicatorMarginHorizontal;
        return i0;
    }

    /** getItemActiveIndicatorShapeAppearance()Lcom/google/android/material/shape/ShapeAppearanceModel; */
    public static Object getItemActiveIndicatorShapeAppearance(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.navigation.NavigationBarMenuView) self).itemActiveIndicatorShapeAppearance;
        return o0;
    }

    /** getItemActiveIndicatorWidth()I */
    public static int getItemActiveIndicatorWidth(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.navigation.NavigationBarMenuView) self).itemActiveIndicatorWidth;
        return i0;
    }

    /** getItemBackground()Landroid/graphics/drawable/Drawable; */
    public static Object getItemBackground(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.navigation.NavigationBarMenuView) self).buttons;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    i1 = java.lang.reflect.Array.getLength(o0);
                    if (i1 <= 0) { block = 3; continue; }
                case 2:
                    i1 = 0;
                    o1 = null;
                    o0 = ((Object[]) o0)[i1];
                    o0 = ((api.android.view.View) o0).getBackground();
                    return o0;
                case 3:
                    o0 = ((api.com.google.android.material.navigation.NavigationBarMenuView) self).itemBackground;
                    return o0;
            }
        }
    }

    /** getItemBackgroundRes()I */
    public static int getItemBackgroundRes(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.navigation.NavigationBarMenuView) self).itemBackgroundRes;
        return i0;
    }

    /** getItemIconSize()I */
    public static int getItemIconSize(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.navigation.NavigationBarMenuView) self).itemIconSize;
        return i0;
    }

    /** getItemPaddingBottom()I */
    public static int getItemPaddingBottom(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.navigation.NavigationBarMenuView) self).itemPaddingBottom;
        return i0;
    }

    /** getItemPaddingTop()I */
    public static int getItemPaddingTop(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.navigation.NavigationBarMenuView) self).itemPaddingTop;
        return i0;
    }

    /** getItemRippleColor()Landroid/content/res/ColorStateList; */
    public static Object getItemRippleColor(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.navigation.NavigationBarMenuView) self).itemRippleColor;
        return o0;
    }

    /** getItemTextAppearanceActive()I */
    public static int getItemTextAppearanceActive(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.navigation.NavigationBarMenuView) self).itemTextAppearanceActive;
        return i0;
    }

    /** getItemTextAppearanceInactive()I */
    public static int getItemTextAppearanceInactive(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.navigation.NavigationBarMenuView) self).itemTextAppearanceInactive;
        return i0;
    }

    /** getItemTextColor()Landroid/content/res/ColorStateList; */
    public static Object getItemTextColor(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.navigation.NavigationBarMenuView) self).itemTextColorFromUser;
        return o0;
    }

    /** getLabelVisibilityMode()I */
    public static int getLabelVisibilityMode(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.navigation.NavigationBarMenuView) self).labelVisibilityMode;
        return i0;
    }

    /** getMenu()Landroidx/appcompat/view/menu/MenuBuilder; */
    public static Object getMenu(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.navigation.NavigationBarMenuView) self).menu;
        return o0;
    }

    /** getOrCreateBadge(I)Lcom/google/android/material/badge/BadgeDrawable; */
    public static Object getOrCreateBadge(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.google.android.material.navigation.NavigationBarMenuView) self).validateMenuItemId(arg1);
                    o0 = ((api.com.google.android.material.navigation.NavigationBarMenuView) self).badgeDrawables;
                    o0 = ((api.android.util.SparseArray) o0).get(arg1);
                    o0 = bridge.Runtime.cast(o0, api.com.google.android.material.badge.BadgeDrawable.class);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.android.view.View) self).getContext();
                    o0 = api.com.google.android.material.badge.BadgeDrawable.create(o0);
                    o1 = ((api.com.google.android.material.navigation.NavigationBarMenuView) self).badgeDrawables;
                    ((api.android.util.SparseArray) o1).put(arg1, o0);
                case 2:
                    oA1 = ((api.com.google.android.material.navigation.NavigationBarMenuView) self).findItemView(arg1);
                    if (oA1 == null) { block = 4; continue; }
                case 3:
                    ((api.com.google.android.material.navigation.NavigationBarItemView) oA1).setBadge(o0);
                case 4:
                    return o0;
            }
        }
    }

    /** getSelectedItemId()I */
    public static int getSelectedItemId(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.navigation.NavigationBarMenuView) self).selectedItemId;
        return i0;
    }

    /** getSelectedItemPosition()I */
    public static int getSelectedItemPosition(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.navigation.NavigationBarMenuView) self).selectedItemPosition;
        return i0;
    }

    /** getWindowAnimations()I */
    public static int getWindowAnimations(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }

    /** initialize(Landroidx/appcompat/view/menu/MenuBuilder;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.com.google.android.material.navigation.NavigationBarMenuView) self).menu = arg1;
        return;
    }

    /** isItemActiveIndicatorResizeable()Z */
    public static int isItemActiveIndicatorResizeable(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.navigation.NavigationBarMenuView) self).itemActiveIndicatorResizeable;
        return i0;
    }

    /** isShifting(II)Z */
    public static int isShifting(Object self, int arg1, int arg2) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = -1;
                    i1 = 0;
                    o1 = null;
                    i2 = 1;
                    if (arg1 != i0) { block = 3; continue; }
                case 1:
                    arg1 = 3;
                    if (arg2 <= arg1) { block = 5; continue; }
                case 2:
                    i1 = i2;
                    block = 5; continue;
                case 3:
                    if (arg1 != 0) { block = 5; continue; }
                case 4:
                    block = 2; continue;
                case 5:
                    return i1;
            }
        }
    }

    /** onInitializeAccessibilityNodeInfo(Landroid/view/accessibility/AccessibilityNodeInfo;)V */
    public static void onInitializeAccessibilityNodeInfo(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        ((api.android.view.View) self).$parent$onInitializeAccessibilityNodeInfo(arg1);
        arg1 = api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat.wrap(arg1);
        o0 = ((api.com.google.android.material.navigation.NavigationBarMenuView) self).menu;
        o0 = ((api.androidx.appcompat.view.menu.MenuBuilder) o0).getVisibleItems();
        i0 = ((api.java.util.ArrayList) o0).size();
        i1 = 0;
        o1 = null;
        i2 = 1;
        o0 = api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat$CollectionInfoCompat.obtain(i2, i0, i1, i2);
        ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) arg1).setCollectionInfo(o0);
        return;
    }

    /** removeBadge(I)V */
    public static void removeBadge(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.google.android.material.navigation.NavigationBarMenuView) self).validateMenuItemId(arg1);
                    o0 = ((api.com.google.android.material.navigation.NavigationBarMenuView) self).badgeDrawables;
                    o0 = ((api.android.util.SparseArray) o0).get(arg1);
                    o0 = bridge.Runtime.cast(o0, api.com.google.android.material.badge.BadgeDrawable.class);
                    o1 = ((api.com.google.android.material.navigation.NavigationBarMenuView) self).findItemView(arg1);
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.navigation.NavigationBarItemView) o1).removeBadge();
                case 2:
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    o0 = ((api.com.google.android.material.navigation.NavigationBarMenuView) self).badgeDrawables;
                    ((api.android.util.SparseArray) o0).remove(arg1);
                case 4:
                    return;
            }
        }
    }

    /** restoreBadgeDrawables(Landroid/util/SparseArray;)V */
    public static void restoreBadgeDrawables(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    i1 = i0;
                case 1:
                    i2 = ((api.android.util.SparseArray) arg1).size();
                    if (i1 >= i2) { block = 5; continue; }
                case 2:
                    i2 = ((api.android.util.SparseArray) arg1).keyAt(i1);
                    o3 = ((api.com.google.android.material.navigation.NavigationBarMenuView) self).badgeDrawables;
                    i3 = ((api.android.util.SparseArray) o3).indexOfKey(i2);
                    if (i3 >= 0) { block = 4; continue; }
                case 3:
                    o3 = ((api.com.google.android.material.navigation.NavigationBarMenuView) self).badgeDrawables;
                    o4 = ((api.android.util.SparseArray) arg1).get(i2);
                    o4 = bridge.Runtime.cast(o4, api.com.google.android.material.badge.BadgeDrawable.class);
                    ((api.android.util.SparseArray) o3).append(i2, o4);
                case 4:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 5:
                    arg1 = ((api.com.google.android.material.navigation.NavigationBarMenuView) self).buttons;
                    if (arg1 == null) { block = 9; continue; }
                case 6:
                    i1 = java.lang.reflect.Array.getLength(arg1);
                case 7:
                    if (i0 >= i1) { block = 9; continue; }
                case 8:
                    o2 = ((Object[]) arg1)[i0];
                    o3 = ((api.com.google.android.material.navigation.NavigationBarMenuView) self).badgeDrawables;
                    i4 = ((api.android.view.View) o2).getId();
                    o3 = ((api.android.util.SparseArray) o3).get(i4);
                    o3 = bridge.Runtime.cast(o3, api.com.google.android.material.badge.BadgeDrawable.class);
                    ((api.com.google.android.material.navigation.NavigationBarItemView) o2).setBadge(o3);
                    i0 = i0 + 1;
                    block = 7; continue;
                case 9:
                    return;
            }
        }
    }

    /** setIconTintList(Landroid/content/res/ColorStateList;)V */
    public static void setIconTintList(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.google.android.material.navigation.NavigationBarMenuView) self).itemIconTint = arg1;
                    o0 = ((api.com.google.android.material.navigation.NavigationBarMenuView) self).buttons;
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    i1 = java.lang.reflect.Array.getLength(o0);
                    i2 = 0;
                    o2 = null;
                case 2:
                    if (i2 >= i1) { block = 4; continue; }
                case 3:
                    o3 = ((Object[]) o0)[i2];
                    ((api.com.google.android.material.navigation.NavigationBarItemView) o3).setIconTintList(arg1);
                    i2 = i2 + 1;
                    block = 2; continue;
                case 4:
                    return;
            }
        }
    }

    /** setItemActiveIndicatorColor(Landroid/content/res/ColorStateList;)V */
    public static void setItemActiveIndicatorColor(Object self, Object arg1) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.google.android.material.navigation.NavigationBarMenuView) self).itemActiveIndicatorColor = arg1;
                    arg1 = ((api.com.google.android.material.navigation.NavigationBarMenuView) self).buttons;
                    if (arg1 == null) { block = 4; continue; }
                case 1:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    i1 = 0;
                    o1 = null;
                case 2:
                    if (i1 >= i0) { block = 4; continue; }
                case 3:
                    o2 = ((Object[]) arg1)[i1];
                    o3 = ((api.com.google.android.material.navigation.NavigationBarMenuView) self).createItemActiveIndicatorDrawable();
                    ((api.com.google.android.material.navigation.NavigationBarItemView) o2).setActiveIndicatorDrawable(o3);
                    i1 = i1 + 1;
                    block = 2; continue;
                case 4:
                    return;
            }
        }
    }

    /** setItemActiveIndicatorEnabled(Z)V */
    public static void setItemActiveIndicatorEnabled(Object self, int arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.google.android.material.navigation.NavigationBarMenuView) self).itemActiveIndicatorEnabled = arg1;
                    o0 = ((api.com.google.android.material.navigation.NavigationBarMenuView) self).buttons;
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    i1 = java.lang.reflect.Array.getLength(o0);
                    i2 = 0;
                    o2 = null;
                case 2:
                    if (i2 >= i1) { block = 4; continue; }
                case 3:
                    o3 = ((Object[]) o0)[i2];
                    ((api.com.google.android.material.navigation.NavigationBarItemView) o3).setActiveIndicatorEnabled(arg1);
                    i2 = i2 + 1;
                    block = 2; continue;
                case 4:
                    return;
            }
        }
    }

    /** setItemActiveIndicatorHeight(I)V */
    public static void setItemActiveIndicatorHeight(Object self, int arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.google.android.material.navigation.NavigationBarMenuView) self).itemActiveIndicatorHeight = arg1;
                    o0 = ((api.com.google.android.material.navigation.NavigationBarMenuView) self).buttons;
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    i1 = java.lang.reflect.Array.getLength(o0);
                    i2 = 0;
                    o2 = null;
                case 2:
                    if (i2 >= i1) { block = 4; continue; }
                case 3:
                    o3 = ((Object[]) o0)[i2];
                    ((api.com.google.android.material.navigation.NavigationBarItemView) o3).setActiveIndicatorHeight(arg1);
                    i2 = i2 + 1;
                    block = 2; continue;
                case 4:
                    return;
            }
        }
    }

    /** setItemActiveIndicatorMarginHorizontal(I)V */
    public static void setItemActiveIndicatorMarginHorizontal(Object self, int arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.google.android.material.navigation.NavigationBarMenuView) self).itemActiveIndicatorMarginHorizontal = arg1;
                    o0 = ((api.com.google.android.material.navigation.NavigationBarMenuView) self).buttons;
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    i1 = java.lang.reflect.Array.getLength(o0);
                    i2 = 0;
                    o2 = null;
                case 2:
                    if (i2 >= i1) { block = 4; continue; }
                case 3:
                    o3 = ((Object[]) o0)[i2];
                    ((api.com.google.android.material.navigation.NavigationBarItemView) o3).setActiveIndicatorMarginHorizontal(arg1);
                    i2 = i2 + 1;
                    block = 2; continue;
                case 4:
                    return;
            }
        }
    }

    /** setItemActiveIndicatorResizeable(Z)V */
    public static void setItemActiveIndicatorResizeable(Object self, int arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.google.android.material.navigation.NavigationBarMenuView) self).itemActiveIndicatorResizeable = arg1;
                    o0 = ((api.com.google.android.material.navigation.NavigationBarMenuView) self).buttons;
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    i1 = java.lang.reflect.Array.getLength(o0);
                    i2 = 0;
                    o2 = null;
                case 2:
                    if (i2 >= i1) { block = 4; continue; }
                case 3:
                    o3 = ((Object[]) o0)[i2];
                    ((api.com.google.android.material.navigation.NavigationBarItemView) o3).setActiveIndicatorResizeable(arg1);
                    i2 = i2 + 1;
                    block = 2; continue;
                case 4:
                    return;
            }
        }
    }

    /** setItemActiveIndicatorShapeAppearance(Lcom/google/android/material/shape/ShapeAppearanceModel;)V */
    public static void setItemActiveIndicatorShapeAppearance(Object self, Object arg1) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.google.android.material.navigation.NavigationBarMenuView) self).itemActiveIndicatorShapeAppearance = arg1;
                    arg1 = ((api.com.google.android.material.navigation.NavigationBarMenuView) self).buttons;
                    if (arg1 == null) { block = 4; continue; }
                case 1:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    i1 = 0;
                    o1 = null;
                case 2:
                    if (i1 >= i0) { block = 4; continue; }
                case 3:
                    o2 = ((Object[]) arg1)[i1];
                    o3 = ((api.com.google.android.material.navigation.NavigationBarMenuView) self).createItemActiveIndicatorDrawable();
                    ((api.com.google.android.material.navigation.NavigationBarItemView) o2).setActiveIndicatorDrawable(o3);
                    i1 = i1 + 1;
                    block = 2; continue;
                case 4:
                    return;
            }
        }
    }

    /** setItemActiveIndicatorWidth(I)V */
    public static void setItemActiveIndicatorWidth(Object self, int arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.google.android.material.navigation.NavigationBarMenuView) self).itemActiveIndicatorWidth = arg1;
                    o0 = ((api.com.google.android.material.navigation.NavigationBarMenuView) self).buttons;
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    i1 = java.lang.reflect.Array.getLength(o0);
                    i2 = 0;
                    o2 = null;
                case 2:
                    if (i2 >= i1) { block = 4; continue; }
                case 3:
                    o3 = ((Object[]) o0)[i2];
                    ((api.com.google.android.material.navigation.NavigationBarItemView) o3).setActiveIndicatorWidth(arg1);
                    i2 = i2 + 1;
                    block = 2; continue;
                case 4:
                    return;
            }
        }
    }

    /** setItemBackground(Landroid/graphics/drawable/Drawable;)V */
    public static void setItemBackground(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.google.android.material.navigation.NavigationBarMenuView) self).itemBackground = arg1;
                    o0 = ((api.com.google.android.material.navigation.NavigationBarMenuView) self).buttons;
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    i1 = java.lang.reflect.Array.getLength(o0);
                    i2 = 0;
                    o2 = null;
                case 2:
                    if (i2 >= i1) { block = 4; continue; }
                case 3:
                    o3 = ((Object[]) o0)[i2];
                    ((api.com.google.android.material.navigation.NavigationBarItemView) o3).setItemBackground(arg1);
                    i2 = i2 + 1;
                    block = 2; continue;
                case 4:
                    return;
            }
        }
    }

    /** setItemBackgroundRes(I)V */
    public static void setItemBackgroundRes(Object self, int arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.google.android.material.navigation.NavigationBarMenuView) self).itemBackgroundRes = arg1;
                    o0 = ((api.com.google.android.material.navigation.NavigationBarMenuView) self).buttons;
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    i1 = java.lang.reflect.Array.getLength(o0);
                    i2 = 0;
                    o2 = null;
                case 2:
                    if (i2 >= i1) { block = 4; continue; }
                case 3:
                    o3 = ((Object[]) o0)[i2];
                    ((api.com.google.android.material.navigation.NavigationBarItemView) o3).setItemBackground(arg1);
                    i2 = i2 + 1;
                    block = 2; continue;
                case 4:
                    return;
            }
        }
    }

    /** setItemIconSize(I)V */
    public static void setItemIconSize(Object self, int arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.google.android.material.navigation.NavigationBarMenuView) self).itemIconSize = arg1;
                    o0 = ((api.com.google.android.material.navigation.NavigationBarMenuView) self).buttons;
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    i1 = java.lang.reflect.Array.getLength(o0);
                    i2 = 0;
                    o2 = null;
                case 2:
                    if (i2 >= i1) { block = 4; continue; }
                case 3:
                    o3 = ((Object[]) o0)[i2];
                    ((api.com.google.android.material.navigation.NavigationBarItemView) o3).setIconSize(arg1);
                    i2 = i2 + 1;
                    block = 2; continue;
                case 4:
                    return;
            }
        }
    }

    /** setItemOnTouchListener(ILandroid/view/View$OnTouchListener;)V */
    public static void setItemOnTouchListener(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.navigation.NavigationBarMenuView) self).onTouchListeners;
                    ((api.android.util.SparseArray) o0).remove(arg1);
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.google.android.material.navigation.NavigationBarMenuView) self).onTouchListeners;
                    ((api.android.util.SparseArray) o0).put(arg1, arg2);
                case 3:
                    o0 = ((api.com.google.android.material.navigation.NavigationBarMenuView) self).buttons;
                    if (o0 == null) { block = 9; continue; }
                case 4:
                    i1 = java.lang.reflect.Array.getLength(o0);
                    i2 = 0;
                    o2 = null;
                case 5:
                    if (i2 >= i1) { block = 9; continue; }
                case 6:
                    o3 = ((Object[]) o0)[i2];
                    o4 = ((api.com.google.android.material.navigation.NavigationBarItemView) o3).getItemData();
                    i4 = ((api.androidx.appcompat.view.menu.MenuItemImpl) o4).getItemId();
                    if (i4 != arg1) { block = 8; continue; }
                case 7:
                    ((api.android.view.View) o3).setOnTouchListener(arg2);
                case 8:
                    i2 = i2 + 1;
                    block = 5; continue;
                case 9:
                    return;
            }
        }
    }

    /** setItemPaddingBottom(I)V */
    public static void setItemPaddingBottom(Object self, int arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.google.android.material.navigation.NavigationBarMenuView) self).itemPaddingBottom = arg1;
                    o0 = ((api.com.google.android.material.navigation.NavigationBarMenuView) self).buttons;
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    i1 = java.lang.reflect.Array.getLength(o0);
                    i2 = 0;
                    o2 = null;
                case 2:
                    if (i2 >= i1) { block = 4; continue; }
                case 3:
                    o3 = ((Object[]) o0)[i2];
                    ((api.com.google.android.material.navigation.NavigationBarItemView) o3).setItemPaddingBottom(arg1);
                    i2 = i2 + 1;
                    block = 2; continue;
                case 4:
                    return;
            }
        }
    }

    /** setItemPaddingTop(I)V */
    public static void setItemPaddingTop(Object self, int arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.google.android.material.navigation.NavigationBarMenuView) self).itemPaddingTop = arg1;
                    o0 = ((api.com.google.android.material.navigation.NavigationBarMenuView) self).buttons;
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    i1 = java.lang.reflect.Array.getLength(o0);
                    i2 = 0;
                    o2 = null;
                case 2:
                    if (i2 >= i1) { block = 4; continue; }
                case 3:
                    o3 = ((Object[]) o0)[i2];
                    ((api.com.google.android.material.navigation.NavigationBarItemView) o3).setItemPaddingTop(arg1);
                    i2 = i2 + 1;
                    block = 2; continue;
                case 4:
                    return;
            }
        }
    }

    /** setItemRippleColor(Landroid/content/res/ColorStateList;)V */
    public static void setItemRippleColor(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.google.android.material.navigation.NavigationBarMenuView) self).itemRippleColor = arg1;
                    o0 = ((api.com.google.android.material.navigation.NavigationBarMenuView) self).buttons;
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    i1 = java.lang.reflect.Array.getLength(o0);
                    i2 = 0;
                    o2 = null;
                case 2:
                    if (i2 >= i1) { block = 4; continue; }
                case 3:
                    o3 = ((Object[]) o0)[i2];
                    ((api.com.google.android.material.navigation.NavigationBarItemView) o3).setItemRippleColor(arg1);
                    i2 = i2 + 1;
                    block = 2; continue;
                case 4:
                    return;
            }
        }
    }

    /** setItemTextAppearanceActive(I)V */
    public static void setItemTextAppearanceActive(Object self, int arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.google.android.material.navigation.NavigationBarMenuView) self).itemTextAppearanceActive = arg1;
                    o0 = ((api.com.google.android.material.navigation.NavigationBarMenuView) self).buttons;
                    if (o0 == null) { block = 6; continue; }
                case 1:
                    i1 = java.lang.reflect.Array.getLength(o0);
                    i2 = 0;
                    o2 = null;
                case 2:
                    if (i2 >= i1) { block = 6; continue; }
                case 3:
                    o3 = ((Object[]) o0)[i2];
                    ((api.com.google.android.material.navigation.NavigationBarItemView) o3).setTextAppearanceActive(arg1);
                    o4 = ((api.com.google.android.material.navigation.NavigationBarMenuView) self).itemTextColorFromUser;
                    if (o4 == null) { block = 5; continue; }
                case 4:
                    ((api.com.google.android.material.navigation.NavigationBarItemView) o3).setTextColor(o4);
                case 5:
                    i2 = i2 + 1;
                    block = 2; continue;
                case 6:
                    return;
            }
        }
    }

    /** setItemTextAppearanceInactive(I)V */
    public static void setItemTextAppearanceInactive(Object self, int arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.google.android.material.navigation.NavigationBarMenuView) self).itemTextAppearanceInactive = arg1;
                    o0 = ((api.com.google.android.material.navigation.NavigationBarMenuView) self).buttons;
                    if (o0 == null) { block = 6; continue; }
                case 1:
                    i1 = java.lang.reflect.Array.getLength(o0);
                    i2 = 0;
                    o2 = null;
                case 2:
                    if (i2 >= i1) { block = 6; continue; }
                case 3:
                    o3 = ((Object[]) o0)[i2];
                    ((api.com.google.android.material.navigation.NavigationBarItemView) o3).setTextAppearanceInactive(arg1);
                    o4 = ((api.com.google.android.material.navigation.NavigationBarMenuView) self).itemTextColorFromUser;
                    if (o4 == null) { block = 5; continue; }
                case 4:
                    ((api.com.google.android.material.navigation.NavigationBarItemView) o3).setTextColor(o4);
                case 5:
                    i2 = i2 + 1;
                    block = 2; continue;
                case 6:
                    return;
            }
        }
    }

    /** setItemTextColor(Landroid/content/res/ColorStateList;)V */
    public static void setItemTextColor(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.google.android.material.navigation.NavigationBarMenuView) self).itemTextColorFromUser = arg1;
                    o0 = ((api.com.google.android.material.navigation.NavigationBarMenuView) self).buttons;
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    i1 = java.lang.reflect.Array.getLength(o0);
                    i2 = 0;
                    o2 = null;
                case 2:
                    if (i2 >= i1) { block = 4; continue; }
                case 3:
                    o3 = ((Object[]) o0)[i2];
                    ((api.com.google.android.material.navigation.NavigationBarItemView) o3).setTextColor(arg1);
                    i2 = i2 + 1;
                    block = 2; continue;
                case 4:
                    return;
            }
        }
    }

    /** setLabelVisibilityMode(I)V */
    public static void setLabelVisibilityMode(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.navigation.NavigationBarMenuView) self).labelVisibilityMode = arg1;
        return;
    }

    /** setPresenter(Lcom/google/android/material/navigation/NavigationBarPresenter;)V */
    public static void setPresenter(Object self, Object arg1) throws Throwable {
        ((api.com.google.android.material.navigation.NavigationBarMenuView) self).presenter = arg1;
        return;
    }

    /** tryRestoreSelectedItemId(I)V */
    public static void tryRestoreSelectedItemId(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.navigation.NavigationBarMenuView) self).menu;
                    i0 = ((api.androidx.appcompat.view.menu.MenuBuilder) o0).size();
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 5; continue; }
                case 2:
                    o2 = ((api.com.google.android.material.navigation.NavigationBarMenuView) self).menu;
                    o2 = ((api.androidx.appcompat.view.menu.MenuBuilder) o2).getItem(i1);
                    i3 = ((api.android.view.MenuItem) o2).getItemId();
                    if (arg1 != i3) { block = 4; continue; }
                case 3:
                    ((api.com.google.android.material.navigation.NavigationBarMenuView) self).selectedItemId = arg1;
                    ((api.com.google.android.material.navigation.NavigationBarMenuView) self).selectedItemPosition = i1;
                    arg1 = 1;
                    ((api.android.view.MenuItem) o2).setChecked(arg1);
                    block = 5; continue;
                case 4:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 5:
                    return;
            }
        }
    }

    /** updateMenuView()V */
    public static void updateMenuView(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.navigation.NavigationBarMenuView) self).menu;
                    if (o0 == null) { block = 16; continue; }
                case 1:
                    o1 = ((api.com.google.android.material.navigation.NavigationBarMenuView) self).buttons;
                    if (o1 != null) { block = 3; continue; }
                case 2:
                    block = 16; continue;
                case 3:
                    i0 = ((api.androidx.appcompat.view.menu.MenuBuilder) o0).size();
                    o1 = ((api.com.google.android.material.navigation.NavigationBarMenuView) self).buttons;
                    i1 = java.lang.reflect.Array.getLength(o1);
                    if (i0 == i1) { block = 5; continue; }
                case 4:
                    ((api.com.google.android.material.navigation.NavigationBarMenuView) self).buildMenuView();
                    return;
                case 5:
                    i1 = ((api.com.google.android.material.navigation.NavigationBarMenuView) self).selectedItemId;
                    i2 = 0;
                    o2 = null;
                    i3 = i2;
                case 6:
                    if (i3 >= i0) { block = 10; continue; }
                case 7:
                    o4 = ((api.com.google.android.material.navigation.NavigationBarMenuView) self).menu;
                    o4 = ((api.androidx.appcompat.view.menu.MenuBuilder) o4).getItem(i3);
                    i5 = ((api.android.view.MenuItem) o4).isChecked();
                    if (i5 == 0) { block = 9; continue; }
                case 8:
                    i4 = ((api.android.view.MenuItem) o4).getItemId();
                    ((api.com.google.android.material.navigation.NavigationBarMenuView) self).selectedItemId = i4;
                    ((api.com.google.android.material.navigation.NavigationBarMenuView) self).selectedItemPosition = i3;
                case 9:
                    i3 = i3 + 1;
                    block = 6; continue;
                case 10:
                    i3 = ((api.com.google.android.material.navigation.NavigationBarMenuView) self).selectedItemId;
                    if (i1 == i3) { block = 13; continue; }
                case 11:
                    o1 = ((api.com.google.android.material.navigation.NavigationBarMenuView) self).set;
                    if (o1 == null) { block = 13; continue; }
                case 12:
                    api.androidx.transition.TransitionManager.beginDelayedTransition(self, o1);
                case 13:
                    i1 = ((api.com.google.android.material.navigation.NavigationBarMenuView) self).labelVisibilityMode;
                    o3 = ((api.com.google.android.material.navigation.NavigationBarMenuView) self).menu;
                    o3 = ((api.androidx.appcompat.view.menu.MenuBuilder) o3).getVisibleItems();
                    i3 = ((api.java.util.ArrayList) o3).size();
                    i1 = ((api.com.google.android.material.navigation.NavigationBarMenuView) self).isShifting(i1, i3);
                    i3 = i2;
                case 14:
                    if (i3 >= i0) { block = 16; continue; }
                case 15:
                    o4 = ((api.com.google.android.material.navigation.NavigationBarMenuView) self).presenter;
                    i5 = 1;
                    ((api.com.google.android.material.navigation.NavigationBarPresenter) o4).setUpdateSuspended(i5);
                    o4 = ((api.com.google.android.material.navigation.NavigationBarMenuView) self).buttons;
                    o4 = ((Object[]) o4)[i3];
                    i5 = ((api.com.google.android.material.navigation.NavigationBarMenuView) self).labelVisibilityMode;
                    ((api.com.google.android.material.navigation.NavigationBarItemView) o4).setLabelVisibilityMode(i5);
                    o4 = ((api.com.google.android.material.navigation.NavigationBarMenuView) self).buttons;
                    o4 = ((Object[]) o4)[i3];
                    ((api.com.google.android.material.navigation.NavigationBarItemView) o4).setShifting(i1);
                    o4 = ((api.com.google.android.material.navigation.NavigationBarMenuView) self).buttons;
                    o4 = ((Object[]) o4)[i3];
                    o5 = ((api.com.google.android.material.navigation.NavigationBarMenuView) self).menu;
                    o5 = ((api.androidx.appcompat.view.menu.MenuBuilder) o5).getItem(i3);
                    o5 = bridge.Runtime.cast(o5, api.androidx.appcompat.view.menu.MenuItemImpl.class);
                    ((api.com.google.android.material.navigation.NavigationBarItemView) o4).initialize(o5, i2);
                    o4 = ((api.com.google.android.material.navigation.NavigationBarMenuView) self).presenter;
                    ((api.com.google.android.material.navigation.NavigationBarPresenter) o4).setUpdateSuspended(i2);
                    i3 = i3 + 1;
                    block = 14; continue;
                case 16:
                    return;
            }
        }
    }
}
