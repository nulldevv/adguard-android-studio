package androidx.transition;

/** WindowIdApi14.java */
class WindowIdApi14 implements androidx.transition.WindowIdImpl {
    private final android.os.IBinder mToken;

    public WindowIdApi14(android.os.IBinder iBinder) {
        this.mToken = iBinder;
    }

    public boolean equals(Object object) {
        boolean flag = object instanceof androidx.transition.WindowIdApi14;
        if (!flag) {
            return false;
        }
        androidx.transition.WindowIdApi14 windowIdApi14 = (androidx.transition.WindowIdApi14) object;
        android.os.IBinder iBinder = windowIdApi14.mToken;
        android.os.IBinder iBinder2 = this.mToken;
        boolean flag2 = iBinder.equals((Object) iBinder2);
        if (!flag2) {
            return false;
        }
        return true;
    }

    public int hashCode() {
        android.os.IBinder iBinder = this.mToken;
        return iBinder.hashCode();
    }
}
