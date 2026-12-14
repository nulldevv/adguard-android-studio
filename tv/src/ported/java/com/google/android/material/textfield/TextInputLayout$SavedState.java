package com.google.android.material.textfield;

/** TextInputLayout.java */
class TextInputLayout$SavedState extends androidx.customview.view.AbsSavedState {
    public static final android.os.Parcelable.Creator CREATOR;
    CharSequence error;
    boolean isEndIconChecked;

    static {
        com.google.android.material.textfield.TextInputLayout$SavedState$1 item = new com.google.android.material.textfield.TextInputLayout$SavedState$1();
        CREATOR = item;
    }

    public TextInputLayout$SavedState(android.os.Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        android.os.Parcelable.Creator creator = android.text.TextUtils.CHAR_SEQUENCE_CREATOR;
        Object object = creator.createFromParcel(parcel);
        CharSequence charSequence = (CharSequence) object;
        this.error = charSequence;
        int value = parcel.readInt();
        if (value != 1) {
            this.isEndIconChecked = false;
            return;
        }
        this.isEndIconChecked = true;
    }

    public TextInputLayout$SavedState(android.os.Parcelable parcelable) {
        super(parcelable);
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("TextInputLayout.SavedState{");
        int value = System.identityHashCode((Object) this);
        String text = Integer.toHexString(value);
        stringBuilder.append(text);
        stringBuilder.append(" error=");
        CharSequence charSequence = this.error;
        stringBuilder.append((Object) charSequence);
        stringBuilder.append("}");
        return stringBuilder.toString();
    }

    public void writeToParcel(android.os.Parcel parcel, int value) {
        super.writeToParcel(parcel, value);
        CharSequence charSequence = this.error;
        android.text.TextUtils.writeToParcel(charSequence, parcel, value);
        boolean flag = this.isEndIconChecked;
        parcel.writeInt((flag ? 1 : 0));
    }
}
