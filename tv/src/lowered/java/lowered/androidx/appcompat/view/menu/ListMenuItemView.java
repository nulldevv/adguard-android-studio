package lowered.androidx.appcompat.view.menu;

/** ListMenuItemView.java (androidx.appcompat.view.menu.ListMenuItemView) */
public final class ListMenuItemView {
    public static final String TAG = "ListMenuItemView";
    /** Landroid/graphics/drawable/Drawable; */
    public Object mBackground;
    /** Landroid/widget/CheckBox; */
    public Object mCheckBox;
    /** Landroid/widget/LinearLayout; */
    public Object mContent;
    public boolean mForceShowIcon;
    /** Landroid/widget/ImageView; */
    public Object mGroupDivider;
    public boolean mHasListDivider;
    /** Landroid/widget/ImageView; */
    public Object mIconView;
    /** Landroid/view/LayoutInflater; */
    public Object mInflater;
    /** Landroidx/appcompat/view/menu/MenuItemImpl; */
    public Object mItemData;
    public boolean mPreserveIconSpacing;
    /** Landroid/widget/RadioButton; */
    public Object mRadioButton;
    /** Landroid/widget/TextView; */
    public Object mShortcutView;
    /** Landroid/graphics/drawable/Drawable; */
    public Object mSubMenuArrow;
    /** Landroid/widget/ImageView; */
    public Object mSubMenuArrowView;
    public int mTextAppearance;
    /** Landroid/content/Context; */
    public Object mTextAppearanceContext;
    /** Landroid/widget/TextView; */
    public Object mTitleView;

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int i0 = 0;
        i0 = api.androidx.appcompat.R$attr.listMenuViewStyle;
        ((api.androidx.appcompat.view.menu.ListMenuItemView) self).$init(arg1, arg2, i0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA3 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        ((api.android.widget.LinearLayout) self).$init(arg1, arg2);
        o0 = ((api.android.view.View) self).getContext();
        o1 = api.androidx.appcompat.R$styleable.MenuView;
        i2 = 0;
        o2 = null;
        arg2 = api.androidx.appcompat.widget.TintTypedArray.obtainStyledAttributes(o0, arg2, o1, arg3, i2);
        arg3 = api.androidx.appcompat.R$styleable.MenuView_android_itemBackground;
        oA3 = ((api.androidx.appcompat.widget.TintTypedArray) arg2).getDrawable(arg3);
        ((api.androidx.appcompat.view.menu.ListMenuItemView) self).mBackground = oA3;
        arg3 = api.androidx.appcompat.R$styleable.MenuView_android_itemTextAppearance;
        i0 = -1;
        arg3 = ((api.androidx.appcompat.widget.TintTypedArray) arg2).getResourceId(arg3, i0);
        ((api.androidx.appcompat.view.menu.ListMenuItemView) self).mTextAppearance = arg3;
        arg3 = api.androidx.appcompat.R$styleable.MenuView_preserveIconSpacing;
        arg3 = ((api.androidx.appcompat.widget.TintTypedArray) arg2).getBoolean(arg3, i2);
        ((api.androidx.appcompat.view.menu.ListMenuItemView) self).mPreserveIconSpacing = arg3;
        ((api.androidx.appcompat.view.menu.ListMenuItemView) self).mTextAppearanceContext = arg1;
        arg3 = api.androidx.appcompat.R$styleable.MenuView_subMenuArrow;
        oA3 = ((api.androidx.appcompat.widget.TintTypedArray) arg2).getDrawable(arg3);
        ((api.androidx.appcompat.view.menu.ListMenuItemView) self).mSubMenuArrow = oA3;
        arg1 = ((api.android.content.Context) arg1).getTheme();
        arg3 = 0x1010129;
        oA3 = new int[] {arg3};
        i0 = api.androidx.appcompat.R$attr.dropDownListViewStyle;
        i1 = 0;
        o1 = null;
        arg1 = ((api.android.content.res.Resources$Theme) arg1).obtainStyledAttributes(o1, oA3, i0, i2);
        arg3 = ((api.android.content.res.TypedArray) arg1).hasValue(i2);
        ((api.androidx.appcompat.view.menu.ListMenuItemView) self).mHasListDivider = arg3;
        ((api.androidx.appcompat.widget.TintTypedArray) arg2).recycle();
        ((api.android.content.res.TypedArray) arg1).recycle();
        return;
    }

