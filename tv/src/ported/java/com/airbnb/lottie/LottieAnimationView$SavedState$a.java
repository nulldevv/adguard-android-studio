package com.airbnb.lottie;

/** LottieAnimationView.java */
public class LottieAnimationView$SavedState$a implements android.os.Parcelable.Creator {
    public LottieAnimationView$SavedState$a() {}

    public com.airbnb.lottie.LottieAnimationView$SavedState a(android.os.Parcel parcel) {
        return new com.airbnb.lottie.LottieAnimationView$SavedState(parcel, (com.airbnb.lottie.LottieAnimationView$a) null);
    }

    public com.airbnb.lottie.LottieAnimationView$SavedState[] b(int value) {
        return new com.airbnb.lottie.LottieAnimationView$SavedState[value];
    }

    public Object createFromParcel(android.os.Parcel parcel) {
        com.airbnb.lottie.LottieAnimationView$SavedState savedState = this.a(parcel);
        return savedState;
    }

    public Object[] newArray(int value) {
        com.airbnb.lottie.LottieAnimationView$SavedState[] array = this.b(value);
        return array;
    }
}
