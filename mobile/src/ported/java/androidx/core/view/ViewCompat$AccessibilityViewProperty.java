package androidx.core.view;

/** ViewCompat.java */
abstract class ViewCompat$AccessibilityViewProperty {
    private final int mContentChangeType;
    private final int mFrameworkMinimumSdk;
    private final int mTagKey;
    private final Class mType;

    public ViewCompat$AccessibilityViewProperty(int value, Class type, int value2) {
        this(value, type, 0, value2);
    }

    public ViewCompat$AccessibilityViewProperty(int value, Class type, int value2, int value3) {
        this.mTagKey = value;
        this.mType = type;
        this.mContentChangeType = value2;
        this.mFrameworkMinimumSdk = value3;
    }

    private boolean frameworkAvailable() {
        int value = android.os.Build.VERSION.SDK_INT;
        int value2 = this.mFrameworkMinimumSdk;
        if (value < value2) {
            return false;
        }
        return true;
    }

    public boolean booleanNullToFalseEquals(Boolean item, Boolean item2) {
        if (item == null) {
            if (item2 == null) {
                if (0 != 0) {
                    return false;
                }
                return true;
            }
            boolean flag = item2.booleanValue();
            if (!flag) {
                if (0 != 0) {
                    return false;
                }
                return true;
            }
            if (0 != 1) {
                return false;
            }
            return true;
        }
        boolean flag2 = item.booleanValue();
        if (!flag2) {
            if (item2 == null) {
                if (0 != 0) {
                    return false;
                }
                return true;
            }
            boolean flag3 = item2.booleanValue();
            if (!flag3) {
                if (0 != 0) {
                    return false;
                }
                return true;
            }
            if (0 != 1) {
                return false;
            }
            return true;
        }
        if (item2 == null) {
            if (1 != 0) {
                return false;
            }
            return true;
        }
        boolean flag4 = item2.booleanValue();
        if (!flag4) {
            if (1 != 0) {
                return false;
            }
            return true;
        }
        if (1 != 1) {
            return false;
        }
        return true;
    }

    public abstract Object frameworkGet(android.view.View view);

    public abstract void frameworkSet(android.view.View view, Object object);

    public Object get(android.view.View view) {
        boolean flag = this.frameworkAvailable();
        if (!flag) {
            int value = this.mTagKey;
            Object object = view.getTag(value);
            Class type = this.mType;
            boolean flag2 = type.isInstance(object);
            if (!flag2) {
                return null;
            }
            return object;
        }
        return this.frameworkGet(view);
    }

    public void set(android.view.View view, Object object) {
        boolean flag = this.frameworkAvailable();
        if (!flag) {
            Object object2 = this.get(view);
            boolean flag2 = this.shouldUpdate(object2, object);
            if (!flag2) {
                return;
            }
            androidx.core.view.ViewCompat.ensureAccessibilityDelegateCompat(view);
            int value = this.mTagKey;
            view.setTag(value, object);
            int value2 = this.mContentChangeType;
            androidx.core.view.ViewCompat.notifyViewAccessibilityStateChangedIfNeeded(view, value2);
            return;
        }
        this.frameworkSet(view, object);
    }

    public boolean shouldUpdate(Object object, Object object2) {
        boolean flag = object2.equals(object);
        return (flag ^ true);
    }
}