    /** addContentView(Landroid/view/View;)V */
    public static void addContentView(Object self, Object arg1) throws Throwable {
        int i0 = 0;
        i0 = -1;
        ((api.androidx.appcompat.view.menu.ListMenuItemView) self).addContentView(arg1, i0);
        return;
    }

    /** addContentView(Landroid/view/View;I)V */
    public static void addContentView$2(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.view.menu.ListMenuItemView) self).mContent;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.android.view.ViewGroup) o0).addView(arg1, arg2);
                    block = 3; continue;
                case 2:
                    ((api.android.view.ViewGroup) self).addView(arg1, arg2);
                case 3:
                    return;
            }
        }
    }

    /** getInflater()Landroid/view/LayoutInflater; */
    public static Object getInflater(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.view.menu.ListMenuItemView) self).mInflater;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.android.view.View) self).getContext();
                    o0 = api.android.view.LayoutInflater.from(o0);
                    ((api.androidx.appcompat.view.menu.ListMenuItemView) self).mInflater = o0;
                case 2:
                    o0 = ((api.androidx.appcompat.view.menu.ListMenuItemView) self).mInflater;
                    return o0;
            }
        }
    }

    /** insertCheckBox()V */
    public static void insertCheckBox(Object self) throws Throwable {
        Object o0 = null, o2 = null;
        int i1 = 0, i2 = 0;
        o0 = ((api.androidx.appcompat.view.menu.ListMenuItemView) self).getInflater();
        i1 = api.androidx.appcompat.R$layout.abc_list_menu_item_checkbox;
        i2 = 0;
        o2 = null;
        o0 = ((api.android.view.LayoutInflater) o0).inflate(i1, self, i2);
        o0 = bridge.Runtime.cast(o0, api.android.widget.CheckBox.class);
        ((api.androidx.appcompat.view.menu.ListMenuItemView) self).mCheckBox = o0;
        ((api.androidx.appcompat.view.menu.ListMenuItemView) self).addContentView(o0);
        return;
    }

    /** insertIconView()V */
    public static void insertIconView(Object self) throws Throwable {
        Object o0 = null, o2 = null;
        int i1 = 0, i2 = 0;
        o0 = ((api.androidx.appcompat.view.menu.ListMenuItemView) self).getInflater();
        i1 = api.androidx.appcompat.R$layout.abc_list_menu_item_icon;
        i2 = 0;
        o2 = null;
        o0 = ((api.android.view.LayoutInflater) o0).inflate(i1, self, i2);
        o0 = bridge.Runtime.cast(o0, api.android.widget.ImageView.class);
        ((api.androidx.appcompat.view.menu.ListMenuItemView) self).mIconView = o0;
        ((api.androidx.appcompat.view.menu.ListMenuItemView) self).addContentView(o0, i2);
        return;
    }

    /** insertRadioButton()V */
    public static void insertRadioButton(Object self) throws Throwable {
        Object o0 = null, o2 = null;
        int i1 = 0, i2 = 0;
        o0 = ((api.androidx.appcompat.view.menu.ListMenuItemView) self).getInflater();
        i1 = api.androidx.appcompat.R$layout.abc_list_menu_item_radio;
        i2 = 0;
        o2 = null;
        o0 = ((api.android.view.LayoutInflater) o0).inflate(i1, self, i2);
        o0 = bridge.Runtime.cast(o0, api.android.widget.RadioButton.class);
        ((api.androidx.appcompat.view.menu.ListMenuItemView) self).mRadioButton = o0;
        ((api.androidx.appcompat.view.menu.ListMenuItemView) self).addContentView(o0);
        return;
    }

    /** setSubMenuArrowVisible(Z)V */
    public static void setSubMenuArrowVisible(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.view.menu.ListMenuItemView) self).mSubMenuArrowView;
                    if (o0 == null) { block = 5; continue; }
                case 1:
                    if (arg1 == 0) { block = 3; continue; }
                case 2:
                    arg1 = 0;
                    oA1 = null;
                    block = 4; continue;
                case 3:
                    arg1 = 8;
                case 4:
                    ((api.android.widget.ImageView) o0).setVisibility(arg1);
                case 5:
                    return;
            }
        }
    }

    /** adjustListItemSelectionBounds(Landroid/graphics/Rect;)V */
    public static void adjustListItemSelectionBounds(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.view.menu.ListMenuItemView) self).mGroupDivider;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    i0 = ((api.android.view.View) o0).getVisibility();
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.androidx.appcompat.view.menu.ListMenuItemView) self).mGroupDivider;
                    o0 = ((api.android.view.View) o0).getLayoutParams();
                    o0 = bridge.Runtime.cast(o0, api.android.widget.LinearLayout$LayoutParams.class);
                    i1 = ((api.android.graphics.Rect) arg1).top;
                    o2 = ((api.androidx.appcompat.view.menu.ListMenuItemView) self).mGroupDivider;
                    i2 = ((api.android.view.View) o2).getHeight();
                    i3 = ((api.android.widget.LinearLayout$LayoutParams) o0).topMargin;
                    i2 = i2 + i3;
                    i0 = ((api.android.widget.LinearLayout$LayoutParams) o0).bottomMargin;
                    i2 = i2 + i0;
                    i1 = i1 + i2;
                    ((api.android.graphics.Rect) arg1).top = i1;
                case 3:
                    return;
            }
        }
    }

    /** getItemData()Landroidx/appcompat/view/menu/MenuItemImpl; */
    public static Object getItemData(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.view.menu.ListMenuItemView) self).mItemData;
        return o0;
    }

    /** initialize(Landroidx/appcompat/view/menu/MenuItemImpl;I)V */
    public static void initialize$3(Object self, Object arg1, int arg2) throws Throwable {
        Object oA2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.appcompat.view.menu.ListMenuItemView) self).mItemData = arg1;
                    arg2 = ((api.androidx.appcompat.view.menu.MenuItemImpl) arg1).isVisible();
                    if (arg2 == 0) { block = 2; continue; }
                case 1:
                    arg2 = 0;
                    oA2 = null;
                    block = 3; continue;
                case 2:
                    arg2 = 8;
                case 3:
                    ((api.android.view.View) self).setVisibility(arg2);
                    oA2 = ((api.androidx.appcompat.view.menu.MenuItemImpl) arg1).getTitleForItemView(self);
                    ((api.androidx.appcompat.view.menu.ListMenuItemView) self).setTitle(oA2);
                    arg2 = ((api.androidx.appcompat.view.menu.MenuItemImpl) arg1).isCheckable();
                    ((api.androidx.appcompat.view.menu.ListMenuItemView) self).setCheckable(arg2);
                    arg2 = ((api.androidx.appcompat.view.menu.MenuItemImpl) arg1).shouldShowShortcut();
                    i0 = ((api.androidx.appcompat.view.menu.MenuItemImpl) arg1).getShortcut();
                    ((api.androidx.appcompat.view.menu.ListMenuItemView) self).setShortcut(arg2, i0);
                    oA2 = ((api.androidx.appcompat.view.menu.MenuItemImpl) arg1).getIcon();
                    ((api.androidx.appcompat.view.menu.ListMenuItemView) self).setIcon(oA2);
                    arg2 = ((api.androidx.appcompat.view.menu.MenuItemImpl) arg1).isEnabled();
                    ((api.android.view.View) self).setEnabled(arg2);
                    arg2 = ((api.androidx.appcompat.view.menu.MenuItemImpl) arg1).hasSubMenu();
                    ((api.androidx.appcompat.view.menu.ListMenuItemView) self).setSubMenuArrowVisible(arg2);
                    arg1 = ((api.androidx.appcompat.view.menu.MenuItemImpl) arg1).getContentDescription();
                    ((api.android.view.View) self).setContentDescription(arg1);
                    return;
            }
        }
    }

    /** onFinishInflate()V */
    public static void onFinishInflate(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.view.View) self).$parent$onFinishInflate();
                    o0 = ((api.androidx.appcompat.view.menu.ListMenuItemView) self).mBackground;
                    ((api.android.view.View) self).setBackground(o0);
                    i0 = api.androidx.appcompat.R$id.title;
                    o0 = ((api.android.view.View) self).findViewById(i0);
                    o0 = bridge.Runtime.cast(o0, api.android.widget.TextView.class);
                    ((api.androidx.appcompat.view.menu.ListMenuItemView) self).mTitleView = o0;
                    i1 = ((api.androidx.appcompat.view.menu.ListMenuItemView) self).mTextAppearance;
                    i2 = -1;
                    if (i1 == i2) { block = 2; continue; }
                case 1:
                    o2 = ((api.androidx.appcompat.view.menu.ListMenuItemView) self).mTextAppearanceContext;
                    ((api.android.widget.TextView) o0).setTextAppearance(o2, i1);
                case 2:
                    i0 = api.androidx.appcompat.R$id.shortcut;
                    o0 = ((api.android.view.View) self).findViewById(i0);
                    o0 = bridge.Runtime.cast(o0, api.android.widget.TextView.class);
                    ((api.androidx.appcompat.view.menu.ListMenuItemView) self).mShortcutView = o0;
                    i0 = api.androidx.appcompat.R$id.submenuarrow;
                    o0 = ((api.android.view.View) self).findViewById(i0);
                    o0 = bridge.Runtime.cast(o0, api.android.widget.ImageView.class);
                    ((api.androidx.appcompat.view.menu.ListMenuItemView) self).mSubMenuArrowView = o0;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    o1 = ((api.androidx.appcompat.view.menu.ListMenuItemView) self).mSubMenuArrow;
                    ((api.android.widget.ImageView) o0).setImageDrawable(o1);
                case 4:
                    i0 = api.androidx.appcompat.R$id.group_divider;
                    o0 = ((api.android.view.View) self).findViewById(i0);
                    o0 = bridge.Runtime.cast(o0, api.android.widget.ImageView.class);
                    ((api.androidx.appcompat.view.menu.ListMenuItemView) self).mGroupDivider = o0;
                    i0 = api.androidx.appcompat.R$id.content;
                    o0 = ((api.android.view.View) self).findViewById(i0);
                    o0 = bridge.Runtime.cast(o0, api.android.widget.LinearLayout.class);
                    ((api.androidx.appcompat.view.menu.ListMenuItemView) self).mContent = o0;
                    return;
            }
        }
    }

    /** onMeasure(II)V */
    public static void onMeasure(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.view.menu.ListMenuItemView) self).mIconView;
                    if (o0 == null) { block = 5; continue; }
                case 1:
                    i0 = ((api.androidx.appcompat.view.menu.ListMenuItemView) self).mPreserveIconSpacing;
                    if (i0 == 0) { block = 5; continue; }
                case 2:
                    o0 = ((api.android.view.View) self).getLayoutParams();
                    o1 = ((api.androidx.appcompat.view.menu.ListMenuItemView) self).mIconView;
                    o1 = ((api.android.view.View) o1).getLayoutParams();
                    o1 = bridge.Runtime.cast(o1, api.android.widget.LinearLayout$LayoutParams.class);
                    i0 = ((api.android.view.ViewGroup$LayoutParams) o0).height;
                    if (i0 <= 0) { block = 5; continue; }
                case 3:
                    i2 = ((api.android.widget.LinearLayout$LayoutParams) o1).width;
                    if (i2 > 0) { block = 5; continue; }
                case 4:
                    ((api.android.widget.LinearLayout$LayoutParams) o1).width = i0;
                case 5:
                    ((api.android.widget.LinearLayout) self).$parent$onMeasure(arg1, arg2);
                    return;
            }
        }
    }

    /** prefersCondensedTitle()Z */
    public static int prefersCondensedTitle(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }

    /** setCheckable(Z)V */
    public static void setCheckable(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i0 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != 0) { block = 4; continue; }
                case 1:
                    o0 = ((api.androidx.appcompat.view.menu.ListMenuItemView) self).mRadioButton;
                    if (o0 != null) { block = 4; continue; }
                case 2:
                    o0 = ((api.androidx.appcompat.view.menu.ListMenuItemView) self).mCheckBox;
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    o0 = ((api.androidx.appcompat.view.menu.ListMenuItemView) self).mItemData;
                    i0 = ((api.androidx.appcompat.view.menu.MenuItemImpl) o0).isExclusiveCheckable();
                    if (i0 == 0) { block = 8; continue; }
                case 5:
                    o0 = ((api.androidx.appcompat.view.menu.ListMenuItemView) self).mRadioButton;
                    if (o0 != null) { block = 7; continue; }
                case 6:
                    ((api.androidx.appcompat.view.menu.ListMenuItemView) self).insertRadioButton();
                case 7:
                    o0 = ((api.androidx.appcompat.view.menu.ListMenuItemView) self).mRadioButton;
                    o1 = ((api.androidx.appcompat.view.menu.ListMenuItemView) self).mCheckBox;
                    block = 11; continue;
                case 8:
                    o0 = ((api.androidx.appcompat.view.menu.ListMenuItemView) self).mCheckBox;
                    if (o0 != null) { block = 10; continue; }
                case 9:
                    ((api.androidx.appcompat.view.menu.ListMenuItemView) self).insertCheckBox();
                case 10:
                    o0 = ((api.androidx.appcompat.view.menu.ListMenuItemView) self).mCheckBox;
                    o1 = ((api.androidx.appcompat.view.menu.ListMenuItemView) self).mRadioButton;
                case 11:
                    i2 = 8;
                    if (arg1 == 0) { block = 17; continue; }
                case 12:
                    oA1 = ((api.androidx.appcompat.view.menu.ListMenuItemView) self).mItemData;
                    arg1 = ((api.androidx.appcompat.view.menu.MenuItemImpl) oA1).isChecked();
                    ((api.android.widget.CompoundButton) o0).setChecked(arg1);
                    arg1 = ((api.android.view.View) o0).getVisibility();
                    if (arg1 == 0) { block = 14; continue; }
                case 13:
                    arg1 = 0;
                    oA1 = null;
                    ((api.android.view.View) o0).setVisibility(arg1);
                case 14:
                    if (o1 == null) { block = 21; continue; }
                case 15:
                    arg1 = ((api.android.view.View) o1).getVisibility();
                    if (arg1 == i2) { block = 21; continue; }
                case 16:
                    ((api.android.view.View) o1).setVisibility(i2);
                    block = 21; continue;
                case 17:
                    oA1 = ((api.androidx.appcompat.view.menu.ListMenuItemView) self).mCheckBox;
                    if (oA1 == null) { block = 19; continue; }
                case 18:
                    ((api.android.view.View) oA1).setVisibility(i2);
                case 19:
                    oA1 = ((api.androidx.appcompat.view.menu.ListMenuItemView) self).mRadioButton;
                    if (oA1 == null) { block = 21; continue; }
                case 20:
                    ((api.android.view.View) oA1).setVisibility(i2);
                case 21:
                    return;
            }
        }
    }

    /** setChecked(Z)V */
    public static void setChecked(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.view.menu.ListMenuItemView) self).mItemData;
                    i0 = ((api.androidx.appcompat.view.menu.MenuItemImpl) o0).isExclusiveCheckable();
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    o0 = ((api.androidx.appcompat.view.menu.ListMenuItemView) self).mRadioButton;
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    ((api.androidx.appcompat.view.menu.ListMenuItemView) self).insertRadioButton();
                case 3:
                    o0 = ((api.androidx.appcompat.view.menu.ListMenuItemView) self).mRadioButton;
                    block = 7; continue;
                case 4:
                    o0 = ((api.androidx.appcompat.view.menu.ListMenuItemView) self).mCheckBox;
                    if (o0 != null) { block = 6; continue; }
                case 5:
                    ((api.androidx.appcompat.view.menu.ListMenuItemView) self).insertCheckBox();
                case 6:
                    o0 = ((api.androidx.appcompat.view.menu.ListMenuItemView) self).mCheckBox;
                case 7:
                    ((api.android.widget.CompoundButton) o0).setChecked(arg1);
                    return;
            }
        }
    }

    /** setForceShowIcon(Z)V */
    public static void setForceShowIcon(Object self, int arg1) throws Throwable {
        ((api.androidx.appcompat.view.menu.ListMenuItemView) self).mForceShowIcon = arg1;
        ((api.androidx.appcompat.view.menu.ListMenuItemView) self).mPreserveIconSpacing = arg1;
        return;
    }

    /** setGroupDividerEnabled(Z)V */
    public static void setGroupDividerEnabled(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.view.menu.ListMenuItemView) self).mGroupDivider;
                    if (o0 == null) { block = 6; continue; }
                case 1:
                    i1 = ((api.androidx.appcompat.view.menu.ListMenuItemView) self).mHasListDivider;
                    if (i1 != 0) { block = 4; continue; }
                case 2:
                    if (arg1 == 0) { block = 4; continue; }
                case 3:
                    arg1 = 0;
                    oA1 = null;
                    block = 5; continue;
                case 4:
                    arg1 = 8;
                case 5:
                    ((api.android.widget.ImageView) o0).setVisibility(arg1);
                case 6:
                    return;
            }
        }
    }

    /** setIcon(Landroid/graphics/drawable/Drawable;)V */
    public static void setIcon(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.view.menu.ListMenuItemView) self).mItemData;
                    i0 = ((api.androidx.appcompat.view.menu.MenuItemImpl) o0).shouldShowIcon();
                    i1 = 0;
                    o1 = null;
                    if (i0 != 0) { block = 4; continue; }
                case 1:
                    i0 = ((api.androidx.appcompat.view.menu.ListMenuItemView) self).mForceShowIcon;
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    i0 = i1;
                    block = 5; continue;
                case 4:
                    i0 = 1;
                case 5:
                    if (i0 != 0) { block = 8; continue; }
                case 6:
                    i2 = ((api.androidx.appcompat.view.menu.ListMenuItemView) self).mPreserveIconSpacing;
                    if (i2 != 0) { block = 8; continue; }
                case 7:
                    return;
                case 8:
                    o2 = ((api.androidx.appcompat.view.menu.ListMenuItemView) self).mIconView;
                    if (o2 != null) { block = 12; continue; }
                case 9:
                    if (arg1 != null) { block = 12; continue; }
                case 10:
                    i3 = ((api.androidx.appcompat.view.menu.ListMenuItemView) self).mPreserveIconSpacing;
                    if (i3 != 0) { block = 12; continue; }
                case 11:
                    return;
                case 12:
                    if (o2 != null) { block = 14; continue; }
                case 13:
                    ((api.androidx.appcompat.view.menu.ListMenuItemView) self).insertIconView();
                case 14:
                    if (arg1 != null) { block = 18; continue; }
                case 15:
                    i2 = ((api.androidx.appcompat.view.menu.ListMenuItemView) self).mPreserveIconSpacing;
                    if (i2 == 0) { block = 17; continue; }
                case 16:
                    block = 18; continue;
                case 17:
                    arg1 = ((api.androidx.appcompat.view.menu.ListMenuItemView) self).mIconView;
                    i0 = 8;
                    ((api.android.widget.ImageView) arg1).setVisibility(i0);
                    block = 23; continue;
                case 18:
                    o2 = ((api.androidx.appcompat.view.menu.ListMenuItemView) self).mIconView;
                    if (i0 == 0) { block = 20; continue; }
                case 19:
                    block = 21; continue;
                case 20:
                    iA1 = 0;
                    arg1 = null;
                case 21:
                    ((api.android.widget.ImageView) o2).setImageDrawable(arg1);
                    arg1 = ((api.androidx.appcompat.view.menu.ListMenuItemView) self).mIconView;
                    iA1 = ((api.android.view.View) arg1).getVisibility();
                    if (iA1 == 0) { block = 23; continue; }
                case 22:
                    arg1 = ((api.androidx.appcompat.view.menu.ListMenuItemView) self).mIconView;
                    ((api.android.widget.ImageView) arg1).setVisibility(i1);
                case 23:
                    return;
            }
        }
    }

    /** setShortcut(ZC)V */
    public static void setShortcut(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, oA1 = null, oA2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == 0) { block = 3; continue; }
                case 1:
                    oA1 = ((api.androidx.appcompat.view.menu.ListMenuItemView) self).mItemData;
                    arg1 = ((api.androidx.appcompat.view.menu.MenuItemImpl) oA1).shouldShowShortcut();
                    if (arg1 == 0) { block = 3; continue; }
                case 2:
                    arg1 = 0;
                    oA1 = null;
                    block = 4; continue;
                case 3:
                    arg1 = 8;
                case 4:
                    if (arg1 != 0) { block = 6; continue; }
                case 5:
                    oA2 = ((api.androidx.appcompat.view.menu.ListMenuItemView) self).mShortcutView;
                    o0 = ((api.androidx.appcompat.view.menu.ListMenuItemView) self).mItemData;
                    o0 = ((api.androidx.appcompat.view.menu.MenuItemImpl) o0).getShortcutLabel();
                    ((api.android.widget.TextView) oA2).setText(o0);
                case 6:
                    oA2 = ((api.androidx.appcompat.view.menu.ListMenuItemView) self).mShortcutView;
                    arg2 = ((api.android.view.View) oA2).getVisibility();
                    if (arg2 == arg1) { block = 8; continue; }
                case 7:
                    oA2 = ((api.androidx.appcompat.view.menu.ListMenuItemView) self).mShortcutView;
                    ((api.android.view.View) oA2).setVisibility(arg1);
                case 8:
                    return;
            }
        }
    }

    /** setTitle(Ljava/lang/CharSequence;)V */
    public static void setTitle(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 3; continue; }
                case 1:
                    o0 = ((api.androidx.appcompat.view.menu.ListMenuItemView) self).mTitleView;
                    ((api.android.widget.TextView) o0).setText(arg1);
                    arg1 = ((api.androidx.appcompat.view.menu.ListMenuItemView) self).mTitleView;
                    iA1 = ((api.android.view.View) arg1).getVisibility();
                    if (iA1 == 0) { block = 5; continue; }
                case 2:
                    arg1 = ((api.androidx.appcompat.view.menu.ListMenuItemView) self).mTitleView;
                    i0 = 0;
                    o0 = null;
                    ((api.android.view.View) arg1).setVisibility(i0);
                    block = 5; continue;
                case 3:
                    arg1 = ((api.androidx.appcompat.view.menu.ListMenuItemView) self).mTitleView;
                    iA1 = ((api.android.view.View) arg1).getVisibility();
                    i0 = 8;
                    if (iA1 == i0) { block = 5; continue; }
                case 4:
                    arg1 = ((api.androidx.appcompat.view.menu.ListMenuItemView) self).mTitleView;
                    ((api.android.view.View) arg1).setVisibility(i0);
                case 5:
                    return;
            }
        }
    }

    /** showsIcon()Z */
    public static int showsIcon(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.appcompat.view.menu.ListMenuItemView) self).mForceShowIcon;
        return i0;
    }
}
