package androidx.core.content;

/** IntentSanitizer.java */
public final class IntentSanitizer$Builder {
    private static final int HISTORY_STACK_FLAGS = 0x7debf000;
    private static final int RECEIVER_FLAGS = 0x78200000;
    private boolean mAllowAnyComponent;
    private boolean mAllowClipDataText;
    private boolean mAllowIdentifier;
    private boolean mAllowSelector;
    private boolean mAllowSomeComponents;
    private boolean mAllowSourceBounds;
    private androidx.core.util.Predicate mAllowedActions;
    private androidx.core.util.Predicate mAllowedCategories;
    private androidx.core.util.Predicate mAllowedClipData;
    private androidx.core.util.Predicate mAllowedClipDataUri;
    private androidx.core.util.Predicate mAllowedComponents;
    private androidx.core.util.Predicate mAllowedData;
    private java.util.Map mAllowedExtras;
    private int mAllowedFlags;
    private androidx.core.util.Predicate mAllowedPackages;
    private androidx.core.util.Predicate mAllowedTypes;

    public IntentSanitizer$Builder() {
        androidx.core.content.m item = new androidx.core.content.m();
        this.mAllowedActions = item;
        androidx.core.content.n item2 = new androidx.core.content.n();
        this.mAllowedData = item2;
        androidx.core.content.o item3 = new androidx.core.content.o();
        this.mAllowedTypes = item3;
        androidx.core.content.p item4 = new androidx.core.content.p();
        this.mAllowedCategories = item4;
        androidx.core.content.q item5 = new androidx.core.content.q();
        this.mAllowedPackages = item5;
        androidx.core.content.r item6 = new androidx.core.content.r();
        this.mAllowedComponents = item6;
        java.util.HashMap hashMap = new java.util.HashMap();
        this.mAllowedExtras = hashMap;
        this.mAllowClipDataText = false;
        androidx.core.content.s item7 = new androidx.core.content.s();
        this.mAllowedClipDataUri = item7;
        androidx.core.content.t item8 = new androidx.core.content.t();
        this.mAllowedClipData = item8;
    }

    public static boolean a(android.content.ComponentName componentName) {
        return androidx.core.content.IntentSanitizer$Builder.lambda$new$5(componentName);
    }

    public static boolean b(String text) {
        return androidx.core.content.IntentSanitizer$Builder.lambda$new$2(text);
    }

    public static boolean c(String text, android.content.ComponentName componentName) {
        return androidx.core.content.IntentSanitizer$Builder.lambda$allowComponentWithPackage$9(text, componentName);
    }

    public static boolean d(String text, android.net.Uri uri) {
        return androidx.core.content.IntentSanitizer$Builder.lambda$allowClipDataUriWithAuthority$11(text, uri);
    }

    public static boolean e(Class type, androidx.core.util.Predicate predicate, Object object) {
        return androidx.core.content.IntentSanitizer$Builder.lambda$allowExtra$13(type, predicate, object);
    }

    public static boolean f(String text) {
        return androidx.core.content.IntentSanitizer$Builder.lambda$new$4(text);
    }

    public static boolean g(String text, android.net.Uri uri) {
        return androidx.core.content.IntentSanitizer$Builder.lambda$allowExtraOutput$16(text, uri);
    }

    public static boolean h(String text, android.net.Uri uri) {
        return androidx.core.content.IntentSanitizer$Builder.lambda$allowExtraStreamUriWithAuthority$15(text, uri);
    }

    public static boolean i(Object object) {
        return androidx.core.content.IntentSanitizer$Builder.lambda$allowExtra$14(object);
    }

    public static boolean j(android.content.ComponentName componentName) {
        return androidx.core.content.IntentSanitizer$Builder.lambda$allowAnyComponent$10(componentName);
    }

    public static boolean k(String text) {
        return androidx.core.content.IntentSanitizer$Builder.lambda$new$3(text);
    }

    public static boolean l(android.net.Uri uri) {
        return androidx.core.content.IntentSanitizer$Builder.lambda$new$1(uri);
    }

