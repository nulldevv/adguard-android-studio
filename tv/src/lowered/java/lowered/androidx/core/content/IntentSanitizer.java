package lowered.androidx.core.content;

/** IntentSanitizer.java (androidx.core.content.IntentSanitizer) */
public final class IntentSanitizer {
    public static final String TAG = "IntentSanitizer";
    public boolean mAllowAnyComponent;
    public boolean mAllowClipDataText;
    public boolean mAllowIdentifier;
    public boolean mAllowSelector;
    public boolean mAllowSourceBounds;
    /** Landroidx/core/util/Predicate; */
    public Object mAllowedActions;
    /** Landroidx/core/util/Predicate; */
    public Object mAllowedCategories;
    /** Landroidx/core/util/Predicate; */
    public Object mAllowedClipData;
    /** Landroidx/core/util/Predicate; */
    public Object mAllowedClipDataUri;
    /** Landroidx/core/util/Predicate; */
    public Object mAllowedComponents;
    /** Landroidx/core/util/Predicate; */
    public Object mAllowedData;
    /** Ljava/util/Map; */
    public Object mAllowedExtras;
    public int mAllowedFlags;
    /** Landroidx/core/util/Predicate; */
    public Object mAllowedPackages;
    /** Landroidx/core/util/Predicate; */
    public Object mAllowedTypes;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** <init>(Landroidx/core/content/IntentSanitizer$1;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.androidx.core.content.IntentSanitizer) self).$init();
        return;
    }

    /** a(Ljava/lang/String;)V */
    public static void a(Object arg1) throws Throwable {
        api.androidx.core.content.IntentSanitizer.lambda$sanitizeByThrowing$1(arg1);
        return;
    }

    /** access$1002(Landroidx/core/content/IntentSanitizer;Z)Z */
    public static int access$1002(Object arg1, int arg2) throws Throwable {
        ((api.androidx.core.content.IntentSanitizer) arg1).mAllowClipDataText = arg2;
        return arg2;
    }

    /** access$102(Landroidx/core/content/IntentSanitizer;I)I */
    public static int access$102(Object arg1, int arg2) throws Throwable {
        ((api.androidx.core.content.IntentSanitizer) arg1).mAllowedFlags = arg2;
        return arg2;
    }

    /** access$1102(Landroidx/core/content/IntentSanitizer;Landroidx/core/util/Predicate;)Landroidx/core/util/Predicate; */
    public static Object access$1102(Object arg1, Object arg2) throws Throwable {
        ((api.androidx.core.content.IntentSanitizer) arg1).mAllowedClipDataUri = arg2;
        return arg2;
    }

    /** access$1202(Landroidx/core/content/IntentSanitizer;Landroidx/core/util/Predicate;)Landroidx/core/util/Predicate; */
    public static Object access$1202(Object arg1, Object arg2) throws Throwable {
        ((api.androidx.core.content.IntentSanitizer) arg1).mAllowedClipData = arg2;
        return arg2;
    }

    /** access$1302(Landroidx/core/content/IntentSanitizer;Z)Z */
    public static int access$1302(Object arg1, int arg2) throws Throwable {
        ((api.androidx.core.content.IntentSanitizer) arg1).mAllowIdentifier = arg2;
        return arg2;
    }

    /** access$1402(Landroidx/core/content/IntentSanitizer;Z)Z */
    public static int access$1402(Object arg1, int arg2) throws Throwable {
        ((api.androidx.core.content.IntentSanitizer) arg1).mAllowSelector = arg2;
        return arg2;
    }

    /** access$1502(Landroidx/core/content/IntentSanitizer;Z)Z */
    public static int access$1502(Object arg1, int arg2) throws Throwable {
        ((api.androidx.core.content.IntentSanitizer) arg1).mAllowSourceBounds = arg2;
        return arg2;
    }

    /** access$202(Landroidx/core/content/IntentSanitizer;Landroidx/core/util/Predicate;)Landroidx/core/util/Predicate; */
    public static Object access$202(Object arg1, Object arg2) throws Throwable {
        ((api.androidx.core.content.IntentSanitizer) arg1).mAllowedActions = arg2;
        return arg2;
    }

    /** access$302(Landroidx/core/content/IntentSanitizer;Landroidx/core/util/Predicate;)Landroidx/core/util/Predicate; */
    public static Object access$302(Object arg1, Object arg2) throws Throwable {
        ((api.androidx.core.content.IntentSanitizer) arg1).mAllowedData = arg2;
        return arg2;
    }

    /** access$402(Landroidx/core/content/IntentSanitizer;Landroidx/core/util/Predicate;)Landroidx/core/util/Predicate; */
    public static Object access$402(Object arg1, Object arg2) throws Throwable {
        ((api.androidx.core.content.IntentSanitizer) arg1).mAllowedTypes = arg2;
        return arg2;
    }

    /** access$502(Landroidx/core/content/IntentSanitizer;Landroidx/core/util/Predicate;)Landroidx/core/util/Predicate; */
    public static Object access$502(Object arg1, Object arg2) throws Throwable {
        ((api.androidx.core.content.IntentSanitizer) arg1).mAllowedCategories = arg2;
        return arg2;
    }

    /** access$602(Landroidx/core/content/IntentSanitizer;Landroidx/core/util/Predicate;)Landroidx/core/util/Predicate; */
    public static Object access$602(Object arg1, Object arg2) throws Throwable {
        ((api.androidx.core.content.IntentSanitizer) arg1).mAllowedPackages = arg2;
        return arg2;
    }

    /** access$702(Landroidx/core/content/IntentSanitizer;Z)Z */
    public static int access$702(Object arg1, int arg2) throws Throwable {
        ((api.androidx.core.content.IntentSanitizer) arg1).mAllowAnyComponent = arg2;
        return arg2;
    }

    /** access$802(Landroidx/core/content/IntentSanitizer;Landroidx/core/util/Predicate;)Landroidx/core/util/Predicate; */
    public static Object access$802(Object arg1, Object arg2) throws Throwable {
        ((api.androidx.core.content.IntentSanitizer) arg1).mAllowedComponents = arg2;
        return arg2;
    }

    /** access$902(Landroidx/core/content/IntentSanitizer;Ljava/util/Map;)Ljava/util/Map; */
    public static Object access$902(Object arg1, Object arg2) throws Throwable {
        ((api.androidx.core.content.IntentSanitizer) arg1).mAllowedExtras = arg2;
        return arg2;
    }

    /** b(Ljava/lang/String;)V */
    public static void b(Object arg1) throws Throwable {
        api.androidx.core.content.IntentSanitizer.lambda$sanitizeByFiltering$0(arg1);
        return;
    }

    /** checkOtherMembers(ILandroid/content/ClipData$Item;Landroidx/core/util/Consumer;)V */
    public static void checkOtherMembers(int arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, oA0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.content.ClipData$Item) arg2).getHtmlText();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.android.content.ClipData$Item) arg2).getIntent();
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "ClipData item at position ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    oA0 = " contains htmlText, textLinks or intent: ";
                    ((api.java.lang.StringBuilder) o0).append(oA0);
                    ((api.java.lang.StringBuilder) o0).append$2(arg2);
                    oA0 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.androidx.core.util.Consumer) arg3).accept(oA0);
                case 3:
                    return;
            }
        }
    }

    /** lambda$sanitizeByFiltering$0(Ljava/lang/String;)V */
    public static void lambda$sanitizeByFiltering$0(Object arg1) throws Throwable {
        return;
    }

    /** lambda$sanitizeByThrowing$1(Ljava/lang/String;)V */
    public static void lambda$sanitizeByThrowing$1(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.java.lang.SecurityException.$allocate();
        ((api.java.lang.SecurityException) o0).$init(arg1);
        throw (Throwable) o0;
    }

    /** putExtra(Landroid/content/Intent;Ljava/lang/String;Ljava/lang/Object;)V */
    public static void putExtra(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg3 != null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.android.content.Intent) arg1).getExtras();
                    iA3 = 0;
                    arg3 = null;
                    ((api.android.os.BaseBundle) arg1).putString(arg2, arg3);
                    block = 8; continue;
                case 2:
                    i0 = (arg3 instanceof api.android.os.Parcelable ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    arg3 = bridge.Runtime.cast(arg3, api.android.os.Parcelable.class);
                    ((api.android.content.Intent) arg1).putExtra$5(arg2, arg3);
                    block = 8; continue;
                case 4:
                    i0 = (arg3 instanceof api.android.os.Parcelable[] ? 1 : 0);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    arg3 = bridge.Runtime.cast(arg3, api.android.os.Parcelable[].class);
                    ((api.android.content.Intent) arg1).putExtra$7(arg2, arg3);
                    block = 8; continue;
                case 6:
                    i0 = (arg3 instanceof api.java.io.Serializable ? 1 : 0);
                    if (i0 == 0) { block = 9; continue; }
                case 7:
                    arg3 = bridge.Runtime.cast(arg3, api.java.io.Serializable.class);
                    ((api.android.content.Intent) arg1).putExtra$8(arg2, arg3);
                case 8:
                    return;
                case 9:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    arg2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg2).$init();
                    o0 = "Unsupported type ";
                    ((api.java.lang.StringBuilder) arg2).append(o0);
                    arg3 = ((api.java.lang.Object) arg3).$getClass();
                    ((api.java.lang.StringBuilder) arg2).append$2(arg3);
                    arg2 = ((api.java.lang.StringBuilder) arg2).$toString();
                    ((api.java.lang.IllegalArgumentException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** sanitizeClipData(Landroid/content/Intent;Landroid/content/Intent;Landroidx/core/util/Predicate;ZLandroidx/core/util/Predicate;Landroidx/core/util/Consumer;)V */
    public static void sanitizeClipData(Object arg1, Object arg2, Object arg3, int arg4, Object arg5, Object arg6) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, i6 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.android.content.Intent) arg1).getClipData();
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    if (arg3 == null) { block = 5; continue; }
                case 3:
                    iA2 = ((api.androidx.core.util.Predicate) arg3).test(arg1);
                    if (iA2 == 0) { block = 5; continue; }
                case 4:
                    ((api.android.content.Intent) arg2).setClipData(arg1);
                    block = 32; continue;
                case 5:
                    iA2 = 0;
                    arg3 = null;
                    i0 = 0;
                    o0 = null;
                    o1 = arg3;
                case 6:
                    i2 = ((api.android.content.ClipData) arg1).getItemCount();
                    if (i0 >= i2) { block = 30; continue; }
                case 7:
                    o2 = ((api.android.content.ClipData) arg1).getItemAt(i0);
                    i3 = api.android.os.Build$VERSION.SDK_INT;
                    i4 = 31;
                    if (i3 < i4) { block = 9; continue; }
                case 8:
                    api.androidx.core.content.IntentSanitizer$Api31Impl.checkOtherMembers(i0, o2, arg6);
                    block = 10; continue;
                case 9:
                    api.androidx.core.content.IntentSanitizer.checkOtherMembers(i0, o2, arg6);
                case 10:
                    if (arg4 == 0) { block = 12; continue; }
                case 11:
                    o3 = ((api.android.content.ClipData$Item) o2).getText();
                    block = 15; continue;
                case 12:
                    o3 = ((api.android.content.ClipData$Item) o2).getText();
                    if (o3 == null) { block = 14; continue; }
                case 13:
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = "Item text cannot contain value. Item position: ";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    ((api.java.lang.StringBuilder) o3).append(i0);
                    o4 = ". Text: ";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    o4 = ((api.android.content.ClipData$Item) o2).getText();
                    ((api.java.lang.StringBuilder) o3).append$2(o4);
                    o3 = ((api.java.lang.StringBuilder) o3).$toString();
                    ((api.androidx.core.util.Consumer) arg6).accept(o3);
                case 14:
                    o3 = arg3;
                case 15:
                    o4 = ". URI: ";
                    o5 = "Item URI is not allowed. Item position: ";
                    if (arg5 != null) { block = 18; continue; }
                case 16:
                    o6 = ((api.android.content.ClipData$Item) o2).getUri();
                    if (o6 == null) { block = 22; continue; }
                case 17:
                    o6 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o6).$init();
                    ((api.java.lang.StringBuilder) o6).append(o5);
                    ((api.java.lang.StringBuilder) o6).append(i0);
                    ((api.java.lang.StringBuilder) o6).append(o4);
                    o2 = ((api.android.content.ClipData$Item) o2).getUri();
                    ((api.java.lang.StringBuilder) o6).append$2(o2);
                    o2 = ((api.java.lang.StringBuilder) o6).$toString();
                    ((api.androidx.core.util.Consumer) arg6).accept(o2);
                    block = 22; continue;
                case 18:
                    o6 = ((api.android.content.ClipData$Item) o2).getUri();
                    if (o6 == null) { block = 23; continue; }
                case 19:
                    o6 = ((api.android.content.ClipData$Item) o2).getUri();
                    i6 = ((api.androidx.core.util.Predicate) arg5).test(o6);
                    if (i6 == 0) { block = 21; continue; }
                case 20:
                    block = 23; continue;
                case 21:
                    o6 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o6).$init();
                    ((api.java.lang.StringBuilder) o6).append(o5);
                    ((api.java.lang.StringBuilder) o6).append(i0);
                    ((api.java.lang.StringBuilder) o6).append(o4);
                    o2 = ((api.android.content.ClipData$Item) o2).getUri();
                    ((api.java.lang.StringBuilder) o6).append$2(o2);
                    o2 = ((api.java.lang.StringBuilder) o6).$toString();
                    ((api.androidx.core.util.Consumer) arg6).accept(o2);
                case 22:
                    o2 = arg3;
                    block = 24; continue;
                case 23:
                    o2 = ((api.android.content.ClipData$Item) o2).getUri();
                case 24:
                    if (o3 != null) { block = 26; continue; }
                case 25:
                    if (o2 == null) { block = 29; continue; }
                case 26:
                    if (o1 != null) { block = 28; continue; }
                case 27:
                    o1 = api.android.content.ClipData.$allocate();
                    o4 = ((api.android.content.ClipData) arg1).getDescription();
                    o5 = api.android.content.ClipData$Item.$allocate();
                    ((api.android.content.ClipData$Item) o5).$init(o3, arg3, o2);
                    ((api.android.content.ClipData) o1).$init(o4, o5);
                    block = 29; continue;
                case 28:
                    o4 = api.android.content.ClipData$Item.$allocate();
                    ((api.android.content.ClipData$Item) o4).$init(o3, arg3, o2);
                    ((api.android.content.ClipData) o1).addItem(o4);
                case 29:
                    i0 = i0 + 1;
                    block = 6; continue;
                case 30:
                    if (o1 == null) { block = 32; continue; }
                case 31:
                    ((api.android.content.Intent) arg2).setClipData(o1);
                case 32:
                    return;
            }
        }
    }

    /** sanitize(Landroid/content/Intent;Landroidx/core/util/Consumer;)Landroid/content/Intent; */
    public static Object sanitize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o6 = api.android.content.Intent.$allocate();
                    ((api.android.content.Intent) o6).$init();
                    o0 = ((api.android.content.Intent) arg1).getComponent();
                    i1 = ((api.androidx.core.content.IntentSanitizer) self).mAllowAnyComponent;
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    o1 = ((api.androidx.core.content.IntentSanitizer) self).mAllowedComponents;
                    i1 = ((api.androidx.core.util.Predicate) o1).test(o0);
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    ((api.android.content.Intent) o6).setComponent(o0);
                    block = 5; continue;
                case 4:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Component is not allowed: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(o0);
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.androidx.core.util.Consumer) arg2).accept(o0);
                    o0 = api.android.content.ComponentName.$allocate();
                    o1 = "android";
                    o2 = "java.lang.Void";
                    ((api.android.content.ComponentName) o0).$init$3(o1, o2);
                    ((api.android.content.Intent) o6).setComponent(o0);
                case 5:
                    o0 = ((api.android.content.Intent) arg1).getPackage();
                    if (o0 == null) { block = 9; continue; }
                case 6:
                    o1 = ((api.androidx.core.content.IntentSanitizer) self).mAllowedPackages;
                    i1 = ((api.androidx.core.util.Predicate) o1).test(o0);
                    if (i1 == 0) { block = 8; continue; }
                case 7:
                    block = 9; continue;
                case 8:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Package is not allowed: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.androidx.core.util.Consumer) arg2).accept(o0);
                    block = 10; continue;
                case 9:
                    ((api.android.content.Intent) o6).setPackage(o0);
                case 10:
                    i0 = ((api.androidx.core.content.IntentSanitizer) self).mAllowedFlags;
                    i1 = ((api.android.content.Intent) arg1).getFlags();
                    i0 = i0 | i1;
                    i1 = ((api.androidx.core.content.IntentSanitizer) self).mAllowedFlags;
                    if (i0 != i1) { block = 12; continue; }
                case 11:
                    i0 = ((api.android.content.Intent) arg1).getFlags();
                    ((api.android.content.Intent) o6).setFlags(i0);
                    block = 13; continue;
                case 12:
                    i0 = ((api.android.content.Intent) arg1).getFlags();
                    i0 = i0 & i1;
                    ((api.android.content.Intent) o6).setFlags(i0);
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "The intent contains flags that are not allowed: 0x";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    i1 = ((api.android.content.Intent) arg1).getFlags();
                    i2 = ((api.androidx.core.content.IntentSanitizer) self).mAllowedFlags;
                    i2 = ~i2;
                    i1 = i1 & i2;
                    o1 = api.java.lang.Integer.toHexString(i1);
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.androidx.core.util.Consumer) arg2).accept(o0);
                case 13:
                    o0 = ((api.android.content.Intent) arg1).getAction();
                    if (o0 == null) { block = 17; continue; }
                case 14:
                    o1 = ((api.androidx.core.content.IntentSanitizer) self).mAllowedActions;
                    i1 = ((api.androidx.core.util.Predicate) o1).test(o0);
                    if (i1 == 0) { block = 16; continue; }
                case 15:
                    block = 17; continue;
                case 16:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Action is not allowed: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.androidx.core.util.Consumer) arg2).accept(o0);
                    block = 18; continue;
                case 17:
                    ((api.android.content.Intent) o6).setAction(o0);
                case 18:
                    o0 = ((api.android.content.Intent) arg1).getData();
                    if (o0 == null) { block = 22; continue; }
                case 19:
                    o1 = ((api.androidx.core.content.IntentSanitizer) self).mAllowedData;
                    i1 = ((api.androidx.core.util.Predicate) o1).test(o0);
                    if (i1 == 0) { block = 21; continue; }
                case 20:
                    block = 22; continue;
                case 21:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Data is not allowed: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(o0);
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.androidx.core.util.Consumer) arg2).accept(o0);
                    block = 23; continue;
                case 22:
                    ((api.android.content.Intent) o6).setData(o0);
                case 23:
                    o0 = ((api.android.content.Intent) arg1).getType();
                    if (o0 == null) { block = 27; continue; }
                case 24:
                    o1 = ((api.androidx.core.content.IntentSanitizer) self).mAllowedTypes;
                    i1 = ((api.androidx.core.util.Predicate) o1).test(o0);
                    if (i1 == 0) { block = 26; continue; }
                case 25:
                    block = 27; continue;
                case 26:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Type is not allowed: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.androidx.core.util.Consumer) arg2).accept(o0);
                    block = 28; continue;
                case 27:
                    o1 = ((api.android.content.Intent) o6).getData();
                    ((api.android.content.Intent) o6).setDataAndType(o1, o0);
                case 28:
                    o0 = ((api.android.content.Intent) arg1).getCategories();
                    if (o0 == null) { block = 34; continue; }
                case 29:
                    o0 = ((api.java.util.Set) o0).iterator();
                case 30:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 34; continue; }
                case 31:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    o2 = ((api.androidx.core.content.IntentSanitizer) self).mAllowedCategories;
                    i2 = ((api.androidx.core.util.Predicate) o2).test(o1);
                    if (i2 == 0) { block = 33; continue; }
                case 32:
                    ((api.android.content.Intent) o6).addCategory(o1);
                    block = 30; continue;
                case 33:
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Category is not allowed: ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(o1);
                    o1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.androidx.core.util.Consumer) arg2).accept(o1);
                    block = 30; continue;
                case 34:
                    o0 = ((api.android.content.Intent) arg1).getExtras();
                    if (o0 == null) { block = 47; continue; }
                case 35:
                    o1 = ((api.android.os.BaseBundle) o0).keySet();
                    o1 = ((api.java.util.Set) o1).iterator();
                case 36:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 47; continue; }
                case 37:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    o3 = "android.intent.extra.STREAM";
                    i3 = ((api.java.lang.String) o2).$equals(o3);
                    if (i3 == 0) { block = 40; continue; }
                case 38:
                    i3 = ((api.androidx.core.content.IntentSanitizer) self).mAllowedFlags;
                    i3 = i3 & 1;
                    if (i3 != 0) { block = 40; continue; }
                case 39:
                    o2 = "Allowing Extra Stream requires also allowing at least  FLAG_GRANT_READ_URI_PERMISSION Flag.";
                    ((api.androidx.core.util.Consumer) arg2).accept(o2);
                    block = 36; continue;
                case 40:
                    o3 = "output";
                    i3 = ((api.java.lang.String) o2).$equals(o3);
                    if (i3 == 0) { block = 43; continue; }
                case 41:
                    i3 = ((api.androidx.core.content.IntentSanitizer) self).mAllowedFlags;
                    i3 = ~i3;
                    i3 = i3 & 3;
                    if (i3 == 0) { block = 43; continue; }
                case 42:
                    o2 = "Allowing Extra Output requires also allowing FLAG_GRANT_READ_URI_PERMISSION and FLAG_GRANT_WRITE_URI_PERMISSION Flags.";
                    ((api.androidx.core.util.Consumer) arg2).accept(o2);
                    block = 36; continue;
                case 43:
                    o3 = ((api.android.os.BaseBundle) o0).get(o2);
                    o4 = ((api.androidx.core.content.IntentSanitizer) self).mAllowedExtras;
                    o4 = ((api.java.util.Map) o4).get(o2);
                    o4 = bridge.Runtime.cast(o4, api.androidx.core.util.Predicate.class);
                    if (o4 == null) { block = 46; continue; }
                case 44:
                    i4 = ((api.androidx.core.util.Predicate) o4).test(o3);
                    if (i4 == 0) { block = 46; continue; }
                case 45:
                    ((api.androidx.core.content.IntentSanitizer) self).putExtra(o6, o2, o3);
                    block = 36; continue;
                case 46:
                    o4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o4).$init();
                    o5 = "Extra is not allowed. Key: ";
                    ((api.java.lang.StringBuilder) o4).append(o5);
                    ((api.java.lang.StringBuilder) o4).append(o2);
                    o2 = ". Value: ";
                    ((api.java.lang.StringBuilder) o4).append(o2);
                    ((api.java.lang.StringBuilder) o4).append$2(o3);
                    o2 = ((api.java.lang.StringBuilder) o4).$toString();
                    ((api.androidx.core.util.Consumer) arg2).accept(o2);
                    block = 36; continue;
                case 47:
                    o2 = ((api.androidx.core.content.IntentSanitizer) self).mAllowedClipData;
                    i3 = ((api.androidx.core.content.IntentSanitizer) self).mAllowClipDataText;
                    o4 = ((api.androidx.core.content.IntentSanitizer) self).mAllowedClipDataUri;
                    o0 = arg1;
                    o1 = o6;
                    o5 = arg2;
                    api.androidx.core.content.IntentSanitizer.sanitizeClipData(o0, o1, o2, i3, o4, o5);
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = 29;
                    if (i0 < i1) { block = 52; continue; }
                case 48:
                    i0 = ((api.androidx.core.content.IntentSanitizer) self).mAllowIdentifier;
                    if (i0 == 0) { block = 50; continue; }
                case 49:
                    o0 = api.androidx.core.content.IntentSanitizer$Api29Impl.getIdentifier(arg1);
                    api.androidx.core.content.IntentSanitizer$Api29Impl.setIdentifier(o6, o0);
                    block = 52; continue;
                case 50:
                    o0 = api.androidx.core.content.IntentSanitizer$Api29Impl.getIdentifier(arg1);
                    if (o0 == null) { block = 52; continue; }
                case 51:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Identifier is not allowed: ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = api.androidx.core.content.IntentSanitizer$Api29Impl.getIdentifier(arg1);
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.androidx.core.util.Consumer) arg2).accept(o0);
                case 52:
                    i0 = ((api.androidx.core.content.IntentSanitizer) self).mAllowSelector;
                    if (i0 == 0) { block = 54; continue; }
                case 53:
                    o0 = ((api.android.content.Intent) arg1).getSelector();
                    ((api.android.content.Intent) o6).setSelector(o0);
                    block = 56; continue;
                case 54:
                    o0 = ((api.android.content.Intent) arg1).getSelector();
                    if (o0 == null) { block = 56; continue; }
                case 55:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Selector is not allowed: ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.android.content.Intent) arg1).getSelector();
                    ((api.java.lang.StringBuilder) o0).append$2(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.androidx.core.util.Consumer) arg2).accept(o0);
                case 56:
                    i0 = ((api.androidx.core.content.IntentSanitizer) self).mAllowSourceBounds;
                    if (i0 == 0) { block = 58; continue; }
                case 57:
                    arg1 = ((api.android.content.Intent) arg1).getSourceBounds();
                    ((api.android.content.Intent) o6).setSourceBounds(arg1);
                    block = 60; continue;
                case 58:
                    o0 = ((api.android.content.Intent) arg1).getSourceBounds();
                    if (o0 == null) { block = 60; continue; }
                case 59:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "SourceBounds is not allowed: ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    arg1 = ((api.android.content.Intent) arg1).getSourceBounds();
                    ((api.java.lang.StringBuilder) o0).append$2(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.androidx.core.util.Consumer) arg2).accept(arg1);
                case 60:
                    return o6;
            }
        }
    }

    /** sanitizeByFiltering(Landroid/content/Intent;)Landroid/content/Intent; */
    public static Object sanitizeByFiltering(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.core.content.b.$allocate();
        ((api.androidx.core.content.b) o0).$init();
        arg1 = ((api.androidx.core.content.IntentSanitizer) self).sanitize(arg1, o0);
        return arg1;
    }

    /** sanitizeByThrowing(Landroid/content/Intent;)Landroid/content/Intent; */
    public static Object sanitizeByThrowing(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.core.content.a.$allocate();
        ((api.androidx.core.content.a) o0).$init();
        arg1 = ((api.androidx.core.content.IntentSanitizer) self).sanitize(arg1, o0);
        return arg1;
    }
}
