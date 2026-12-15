package lowered.androidx.appcompat.widget;

/** SuggestionsAdapter.java (androidx.appcompat.widget.SuggestionsAdapter) */
public final class SuggestionsAdapter {
    public static final boolean DBG = false;
    public static final int INVALID_INDEX = -1;
    public static final String LOG_TAG = "SuggestionsAdapter";
    public static final int QUERY_LIMIT = 50;
    public static final int REFINE_ALL = 2;
    public static final int REFINE_BY_ENTRY = 1;
    public static int REFINE_NONE;
    public boolean mClosed;
    public int mCommitIconResId;
    public int mFlagsCol;
    public int mIconName1Col;
    public int mIconName2Col;
    /** Ljava/util/WeakHashMap; */
    public Object mOutsideDrawablesCache;
    /** Landroid/content/Context; */
    public Object mProviderContext;
    public int mQueryRefinement;
    /** Landroidx/appcompat/widget/SearchView; */
    public Object mSearchView;
    /** Landroid/app/SearchableInfo; */
    public Object mSearchable;
    public int mText1Col;
    public int mText2Col;
    public int mText2UrlCol;
    /** Landroid/content/res/ColorStateList; */
    public Object mUrlColor;

    /** <init>(Landroid/content/Context;Landroidx/appcompat/widget/SearchView;Landroid/app/SearchableInfo;Ljava/util/WeakHashMap;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA2 = 0;
        i0 = ((api.androidx.appcompat.widget.SearchView) arg2).getSuggestionRowLayout();
        i1 = 0;
        o1 = null;
        i2 = 1;
        ((api.androidx.cursoradapter.widget.ResourceCursorAdapter) self).$init(arg1, i0, o1, i2);
        i0 = 0;
        o0 = null;
        ((api.androidx.appcompat.widget.SuggestionsAdapter) self).mClosed = i0;
        ((api.androidx.appcompat.widget.SuggestionsAdapter) self).mQueryRefinement = i2;
        i0 = -1;
        ((api.androidx.appcompat.widget.SuggestionsAdapter) self).mText1Col = i0;
        ((api.androidx.appcompat.widget.SuggestionsAdapter) self).mText2Col = i0;
        ((api.androidx.appcompat.widget.SuggestionsAdapter) self).mText2UrlCol = i0;
        ((api.androidx.appcompat.widget.SuggestionsAdapter) self).mIconName1Col = i0;
        ((api.androidx.appcompat.widget.SuggestionsAdapter) self).mIconName2Col = i0;
        ((api.androidx.appcompat.widget.SuggestionsAdapter) self).mFlagsCol = i0;
        ((api.androidx.appcompat.widget.SuggestionsAdapter) self).mSearchView = arg2;
        ((api.androidx.appcompat.widget.SuggestionsAdapter) self).mSearchable = arg3;
        iA2 = ((api.androidx.appcompat.widget.SearchView) arg2).getSuggestionCommitIconResId();
        ((api.androidx.appcompat.widget.SuggestionsAdapter) self).mCommitIconResId = iA2;
        ((api.androidx.appcompat.widget.SuggestionsAdapter) self).mProviderContext = arg1;
        ((api.androidx.appcompat.widget.SuggestionsAdapter) self).mOutsideDrawablesCache = arg4;
        return;
    }

    /** checkIconCache(Ljava/lang/String;)Landroid/graphics/drawable/Drawable; */
    public static Object checkIconCache(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.SuggestionsAdapter) self).mOutsideDrawablesCache;
                    arg1 = ((api.java.util.WeakHashMap) o0).get(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.android.graphics.drawable.Drawable$ConstantState.class);
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
                case 2:
                    arg1 = ((api.android.graphics.drawable.Drawable$ConstantState) arg1).newDrawable();
                    return arg1;
            }
        }
    }

    /** formatUrl(Ljava/lang/CharSequence;)Ljava/lang/CharSequence; */
    public static Object formatUrl(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i6 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.SuggestionsAdapter) self).mUrlColor;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.android.util.TypedValue.$allocate();
                    ((api.android.util.TypedValue) o0).$init();
                    o1 = ((api.androidx.appcompat.widget.SuggestionsAdapter) self).mProviderContext;
                    o1 = ((api.android.content.Context) o1).getTheme();
                    i2 = api.androidx.appcompat.R$attr.textColorSearchUrl;
                    i3 = 1;
                    ((api.android.content.res.Resources$Theme) o1).resolveAttribute(i2, o0, i3);
                    o1 = ((api.androidx.appcompat.widget.SuggestionsAdapter) self).mProviderContext;
                    o1 = ((api.android.content.Context) o1).getResources();
                    i0 = ((api.android.util.TypedValue) o0).resourceId;
                    o0 = ((api.android.content.res.Resources) o1).getColorStateList(i0);
                    ((api.androidx.appcompat.widget.SuggestionsAdapter) self).mUrlColor = o0;
                case 2:
                    o0 = api.android.text.SpannableString.$allocate();
                    ((api.android.text.SpannableString) o0).$init(arg1);
                    o7 = api.android.text.style.TextAppearanceSpan.$allocate();
                    o5 = ((api.androidx.appcompat.widget.SuggestionsAdapter) self).mUrlColor;
                    i6 = 0;
                    o6 = null;
                    i2 = 0;
                    o2 = null;
                    i3 = 0;
                    o3 = null;
                    i4 = 0;
                    o4 = null;
                    o1 = o7;
                    ((api.android.text.style.TextAppearanceSpan) o1).$init(o2, i3, i4, o5, o6);
                    iA1 = ((api.java.lang.CharSequence) arg1).length();
                    i1 = 33;
                    i2 = 0;
                    o2 = null;
                    ((api.android.text.SpannableString) o0).setSpan(o7, i2, iA1, i1);
                    return o0;
            }
        }
    }

    /** getActivityIcon(Landroid/content/ComponentName;)Landroid/graphics/drawable/Drawable; */
    public static Object getActivityIcon(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null;
        int i2 = 0, i3 = 0, i4 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "SuggestionsAdapter";
                    o1 = ((api.androidx.appcompat.widget.SuggestionsAdapter) self).mProviderContext;
                    o1 = ((api.android.content.Context) o1).getPackageManager();
                    i2 = 128;
                    i3 = 0;
                    o3 = null;
                case 1:
                    try {
                        o2 = ((api.android.content.pm.PackageManager) o1).getActivityInfo(arg1, i2);
                    } catch (caught.api.android.content.pm.PackageManager$NameNotFoundException error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 2:
                    i4 = ((api.android.content.pm.ComponentInfo) o2).getIconResource();
                    if (i4 != 0) { block = 4; continue; }
                case 3:
                    return o3;
                case 4:
                    o5 = ((api.android.content.ComponentName) arg1).getPackageName();
                    o2 = ((api.android.content.pm.ActivityInfo) o2).applicationInfo;
                    o1 = ((api.android.content.pm.PackageManager) o1).getDrawable(o5, i4, o2);
                    if (o1 != null) { block = 6; continue; }
                case 5:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Invalid icon resource ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(i4);
                    o2 = " for ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    arg1 = ((api.android.content.ComponentName) arg1).flattenToShortString();
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    api.io.sentry.android.core.SentryLogcatAdapter.f(o0, arg1);
                    return o3;
                case 6:
                    return o1;
                case 7:
                    arg1 = caughtError;
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                    api.io.sentry.android.core.SentryLogcatAdapter.f(o0, arg1);
                    return o3;
            }
        }
    }

    /** getActivityIconWithCache(Landroid/content/ComponentName;)Landroid/graphics/drawable/Drawable; */
    public static Object getActivityIconWithCache(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.content.ComponentName) arg1).flattenToShortString();
                    o1 = ((api.androidx.appcompat.widget.SuggestionsAdapter) self).mOutsideDrawablesCache;
                    i1 = ((api.java.util.WeakHashMap) o1).containsKey(o0);
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 5; continue; }
                case 1:
                    arg1 = ((api.androidx.appcompat.widget.SuggestionsAdapter) self).mOutsideDrawablesCache;
                    arg1 = ((api.java.util.WeakHashMap) arg1).get(o0);
                    arg1 = bridge.Runtime.cast(arg1, api.android.graphics.drawable.Drawable$ConstantState.class);
                    if (arg1 != null) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    o0 = ((api.androidx.appcompat.widget.SuggestionsAdapter) self).mProviderContext;
                    o0 = ((api.android.content.Context) o0).getResources();
                    o2 = ((api.android.graphics.drawable.Drawable$ConstantState) arg1).newDrawable(o0);
                case 4:
                    return o2;
                case 5:
                    arg1 = ((api.androidx.appcompat.widget.SuggestionsAdapter) self).getActivityIcon(arg1);
                    if (arg1 != null) { block = 7; continue; }
                case 6:
                    block = 8; continue;
                case 7:
                    o2 = ((api.android.graphics.drawable.Drawable) arg1).getConstantState();
                case 8:
                    o1 = ((api.androidx.appcompat.widget.SuggestionsAdapter) self).mOutsideDrawablesCache;
                    ((api.java.util.WeakHashMap) o1).put(o0, o2);
                    return arg1;
            }
        }
    }

    /** getColumnString(Landroid/database/Cursor;Ljava/lang/String;)Ljava/lang/String; */
    public static Object getColumnString(Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        iA1 = ((api.android.database.Cursor) arg1).getColumnIndex(arg2);
        arg1 = api.androidx.appcompat.widget.SuggestionsAdapter.getStringOrNull(arg1, iA1);
        return arg1;
    }

    /** getDefaultIcon1()Landroid/graphics/drawable/Drawable; */
    public static Object getDefaultIcon1(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.SuggestionsAdapter) self).mSearchable;
                    o0 = ((api.android.app.SearchableInfo) o0).getSearchActivity();
                    o0 = ((api.androidx.appcompat.widget.SuggestionsAdapter) self).getActivityIconWithCache(o0);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    o0 = ((api.androidx.appcompat.widget.SuggestionsAdapter) self).mProviderContext;
                    o0 = ((api.android.content.Context) o0).getPackageManager();
                    o0 = ((api.android.content.pm.PackageManager) o0).getDefaultActivityIcon();
                    return o0;
            }
        }
    }

    /** getDrawable(Landroid/net/Uri;)Landroid/graphics/drawable/Drawable; */
    public static Object getDrawable(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i2 = 0, i3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "Error closing icon stream for ";
                    o1 = "SuggestionsAdapter";
                    i2 = 0;
                    o2 = null;
                case 1:
                    try {
                        o3 = ((api.android.net.Uri) arg1).getScheme();
                        o4 = "android.resource";
                        i3 = ((api.java.lang.String) o4).$equals(o3);
                    } catch (caught.api.java.io.FileNotFoundException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 2:
                    if (i3 == 0) { block = 7; continue; }
                case 3:
                    try {
                        arg1 = ((api.androidx.appcompat.widget.SuggestionsAdapter) self).getDrawableFromResourceUri(arg1);
                    } catch (caught.api.android.content.res.Resources$NotFoundException error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (caught.api.java.io.FileNotFoundException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    return arg1;
                case 5:
                    o0 = caughtError;
                    block = 22; continue;
                case 6:
                    try {
                        o0 = api.java.io.FileNotFoundException.$allocate();
                        o3 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o3).$init();
                        o4 = "Resource does not exist: ";
                        ((api.java.lang.StringBuilder) o3).append(o4);
                        ((api.java.lang.StringBuilder) o3).append$2(arg1);
                        o3 = ((api.java.lang.StringBuilder) o3).$toString();
                        ((api.java.io.FileNotFoundException) o0).$init(o3);
                        throw (Throwable) o0;
                    } catch (caught.api.java.io.FileNotFoundException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 7:
                    try {
                        o3 = ((api.androidx.appcompat.widget.SuggestionsAdapter) self).mProviderContext;
                        o3 = ((api.android.content.Context) o3).getContentResolver();
                        o3 = ((api.android.content.ContentResolver) o3).openInputStream(arg1);
                    } catch (caught.api.java.io.FileNotFoundException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 8:
                    if (o3 == null) { block = 21; continue; }
                case 9:
                    try {
                        o4 = api.android.graphics.drawable.Drawable.createFromStream(o3, o2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 10:
                    try {
                        ((api.java.io.InputStream) o3).close();
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 11:
                    block = 14; continue;
                case 12:
                    o3 = caughtError;
                case 13:
                    try {
                        o5 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o5).$init();
                        ((api.java.lang.StringBuilder) o5).append(o0);
                        ((api.java.lang.StringBuilder) o5).append$2(arg1);
                        o0 = ((api.java.lang.StringBuilder) o5).$toString();
                        api.io.sentry.android.core.SentryLogcatAdapter.e(o1, o0, o3);
                    } catch (caught.api.java.io.FileNotFoundException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 14:
                    return o4;
                case 15:
                    o4 = caughtError;
                case 16:
                    try {
                        ((api.java.io.InputStream) o3).close();
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 18; continue;
                    }
                case 17:
                    block = 20; continue;
                case 18:
                    o3 = caughtError;
                case 19:
                    try {
                        o5 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o5).$init();
                        ((api.java.lang.StringBuilder) o5).append(o0);
                        ((api.java.lang.StringBuilder) o5).append$2(arg1);
                        o0 = ((api.java.lang.StringBuilder) o5).$toString();
                        api.io.sentry.android.core.SentryLogcatAdapter.e(o1, o0, o3);
                    } catch (caught.api.java.io.FileNotFoundException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 20:
                    try {
                        throw (Throwable) o4;
                    } catch (caught.api.java.io.FileNotFoundException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 21:
                    try {
                        o0 = api.java.io.FileNotFoundException.$allocate();
                        o3 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o3).$init();
                        o4 = "Failed to open ";
                        ((api.java.lang.StringBuilder) o3).append(o4);
                        ((api.java.lang.StringBuilder) o3).append$2(arg1);
                        o3 = ((api.java.lang.StringBuilder) o3).$toString();
                        ((api.java.io.FileNotFoundException) o0).$init(o3);
                        throw (Throwable) o0;
                    } catch (caught.api.java.io.FileNotFoundException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 22:
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = "Icon not found: ";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    ((api.java.lang.StringBuilder) o3).append$2(arg1);
                    arg1 = ", ";
                    ((api.java.lang.StringBuilder) o3).append(arg1);
                    arg1 = ((api.java.lang.Throwable) o0).getMessage();
                    ((api.java.lang.StringBuilder) o3).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o3).$toString();
                    api.io.sentry.android.core.SentryLogcatAdapter.f(o1, arg1);
                    return o2;
            }
        }
    }

    /** getDrawableFromResourceValue(Ljava/lang/String;)Landroid/graphics/drawable/Drawable; */
    public static Object getDrawableFromResourceValue(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg1 == null) { block = 12; continue; }
                case 1:
                    i1 = ((api.java.lang.String) arg1).isEmpty();
                    if (i1 != 0) { block = 12; continue; }
                case 2:
                    o1 = "0";
                    i1 = ((api.java.lang.String) o1).$equals(arg1);
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    block = 12; continue;
                case 4:
                    try {
                        i1 = api.java.lang.Integer.parseInt(arg1);
                        o2 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o2).$init();
                        o3 = "android.resource://";
                        ((api.java.lang.StringBuilder) o2).append(o3);
                        o3 = ((api.androidx.appcompat.widget.SuggestionsAdapter) self).mProviderContext;
                        o3 = ((api.android.content.Context) o3).getPackageName();
                        ((api.java.lang.StringBuilder) o2).append(o3);
                        o3 = "/";
                        ((api.java.lang.StringBuilder) o2).append(o3);
                        ((api.java.lang.StringBuilder) o2).append(i1);
                        o2 = ((api.java.lang.StringBuilder) o2).$toString();
                        o3 = ((api.androidx.appcompat.widget.SuggestionsAdapter) self).checkIconCache(o2);
                        if (o3 == null) { block = 6; continue; }
                    } catch (caught.api.java.lang.NumberFormatException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.android.content.res.Resources$NotFoundException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 5:
                    try {
                        return o3;
                    } catch (caught.api.java.lang.NumberFormatException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.android.content.res.Resources$NotFoundException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 6:
                    try {
                        o3 = ((api.androidx.appcompat.widget.SuggestionsAdapter) self).mProviderContext;
                        o1 = api.androidx.core.content.ContextCompat.getDrawable(o3, i1);
                        ((api.androidx.appcompat.widget.SuggestionsAdapter) self).storeInIconCache(o2, o1);
                    } catch (caught.api.java.lang.NumberFormatException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.android.content.res.Resources$NotFoundException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 7:
                    return o1;
                case 8:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Icon resource not found: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    o1 = "SuggestionsAdapter";
                    api.io.sentry.android.core.SentryLogcatAdapter.f(o1, arg1);
                    return o0;
                case 9:
                    o0 = ((api.androidx.appcompat.widget.SuggestionsAdapter) self).checkIconCache(arg1);
                    if (o0 == null) { block = 11; continue; }
                case 10:
                    return o0;
                case 11:
                    o0 = api.android.net.Uri.parse(arg1);
                    o0 = ((api.androidx.appcompat.widget.SuggestionsAdapter) self).getDrawable(o0);
                    ((api.androidx.appcompat.widget.SuggestionsAdapter) self).storeInIconCache(arg1, o0);
                case 12:
                    return o0;
            }
        }
    }

    /** getIcon1(Landroid/database/Cursor;)Landroid/graphics/drawable/Drawable; */
    public static Object getIcon1(Object self, Object arg1) throws Throwable {
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.widget.SuggestionsAdapter) self).mIconName1Col;
                    i1 = -1;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
                case 2:
                    arg1 = ((api.android.database.Cursor) arg1).getString(i0);
                    arg1 = ((api.androidx.appcompat.widget.SuggestionsAdapter) self).getDrawableFromResourceValue(arg1);
                    if (arg1 == null) { block = 4; continue; }
                case 3:
                    return arg1;
                case 4:
                    arg1 = ((api.androidx.appcompat.widget.SuggestionsAdapter) self).getDefaultIcon1();
                    return arg1;
            }
        }
    }

    /** getIcon2(Landroid/database/Cursor;)Landroid/graphics/drawable/Drawable; */
    public static Object getIcon2(Object self, Object arg1) throws Throwable {
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.widget.SuggestionsAdapter) self).mIconName2Col;
                    i1 = -1;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
                case 2:
                    arg1 = ((api.android.database.Cursor) arg1).getString(i0);
                    arg1 = ((api.androidx.appcompat.widget.SuggestionsAdapter) self).getDrawableFromResourceValue(arg1);
                    return arg1;
            }
        }
    }

    /** getStringOrNull(Landroid/database/Cursor;I)Ljava/lang/String; */
    public static Object getStringOrNull(Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i0 = 0, i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = -1;
                    i1 = 0;
                    o1 = null;
                    if (arg2 != i0) { block = 2; continue; }
                case 1:
                    return o1;
                case 2:
                    try {
                        arg1 = ((api.android.database.Cursor) arg1).getString(arg2);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    return arg1;
                case 4:
                    arg1 = caughtError;
                    oA1 = "SuggestionsAdapter";
                    o0 = "unexpected error retrieving valid column from cursor, did the remote process die?";
                    api.io.sentry.android.core.SentryLogcatAdapter.e(oA1, o0, arg1);
                    return o1;
            }
        }
    }

    /** setViewDrawable(Landroid/widget/ImageView;Landroid/graphics/drawable/Drawable;I)V */
    public static void setViewDrawable(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object oA3 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.widget.ImageView) arg1).setImageDrawable(arg2);
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    ((api.android.widget.ImageView) arg1).setVisibility(arg3);
                    block = 3; continue;
                case 2:
                    arg3 = 0;
                    oA3 = null;
                    ((api.android.widget.ImageView) arg1).setVisibility(arg3);
                    ((api.android.graphics.drawable.Drawable) arg2).setVisible(arg3, arg3);
                    iA1 = 1;
                    ((api.android.graphics.drawable.Drawable) arg2).setVisible(iA1, arg3);
                case 3:
                    return;
            }
        }
    }

    /** setViewText(Landroid/widget/TextView;Ljava/lang/CharSequence;)V */
    public static void setViewText(Object self, Object arg1, Object arg2) throws Throwable {
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.widget.TextView) arg1).setText(arg2);
                    iA2 = api.android.text.TextUtils.isEmpty(arg2);
                    if (iA2 == 0) { block = 2; continue; }
                case 1:
                    iA2 = 8;
                    ((api.android.view.View) arg1).setVisibility(iA2);
                    block = 3; continue;
                case 2:
                    iA2 = 0;
                    arg2 = null;
                    ((api.android.view.View) arg1).setVisibility(iA2);
                case 3:
                    return;
            }
        }
    }

    /** storeInIconCache(Ljava/lang/String;Landroid/graphics/drawable/Drawable;)V */
    public static void storeInIconCache(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.appcompat.widget.SuggestionsAdapter) self).mOutsideDrawablesCache;
                    arg2 = ((api.android.graphics.drawable.Drawable) arg2).getConstantState();
                    ((api.java.util.WeakHashMap) o0).put(arg1, arg2);
                case 2:
                    return;
            }
        }
    }

    /** updateSpinnerState(Landroid/database/Cursor;)V */
    public static void updateSpinnerState(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.android.database.Cursor) arg1).getExtras();
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                case 3:
                    if (arg1 == null) { block = 5; continue; }
                case 4:
                    o0 = "in_progress";
                    ((api.android.os.BaseBundle) arg1).getBoolean(o0);
                case 5:
                    return;
            }
        }
    }

    /** bindView(Landroid/view/View;Landroid/content/Context;Landroid/database/Cursor;)V */
    public static void bindView(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, iA2 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.android.view.View) arg1).getTag();
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.appcompat.widget.SuggestionsAdapter$ChildViewCache.class);
                    iA2 = ((api.androidx.appcompat.widget.SuggestionsAdapter) self).mFlagsCol;
                    i0 = -1;
                    i1 = 0;
                    o1 = null;
                    if (iA2 == i0) { block = 2; continue; }
                case 1:
                    iA2 = ((api.android.database.Cursor) arg3).getInt(iA2);
                    block = 3; continue;
                case 2:
                    iA2 = i1;
                case 3:
                    o0 = ((api.androidx.appcompat.widget.SuggestionsAdapter$ChildViewCache) arg1).mText1;
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    i0 = ((api.androidx.appcompat.widget.SuggestionsAdapter) self).mText1Col;
                    o0 = api.androidx.appcompat.widget.SuggestionsAdapter.getStringOrNull(arg3, i0);
                    o2 = ((api.androidx.appcompat.widget.SuggestionsAdapter$ChildViewCache) arg1).mText1;
                    ((api.androidx.appcompat.widget.SuggestionsAdapter) self).setViewText(o2, o0);
                case 5:
                    o0 = ((api.androidx.appcompat.widget.SuggestionsAdapter$ChildViewCache) arg1).mText2;
                    i2 = 2;
                    i3 = 1;
                    if (o0 == null) { block = 15; continue; }
                case 6:
                    i0 = ((api.androidx.appcompat.widget.SuggestionsAdapter) self).mText2UrlCol;
                    o0 = api.androidx.appcompat.widget.SuggestionsAdapter.getStringOrNull(arg3, i0);
                    if (o0 == null) { block = 8; continue; }
                case 7:
                    o0 = ((api.androidx.appcompat.widget.SuggestionsAdapter) self).formatUrl(o0);
                    block = 9; continue;
                case 8:
                    i0 = ((api.androidx.appcompat.widget.SuggestionsAdapter) self).mText2Col;
                    o0 = api.androidx.appcompat.widget.SuggestionsAdapter.getStringOrNull(arg3, i0);
                case 9:
                    i4 = api.android.text.TextUtils.isEmpty(o0);
                    if (i4 == 0) { block = 12; continue; }
                case 10:
                    o4 = ((api.androidx.appcompat.widget.SuggestionsAdapter$ChildViewCache) arg1).mText1;
                    if (o4 == null) { block = 14; continue; }
                case 11:
                    ((api.android.widget.TextView) o4).setSingleLine(i1);
                    o4 = ((api.androidx.appcompat.widget.SuggestionsAdapter$ChildViewCache) arg1).mText1;
                    ((api.android.widget.TextView) o4).setMaxLines(i2);
                    block = 14; continue;
                case 12:
                    o4 = ((api.androidx.appcompat.widget.SuggestionsAdapter$ChildViewCache) arg1).mText1;
                    if (o4 == null) { block = 14; continue; }
                case 13:
                    ((api.android.widget.TextView) o4).setSingleLine(i3);
                    o4 = ((api.androidx.appcompat.widget.SuggestionsAdapter$ChildViewCache) arg1).mText1;
                    ((api.android.widget.TextView) o4).setMaxLines(i3);
                case 14:
                    o4 = ((api.androidx.appcompat.widget.SuggestionsAdapter$ChildViewCache) arg1).mText2;
                    ((api.androidx.appcompat.widget.SuggestionsAdapter) self).setViewText(o4, o0);
                case 15:
                    o0 = ((api.androidx.appcompat.widget.SuggestionsAdapter$ChildViewCache) arg1).mIcon1;
                    if (o0 == null) { block = 17; continue; }
                case 16:
                    o4 = ((api.androidx.appcompat.widget.SuggestionsAdapter) self).getIcon1(arg3);
                    i5 = 4;
                    ((api.androidx.appcompat.widget.SuggestionsAdapter) self).setViewDrawable(o0, o4, i5);
                case 17:
                    o0 = ((api.androidx.appcompat.widget.SuggestionsAdapter$ChildViewCache) arg1).mIcon2;
                    i4 = 8;
                    if (o0 == null) { block = 19; continue; }
                case 18:
                    arg3 = ((api.androidx.appcompat.widget.SuggestionsAdapter) self).getIcon2(arg3);
                    ((api.androidx.appcompat.widget.SuggestionsAdapter) self).setViewDrawable(o0, arg3, i4);
                case 19:
                    iA3 = ((api.androidx.appcompat.widget.SuggestionsAdapter) self).mQueryRefinement;
                    if (iA3 == i2) { block = 24; continue; }
                case 20:
                    if (iA3 != i3) { block = 23; continue; }
                case 21:
                    iA2 = iA2 & i3;
                    if (iA2 == 0) { block = 23; continue; }
                case 22:
                    block = 24; continue;
                case 23:
                    arg1 = ((api.androidx.appcompat.widget.SuggestionsAdapter$ChildViewCache) arg1).mIconRefine;
                    ((api.android.widget.ImageView) arg1).setVisibility(i4);
                    block = 25; continue;
                case 24:
                    arg2 = ((api.androidx.appcompat.widget.SuggestionsAdapter$ChildViewCache) arg1).mIconRefine;
                    ((api.android.widget.ImageView) arg2).setVisibility(i1);
                    arg2 = ((api.androidx.appcompat.widget.SuggestionsAdapter$ChildViewCache) arg1).mIconRefine;
                    arg3 = ((api.androidx.appcompat.widget.SuggestionsAdapter$ChildViewCache) arg1).mText1;
                    arg3 = ((api.android.widget.TextView) arg3).getText();
                    ((api.android.view.View) arg2).setTag(arg3);
                    arg1 = ((api.androidx.appcompat.widget.SuggestionsAdapter$ChildViewCache) arg1).mIconRefine;
                    ((api.android.view.View) arg1).setOnClickListener(self);
                case 25:
                    return;
            }
        }
    }

    /** changeCursor(Landroid/database/Cursor;)V */
    public static void changeCursor(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.widget.SuggestionsAdapter) self).mClosed;
                    o1 = "SuggestionsAdapter";
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    o0 = "Tried to change cursor after adapter was closed.";
                    api.io.sentry.android.core.SentryLogcatAdapter.f(o1, o0);
                    if (arg1 == null) { block = 3; continue; }
                case 2:
                    ((api.android.database.Cursor) arg1).close();
                case 3:
                    return;
                case 4:
                    try {
                        ((api.androidx.cursoradapter.widget.CursorAdapter) self).$parent$changeCursor(arg1);
                        if (arg1 == null) { block = 8; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 5:
                    try {
                        o0 = "suggest_text_1";
                        i0 = ((api.android.database.Cursor) arg1).getColumnIndex(o0);
                        ((api.androidx.appcompat.widget.SuggestionsAdapter) self).mText1Col = i0;
                        o0 = "suggest_text_2";
                        i0 = ((api.android.database.Cursor) arg1).getColumnIndex(o0);
                        ((api.androidx.appcompat.widget.SuggestionsAdapter) self).mText2Col = i0;
                        o0 = "suggest_text_2_url";
                        i0 = ((api.android.database.Cursor) arg1).getColumnIndex(o0);
                        ((api.androidx.appcompat.widget.SuggestionsAdapter) self).mText2UrlCol = i0;
                        o0 = "suggest_icon_1";
                        i0 = ((api.android.database.Cursor) arg1).getColumnIndex(o0);
                        ((api.androidx.appcompat.widget.SuggestionsAdapter) self).mIconName1Col = i0;
                        o0 = "suggest_icon_2";
                        i0 = ((api.android.database.Cursor) arg1).getColumnIndex(o0);
                        ((api.androidx.appcompat.widget.SuggestionsAdapter) self).mIconName2Col = i0;
                        o0 = "suggest_flags";
                        iA1 = ((api.android.database.Cursor) arg1).getColumnIndex(o0);
                        ((api.androidx.appcompat.widget.SuggestionsAdapter) self).mFlagsCol = iA1;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 6:
                    block = 8; continue;
                case 7:
                    arg1 = caughtError;
                    o0 = "error changing cursor and caching columns";
                    api.io.sentry.android.core.SentryLogcatAdapter.e(o1, o0, arg1);
                case 8:
                    return;
            }
        }
    }

    /** close()V */
    public static void close(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.androidx.appcompat.widget.SuggestionsAdapter) self).changeCursor(o0);
        i0 = 1;
        ((api.androidx.appcompat.widget.SuggestionsAdapter) self).mClosed = i0;
        return;
    }

    /** convertToString(Landroid/database/Cursor;)Ljava/lang/CharSequence; */
    public static Object convertToString(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    o1 = "suggest_intent_query";
                    o1 = api.androidx.appcompat.widget.SuggestionsAdapter.getColumnString(arg1, o1);
                    if (o1 == null) { block = 4; continue; }
                case 3:
                    return o1;
                case 4:
                    o1 = ((api.androidx.appcompat.widget.SuggestionsAdapter) self).mSearchable;
                    i1 = ((api.android.app.SearchableInfo) o1).shouldRewriteQueryFromData();
                    if (i1 == 0) { block = 7; continue; }
                case 5:
                    o1 = "suggest_intent_data";
                    o1 = api.androidx.appcompat.widget.SuggestionsAdapter.getColumnString(arg1, o1);
                    if (o1 == null) { block = 7; continue; }
                case 6:
                    return o1;
                case 7:
                    o1 = ((api.androidx.appcompat.widget.SuggestionsAdapter) self).mSearchable;
                    i1 = ((api.android.app.SearchableInfo) o1).shouldRewriteQueryFromText();
                    if (i1 == 0) { block = 10; continue; }
                case 8:
                    o1 = "suggest_text_1";
                    arg1 = api.androidx.appcompat.widget.SuggestionsAdapter.getColumnString(arg1, o1);
                    if (arg1 == null) { block = 10; continue; }
                case 9:
                    return arg1;
                case 10:
                    return o0;
            }
        }
    }

    /** getDrawableFromResourceUri(Landroid/net/Uri;)Landroid/graphics/drawable/Drawable; */
    public static Object getDrawableFromResourceUri(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.net.Uri) arg1).getAuthority();
                    i1 = api.android.text.TextUtils.isEmpty(o0);
                    if (i1 != 0) { block = 15; continue; }
                case 1:
                    try {
                        o1 = ((api.androidx.appcompat.widget.SuggestionsAdapter) self).mProviderContext;
                        o1 = ((api.android.content.Context) o1).getPackageManager();
                        o1 = ((api.android.content.pm.PackageManager) o1).getResourcesForApplication(o0);
                    } catch (caught.api.android.content.pm.PackageManager$NameNotFoundException error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 2:
                    o2 = ((api.android.net.Uri) arg1).getPathSegments();
                    if (o2 == null) { block = 13; continue; }
                case 3:
                    i3 = ((api.java.util.List) o2).size();
                    i4 = 0;
                    o4 = null;
                    i5 = 1;
                    if (i3 != i5) { block = 7; continue; }
                case 4:
                    try {
                        o0 = ((api.java.util.List) o2).get(i4);
                        o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
                        i0 = api.java.lang.Integer.parseInt(o0);
                    } catch (caught.api.java.lang.NumberFormatException error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    block = 9; continue;
                case 6:
                    o0 = api.java.io.FileNotFoundException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Single path segment is not a resource ID: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.io.FileNotFoundException) o0).$init(arg1);
                    throw (Throwable) o0;
                case 7:
                    i6 = 2;
                    if (i3 != i6) { block = 12; continue; }
                case 8:
                    o3 = ((api.java.util.List) o2).get(i5);
                    o3 = bridge.Runtime.cast(o3, api.java.lang.String.class);
                    o2 = ((api.java.util.List) o2).get(i4);
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    i0 = ((api.android.content.res.Resources) o1).getIdentifier(o3, o2, o0);
                case 9:
                    if (i0 == 0) { block = 11; continue; }
                case 10:
                    arg1 = ((api.android.content.res.Resources) o1).getDrawable(i0);
                    return arg1;
                case 11:
                    o0 = api.java.io.FileNotFoundException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "No resource found for: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.io.FileNotFoundException) o0).$init(arg1);
                    throw (Throwable) o0;
                case 12:
                    o0 = api.java.io.FileNotFoundException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "More than two path segments: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.io.FileNotFoundException) o0).$init(arg1);
                    throw (Throwable) o0;
                case 13:
                    o0 = api.java.io.FileNotFoundException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "No path: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.io.FileNotFoundException) o0).$init(arg1);
                    throw (Throwable) o0;
                case 14:
                    o0 = api.java.io.FileNotFoundException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "No package found for authority: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.io.FileNotFoundException) o0).$init(arg1);
                    throw (Throwable) o0;
                case 15:
                    o0 = api.java.io.FileNotFoundException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "No authority: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.io.FileNotFoundException) o0).$init(arg1);
                    throw (Throwable) o0;
            }
        }
    }

    /** getDropDownView(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View; */
    public static Object getDropDownView(Object self, int arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, oA1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        oA1 = ((api.androidx.cursoradapter.widget.CursorAdapter) self).$parent$getDropDownView(arg1, arg2, arg3);
                    } catch (caught.api.java.lang.RuntimeException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return oA1;
                case 2:
                    oA1 = caughtError;
                    arg2 = "SuggestionsAdapter";
                    o0 = "Search suggestions cursor threw exception.";
                    api.io.sentry.android.core.SentryLogcatAdapter.g(arg2, o0, oA1);
                    arg2 = ((api.androidx.appcompat.widget.SuggestionsAdapter) self).mProviderContext;
                    o0 = ((api.androidx.cursoradapter.widget.CursorAdapter) self).getCursor();
                    arg2 = ((api.androidx.cursoradapter.widget.ResourceCursorAdapter) self).newDropDownView(arg2, o0, arg3);
                    if (arg2 == null) { block = 4; continue; }
                case 3:
                    arg3 = ((api.android.view.View) arg2).getTag();
                    arg3 = bridge.Runtime.cast(arg3, api.androidx.appcompat.widget.SuggestionsAdapter$ChildViewCache.class);
                    arg3 = ((api.androidx.appcompat.widget.SuggestionsAdapter$ChildViewCache) arg3).mText1;
                    oA1 = ((api.java.lang.Object) oA1).$toString();
                    ((api.android.widget.TextView) arg3).setText(oA1);
                case 4:
                    return arg2;
            }
        }
    }

    /** getQueryRefinement()I */
    public static int getQueryRefinement(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.appcompat.widget.SuggestionsAdapter) self).mQueryRefinement;
        return i0;
    }

    /** getSearchManagerSuggestions(Landroid/app/SearchableInfo;Ljava/lang/String;I)Landroid/database/Cursor; */
    public static Object getSearchManagerSuggestions(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i0 = 0, i5 = 0, i8 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    o1 = ((api.android.app.SearchableInfo) arg1).getSuggestAuthority();
                    if (o1 != null) { block = 4; continue; }
                case 3:
                    return o0;
                case 4:
                    o2 = api.android.net.Uri$Builder.$allocate();
                    ((api.android.net.Uri$Builder) o2).$init();
                    o3 = "content";
                    o2 = ((api.android.net.Uri$Builder) o2).scheme(o3);
                    o1 = ((api.android.net.Uri$Builder) o2).authority(o1);
                    o2 = "";
                    o1 = ((api.android.net.Uri$Builder) o1).query(o2);
                    o1 = ((api.android.net.Uri$Builder) o1).fragment(o2);
                    o2 = ((api.android.app.SearchableInfo) arg1).getSuggestPath();
                    if (o2 == null) { block = 6; continue; }
                case 5:
                    ((api.android.net.Uri$Builder) o1).appendEncodedPath(o2);
                case 6:
                    o2 = "search_suggest_query";
                    ((api.android.net.Uri$Builder) o1).appendPath(o2);
                    o6 = ((api.android.app.SearchableInfo) arg1).getSuggestSelection();
                    if (o6 == null) { block = 9; continue; }
                case 7:
                    iA1 = 1;
                    o0 = new api.java.lang.String[iA1];
                    iA1 = 0;
                    arg1 = null;
                    ((Object[]) o0)[iA1] = arg2;
                case 8:
                    o7 = o0;
                    block = 10; continue;
                case 9:
                    ((api.android.net.Uri$Builder) o1).appendPath(arg2);
                    block = 8; continue;
                case 10:
                    if (arg3 <= 0) { block = 12; continue; }
                case 11:
                    arg1 = "limit";
                    arg2 = api.java.lang.String.valueOf$2(arg3);
                    ((api.android.net.Uri$Builder) o1).appendQueryParameter(arg1, arg2);
                case 12:
                    o4 = ((api.android.net.Uri$Builder) o1).build();
                    arg1 = ((api.androidx.appcompat.widget.SuggestionsAdapter) self).mProviderContext;
                    o3 = ((api.android.content.Context) arg1).getContentResolver();
                    i5 = 0;
                    o5 = null;
                    i8 = 0;
                    o8 = null;
                    arg1 = ((api.android.content.ContentResolver) o3).query(o4, o5, o6, o7, o8);
                    return arg1;
            }
        }
    }

    /** getView(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View; */
    public static Object getView(Object self, int arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, oA1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        oA1 = ((api.androidx.cursoradapter.widget.CursorAdapter) self).$parent$getView(arg1, arg2, arg3);
                    } catch (caught.api.java.lang.RuntimeException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return oA1;
                case 2:
                    oA1 = caughtError;
                    arg2 = "SuggestionsAdapter";
                    o0 = "Search suggestions cursor threw exception.";
                    api.io.sentry.android.core.SentryLogcatAdapter.g(arg2, o0, oA1);
                    arg2 = ((api.androidx.appcompat.widget.SuggestionsAdapter) self).mProviderContext;
                    o0 = ((api.androidx.cursoradapter.widget.CursorAdapter) self).getCursor();
                    arg2 = ((api.androidx.appcompat.widget.SuggestionsAdapter) self).newView(arg2, o0, arg3);
                    if (arg2 == null) { block = 4; continue; }
                case 3:
                    arg3 = ((api.android.view.View) arg2).getTag();
                    arg3 = bridge.Runtime.cast(arg3, api.androidx.appcompat.widget.SuggestionsAdapter$ChildViewCache.class);
                    arg3 = ((api.androidx.appcompat.widget.SuggestionsAdapter$ChildViewCache) arg3).mText1;
                    oA1 = ((api.java.lang.Object) oA1).$toString();
                    ((api.android.widget.TextView) arg3).setText(oA1);
                case 4:
                    return arg2;
            }
        }
    }

    /** hasStableIds()Z */
    public static int hasStableIds(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }

    /** newView(Landroid/content/Context;Landroid/database/Cursor;Landroid/view/ViewGroup;)Landroid/view/View; */
    public static Object newView(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA2 = 0, iA3 = 0;
        arg1 = ((api.androidx.cursoradapter.widget.ResourceCursorAdapter) self).$parent$newView(arg1, arg2, arg3);
        arg2 = api.androidx.appcompat.widget.SuggestionsAdapter$ChildViewCache.$allocate();
        ((api.androidx.appcompat.widget.SuggestionsAdapter$ChildViewCache) arg2).$init(arg1);
        ((api.android.view.View) arg1).setTag(arg2);
        iA2 = api.androidx.appcompat.R$id.edit_query;
        arg2 = ((api.android.view.View) arg1).findViewById(iA2);
        arg2 = bridge.Runtime.cast(arg2, api.android.widget.ImageView.class);
        iA3 = ((api.androidx.appcompat.widget.SuggestionsAdapter) self).mCommitIconResId;
        ((api.android.widget.ImageView) arg2).setImageResource(iA3);
        return arg1;
    }

    /** notifyDataSetChanged()V */
    public static void notifyDataSetChanged(Object self) throws Throwable {
        Object o0 = null;
        ((api.android.widget.BaseAdapter) self).$parent$notifyDataSetChanged();
        o0 = ((api.androidx.cursoradapter.widget.CursorAdapter) self).getCursor();
        ((api.androidx.appcompat.widget.SuggestionsAdapter) self).updateSpinnerState(o0);
        return;
    }

    /** notifyDataSetInvalidated()V */
    public static void notifyDataSetInvalidated(Object self) throws Throwable {
        Object o0 = null;
        ((api.android.widget.BaseAdapter) self).$parent$notifyDataSetInvalidated();
        o0 = ((api.androidx.cursoradapter.widget.CursorAdapter) self).getCursor();
        ((api.androidx.appcompat.widget.SuggestionsAdapter) self).updateSpinnerState(o0);
        return;
    }

    /** onClick(Landroid/view/View;)V */
    public static void onClick(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.android.view.View) arg1).getTag();
                    i0 = (arg1 instanceof api.java.lang.CharSequence ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.appcompat.widget.SuggestionsAdapter) self).mSearchView;
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.CharSequence.class);
                    ((api.androidx.appcompat.widget.SearchView) o0).onQueryRefine(arg1);
                case 2:
                    return;
            }
        }
    }

    /** runQueryOnBackgroundThread(Ljava/lang/CharSequence;)Landroid/database/Cursor; */
    public static Object runQueryOnBackgroundThread(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = "";
                    block = 3; continue;
                case 2:
                    arg1 = ((api.java.lang.CharSequence) arg1).$toString();
                case 3:
                    o0 = ((api.androidx.appcompat.widget.SuggestionsAdapter) self).mSearchView;
                    i0 = ((api.android.view.View) o0).getVisibility();
                    i1 = 0;
                    o1 = null;
                    if (i0 != 0) { block = 10; continue; }
                case 4:
                    o0 = ((api.androidx.appcompat.widget.SuggestionsAdapter) self).mSearchView;
                    i0 = ((api.android.view.View) o0).getWindowVisibility();
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    block = 10; continue;
                case 6:
                    try {
                        o0 = ((api.androidx.appcompat.widget.SuggestionsAdapter) self).mSearchable;
                        i2 = 50;
                        arg1 = ((api.androidx.appcompat.widget.SuggestionsAdapter) self).getSearchManagerSuggestions(o0, arg1, i2);
                        if (arg1 == null) { block = 10; continue; }
                    } catch (caught.api.java.lang.RuntimeException error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 7:
                    try {
                        ((api.android.database.Cursor) arg1).getCount();
                    } catch (caught.api.java.lang.RuntimeException error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 8:
                    return arg1;
                case 9:
                    arg1 = caughtError;
                    o0 = "SuggestionsAdapter";
                    o2 = "Search suggestions query threw an exception.";
                    api.io.sentry.android.core.SentryLogcatAdapter.g(o0, o2, arg1);
                case 10:
                    return o1;
            }
        }
    }

    /** setQueryRefinement(I)V */
    public static void setQueryRefinement(Object self, int arg1) throws Throwable {
        ((api.androidx.appcompat.widget.SuggestionsAdapter) self).mQueryRefinement = arg1;
        return;
    }
}
