package androidx.core.view.accessibility;

/** AccessibilityWindowInfoCompat.java */
public class AccessibilityWindowInfoCompat {
    public static final int TYPE_ACCESSIBILITY_OVERLAY = 4;
    public static final int TYPE_APPLICATION = 1;
    public static final int TYPE_INPUT_METHOD = 2;
    public static final int TYPE_MAGNIFICATION_OVERLAY = 6;
    public static final int TYPE_SPLIT_SCREEN_DIVIDER = 5;
    public static final int TYPE_SYSTEM = 3;
    private static final int UNDEFINED = -1;
    private final Object mInfo;

    public AccessibilityWindowInfoCompat() {
        int value = android.os.Build.VERSION.SDK_INT;
        if (value < 30) {
            this.mInfo = null;
            return;
        }
        android.view.accessibility.AccessibilityWindowInfo accessibilityWindowInfo = androidx.core.view.accessibility.AccessibilityWindowInfoCompat$Api30Impl.instantiateAccessibilityWindowInfo();
        this.mInfo = accessibilityWindowInfo;
    }

    private AccessibilityWindowInfoCompat(Object object) {
        this.mInfo = object;
    }

    public static androidx.core.view.accessibility.AccessibilityWindowInfoCompat obtain() {
        android.view.accessibility.AccessibilityWindowInfo accessibilityWindowInfo = androidx.core.view.accessibility.AccessibilityWindowInfoCompat$Api21Impl.obtain();
        return androidx.core.view.accessibility.AccessibilityWindowInfoCompat.wrapNonNullInstance((Object) accessibilityWindowInfo);
    }

    public static androidx.core.view.accessibility.AccessibilityWindowInfoCompat obtain(androidx.core.view.accessibility.AccessibilityWindowInfoCompat accessibilityWindowInfoCompat) {
        if (accessibilityWindowInfoCompat != null) {
            Object object = accessibilityWindowInfoCompat.mInfo;
            android.view.accessibility.AccessibilityWindowInfo accessibilityWindowInfo = (android.view.accessibility.AccessibilityWindowInfo) object;
            android.view.accessibility.AccessibilityWindowInfo accessibilityWindowInfo2 = androidx.core.view.accessibility.AccessibilityWindowInfoCompat$Api21Impl.obtain(accessibilityWindowInfo);
            return androidx.core.view.accessibility.AccessibilityWindowInfoCompat.wrapNonNullInstance((Object) accessibilityWindowInfo2);
        }
        return null;
    }

    private static String typeToString(int value) {
        if (value == 1) {
            return "TYPE_APPLICATION";
        }
        if (value == 2) {
            return "TYPE_INPUT_METHOD";
        }
        if (value == 3) {
            return "TYPE_SYSTEM";
        }
        if (value == 4) {
            return "TYPE_ACCESSIBILITY_OVERLAY";
        }
        return "<UNKNOWN>";
    }

    public static androidx.core.view.accessibility.AccessibilityWindowInfoCompat wrapNonNullInstance(Object object) {
        if (object == null) {
            return null;
        }
        return new androidx.core.view.accessibility.AccessibilityWindowInfoCompat(object);
    }