    private static boolean lambda$allowAnyComponent$10(android.content.ComponentName componentName) {
        return true;
    }

    private static boolean lambda$allowClipDataUriWithAuthority$11(String text, android.net.Uri uri) {
        String text2 = uri.getAuthority();
        return text.equals((Object) text2);
    }

    private static boolean lambda$allowComponentWithPackage$9(String text, android.content.ComponentName componentName) {
        String text2 = componentName.getPackageName();
        return text.equals((Object) text2);
    }

    private static boolean lambda$allowDataWithAuthority$8(String text, android.net.Uri uri) {
        String text2 = uri.getAuthority();
        return text.equals((Object) text2);
    }

    private static boolean lambda$allowExtra$12(Object object) {
        return true;
    }

    private static boolean lambda$allowExtra$13(Class type, androidx.core.util.Predicate predicate, Object object) {
        boolean flag = type.isInstance(object);
        if (!flag) {
            return false;
        }
        Object object2 = type.cast(object);
        boolean flag2 = predicate.test(object2);
        if (!flag2) {
            return false;
        }
        return true;
    }

    private static boolean lambda$allowExtra$14(Object object) {
        return false;
    }

    private static boolean lambda$allowExtraOutput$16(String text, android.net.Uri uri) {
        String text2 = uri.getAuthority();
        return text.equals((Object) text2);
    }

    private static boolean lambda$allowExtraStreamUriWithAuthority$15(String text, android.net.Uri uri) {
        String text2 = uri.getAuthority();
        return text.equals((Object) text2);
    }

    private static boolean lambda$new$0(String text) {
        return false;
    }

    private static boolean lambda$new$1(android.net.Uri uri) {
        return false;
    }

    private static boolean lambda$new$2(String text) {
        return false;
    }

    private static boolean lambda$new$3(String text) {
        return false;
    }

    private static boolean lambda$new$4(String text) {
        return false;
    }

    private static boolean lambda$new$5(android.content.ComponentName componentName) {
        return false;
    }

    private static boolean lambda$new$6(android.net.Uri uri) {
        return false;
    }

    private static boolean lambda$new$7(android.content.ClipData clipData) {
        return false;
    }

    public static boolean m(android.net.Uri uri) {
        return androidx.core.content.IntentSanitizer$Builder.lambda$new$6(uri);
    }

    public static boolean n(String text, android.net.Uri uri) {
        return androidx.core.content.IntentSanitizer$Builder.lambda$allowDataWithAuthority$8(text, uri);
    }

    public static boolean o(Object object) {
        return androidx.core.content.IntentSanitizer$Builder.lambda$allowExtra$12(object);
    }

    public static boolean p(String text) {
        return androidx.core.content.IntentSanitizer$Builder.lambda$new$0(text);
    }

    public static boolean q(android.content.ClipData clipData) {
        return androidx.core.content.IntentSanitizer$Builder.lambda$new$7(clipData);
    }

    public androidx.core.content.IntentSanitizer$Builder allowAction(androidx.core.util.Predicate predicate) {
        androidx.core.util.Preconditions.checkNotNull((Object) predicate);
        androidx.core.util.Predicate predicate2 = this.mAllowedActions;
        androidx.core.util.Predicate predicate3 = predicate2.or(predicate);
        this.mAllowedActions = predicate3;
        return this;
    }

    public androidx.core.content.IntentSanitizer$Builder allowAction(String text) {
        androidx.core.util.Preconditions.checkNotNull((Object) text);
        java.util.Objects.requireNonNull((Object) text);
        androidx.core.content.d item = new androidx.core.content.d(text);
        this.allowAction((androidx.core.util.Predicate) item);
        return this;
    }

    public androidx.core.content.IntentSanitizer$Builder allowAnyComponent() {
        this.mAllowAnyComponent = true;
        androidx.core.content.i item = new androidx.core.content.i();
        this.mAllowedComponents = item;
        return this;
    }

    public androidx.core.content.IntentSanitizer$Builder allowCategory(androidx.core.util.Predicate predicate) {
        androidx.core.util.Preconditions.checkNotNull((Object) predicate);
        androidx.core.util.Predicate predicate2 = this.mAllowedCategories;
        androidx.core.util.Predicate predicate3 = predicate2.or(predicate);
        this.mAllowedCategories = predicate3;
        return this;
    }

