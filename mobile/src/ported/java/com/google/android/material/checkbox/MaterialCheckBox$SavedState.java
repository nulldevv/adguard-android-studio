package com.google.android.material.checkbox;

/** MaterialCheckBox.java */
class MaterialCheckBox$SavedState extends android.view.View.BaseSavedState {
    public static final android.os.Parcelable.Creator CREATOR;
    int checkedState;

    static {
        com.google.android.material.checkbox.MaterialCheckBox$SavedState$1 item = new com.google.android.material.checkbox.MaterialCheckBox$SavedState$1();
        CREATOR = item;
    }

    private MaterialCheckBox$SavedState(android.os.Parcel parcel) {
        super(parcel);
        Class type = this.getClass();
        ClassLoader classLoader = type.getClassLoader();
        Object object = parcel.readValue(classLoader);
        Integer integer = (Integer) object;
        int value = integer.intValue();
        this.checkedState = value;
    }

    public MaterialCheckBox$SavedState(android.os.Parcel parcel, com.google.android.material.checkbox.MaterialCheckBox$1 item) {
        this(parcel);
    }

    public MaterialCheckBox$SavedState(android.os.Parcelable parcelable) {
        super(parcelable);
    }

    private String getCheckedStateString() {
        int value = this.checkedState;
        if (value == 1) {
            return "checked";
        }
        if (value == 2) {
            return "indeterminate";
        }
        return "unchecked";
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("MaterialCheckBox.SavedState{");
        int value = System.identityHashCode((Object) this);
        String text = Integer.toHexString(value);
        stringBuilder.append(text);
        stringBuilder.append(" CheckedState=");
        String text2 = this.getCheckedStateString();
        stringBuilder.append(text2);
        stringBuilder.append("}");
        return stringBuilder.toString();
    }

    public void writeToParcel(android.os.Parcel parcel, int value) {
        super.writeToParcel(parcel, value);
        int value2 = this.checkedState;
        Integer integer = Integer.valueOf(value2);
        parcel.writeValue((Object) integer);
    }
}
