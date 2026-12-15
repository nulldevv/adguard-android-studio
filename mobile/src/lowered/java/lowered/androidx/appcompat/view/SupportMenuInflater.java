package lowered.androidx.appcompat.view;

/** SupportMenuInflater.java (androidx.appcompat.view.SupportMenuInflater) */
public final class SupportMenuInflater {
    /** [Ljava/lang/Class; */
    public static Object[] ACTION_PROVIDER_CONSTRUCTOR_SIGNATURE;
    /** [Ljava/lang/Class; */
    public static Object[] ACTION_VIEW_CONSTRUCTOR_SIGNATURE;
    public static final String LOG_TAG = "SupportMenuInflater";
    public static final int NO_ID = 0;
    public static final String XML_GROUP = "group";
    public static final String XML_ITEM = "item";
    public static final String XML_MENU = "menu";
    /** [Ljava/lang/Object; */
    public Object[] mActionProviderConstructorArguments;
    /** [Ljava/lang/Object; */
    public Object[] mActionViewConstructorArguments;
    /** Landroid/content/Context; */
    public Object mContext;
    /** Ljava/lang/Object; */
    public Object mRealOwner;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.android.content.Context.class;
        o0 = new api.java.lang.Class[] {(api.java.lang.Class) o0};
        api.androidx.appcompat.view.SupportMenuInflater.ACTION_VIEW_CONSTRUCTOR_SIGNATURE = o0;
        api.androidx.appcompat.view.SupportMenuInflater.ACTION_PROVIDER_CONSTRUCTOR_SIGNATURE = o0;
        return;
    }

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.android.view.MenuInflater) self).$init(arg1);
        ((api.androidx.appcompat.view.SupportMenuInflater) self).mContext = arg1;
        arg1 = new api.java.lang.Object[] {(api.java.lang.Object) arg1};
        ((api.androidx.appcompat.view.SupportMenuInflater) self).mActionViewConstructorArguments = arg1;
        ((api.androidx.appcompat.view.SupportMenuInflater) self).mActionProviderConstructorArguments = arg1;
        return;
    }

    /** findRealOwner(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object findRealOwner(Object self, Object arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.android.app.Activity ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return arg1;
                case 2:
                    i0 = (arg1 instanceof api.android.content.ContextWrapper ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    arg1 = bridge.Runtime.cast(arg1, api.android.content.ContextWrapper.class);
                    arg1 = ((api.android.content.ContextWrapper) arg1).getBaseContext();
                    arg1 = ((api.androidx.appcompat.view.SupportMenuInflater) self).findRealOwner(arg1);
                case 4:
                    return arg1;
            }
        }
    }

    /** parseMenu(Lorg/xmlpull/v1/XmlPullParser;Landroid/util/AttributeSet;Landroid/view/Menu;)V */
    public static void parseMenu(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o2 = null, o4 = null, o5 = null, o8 = null, o9 = null, o10 = null;
        int i1 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i9 = 0, i10 = 0, i11 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.appcompat.view.SupportMenuInflater$MenuState.$allocate();
                    ((api.androidx.appcompat.view.SupportMenuInflater$MenuState) o0).$init(self, arg3);
                    iA3 = ((api.org.xmlpull.v1.XmlPullParser) arg1).getEventType();
                case 1:
                    i1 = 2;
                    o2 = "menu";
                    i3 = 1;
                    if (iA3 != i1) { block = 5; continue; }
                case 2:
                    arg3 = ((api.org.xmlpull.v1.XmlPullParser) arg1).getName();
                    i4 = ((api.java.lang.String) arg3).$equals(o2);
                    if (i4 == 0) { block = 4; continue; }
                case 3:
                    iA3 = ((api.org.xmlpull.v1.XmlPullParser) arg1).next();
                    block = 6; continue;
                case 4:
                    arg1 = api.java.lang.RuntimeException.$allocate();
                    arg2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg2).$init();
                    o0 = "Expecting menu, got ";
                    ((api.java.lang.StringBuilder) arg2).append(o0);
                    ((api.java.lang.StringBuilder) arg2).append(arg3);
                    arg2 = ((api.java.lang.StringBuilder) arg2).$toString();
                    ((api.java.lang.RuntimeException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 5:
                    iA3 = ((api.org.xmlpull.v1.XmlPullParser) arg1).next();
                    if (iA3 != i3) { block = 1; continue; }
                case 6:
                    i4 = 0;
                    o4 = null;
                    i5 = 0;
                    o5 = null;
                    i6 = i4;
                    i7 = i6;
                    o8 = o5;
                case 7:
                    if (i6 != 0) { block = 36; continue; }
                case 8:
                    if (iA3 == i3) { block = 35; continue; }
                case 9:
                    o9 = "item";
                    o10 = "group";
                    if (iA3 == i1) { block = 25; continue; }
                case 10:
                    i11 = 3;
                    if (iA3 == i11) { block = 12; continue; }
                case 11:
                    block = 34; continue;
                case 12:
                    arg3 = ((api.org.xmlpull.v1.XmlPullParser) arg1).getName();
                    if (i7 == 0) { block = 15; continue; }
                case 13:
                    i11 = ((api.java.lang.String) arg3).$equals(o8);
                    if (i11 == 0) { block = 15; continue; }
                case 14:
                    i7 = i4;
                    o8 = o5;
                    block = 34; continue;
                case 15:
                    i10 = ((api.java.lang.String) arg3).$equals(o10);
                    if (i10 == 0) { block = 17; continue; }
                case 16:
                    ((api.androidx.appcompat.view.SupportMenuInflater$MenuState) o0).resetGroup();
                    block = 34; continue;
                case 17:
                    i9 = ((api.java.lang.String) arg3).$equals(o9);
                    if (i9 == 0) { block = 23; continue; }
                case 18:
                    iA3 = ((api.androidx.appcompat.view.SupportMenuInflater$MenuState) o0).hasAddedItem();
                    if (iA3 != 0) { block = 34; continue; }
                case 19:
                    arg3 = ((api.androidx.appcompat.view.SupportMenuInflater$MenuState) o0).itemActionProvider;
                    if (arg3 == null) { block = 22; continue; }
                case 20:
                    iA3 = ((api.androidx.core.view.ActionProvider) arg3).hasSubMenu();
                    if (iA3 == 0) { block = 22; continue; }
                case 21:
                    ((api.androidx.appcompat.view.SupportMenuInflater$MenuState) o0).addSubMenuItem();
                    block = 34; continue;
                case 22:
                    ((api.androidx.appcompat.view.SupportMenuInflater$MenuState) o0).addItem();
                    block = 34; continue;
                case 23:
                    iA3 = ((api.java.lang.String) arg3).$equals(o2);
                    if (iA3 == 0) { block = 34; continue; }
                case 24:
                    i6 = i3;
                    block = 34; continue;
                case 25:
                    if (i7 == 0) { block = 27; continue; }
                case 26:
                    block = 34; continue;
                case 27:
                    arg3 = ((api.org.xmlpull.v1.XmlPullParser) arg1).getName();
                    i10 = ((api.java.lang.String) arg3).$equals(o10);
                    if (i10 == 0) { block = 29; continue; }
                case 28:
                    ((api.androidx.appcompat.view.SupportMenuInflater$MenuState) o0).readGroup(arg2);
                    block = 34; continue;
                case 29:
                    i9 = ((api.java.lang.String) arg3).$equals(o9);
                    if (i9 == 0) { block = 31; continue; }
                case 30:
                    ((api.androidx.appcompat.view.SupportMenuInflater$MenuState) o0).readItem(arg2);
                    block = 34; continue;
                case 31:
                    i9 = ((api.java.lang.String) arg3).$equals(o2);
                    if (i9 == 0) { block = 33; continue; }
                case 32:
                    arg3 = ((api.androidx.appcompat.view.SupportMenuInflater$MenuState) o0).addSubMenuItem();
                    ((api.androidx.appcompat.view.SupportMenuInflater) self).parseMenu(arg1, arg2, arg3);
                    block = 34; continue;
                case 33:
                    o8 = arg3;
                    i7 = i3;
                case 34:
                    iA3 = ((api.org.xmlpull.v1.XmlPullParser) arg1).next();
                    block = 7; continue;
                case 35:
                    arg1 = api.java.lang.RuntimeException.$allocate();
                    arg2 = "Unexpected end of document";
                    ((api.java.lang.RuntimeException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 36:
                    return;
            }
        }
    }

    /** getRealOwner()Ljava/lang/Object; */
    public static Object getRealOwner(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.view.SupportMenuInflater) self).mRealOwner;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.appcompat.view.SupportMenuInflater) self).mContext;
                    o0 = ((api.androidx.appcompat.view.SupportMenuInflater) self).findRealOwner(o0);
                    ((api.androidx.appcompat.view.SupportMenuInflater) self).mRealOwner = o0;
                case 2:
                    o0 = ((api.androidx.appcompat.view.SupportMenuInflater) self).mRealOwner;
                    return o0;
            }
        }
    }

    /** inflate(ILandroid/view/Menu;)V */
    public static void inflate(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, oA1 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "Error inflating menu XML";
                    i1 = (arg2 instanceof api.androidx.core.internal.view.SupportMenu ? 1 : 0);
                    if (i1 != 0) { block = 2; continue; }
                case 1:
                    ((api.android.view.MenuInflater) self).$parent$inflate(arg1, arg2);
                    return;
                case 2:
                    i1 = 0;
                    o1 = null;
                    i2 = 0;
                    o2 = null;
                case 3:
                    try {
                        o3 = ((api.androidx.appcompat.view.SupportMenuInflater) self).mContext;
                        o3 = ((api.android.content.Context) o3).getResources();
                        o1 = ((api.android.content.res.Resources) o3).getLayout(arg1);
                        oA1 = api.android.util.Xml.asAttributeSet(o1);
                        i3 = (arg2 instanceof api.androidx.appcompat.view.menu.MenuBuilder ? 1 : 0);
                        if (i3 == 0) { block = 9; continue; }
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 4:
                    try {
                        o3 = arg2;
                        o3 = bridge.Runtime.cast(o3, api.androidx.appcompat.view.menu.MenuBuilder.class);
                        i4 = ((api.androidx.appcompat.view.menu.MenuBuilder) o3).isDispatchingItemsChanged();
                        if (i4 == 0) { block = 9; continue; }
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    try {
                        ((api.androidx.appcompat.view.menu.MenuBuilder) o3).stopDispatchingItemsChanged();
                        i2 = 1;
                        block = 9; continue;
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 6:
                    try {
                        oA1 = caughtError;
                        block = 17; continue;
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 7:
                    try {
                        oA1 = caughtError;
                        block = 15; continue;
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 8:
                    try {
                        oA1 = caughtError;
                        block = 16; continue;
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 9:
                    try {
                        ((api.androidx.appcompat.view.SupportMenuInflater) self).parseMenu(o1, oA1, arg2);
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 10:
                    if (i2 == 0) { block = 12; continue; }
                case 11:
                    arg2 = bridge.Runtime.cast(arg2, api.androidx.appcompat.view.menu.MenuBuilder.class);
                    ((api.androidx.appcompat.view.menu.MenuBuilder) arg2).startDispatchingItemsChanged();
                case 12:
                    if (o1 == null) { block = 14; continue; }
                case 13:
                    ((api.android.content.res.XmlResourceParser) o1).close();
                case 14:
                    return;
                case 15:
                    try {
                        o3 = api.android.view.InflateException.$allocate();
                        ((api.android.view.InflateException) o3).$init(o0, oA1);
                        throw (Throwable) o3;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 16:
                    try {
                        o3 = api.android.view.InflateException.$allocate();
                        ((api.android.view.InflateException) o3).$init(o0, oA1);
                        throw (Throwable) o3;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 17:
                    if (i2 == 0) { block = 19; continue; }
                case 18:
                    arg2 = bridge.Runtime.cast(arg2, api.androidx.appcompat.view.menu.MenuBuilder.class);
                    ((api.androidx.appcompat.view.menu.MenuBuilder) arg2).startDispatchingItemsChanged();
                case 19:
                    if (o1 == null) { block = 21; continue; }
                case 20:
                    ((api.android.content.res.XmlResourceParser) o1).close();
                case 21:
                    throw (Throwable) oA1;
            }
        }
    }
}
