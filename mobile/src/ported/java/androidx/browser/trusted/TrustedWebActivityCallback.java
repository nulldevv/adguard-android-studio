package androidx.browser.trusted;

/** TrustedWebActivityCallback.java */
public abstract class TrustedWebActivityCallback {
    public TrustedWebActivityCallback() {}

    public abstract void onExtraCallback(String text, android.os.Bundle bundle);
}