    public androidx.core.content.IntentSanitizer$Builder allowCategory(String text) {
        androidx.core.util.Preconditions.checkNotNull((Object) text);
        java.util.Objects.requireNonNull((Object) text);
        androidx.core.content.d item = new androidx.core.content.d(text);
        return this.allowCategory((androidx.core.util.Predicate) item);
    }

    public androidx.core.content.IntentSanitizer$Builder allowClipData(androidx.core.util.Predicate predicate) {
        androidx.core.util.Preconditions.checkNotNull((Object) predicate);
        androidx.core.util.Predicate predicate2 = this.mAllowedClipData;
        androidx.core.util.Predicate predicate3 = predicate2.or(predicate);
        this.mAllowedClipData = predicate3;
        return this;
    }

    public androidx.core.content.IntentSanitizer$Builder allowClipDataText() {
        this.mAllowClipDataText = true;
        return this;
    }

    public androidx.core.content.IntentSanitizer$Builder allowClipDataUri(androidx.core.util.Predicate predicate) {
        androidx.core.util.Preconditions.checkNotNull((Object) predicate);
        androidx.core.util.Predicate predicate2 = this.mAllowedClipDataUri;
        androidx.core.util.Predicate predicate3 = predicate2.or(predicate);
        this.mAllowedClipDataUri = predicate3;
        return this;
    }

    public androidx.core.content.IntentSanitizer$Builder allowClipDataUriWithAuthority(String text) {
        androidx.core.util.Preconditions.checkNotNull((Object) text);
        androidx.core.content.j item = new androidx.core.content.j(text);
        return this.allowClipDataUri((androidx.core.util.Predicate) item);
    }

    public androidx.core.content.IntentSanitizer$Builder allowComponent(android.content.ComponentName componentName) {
        androidx.core.util.Preconditions.checkNotNull((Object) componentName);
        java.util.Objects.requireNonNull((Object) componentName);
        androidx.core.content.h item = new androidx.core.content.h(componentName);
        return this.allowComponent((androidx.core.util.Predicate) item);
    }

    public androidx.core.content.IntentSanitizer$Builder allowComponent(androidx.core.util.Predicate predicate) {
        androidx.core.util.Preconditions.checkNotNull((Object) predicate);
        this.mAllowSomeComponents = true;
        androidx.core.util.Predicate predicate2 = this.mAllowedComponents;
        androidx.core.util.Predicate predicate3 = predicate2.or(predicate);
        this.mAllowedComponents = predicate3;
        return this;
    }

    public androidx.core.content.IntentSanitizer$Builder allowComponentWithPackage(String text) {
        androidx.core.util.Preconditions.checkNotNull((Object) text);
        androidx.core.content.e item = new androidx.core.content.e(text);
        return this.allowComponent((androidx.core.util.Predicate) item);
    }

    public androidx.core.content.IntentSanitizer$Builder allowData(androidx.core.util.Predicate predicate) {
        androidx.core.util.Preconditions.checkNotNull((Object) predicate);
        androidx.core.util.Predicate predicate2 = this.mAllowedData;
        androidx.core.util.Predicate predicate3 = predicate2.or(predicate);
        this.mAllowedData = predicate3;
        return this;
    }

    public androidx.core.content.IntentSanitizer$Builder allowDataWithAuthority(String text) {
        androidx.core.util.Preconditions.checkNotNull((Object) text);
        androidx.core.content.f item = new androidx.core.content.f(text);
        this.allowData((androidx.core.util.Predicate) item);
        return this;
    }

