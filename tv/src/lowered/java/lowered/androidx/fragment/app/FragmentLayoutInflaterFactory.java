package lowered.androidx.fragment.app;

/** FragmentLayoutInflaterFactory.java (androidx.fragment.app.FragmentLayoutInflaterFactory) */
public final class FragmentLayoutInflaterFactory {
    public static final String TAG = "FragmentManager";
    /** Landroidx/fragment/app/FragmentManager; */
    public Object mFragmentManager;

    /** <init>(Landroidx/fragment/app/FragmentManager;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.androidx.fragment.app.FragmentLayoutInflaterFactory) self).mFragmentManager = arg1;
        return;
    }

    /** onCreateView(Landroid/view/View;Ljava/lang/String;Landroid/content/Context;Landroid/util/AttributeSet;)Landroid/view/View; */
    public static Object onCreateView(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i6 = 0, i7 = 0, iA2 = 0, iA3 = 0, iA4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.fragment.app.FragmentContainerView.class;
                    o0 = ((api.java.lang.Class) o0).getName();
                    i0 = ((api.java.lang.String) o0).$equals(arg2);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = api.androidx.fragment.app.FragmentContainerView.$allocate();
                    arg2 = ((api.androidx.fragment.app.FragmentLayoutInflaterFactory) self).mFragmentManager;
                    ((api.androidx.fragment.app.FragmentContainerView) arg1).$init(arg3, arg4, arg2);
                    return arg1;
                case 2:
                    o0 = "fragment";
                    iA2 = ((api.java.lang.String) o0).$equals(arg2);
                    i0 = 0;
                    o0 = null;
                    if (iA2 != 0) { block = 4; continue; }
                case 3:
                    return o0;
                case 4:
                    arg2 = "class";
                    arg2 = ((api.android.util.AttributeSet) arg4).getAttributeValue(o0, arg2);
                    o1 = api.androidx.fragment.R$styleable.Fragment;
                    o1 = ((api.android.content.Context) arg3).obtainStyledAttributes(arg4, o1);
                    if (arg2 != null) { block = 6; continue; }
                case 5:
                    iA2 = api.androidx.fragment.R$styleable.Fragment_android_name;
                    arg2 = ((api.android.content.res.TypedArray) o1).getString(iA2);
                case 6:
                    i2 = api.androidx.fragment.R$styleable.Fragment_android_id;
                    i3 = -1;
                    i2 = ((api.android.content.res.TypedArray) o1).getResourceId(i2, i3);
                    i4 = api.androidx.fragment.R$styleable.Fragment_android_tag;
                    o4 = ((api.android.content.res.TypedArray) o1).getString(i4);
                    ((api.android.content.res.TypedArray) o1).recycle();
                    if (arg2 == null) { block = 42; continue; }
                case 7:
                    o1 = ((api.android.content.Context) arg3).getClassLoader();
                    i1 = api.androidx.fragment.app.FragmentFactory.isFragmentClass(o1, arg2);
                    if (i1 != 0) { block = 9; continue; }
                case 8:
                    block = 42; continue;
                case 9:
                    if (arg1 == null) { block = 11; continue; }
                case 10:
                    i1 = ((api.android.view.View) arg1).getId();
                    block = 12; continue;
                case 11:
                    i1 = 0;
                    o1 = null;
                case 12:
                    if (i1 != i3) { block = 17; continue; }
                case 13:
                    if (i2 != i3) { block = 17; continue; }
                case 14:
                    if (o4 == null) { block = 16; continue; }
                case 15:
                    block = 17; continue;
                case 16:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    arg3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg3).$init();
                    arg4 = ((api.android.util.AttributeSet) arg4).getPositionDescription();
                    ((api.java.lang.StringBuilder) arg3).append(arg4);
                    arg4 = ": Must specify unique android:id, android:tag, or have a parent with an id for ";
                    ((api.java.lang.StringBuilder) arg3).append(arg4);
                    ((api.java.lang.StringBuilder) arg3).append(arg2);
                    arg2 = ((api.java.lang.StringBuilder) arg3).$toString();
                    ((api.java.lang.IllegalArgumentException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 17:
                    if (i2 == i3) { block = 19; continue; }
                case 18:
                    o0 = ((api.androidx.fragment.app.FragmentLayoutInflaterFactory) self).mFragmentManager;
                    o0 = ((api.androidx.fragment.app.FragmentManager) o0).findFragmentById(i2);
                case 19:
                    if (o0 != null) { block = 22; continue; }
                case 20:
                    if (o4 == null) { block = 22; continue; }
                case 21:
                    o0 = ((api.androidx.fragment.app.FragmentLayoutInflaterFactory) self).mFragmentManager;
                    o0 = ((api.androidx.fragment.app.FragmentManager) o0).findFragmentByTag(o4);
                case 22:
                    if (o0 != null) { block = 25; continue; }
                case 23:
                    if (i1 == i3) { block = 25; continue; }
                case 24:
                    o0 = ((api.androidx.fragment.app.FragmentLayoutInflaterFactory) self).mFragmentManager;
                    o0 = ((api.androidx.fragment.app.FragmentManager) o0).findFragmentById(i1);
                case 25:
                    o3 = "Fragment ";
                    o5 = "FragmentManager";
                    i6 = 2;
                    i7 = 1;
                    if (o0 != null) { block = 31; continue; }
                case 26:
                    o0 = ((api.androidx.fragment.app.FragmentLayoutInflaterFactory) self).mFragmentManager;
                    o0 = ((api.androidx.fragment.app.FragmentManager) o0).getFragmentFactory();
                    arg3 = ((api.android.content.Context) arg3).getClassLoader();
                    o0 = ((api.androidx.fragment.app.FragmentFactory) o0).instantiate(arg3, arg2);
                    ((api.androidx.fragment.app.Fragment) o0).mFromLayout = i7;
                    if (i2 == 0) { block = 28; continue; }
                case 27:
                    iA3 = i2;
                    block = 29; continue;
                case 28:
                    iA3 = i1;
                case 29:
                    ((api.androidx.fragment.app.Fragment) o0).mFragmentId = iA3;
                    ((api.androidx.fragment.app.Fragment) o0).mContainerId = i1;
                    ((api.androidx.fragment.app.Fragment) o0).mTag = o4;
                    ((api.androidx.fragment.app.Fragment) o0).mInLayout = i7;
                    arg3 = ((api.androidx.fragment.app.FragmentLayoutInflaterFactory) self).mFragmentManager;
                    ((api.androidx.fragment.app.Fragment) o0).mFragmentManager = arg3;
                    arg3 = ((api.androidx.fragment.app.FragmentManager) arg3).getHost();
                    ((api.androidx.fragment.app.Fragment) o0).mHost = arg3;
                    arg3 = ((api.androidx.fragment.app.FragmentLayoutInflaterFactory) self).mFragmentManager;
                    arg3 = ((api.androidx.fragment.app.FragmentManager) arg3).getHost();
                    arg3 = ((api.androidx.fragment.app.FragmentHostCallback) arg3).getContext();
                    o1 = ((api.androidx.fragment.app.Fragment) o0).mSavedFragmentState;
                    ((api.androidx.fragment.app.Fragment) o0).onInflate$2(arg3, arg4, o1);
                    arg3 = ((api.androidx.fragment.app.FragmentLayoutInflaterFactory) self).mFragmentManager;
                    arg3 = ((api.androidx.fragment.app.FragmentManager) arg3).addFragment(o0);
                    iA4 = api.androidx.fragment.app.FragmentManager.isLoggingEnabled(i6);
                    if (iA4 == 0) { block = 34; continue; }
                case 30:
                    arg4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg4).$init();
                    ((api.java.lang.StringBuilder) arg4).append(o3);
                    ((api.java.lang.StringBuilder) arg4).append$2(o0);
                    o1 = " has been inflated via the <fragment> tag: id=0x";
                    ((api.java.lang.StringBuilder) arg4).append(o1);
                    o1 = api.java.lang.Integer.toHexString(i2);
                    ((api.java.lang.StringBuilder) arg4).append(o1);
                    arg4 = ((api.java.lang.StringBuilder) arg4).$toString();
                    api.android.util.Log.v(o5, arg4);
                    block = 34; continue;
                case 31:
                    iA3 = ((api.androidx.fragment.app.Fragment) o0).mInLayout;
                    if (iA3 != 0) { block = 41; continue; }
                case 32:
                    ((api.androidx.fragment.app.Fragment) o0).mInLayout = i7;
                    arg3 = ((api.androidx.fragment.app.FragmentLayoutInflaterFactory) self).mFragmentManager;
                    ((api.androidx.fragment.app.Fragment) o0).mFragmentManager = arg3;
                    arg3 = ((api.androidx.fragment.app.FragmentManager) arg3).getHost();
                    ((api.androidx.fragment.app.Fragment) o0).mHost = arg3;
                    arg3 = ((api.androidx.fragment.app.FragmentLayoutInflaterFactory) self).mFragmentManager;
                    arg3 = ((api.androidx.fragment.app.FragmentManager) arg3).getHost();
                    arg3 = ((api.androidx.fragment.app.FragmentHostCallback) arg3).getContext();
                    o1 = ((api.androidx.fragment.app.Fragment) o0).mSavedFragmentState;
                    ((api.androidx.fragment.app.Fragment) o0).onInflate$2(arg3, arg4, o1);
                    arg3 = ((api.androidx.fragment.app.FragmentLayoutInflaterFactory) self).mFragmentManager;
                    arg3 = ((api.androidx.fragment.app.FragmentManager) arg3).createOrGetFragmentStateManager(o0);
                    iA4 = api.androidx.fragment.app.FragmentManager.isLoggingEnabled(i6);
                    if (iA4 == 0) { block = 34; continue; }
                case 33:
                    arg4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg4).$init();
                    o1 = "Retained Fragment ";
                    ((api.java.lang.StringBuilder) arg4).append(o1);
                    ((api.java.lang.StringBuilder) arg4).append$2(o0);
                    o1 = " has been re-attached via the <fragment> tag: id=0x";
                    ((api.java.lang.StringBuilder) arg4).append(o1);
                    o1 = api.java.lang.Integer.toHexString(i2);
                    ((api.java.lang.StringBuilder) arg4).append(o1);
                    arg4 = ((api.java.lang.StringBuilder) arg4).$toString();
                    api.android.util.Log.v(o5, arg4);
                case 34:
                    arg1 = bridge.Runtime.cast(arg1, api.android.view.ViewGroup.class);
                    api.androidx.fragment.app.strictmode.FragmentStrictMode.onFragmentTagUsage(o0, arg1);
                    ((api.androidx.fragment.app.Fragment) o0).mContainer = arg1;
                    ((api.androidx.fragment.app.FragmentStateManager) arg3).moveToExpectedState();
                    ((api.androidx.fragment.app.FragmentStateManager) arg3).ensureInflatedView();
                    arg1 = ((api.androidx.fragment.app.Fragment) o0).mView;
                    if (arg1 == null) { block = 40; continue; }
                case 35:
                    if (i2 == 0) { block = 37; continue; }
                case 36:
                    ((api.android.view.View) arg1).setId(i2);
                case 37:
                    arg1 = ((api.androidx.fragment.app.Fragment) o0).mView;
                    arg1 = ((api.android.view.View) arg1).getTag();
                    if (arg1 != null) { block = 39; continue; }
                case 38:
                    arg1 = ((api.androidx.fragment.app.Fragment) o0).mView;
                    ((api.android.view.View) arg1).setTag(o4);
                case 39:
                    arg1 = ((api.androidx.fragment.app.Fragment) o0).mView;
                    arg2 = api.androidx.fragment.app.FragmentLayoutInflaterFactory$1.$allocate();
                    ((api.androidx.fragment.app.FragmentLayoutInflaterFactory$1) arg2).$init(self, arg3);
                    ((api.android.view.View) arg1).addOnAttachStateChangeListener(arg2);
                    arg1 = ((api.androidx.fragment.app.Fragment) o0).mView;
                    return arg1;
                case 40:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    arg3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg3).$init();
                    ((api.java.lang.StringBuilder) arg3).append(o3);
                    ((api.java.lang.StringBuilder) arg3).append(arg2);
                    arg2 = " did not create a view.";
                    ((api.java.lang.StringBuilder) arg3).append(arg2);
                    arg2 = ((api.java.lang.StringBuilder) arg3).$toString();
                    ((api.java.lang.IllegalStateException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 41:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    arg3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg3).$init();
                    arg4 = ((api.android.util.AttributeSet) arg4).getPositionDescription();
                    ((api.java.lang.StringBuilder) arg3).append(arg4);
                    arg4 = ": Duplicate id 0x";
                    ((api.java.lang.StringBuilder) arg3).append(arg4);
                    arg4 = api.java.lang.Integer.toHexString(i2);
                    ((api.java.lang.StringBuilder) arg3).append(arg4);
                    arg4 = ", tag ";
                    ((api.java.lang.StringBuilder) arg3).append(arg4);
                    ((api.java.lang.StringBuilder) arg3).append(o4);
                    arg4 = ", or parent id 0x";
                    ((api.java.lang.StringBuilder) arg3).append(arg4);
                    arg4 = api.java.lang.Integer.toHexString(i1);
                    ((api.java.lang.StringBuilder) arg3).append(arg4);
                    arg4 = " with another fragment for ";
                    ((api.java.lang.StringBuilder) arg3).append(arg4);
                    ((api.java.lang.StringBuilder) arg3).append(arg2);
                    arg2 = ((api.java.lang.StringBuilder) arg3).$toString();
                    ((api.java.lang.IllegalArgumentException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 42:
                    return o0;
            }
        }
    }

    /** onCreateView(Ljava/lang/String;Landroid/content/Context;Landroid/util/AttributeSet;)Landroid/view/View; */
    public static Object onCreateView$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        arg1 = ((api.androidx.fragment.app.FragmentLayoutInflaterFactory) self).onCreateView(o0, arg1, arg2, arg3);
        return arg1;
    }
}
