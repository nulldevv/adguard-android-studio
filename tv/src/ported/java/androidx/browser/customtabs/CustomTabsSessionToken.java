package androidx.browser.customtabs;

/** CustomTabsSessionToken.java */
public class CustomTabsSessionToken {
    private static final String TAG = "CustomTabsSessionToken";
    private final androidx.browser.customtabs.CustomTabsCallback mCallback;
    final android.support.customtabs.a mCallbackBinder;
    private final android.app.PendingIntent mSessionId;

    public CustomTabsSessionToken(android.support.customtabs.a item, android.app.PendingIntent pendingIntent) {
        if (item != null) {
            this.mCallbackBinder = item;
            this.mSessionId = pendingIntent;
            if (item != null) {
                androidx.browser.customtabs.CustomTabsSessionToken$1 item2 = new androidx.browser.customtabs.CustomTabsSessionToken$1(this);
                this.mCallback = item2;
                return;
            }
            this.mCallback = null;
            return;
        }
        if (pendingIntent == null) {
            IllegalStateException illegalStateException = new IllegalStateException("CustomTabsSessionToken must have either a session id or a callback (or both).");
            throw illegalStateException;
        }
        this.mCallbackBinder = item;
        this.mSessionId = pendingIntent;
        if (item != null) {
            androidx.browser.customtabs.CustomTabsSessionToken$1 item3 = new androidx.browser.customtabs.CustomTabsSessionToken$1(this);
            this.mCallback = item3;
            return;
        }
        this.mCallback = null;
    }

    public static androidx.browser.customtabs.CustomTabsSessionToken createMockSessionTokenForTesting() {
        androidx.browser.customtabs.CustomTabsSessionToken$MockCallback mockCallback = new androidx.browser.customtabs.CustomTabsSessionToken$MockCallback();
        return new androidx.browser.customtabs.CustomTabsSessionToken((android.support.customtabs.a) mockCallback, (android.app.PendingIntent) null);
    }

    private android.os.IBinder getCallbackBinderAssertNotNull() {
        android.support.customtabs.a item = this.mCallbackBinder;
        if (item == null) {
            IllegalStateException illegalStateException = new IllegalStateException("CustomTabSessionToken must have valid binder or pending session");
            throw illegalStateException;
        }
        return ((android.os.IInterface) item).asBinder();
    }

    public static androidx.browser.customtabs.CustomTabsSessionToken getSessionTokenFromIntent(android.content.Intent intent) {
        android.os.Bundle bundle = intent.getExtras();
        if (bundle != null) {
            android.os.IBinder iBinder = androidx.core.app.BundleCompat.getBinder(bundle, "android.support.customtabs.extra.SESSION");
            android.os.Parcelable parcelable = intent.getParcelableExtra("android.support.customtabs.extra.SESSION_ID");
            android.app.PendingIntent pendingIntent = (android.app.PendingIntent) parcelable;
            if (iBinder != null) {
                if (iBinder != null) {
                    android.support.customtabs.a item = android.support.customtabs.a$a.asInterface(iBinder);
                    return new androidx.browser.customtabs.CustomTabsSessionToken(item, pendingIntent);
                }
                return new androidx.browser.customtabs.CustomTabsSessionToken((android.support.customtabs.a) null, pendingIntent);
            }
            if (pendingIntent != null) {
                if (iBinder != null) {
                    android.support.customtabs.a item2 = android.support.customtabs.a$a.asInterface(iBinder);
                    return new androidx.browser.customtabs.CustomTabsSessionToken(item2, pendingIntent);
                }
                return new androidx.browser.customtabs.CustomTabsSessionToken((android.support.customtabs.a) null, pendingIntent);
            }
            return null;
        }
        return null;
    }

    public boolean equals(Object object) {
        boolean flag = object instanceof androidx.browser.customtabs.CustomTabsSessionToken;
        if (flag) {
            androidx.browser.customtabs.CustomTabsSessionToken customTabsSessionToken = (androidx.browser.customtabs.CustomTabsSessionToken) object;
            android.app.PendingIntent pendingIntent = customTabsSessionToken.getId();
            android.app.PendingIntent pendingIntent2 = this.mSessionId;
            if (pendingIntent2 != null) {
                if (pendingIntent != null) {
                    if (0 == 0) {
                        if (pendingIntent2 == null) {
                            android.os.IBinder iBinder = this.getCallbackBinderAssertNotNull();
                            android.os.IBinder iBinder2 = customTabsSessionToken.getCallbackBinderAssertNotNull();
                            return iBinder.equals((Object) iBinder2);
                        }
                        return pendingIntent2.equals((Object) pendingIntent);
                    }
                    return false;
                }
                if (0 == 1) {
                    if (pendingIntent2 == null) {
                        android.os.IBinder iBinder3 = this.getCallbackBinderAssertNotNull();
                        android.os.IBinder iBinder4 = customTabsSessionToken.getCallbackBinderAssertNotNull();
                        return iBinder3.equals((Object) iBinder4);
                    }
                    return pendingIntent2.equals((Object) pendingIntent);
                }
                return false;
            }
            if (pendingIntent != null) {
                if (1 == 0) {
                    if (pendingIntent2 == null) {
                        android.os.IBinder iBinder5 = this.getCallbackBinderAssertNotNull();
                        android.os.IBinder iBinder6 = customTabsSessionToken.getCallbackBinderAssertNotNull();
                        return iBinder5.equals((Object) iBinder6);
                    }
                    return pendingIntent2.equals((Object) pendingIntent);
                }
                return false;
            }
            if (1 == 1) {
                if (pendingIntent2 == null) {
                    android.os.IBinder iBinder7 = this.getCallbackBinderAssertNotNull();
                    android.os.IBinder iBinder8 = customTabsSessionToken.getCallbackBinderAssertNotNull();
                    return iBinder7.equals((Object) iBinder8);
                }
                return pendingIntent2.equals((Object) pendingIntent);
            }
            return false;
        }
        return false;
    }

    public androidx.browser.customtabs.CustomTabsCallback getCallback() {
        return this.mCallback;
    }

    public android.os.IBinder getCallbackBinder() {
        android.support.customtabs.a item = this.mCallbackBinder;
        if (item != null) {
            return ((android.os.IInterface) item).asBinder();
        }
        return null;
    }

    public android.app.PendingIntent getId() {
        return this.mSessionId;
    }

    public boolean hasCallback() {
        android.support.customtabs.a item = this.mCallbackBinder;
        if (item == null) {
            return false;
        }
        return true;
    }

    public boolean hasId() {
        android.app.PendingIntent pendingIntent = this.mSessionId;
        if (pendingIntent == null) {
            return false;
        }
        return true;
    }

    public int hashCode() {
        android.app.PendingIntent pendingIntent = this.mSessionId;
        if (pendingIntent == null) {
            android.os.IBinder iBinder = this.getCallbackBinderAssertNotNull();
            return iBinder.hashCode();
        }
        return pendingIntent.hashCode();
    }

    public boolean isAssociatedWith(androidx.browser.customtabs.CustomTabsSession customTabsSession) {
        android.os.IBinder iBinder = customTabsSession.getBinder();
        android.support.customtabs.a item = this.mCallbackBinder;
        return iBinder.equals((Object) item);
    }
}