    public boolean equals(Object object) {
        if (this != object) {
            if (object != null) {
                boolean flag = object instanceof androidx.core.view.accessibility.AccessibilityWindowInfoCompat;
                if (flag) {
                    androidx.core.view.accessibility.AccessibilityWindowInfoCompat accessibilityWindowInfoCompat = (androidx.core.view.accessibility.AccessibilityWindowInfoCompat) object;
                    Object object2 = this.mInfo;
                    if (object2 != null) {
                        Object object3 = accessibilityWindowInfoCompat.mInfo;
                        return object2.equals(object3);
                    }
                    Object object4 = accessibilityWindowInfoCompat.mInfo;
                    if (object4 != null) {
                        return false;
                    }
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public androidx.core.view.accessibility.AccessibilityNodeInfoCompat getAnchor() {
        Object object = this.mInfo;
        android.view.accessibility.AccessibilityWindowInfo accessibilityWindowInfo = (android.view.accessibility.AccessibilityWindowInfo) object;
        android.view.accessibility.AccessibilityNodeInfo accessibilityNodeInfo = androidx.core.view.accessibility.AccessibilityWindowInfoCompat$Api24Impl.getAnchor(accessibilityWindowInfo);
        return androidx.core.view.accessibility.AccessibilityNodeInfoCompat.wrapNonNullInstance((Object) accessibilityNodeInfo);
    }

    public void getBoundsInScreen(android.graphics.Rect rect) {
        Object object = this.mInfo;
        android.view.accessibility.AccessibilityWindowInfo accessibilityWindowInfo = (android.view.accessibility.AccessibilityWindowInfo) object;
        androidx.core.view.accessibility.AccessibilityWindowInfoCompat$Api21Impl.getBoundsInScreen(accessibilityWindowInfo, rect);
    }

    public androidx.core.view.accessibility.AccessibilityWindowInfoCompat getChild(int value) {
        Object object = this.mInfo;
        android.view.accessibility.AccessibilityWindowInfo accessibilityWindowInfo = (android.view.accessibility.AccessibilityWindowInfo) object;
        android.view.accessibility.AccessibilityWindowInfo accessibilityWindowInfo2 = androidx.core.view.accessibility.AccessibilityWindowInfoCompat$Api21Impl.getChild(accessibilityWindowInfo, value);
        return androidx.core.view.accessibility.AccessibilityWindowInfoCompat.wrapNonNullInstance((Object) accessibilityWindowInfo2);
    }

    public int getChildCount() {
        Object object = this.mInfo;
        android.view.accessibility.AccessibilityWindowInfo accessibilityWindowInfo = (android.view.accessibility.AccessibilityWindowInfo) object;
        return androidx.core.view.accessibility.AccessibilityWindowInfoCompat$Api21Impl.getChildCount(accessibilityWindowInfo);
    }

    public int getDisplayId() {
        int value = android.os.Build.VERSION.SDK_INT;
        if (value < 33) {
            return 0;
        }
        Object object = this.mInfo;
        android.view.accessibility.AccessibilityWindowInfo accessibilityWindowInfo = (android.view.accessibility.AccessibilityWindowInfo) object;
        return androidx.core.view.accessibility.AccessibilityWindowInfoCompat$Api33Impl.getDisplayId(accessibilityWindowInfo);
    }

    public int getId() {
        Object object = this.mInfo;
        android.view.accessibility.AccessibilityWindowInfo accessibilityWindowInfo = (android.view.accessibility.AccessibilityWindowInfo) object;
        return androidx.core.view.accessibility.AccessibilityWindowInfoCompat$Api21Impl.getId(accessibilityWindowInfo);
    }

    public int getLayer() {
        Object object = this.mInfo;
        android.view.accessibility.AccessibilityWindowInfo accessibilityWindowInfo = (android.view.accessibility.AccessibilityWindowInfo) object;
        return androidx.core.view.accessibility.AccessibilityWindowInfoCompat$Api21Impl.getLayer(accessibilityWindowInfo);
    }

    public androidx.core.os.LocaleListCompat getLocales() {
        int value = android.os.Build.VERSION.SDK_INT;
        if (value < 34) {
            return androidx.core.os.LocaleListCompat.getEmptyLocaleList();
        }
        Object object = this.mInfo;
        android.view.accessibility.AccessibilityWindowInfo accessibilityWindowInfo = (android.view.accessibility.AccessibilityWindowInfo) object;
        android.os.LocaleList localeList = androidx.core.view.accessibility.AccessibilityWindowInfoCompat$Api34Impl.getLocales(accessibilityWindowInfo);
        return androidx.core.os.LocaleListCompat.wrap(localeList);
    }

    public androidx.core.view.accessibility.AccessibilityWindowInfoCompat getParent() {
        Object object = this.mInfo;
        android.view.accessibility.AccessibilityWindowInfo accessibilityWindowInfo = (android.view.accessibility.AccessibilityWindowInfo) object;
        android.view.accessibility.AccessibilityWindowInfo accessibilityWindowInfo2 = androidx.core.view.accessibility.AccessibilityWindowInfoCompat$Api21Impl.getParent(accessibilityWindowInfo);
        return androidx.core.view.accessibility.AccessibilityWindowInfoCompat.wrapNonNullInstance((Object) accessibilityWindowInfo2);
    }

    public void getRegionInScreen(android.graphics.Region region) {
        int value = android.os.Build.VERSION.SDK_INT;
        if (value < 33) {
            android.graphics.Rect rect = new android.graphics.Rect();
            Object object = this.mInfo;
            android.view.accessibility.AccessibilityWindowInfo accessibilityWindowInfo = (android.view.accessibility.AccessibilityWindowInfo) object;
            androidx.core.view.accessibility.AccessibilityWindowInfoCompat$Api21Impl.getBoundsInScreen(accessibilityWindowInfo, rect);
            region.set(rect);
            return;
        }
        Object object2 = this.mInfo;
        android.view.accessibility.AccessibilityWindowInfo accessibilityWindowInfo2 = (android.view.accessibility.AccessibilityWindowInfo) object2;
        androidx.core.view.accessibility.AccessibilityWindowInfoCompat$Api33Impl.getRegionInScreen(accessibilityWindowInfo2, region);
    }

    public androidx.core.view.accessibility.AccessibilityNodeInfoCompat getRoot() {
        Object object = this.mInfo;
        android.view.accessibility.AccessibilityWindowInfo accessibilityWindowInfo = (android.view.accessibility.AccessibilityWindowInfo) object;
        android.view.accessibility.AccessibilityNodeInfo accessibilityNodeInfo = androidx.core.view.accessibility.AccessibilityWindowInfoCompat$Api21Impl.getRoot(accessibilityWindowInfo);
        return androidx.core.view.accessibility.AccessibilityNodeInfoCompat.wrapNonNullInstance((Object) accessibilityNodeInfo);
    }

    public androidx.core.view.accessibility.AccessibilityNodeInfoCompat getRoot(int value) {
        int value2 = android.os.Build.VERSION.SDK_INT;
        if (value2 < 33) {
            return this.getRoot();
        }
        Object object = this.mInfo;
        return androidx.core.view.accessibility.AccessibilityWindowInfoCompat$Api33Impl.getRoot(object, value);
    }

    public CharSequence getTitle() {
        Object object = this.mInfo;
        android.view.accessibility.AccessibilityWindowInfo accessibilityWindowInfo = (android.view.accessibility.AccessibilityWindowInfo) object;
        return androidx.core.view.accessibility.AccessibilityWindowInfoCompat$Api24Impl.getTitle(accessibilityWindowInfo);
    }

    public long getTransitionTimeMillis() {
        int value = android.os.Build.VERSION.SDK_INT;
        if (value < 34) {
            return 0L;
        }
        Object object = this.mInfo;
        android.view.accessibility.AccessibilityWindowInfo accessibilityWindowInfo = (android.view.accessibility.AccessibilityWindowInfo) object;
        return androidx.core.view.accessibility.AccessibilityWindowInfoCompat$Api34Impl.getTransitionTimeMillis(accessibilityWindowInfo);
    }

    public int getType() {
        Object object = this.mInfo;
        android.view.accessibility.AccessibilityWindowInfo accessibilityWindowInfo = (android.view.accessibility.AccessibilityWindowInfo) object;
        return androidx.core.view.accessibility.AccessibilityWindowInfoCompat$Api21Impl.getType(accessibilityWindowInfo);
    }

    public int hashCode() {
        Object object = this.mInfo;
        if (object != null) {
            return object.hashCode();
        }
        return 0;
    }

    public boolean isAccessibilityFocused() {
        Object object = this.mInfo;
        android.view.accessibility.AccessibilityWindowInfo accessibilityWindowInfo = (android.view.accessibility.AccessibilityWindowInfo) object;
        return androidx.core.view.accessibility.AccessibilityWindowInfoCompat$Api21Impl.isAccessibilityFocused(accessibilityWindowInfo);
    }

    public boolean isActive() {
        Object object = this.mInfo;
        android.view.accessibility.AccessibilityWindowInfo accessibilityWindowInfo = (android.view.accessibility.AccessibilityWindowInfo) object;
        return androidx.core.view.accessibility.AccessibilityWindowInfoCompat$Api21Impl.isActive(accessibilityWindowInfo);
    }

    public boolean isFocused() {
        Object object = this.mInfo;
        android.view.accessibility.AccessibilityWindowInfo accessibilityWindowInfo = (android.view.accessibility.AccessibilityWindowInfo) object;
        return androidx.core.view.accessibility.AccessibilityWindowInfoCompat$Api21Impl.isFocused(accessibilityWindowInfo);
    }

    public boolean isInPictureInPictureMode() {
        Object object = this.mInfo;
        android.view.accessibility.AccessibilityWindowInfo accessibilityWindowInfo = (android.view.accessibility.AccessibilityWindowInfo) object;
        return androidx.core.view.accessibility.AccessibilityWindowInfoCompat$Api26Impl.isInPictureInPictureMode(accessibilityWindowInfo);
    }

    public void recycle() {

    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        android.graphics.Rect rect = new android.graphics.Rect();
        this.getBoundsInScreen(rect);
        stringBuilder.append("AccessibilityWindowInfo[");
        stringBuilder.append("id=");
        int value = this.getId();
        stringBuilder.append(value);
        stringBuilder.append(", type=");
        int value2 = this.getType();
        String text = androidx.core.view.accessibility.AccessibilityWindowInfoCompat.typeToString(value2);
        stringBuilder.append(text);
        stringBuilder.append(", layer=");
        int value3 = this.getLayer();
        stringBuilder.append(value3);
        stringBuilder.append(", bounds=");
        stringBuilder.append((Object) rect);
        stringBuilder.append(", focused=");
        boolean flag = this.isFocused();
        stringBuilder.append(flag);
        stringBuilder.append(", active=");
        boolean flag2 = this.isActive();
        stringBuilder.append(flag2);
        stringBuilder.append(", hasParent=");
        androidx.core.view.accessibility.AccessibilityWindowInfoCompat accessibilityWindowInfoCompat = this.getParent();
        if (accessibilityWindowInfoCompat == null) {
            stringBuilder.append(false);
            stringBuilder.append(", hasChildren=");
            int value4 = this.getChildCount();
            if (value4 <= 0) {
                stringBuilder.append(false);
                stringBuilder.append(", transitionTime=");
                long value5 = this.getTransitionTimeMillis();
                stringBuilder.append(value5);
                stringBuilder.append(", locales=");
                androidx.core.os.LocaleListCompat localeListCompat = this.getLocales();
                stringBuilder.append((Object) localeListCompat);
                stringBuilder.append((char) 93);
                return stringBuilder.toString();
            }
            stringBuilder.append(true);
            stringBuilder.append(", transitionTime=");
            long value6 = this.getTransitionTimeMillis();
            stringBuilder.append(value6);
            stringBuilder.append(", locales=");
            androidx.core.os.LocaleListCompat localeListCompat2 = this.getLocales();
            stringBuilder.append((Object) localeListCompat2);
            stringBuilder.append((char) 93);
            return stringBuilder.toString();
        }
        stringBuilder.append(true);
        stringBuilder.append(", hasChildren=");
        int value7 = this.getChildCount();
        if (value7 <= 0) {
            stringBuilder.append(false);
            stringBuilder.append(", transitionTime=");
            long value8 = this.getTransitionTimeMillis();
            stringBuilder.append(value8);
            stringBuilder.append(", locales=");
            androidx.core.os.LocaleListCompat localeListCompat3 = this.getLocales();
            stringBuilder.append((Object) localeListCompat3);
            stringBuilder.append((char) 93);
            return stringBuilder.toString();
        }
        stringBuilder.append(true);
        stringBuilder.append(", transitionTime=");
        long value9 = this.getTransitionTimeMillis();
        stringBuilder.append(value9);
        stringBuilder.append(", locales=");
        androidx.core.os.LocaleListCompat localeListCompat4 = this.getLocales();
        stringBuilder.append((Object) localeListCompat4);
        stringBuilder.append((char) 93);
        return stringBuilder.toString();
    }

    public android.view.accessibility.AccessibilityWindowInfo unwrap() {
        Object object = this.mInfo;
        return (android.view.accessibility.AccessibilityWindowInfo) object;
    }
}
