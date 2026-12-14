package com.airbnb.lottie;

/** LottieAnimationView.java */
class LottieAnimationView$SavedState extends android.view.View.BaseSavedState {
    public static final android.os.Parcelable.Creator CREATOR;
    public String e;
    public int i;
    public float j;
    public boolean k;
    public String l;
    public int m;
    public int n;

    static {
        com.airbnb.lottie.LottieAnimationView$SavedState$a item = new com.airbnb.lottie.LottieAnimationView$SavedState$a();
        CREATOR = item;
    }

    public LottieAnimationView$SavedState(android.os.Parcel parcel) {
        super(parcel);
        String text = parcel.readString();
        this.e = text;
        float value = parcel.readFloat();
        this.j = value;
        int value2 = parcel.readInt();
        if (value2 != 1) {
            this.k = false;
            String text2 = parcel.readString();
            this.l = text2;
            int value3 = parcel.readInt();
            this.m = value3;
            int value4 = parcel.readInt();
            this.n = value4;
            return;
        }
        this.k = true;
        String text3 = parcel.readString();
        this.l = text3;
        int value5 = parcel.readInt();
        this.m = value5;
        int value6 = parcel.readInt();
        this.n = value6;
    }

    public LottieAnimationView$SavedState(android.os.Parcel parcel, com.airbnb.lottie.LottieAnimationView$a item) {
        this(parcel);
    }

    public LottieAnimationView$SavedState(android.os.Parcelable parcelable) {
        super(parcelable);
    }

    public void writeToParcel(android.os.Parcel parcel, int value) {
        super.writeToParcel(parcel, value);
        String text = this.e;
        parcel.writeString(text);
        float value2 = this.j;
        parcel.writeFloat(value2);
        boolean flag = this.k;
        parcel.writeInt((flag ? 1 : 0));
        String text2 = this.l;
        parcel.writeString(text2);
        int value3 = this.m;
        parcel.writeInt(value3);
        int value4 = this.n;
        parcel.writeInt(value4);
    }
}
