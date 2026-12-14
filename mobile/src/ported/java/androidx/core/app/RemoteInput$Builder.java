package androidx.core.app;

/** RemoteInput.java */
public final class RemoteInput$Builder {
    private boolean mAllowFreeFormTextInput;
    private final java.util.Set mAllowedDataTypes;
    private CharSequence[] mChoices;
    private int mEditChoicesBeforeSending;
    private final android.os.Bundle mExtras;
    private CharSequence mLabel;
    private final String mResultKey;

    public RemoteInput$Builder(String text) {
        java.util.HashSet hashSet = new java.util.HashSet();
        this.mAllowedDataTypes = hashSet;
        android.os.Bundle bundle = new android.os.Bundle();
        this.mExtras = bundle;
        this.mAllowFreeFormTextInput = true;
        this.mEditChoicesBeforeSending = 0;
        if (text == null) {
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException("Result key can\'t be null");
            throw illegalArgumentException;
        }
        this.mResultKey = text;
    }

    public androidx.core.app.RemoteInput$Builder addExtras(android.os.Bundle bundle) {
        if (bundle == null) {
            return this;
        }
        android.os.Bundle bundle2 = this.mExtras;
        bundle2.putAll(bundle);
        return this;
    }

    public androidx.core.app.RemoteInput build() {
        String text = this.mResultKey;
        CharSequence charSequence = this.mLabel;
        CharSequence[] array = this.mChoices;
        boolean flag = this.mAllowFreeFormTextInput;
        int value = this.mEditChoicesBeforeSending;
        android.os.Bundle bundle = this.mExtras;
        java.util.Set set = this.mAllowedDataTypes;
        androidx.core.app.RemoteInput remoteInput = new androidx.core.app.RemoteInput(text, charSequence, array, flag, value, bundle, set);
        return remoteInput;
    }

    public android.os.Bundle getExtras() {
        return this.mExtras;
    }

    public androidx.core.app.RemoteInput$Builder setAllowDataType(String text, boolean flag) {
        if (!flag) {
            java.util.Set set = this.mAllowedDataTypes;
            set.remove((Object) text);
            return this;
        }
        java.util.Set set2 = this.mAllowedDataTypes;
        set2.add((Object) text);
        return this;
    }

    public androidx.core.app.RemoteInput$Builder setAllowFreeFormInput(boolean flag) {
        this.mAllowFreeFormTextInput = flag;
        return this;
    }

    public androidx.core.app.RemoteInput$Builder setChoices(CharSequence[] array) {
        this.mChoices = array;
        return this;
    }

    public androidx.core.app.RemoteInput$Builder setEditChoicesBeforeSending(int value) {
        this.mEditChoicesBeforeSending = value;
        return this;
    }

    public androidx.core.app.RemoteInput$Builder setLabel(CharSequence charSequence) {
        this.mLabel = charSequence;
        return this;
    }
}