    public androidx.core.content.IntentSanitizer$Builder allowExtra(String text, androidx.core.util.Predicate predicate) {
        androidx.core.util.Preconditions.checkNotNull((Object) text);
        androidx.core.util.Preconditions.checkNotNull((Object) predicate);
        java.util.Map map = this.mAllowedExtras;
        Object object = map.get((Object) text);
        androidx.core.util.Predicate predicate2 = (androidx.core.util.Predicate) object;
        if (predicate2 != null) {
            androidx.core.util.Predicate predicate3 = predicate2.or(predicate);
            java.util.Map map2 = this.mAllowedExtras;
            map2.put((Object) text, (Object) predicate3);
            return this;
        }
        androidx.core.content.k item = new androidx.core.content.k();
        androidx.core.util.Predicate predicate4 = ((androidx.core.util.Predicate) item).or(predicate);
        java.util.Map map3 = this.mAllowedExtras;
        map3.put((Object) text, (Object) predicate4);
        return this;
    }

    public androidx.core.content.IntentSanitizer$Builder allowExtra(String text, Class type) {
        androidx.core.content.u item = new androidx.core.content.u();
        return this.allowExtra(text, type, (androidx.core.util.Predicate) item);
    }

    public androidx.core.content.IntentSanitizer$Builder allowExtra(String text, Class type, androidx.core.util.Predicate predicate) {
        androidx.core.util.Preconditions.checkNotNull((Object) text);
        androidx.core.util.Preconditions.checkNotNull((Object) type);
        androidx.core.util.Preconditions.checkNotNull((Object) predicate);
        androidx.core.content.g item = new androidx.core.content.g(type, predicate);
        return this.allowExtra(text, (androidx.core.util.Predicate) item);
    }

    public androidx.core.content.IntentSanitizer$Builder allowExtraOutput(androidx.core.util.Predicate predicate) {
        Class type = android.net.Uri.class;
        this.allowExtra("output", type, predicate);
        return this;
    }

    public androidx.core.content.IntentSanitizer$Builder allowExtraOutput(String text) {
        androidx.core.content.c item = new androidx.core.content.c(text);
        Class type = android.net.Uri.class;
        this.allowExtra("output", type, (androidx.core.util.Predicate) item);
        return this;
    }

    public androidx.core.content.IntentSanitizer$Builder allowExtraStream(androidx.core.util.Predicate predicate) {
        Class type = android.net.Uri.class;
        this.allowExtra("android.intent.extra.STREAM", type, predicate);
        return this;
    }

    public androidx.core.content.IntentSanitizer$Builder allowExtraStreamUriWithAuthority(String text) {
        androidx.core.util.Preconditions.checkNotNull((Object) text);
        androidx.core.content.l item = new androidx.core.content.l(text);
        Class type = android.net.Uri.class;
        this.allowExtra("android.intent.extra.STREAM", type, (androidx.core.util.Predicate) item);
        return this;
    }

    public androidx.core.content.IntentSanitizer$Builder allowFlags(int value) {
        int value2 = this.mAllowedFlags;
        int value3 = (value | value2);
        this.mAllowedFlags = value3;
        return this;
    }

    public androidx.core.content.IntentSanitizer$Builder allowHistoryStackFlags() {
        int value = this.mAllowedFlags;
        int value2 = (value | 0x7debf000);
        this.mAllowedFlags = value2;
        return this;
    }

    public androidx.core.content.IntentSanitizer$Builder allowIdentifier() {
        this.mAllowIdentifier = true;
        return this;
    }

    public androidx.core.content.IntentSanitizer$Builder allowPackage(androidx.core.util.Predicate predicate) {
        androidx.core.util.Preconditions.checkNotNull((Object) predicate);
        androidx.core.util.Predicate predicate2 = this.mAllowedPackages;
        androidx.core.util.Predicate predicate3 = predicate2.or(predicate);
        this.mAllowedPackages = predicate3;
        return this;
    }

    public androidx.core.content.IntentSanitizer$Builder allowPackage(String text) {
        androidx.core.util.Preconditions.checkNotNull((Object) text);
        java.util.Objects.requireNonNull((Object) text);
        androidx.core.content.d item = new androidx.core.content.d(text);
        return this.allowPackage((androidx.core.util.Predicate) item);
    }

    public androidx.core.content.IntentSanitizer$Builder allowReceiverFlags() {
        int value = this.mAllowedFlags;
        int value2 = (value | 0x78200000);
        this.mAllowedFlags = value2;
        return this;
    }

