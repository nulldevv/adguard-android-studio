package androidx.browser.customtabs;

/** R8$$SyntheticClass */
public final class a implements android.os.IBinder.DeathRecipient {
    public final androidx.browser.customtabs.CustomTabsService$1 a;
    public final androidx.browser.customtabs.CustomTabsSessionToken b;

    public a(androidx.browser.customtabs.CustomTabsService$1 item, androidx.browser.customtabs.CustomTabsSessionToken customTabsSessionToken) {
        this.a = item;
        this.b = customTabsSessionToken;
    }

    public final void binderDied() {
        androidx.browser.customtabs.CustomTabsService$1 item = this.a;
        androidx.browser.customtabs.CustomTabsSessionToken customTabsSessionToken = this.b;
        androidx.browser.customtabs.CustomTabsService$1.n0(item, customTabsSessionToken);
    }
}
