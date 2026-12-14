package lowered.androidx.appcompat.app;

/** androidx.appcompat.app.WindowDecorActionBar$TabImpl */
public final class WindowDecorActionBar$TabImpl {
    /** Landroidx/appcompat/app/ActionBar$TabListener; */
    public Object mCallback;
    /** Ljava/lang/CharSequence; */
    public Object mContentDesc;
    /** Landroid/view/View; */
    public Object mCustomView;
    /** Landroid/graphics/drawable/Drawable; */
    public Object mIcon;
    public int mPosition;
    /** Ljava/lang/Object; */
    public Object mTag;
    /** Ljava/lang/CharSequence; */
    public Object mText;
    /** Landroidx/appcompat/app/WindowDecorActionBar; */
    public Object this$0;

    /** <init>(Landroidx/appcompat/app/WindowDecorActionBar;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.androidx.appcompat.app.WindowDecorActionBar$TabImpl) self).this$0 = arg1;
        ((api.androidx.appcompat.app.ActionBar$Tab) self).$init();
        iA1 = -1;
        ((api.androidx.appcompat.app.WindowDecorActionBar$TabImpl) self).mPosition = iA1;
        return;
    }

    /** getCallback()Landroidx/appcompat/app/ActionBar$TabListener; */
    public static Object getCallback(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.app.WindowDecorActionBar$TabImpl) self).mCallback;
        return o0;
    }

    /** getContentDescription()Ljava/lang/CharSequence; */
    public static Object getContentDescription(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.app.WindowDecorActionBar$TabImpl) self).mContentDesc;
        return o0;
    }

    /** getCustomView()Landroid/view/View; */
    public static Object getCustomView(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.app.WindowDecorActionBar$TabImpl) self).mCustomView;
        return o0;
    }

    /** getIcon()Landroid/graphics/drawable/Drawable; */
    public static Object getIcon(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.app.WindowDecorActionBar$TabImpl) self).mIcon;
        return o0;
    }

    /** getPosition()I */
    public static int getPosition(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.appcompat.app.WindowDecorActionBar$TabImpl) self).mPosition;
        return i0;
    }

    /** getTag()Ljava/lang/Object; */
    public static Object getTag(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.app.WindowDecorActionBar$TabImpl) self).mTag;
        return o0;
    }

    /** getText()Ljava/lang/CharSequence; */
    public static Object getText(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.app.WindowDecorActionBar$TabImpl) self).mText;
        return o0;
    }

    /** select()V */
    public static void select(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.app.WindowDecorActionBar$TabImpl) self).this$0;
        ((api.androidx.appcompat.app.WindowDecorActionBar) o0).selectTab(self);
        return;
    }

    /** setContentDescription(I)Landroidx/appcompat/app/ActionBar$Tab; */
    public static Object setContentDescription(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.androidx.appcompat.app.WindowDecorActionBar$TabImpl) self).this$0;
        o0 = ((api.androidx.appcompat.app.WindowDecorActionBar) o0).mContext;
        o0 = ((api.android.content.Context) o0).getResources();
        oA1 = ((api.android.content.res.Resources) o0).getText(arg1);
        oA1 = ((api.androidx.appcompat.app.WindowDecorActionBar$TabImpl) self).setContentDescription(oA1);
        return oA1;
    }

    /** setContentDescription(Ljava/lang/CharSequence;)Landroidx/appcompat/app/ActionBar$Tab; */
    public static Object setContentDescription$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.appcompat.app.WindowDecorActionBar$TabImpl) self).mContentDesc = arg1;
                    iA1 = ((api.androidx.appcompat.app.WindowDecorActionBar$TabImpl) self).mPosition;
                    if (iA1 < 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.appcompat.app.WindowDecorActionBar$TabImpl) self).this$0;
                    o0 = ((api.androidx.appcompat.app.WindowDecorActionBar) o0).mTabScrollView;
                    ((api.androidx.appcompat.widget.ScrollingTabContainerView) o0).updateTab(iA1);
                case 2:
                    return self;
            }
        }
    }

    /** setCustomView(I)Landroidx/appcompat/app/ActionBar$Tab; */
    public static Object setCustomView(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i1 = 0;
        o0 = ((api.androidx.appcompat.app.WindowDecorActionBar$TabImpl) self).this$0;
        o0 = ((api.androidx.appcompat.app.WindowDecorActionBar) o0).getThemedContext();
        o0 = api.android.view.LayoutInflater.from(o0);
        i1 = 0;
        o1 = null;
        oA1 = ((api.android.view.LayoutInflater) o0).inflate(arg1, o1);
        oA1 = ((api.androidx.appcompat.app.WindowDecorActionBar$TabImpl) self).setCustomView(oA1);
        return oA1;
    }

    /** setCustomView(Landroid/view/View;)Landroidx/appcompat/app/ActionBar$Tab; */
    public static Object setCustomView$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.appcompat.app.WindowDecorActionBar$TabImpl) self).mCustomView = arg1;
                    iA1 = ((api.androidx.appcompat.app.WindowDecorActionBar$TabImpl) self).mPosition;
                    if (iA1 < 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.appcompat.app.WindowDecorActionBar$TabImpl) self).this$0;
                    o0 = ((api.androidx.appcompat.app.WindowDecorActionBar) o0).mTabScrollView;
                    ((api.androidx.appcompat.widget.ScrollingTabContainerView) o0).updateTab(iA1);
                case 2:
                    return self;
            }
        }
    }

    /** setIcon(I)Landroidx/appcompat/app/ActionBar$Tab; */
    public static Object setIcon(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.androidx.appcompat.app.WindowDecorActionBar$TabImpl) self).this$0;
        o0 = ((api.androidx.appcompat.app.WindowDecorActionBar) o0).mContext;
        oA1 = api.androidx.appcompat.content.res.AppCompatResources.getDrawable(o0, arg1);
        oA1 = ((api.androidx.appcompat.app.WindowDecorActionBar$TabImpl) self).setIcon(oA1);
        return oA1;
    }

    /** setIcon(Landroid/graphics/drawable/Drawable;)Landroidx/appcompat/app/ActionBar$Tab; */
    public static Object setIcon$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.appcompat.app.WindowDecorActionBar$TabImpl) self).mIcon = arg1;
                    iA1 = ((api.androidx.appcompat.app.WindowDecorActionBar$TabImpl) self).mPosition;
                    if (iA1 < 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.appcompat.app.WindowDecorActionBar$TabImpl) self).this$0;
                    o0 = ((api.androidx.appcompat.app.WindowDecorActionBar) o0).mTabScrollView;
                    ((api.androidx.appcompat.widget.ScrollingTabContainerView) o0).updateTab(iA1);
                case 2:
                    return self;
            }
        }
    }

    /** setPosition(I)V */
    public static void setPosition(Object self, int arg1) throws Throwable {
        ((api.androidx.appcompat.app.WindowDecorActionBar$TabImpl) self).mPosition = arg1;
        return;
    }

    /** setTabListener(Landroidx/appcompat/app/ActionBar$TabListener;)Landroidx/appcompat/app/ActionBar$Tab; */
    public static Object setTabListener(Object self, Object arg1) throws Throwable {
        ((api.androidx.appcompat.app.WindowDecorActionBar$TabImpl) self).mCallback = arg1;
        return self;
    }

    /** setTag(Ljava/lang/Object;)Landroidx/appcompat/app/ActionBar$Tab; */
    public static Object setTag(Object self, Object arg1) throws Throwable {
        ((api.androidx.appcompat.app.WindowDecorActionBar$TabImpl) self).mTag = arg1;
        return self;
    }

    /** setText(I)Landroidx/appcompat/app/ActionBar$Tab; */
    public static Object setText(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.androidx.appcompat.app.WindowDecorActionBar$TabImpl) self).this$0;
        o0 = ((api.androidx.appcompat.app.WindowDecorActionBar) o0).mContext;
        o0 = ((api.android.content.Context) o0).getResources();
        oA1 = ((api.android.content.res.Resources) o0).getText(arg1);
        oA1 = ((api.androidx.appcompat.app.WindowDecorActionBar$TabImpl) self).setText(oA1);
        return oA1;
    }

    /** setText(Ljava/lang/CharSequence;)Landroidx/appcompat/app/ActionBar$Tab; */
    public static Object setText$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.appcompat.app.WindowDecorActionBar$TabImpl) self).mText = arg1;
                    iA1 = ((api.androidx.appcompat.app.WindowDecorActionBar$TabImpl) self).mPosition;
                    if (iA1 < 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.appcompat.app.WindowDecorActionBar$TabImpl) self).this$0;
                    o0 = ((api.androidx.appcompat.app.WindowDecorActionBar) o0).mTabScrollView;
                    ((api.androidx.appcompat.widget.ScrollingTabContainerView) o0).updateTab(iA1);
                case 2:
                    return self;
            }
        }
    }
}