    public androidx.core.content.IntentSanitizer$Builder allowSelector() {
        this.mAllowSelector = true;
        return this;
    }

    public androidx.core.content.IntentSanitizer$Builder allowSourceBounds() {
        this.mAllowSourceBounds = true;
        return this;
    }

    public androidx.core.content.IntentSanitizer$Builder allowType(androidx.core.util.Predicate predicate) {
        androidx.core.util.Preconditions.checkNotNull((Object) predicate);
        androidx.core.util.Predicate predicate2 = this.mAllowedTypes;
        androidx.core.util.Predicate predicate3 = predicate2.or(predicate);
        this.mAllowedTypes = predicate3;
        return this;
    }

    public androidx.core.content.IntentSanitizer$Builder allowType(String text) {
        androidx.core.util.Preconditions.checkNotNull((Object) text);
        java.util.Objects.requireNonNull((Object) text);
        androidx.core.content.d item = new androidx.core.content.d(text);
        return this.allowType((androidx.core.util.Predicate) item);
    }

    public androidx.core.content.IntentSanitizer build() {
        boolean flag = this.mAllowAnyComponent;
        if (!flag) {
            if (flag) {
                androidx.core.content.IntentSanitizer intentSanitizer = new androidx.core.content.IntentSanitizer((androidx.core.content.IntentSanitizer$1) null);
                int value = this.mAllowedFlags;
                androidx.core.content.IntentSanitizer.access$102(intentSanitizer, value);
                androidx.core.util.Predicate predicate = this.mAllowedActions;
                androidx.core.content.IntentSanitizer.access$202(intentSanitizer, predicate);
                androidx.core.util.Predicate predicate2 = this.mAllowedData;
                androidx.core.content.IntentSanitizer.access$302(intentSanitizer, predicate2);
                androidx.core.util.Predicate predicate3 = this.mAllowedTypes;
                androidx.core.content.IntentSanitizer.access$402(intentSanitizer, predicate3);
                androidx.core.util.Predicate predicate4 = this.mAllowedCategories;
                androidx.core.content.IntentSanitizer.access$502(intentSanitizer, predicate4);
                androidx.core.util.Predicate predicate5 = this.mAllowedPackages;
                androidx.core.content.IntentSanitizer.access$602(intentSanitizer, predicate5);
                boolean flag2 = this.mAllowAnyComponent;
                androidx.core.content.IntentSanitizer.access$702(intentSanitizer, flag2);
                androidx.core.util.Predicate predicate6 = this.mAllowedComponents;
                androidx.core.content.IntentSanitizer.access$802(intentSanitizer, predicate6);
                java.util.Map map = this.mAllowedExtras;
                androidx.core.content.IntentSanitizer.access$902(intentSanitizer, map);
                boolean flag3 = this.mAllowClipDataText;
                androidx.core.content.IntentSanitizer.access$1002(intentSanitizer, flag3);
                androidx.core.util.Predicate predicate7 = this.mAllowedClipDataUri;
                androidx.core.content.IntentSanitizer.access$1102(intentSanitizer, predicate7);
                androidx.core.util.Predicate predicate8 = this.mAllowedClipData;
                androidx.core.content.IntentSanitizer.access$1202(intentSanitizer, predicate8);
                boolean flag4 = this.mAllowIdentifier;
                androidx.core.content.IntentSanitizer.access$1302(intentSanitizer, flag4);
                boolean flag5 = this.mAllowSelector;
                androidx.core.content.IntentSanitizer.access$1402(intentSanitizer, flag5);
                boolean flag6 = this.mAllowSourceBounds;
                androidx.core.content.IntentSanitizer.access$1502(intentSanitizer, flag6);
                return intentSanitizer;
            }
            boolean flag7 = this.mAllowSomeComponents;
            if (!flag7) {
                SecurityException securityException = new SecurityException("You must call either allowAnyComponent or one or more of the allowComponent methods; but not both.");
                throw securityException;
            }
            androidx.core.content.IntentSanitizer intentSanitizer2 = new androidx.core.content.IntentSanitizer((androidx.core.content.IntentSanitizer$1) null);
            int value2 = this.mAllowedFlags;
            androidx.core.content.IntentSanitizer.access$102(intentSanitizer2, value2);
            androidx.core.util.Predicate predicate9 = this.mAllowedActions;
            androidx.core.content.IntentSanitizer.access$202(intentSanitizer2, predicate9);
            androidx.core.util.Predicate predicate10 = this.mAllowedData;
            androidx.core.content.IntentSanitizer.access$302(intentSanitizer2, predicate10);
            androidx.core.util.Predicate predicate11 = this.mAllowedTypes;
            androidx.core.content.IntentSanitizer.access$402(intentSanitizer2, predicate11);
            androidx.core.util.Predicate predicate12 = this.mAllowedCategories;
            androidx.core.content.IntentSanitizer.access$502(intentSanitizer2, predicate12);
            androidx.core.util.Predicate predicate13 = this.mAllowedPackages;
            androidx.core.content.IntentSanitizer.access$602(intentSanitizer2, predicate13);
            boolean flag8 = this.mAllowAnyComponent;
            androidx.core.content.IntentSanitizer.access$702(intentSanitizer2, flag8);
            androidx.core.util.Predicate predicate14 = this.mAllowedComponents;
            androidx.core.content.IntentSanitizer.access$802(intentSanitizer2, predicate14);
            java.util.Map map2 = this.mAllowedExtras;
            androidx.core.content.IntentSanitizer.access$902(intentSanitizer2, map2);
            boolean flag9 = this.mAllowClipDataText;
            androidx.core.content.IntentSanitizer.access$1002(intentSanitizer2, flag9);
            androidx.core.util.Predicate predicate15 = this.mAllowedClipDataUri;
            androidx.core.content.IntentSanitizer.access$1102(intentSanitizer2, predicate15);
            androidx.core.util.Predicate predicate16 = this.mAllowedClipData;
            androidx.core.content.IntentSanitizer.access$1202(intentSanitizer2, predicate16);
            boolean flag10 = this.mAllowIdentifier;
            androidx.core.content.IntentSanitizer.access$1302(intentSanitizer2, flag10);
            boolean flag11 = this.mAllowSelector;
            androidx.core.content.IntentSanitizer.access$1402(intentSanitizer2, flag11);
            boolean flag12 = this.mAllowSourceBounds;
            androidx.core.content.IntentSanitizer.access$1502(intentSanitizer2, flag12);
            return intentSanitizer2;
        }
        boolean flag13 = this.mAllowSomeComponents;
        if (flag13) {
            SecurityException securityException2 = new SecurityException("You must call either allowAnyComponent or one or more of the allowComponent methods; but not both.");
            throw securityException2;
        }
        if (flag) {
            androidx.core.content.IntentSanitizer intentSanitizer3 = new androidx.core.content.IntentSanitizer((androidx.core.content.IntentSanitizer$1) null);
            int value3 = this.mAllowedFlags;
            androidx.core.content.IntentSanitizer.access$102(intentSanitizer3, value3);
            androidx.core.util.Predicate predicate17 = this.mAllowedActions;
            androidx.core.content.IntentSanitizer.access$202(intentSanitizer3, predicate17);
            androidx.core.util.Predicate predicate18 = this.mAllowedData;
            androidx.core.content.IntentSanitizer.access$302(intentSanitizer3, predicate18);
            androidx.core.util.Predicate predicate19 = this.mAllowedTypes;
            androidx.core.content.IntentSanitizer.access$402(intentSanitizer3, predicate19);
            androidx.core.util.Predicate predicate20 = this.mAllowedCategories;
            androidx.core.content.IntentSanitizer.access$502(intentSanitizer3, predicate20);
            androidx.core.util.Predicate predicate21 = this.mAllowedPackages;
            androidx.core.content.IntentSanitizer.access$602(intentSanitizer3, predicate21);
            boolean flag14 = this.mAllowAnyComponent;
            androidx.core.content.IntentSanitizer.access$702(intentSanitizer3, flag14);
            androidx.core.util.Predicate predicate22 = this.mAllowedComponents;
            androidx.core.content.IntentSanitizer.access$802(intentSanitizer3, predicate22);
            java.util.Map map3 = this.mAllowedExtras;
            androidx.core.content.IntentSanitizer.access$902(intentSanitizer3, map3);
            boolean flag15 = this.mAllowClipDataText;
            androidx.core.content.IntentSanitizer.access$1002(intentSanitizer3, flag15);
            androidx.core.util.Predicate predicate23 = this.mAllowedClipDataUri;
            androidx.core.content.IntentSanitizer.access$1102(intentSanitizer3, predicate23);
            androidx.core.util.Predicate predicate24 = this.mAllowedClipData;
            androidx.core.content.IntentSanitizer.access$1202(intentSanitizer3, predicate24);
            boolean flag16 = this.mAllowIdentifier;
            androidx.core.content.IntentSanitizer.access$1302(intentSanitizer3, flag16);
            boolean flag17 = this.mAllowSelector;
            androidx.core.content.IntentSanitizer.access$1402(intentSanitizer3, flag17);
            boolean flag18 = this.mAllowSourceBounds;
            androidx.core.content.IntentSanitizer.access$1502(intentSanitizer3, flag18);
            return intentSanitizer3;
        }
        boolean flag19 = this.mAllowSomeComponents;
        if (!flag19) {
            SecurityException securityException3 = new SecurityException("You must call either allowAnyComponent or one or more of the allowComponent methods; but not both.");
            throw securityException3;
        }
        androidx.core.content.IntentSanitizer intentSanitizer4 = new androidx.core.content.IntentSanitizer((androidx.core.content.IntentSanitizer$1) null);
        int value4 = this.mAllowedFlags;
        androidx.core.content.IntentSanitizer.access$102(intentSanitizer4, value4);
        androidx.core.util.Predicate predicate25 = this.mAllowedActions;
        androidx.core.content.IntentSanitizer.access$202(intentSanitizer4, predicate25);
        androidx.core.util.Predicate predicate26 = this.mAllowedData;
        androidx.core.content.IntentSanitizer.access$302(intentSanitizer4, predicate26);
        androidx.core.util.Predicate predicate27 = this.mAllowedTypes;
        androidx.core.content.IntentSanitizer.access$402(intentSanitizer4, predicate27);
        androidx.core.util.Predicate predicate28 = this.mAllowedCategories;
        androidx.core.content.IntentSanitizer.access$502(intentSanitizer4, predicate28);
        androidx.core.util.Predicate predicate29 = this.mAllowedPackages;
        androidx.core.content.IntentSanitizer.access$602(intentSanitizer4, predicate29);
        boolean flag20 = this.mAllowAnyComponent;
        androidx.core.content.IntentSanitizer.access$702(intentSanitizer4, flag20);
        androidx.core.util.Predicate predicate30 = this.mAllowedComponents;
        androidx.core.content.IntentSanitizer.access$802(intentSanitizer4, predicate30);
        java.util.Map map4 = this.mAllowedExtras;
        androidx.core.content.IntentSanitizer.access$902(intentSanitizer4, map4);
        boolean flag21 = this.mAllowClipDataText;
        androidx.core.content.IntentSanitizer.access$1002(intentSanitizer4, flag21);
        androidx.core.util.Predicate predicate31 = this.mAllowedClipDataUri;
        androidx.core.content.IntentSanitizer.access$1102(intentSanitizer4, predicate31);
        androidx.core.util.Predicate predicate32 = this.mAllowedClipData;
        androidx.core.content.IntentSanitizer.access$1202(intentSanitizer4, predicate32);
        boolean flag22 = this.mAllowIdentifier;
        androidx.core.content.IntentSanitizer.access$1302(intentSanitizer4, flag22);
        boolean flag23 = this.mAllowSelector;
        androidx.core.content.IntentSanitizer.access$1402(intentSanitizer4, flag23);
        boolean flag24 = this.mAllowSourceBounds;
        androidx.core.content.IntentSanitizer.access$1502(intentSanitizer4, flag24);
        return intentSanitizer4;
    }
}
