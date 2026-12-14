package androidx.browser.trusted;

/** ConnectionHolder.java */
class ConnectionHolder$WrapperFactory {
    public ConnectionHolder$WrapperFactory() {}

    public androidx.browser.trusted.TrustedWebActivityServiceConnection create(android.content.ComponentName componentName, android.os.IBinder iBinder) {
        android.support.customtabs.trusted.b item = android.support.customtabs.trusted.b$a.asInterface(iBinder);
        return new androidx.browser.trusted.TrustedWebActivityServiceConnection(item, componentName);
    }
}
