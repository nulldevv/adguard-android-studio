package lowered.androidx.viewpager.widget;

/** PagerAdapter.java (androidx.viewpager.widget.PagerAdapter) */
public abstract class PagerAdapter {
    public static final int POSITION_NONE = -2;
    public static final int POSITION_UNCHANGED = -1;
    /** Landroid/database/DataSetObservable; */
    public Object mObservable;
    /** Landroid/database/DataSetObserver; */
    public Object mViewPagerObserver;

    /** getCount()I */
    public abstract int getCount();

    /** isViewFromObject(Landroid/view/View;Ljava/lang/Object;)Z */
    public abstract boolean isViewFromObject(Object arg1, Object arg2);

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        ((api.java.lang.Object) self).$init();
        o0 = api.android.database.DataSetObservable.$allocate();
        ((api.android.database.DataSetObservable) o0).$init();
        ((api.androidx.viewpager.widget.PagerAdapter) self).mObservable = o0;
        return;
    }

    /** destroyItem(Landroid/view/View;ILjava/lang/Object;)V */
    public static void destroyItem(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        Object oA2 = null;
        arg1 = api.java.lang.UnsupportedOperationException.$allocate();
        oA2 = "Required method destroyItem was not overridden";
        ((api.java.lang.UnsupportedOperationException) arg1).$init(oA2);
        throw (Throwable) arg1;
    }

    /** destroyItem(Landroid/view/ViewGroup;ILjava/lang/Object;)V */
    public static void destroyItem$2(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        ((api.androidx.viewpager.widget.PagerAdapter) self).destroyItem(arg1, arg2, arg3);
        return;
    }

    /** finishUpdate(Landroid/view/View;)V */
    public static void finishUpdate(Object self, Object arg1) throws Throwable {
        return;
    }

    /** finishUpdate(Landroid/view/ViewGroup;)V */
    public static void finishUpdate$2(Object self, Object arg1) throws Throwable {
        ((api.androidx.viewpager.widget.PagerAdapter) self).finishUpdate(arg1);
        return;
    }

    /** getItemPosition(Ljava/lang/Object;)I */
    public static int getItemPosition(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = -1;
        return iA1;
    }

    /** getPageTitle(I)Ljava/lang/CharSequence; */
    public static Object getPageTitle(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        arg1 = 0;
        oA1 = null;
        return oA1;
    }

    /** getPageWidth(I)F */
    public static float getPageWidth(Object self, int arg1) throws Throwable {
        arg1 = 0x3f800000;
        return Float.intBitsToFloat(arg1);
    }

    /** instantiateItem(Landroid/view/View;I)Ljava/lang/Object; */
    public static Object instantiateItem(Object self, Object arg1, int arg2) throws Throwable {
        Object oA2 = null;
        arg1 = api.java.lang.UnsupportedOperationException.$allocate();
        oA2 = "Required method instantiateItem was not overridden";
        ((api.java.lang.UnsupportedOperationException) arg1).$init(oA2);
        throw (Throwable) arg1;
    }

    /** instantiateItem(Landroid/view/ViewGroup;I)Ljava/lang/Object; */
    public static Object instantiateItem$2(Object self, Object arg1, int arg2) throws Throwable {
        arg1 = ((api.androidx.viewpager.widget.PagerAdapter) self).instantiateItem(arg1, arg2);
        return arg1;
    }

    /** notifyDataSetChanged()V */
    public static void notifyDataSetChanged(Object self) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = ((api.androidx.viewpager.widget.PagerAdapter) self).mViewPagerObserver;
                        if (o0 == null) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        ((api.android.database.DataSetObserver) o0).onChanged();
                        block = 4; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        o0 = caughtError;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        bridge.Runtime.unlock(self);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    o0 = ((api.androidx.viewpager.widget.PagerAdapter) self).mObservable;
                    ((api.android.database.DataSetObservable) o0).notifyChanged();
                    return;
                case 6:
                    try {
                        bridge.Runtime.unlock(self);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 7:
                    throw (Throwable) o0;
            }
        }
    }

    /** registerDataSetObserver(Landroid/database/DataSetObserver;)V */
    public static void registerDataSetObserver(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.viewpager.widget.PagerAdapter) self).mObservable;
        ((api.android.database.Observable) o0).registerObserver(arg1);
        return;
    }

    /** restoreState(Landroid/os/Parcelable;Ljava/lang/ClassLoader;)V */
    public static void restoreState(Object self, Object arg1, Object arg2) throws Throwable {
        return;
    }

    /** saveState()Landroid/os/Parcelable; */
    public static Object saveState(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return o0;
    }

    /** setPrimaryItem(Landroid/view/View;ILjava/lang/Object;)V */
    public static void setPrimaryItem(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        return;
    }

    /** setPrimaryItem(Landroid/view/ViewGroup;ILjava/lang/Object;)V */
    public static void setPrimaryItem$2(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        ((api.androidx.viewpager.widget.PagerAdapter) self).setPrimaryItem(arg1, arg2, arg3);
        return;
    }

    /** setViewPagerObserver(Landroid/database/DataSetObserver;)V */
    public static void setViewPagerObserver(Object self, Object arg1) throws Throwable {
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        ((api.androidx.viewpager.widget.PagerAdapter) self).mViewPagerObserver = arg1;
                        bridge.Runtime.unlock(self);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 2:
                    try {
                        arg1 = caughtError;
                        bridge.Runtime.unlock(self);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 3:
                    throw (Throwable) arg1;
            }
        }
    }

    /** startUpdate(Landroid/view/View;)V */
    public static void startUpdate(Object self, Object arg1) throws Throwable {
        return;
    }

    /** startUpdate(Landroid/view/ViewGroup;)V */
    public static void startUpdate$2(Object self, Object arg1) throws Throwable {
        ((api.androidx.viewpager.widget.PagerAdapter) self).startUpdate(arg1);
        return;
    }

    /** unregisterDataSetObserver(Landroid/database/DataSetObserver;)V */
    public static void unregisterDataSetObserver(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.viewpager.widget.PagerAdapter) self).mObservable;
        ((api.android.database.Observable) o0).unregisterObserver(arg1);
        return;
    }
}
