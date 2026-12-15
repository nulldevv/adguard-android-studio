package lowered.com.google.android.material.slider;

/** RangeSlider.java (com.google.android.material.slider.RangeSlider$RangeSliderState) */
public final class RangeSlider$RangeSliderState {
    /** Landroid/os/Parcelable$Creator; */
    public static Object CREATOR;
    public float minSeparation;
    public int separationUnit;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.com.google.android.material.slider.RangeSlider$RangeSliderState$1.$allocate();
        ((api.com.google.android.material.slider.RangeSlider$RangeSliderState$1) o0).$init();
        api.com.google.android.material.slider.RangeSlider$RangeSliderState.CREATOR = o0;
        return;
    }

    /** <init>(Landroid/os/Parcel;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        o0 = api.com.google.android.material.slider.RangeSlider$RangeSliderState.class;
        o0 = ((api.java.lang.Class) o0).getClassLoader();
        o0 = ((api.android.os.Parcel) arg1).readParcelable(o0);
        ((api.android.view.AbsSavedState) self).$init(o0);
        i0 = Float.floatToRawIntBits(((api.android.os.Parcel) arg1).readFloat());
        ((api.com.google.android.material.slider.RangeSlider$RangeSliderState) self).minSeparation = Float.intBitsToFloat(i0);
        iA1 = ((api.android.os.Parcel) arg1).readInt();
        ((api.com.google.android.material.slider.RangeSlider$RangeSliderState) self).separationUnit = iA1;
        return;
    }

    /** <init>(Landroid/os/Parcel;Lcom/google/android/material/slider/RangeSlider$1;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.com.google.android.material.slider.RangeSlider$RangeSliderState) self).$init$2(arg1);
        return;
    }

    /** <init>(Landroid/os/Parcelable;)V */
    public static void initialize$3(Object self, Object arg1) throws Throwable {
        ((api.android.view.AbsSavedState) self).$init(arg1);
        return;
    }

    /** access$000(Lcom/google/android/material/slider/RangeSlider$RangeSliderState;)F */
    public static float access$000(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = Float.floatToRawIntBits(((api.com.google.android.material.slider.RangeSlider$RangeSliderState) arg1).minSeparation);
        return Float.intBitsToFloat(iA0);
    }

    /** access$002(Lcom/google/android/material/slider/RangeSlider$RangeSliderState;F)F */
    public static float access$002(Object arg1, float arg2) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg2);
        ((api.com.google.android.material.slider.RangeSlider$RangeSliderState) arg1).minSeparation = Float.intBitsToFloat(bits1);
        return Float.intBitsToFloat(bits1);
    }

    /** access$100(Lcom/google/android/material/slider/RangeSlider$RangeSliderState;)I */
    public static int access$100(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.com.google.android.material.slider.RangeSlider$RangeSliderState) arg1).separationUnit;
        return iA0;
    }

    /** access$102(Lcom/google/android/material/slider/RangeSlider$RangeSliderState;I)I */
    public static int access$102(Object arg1, int arg2) throws Throwable {
        ((api.com.google.android.material.slider.RangeSlider$RangeSliderState) arg1).separationUnit = arg2;
        return arg2;
    }

    /** writeToParcel(Landroid/os/Parcel;I)V */
    public static void writeToParcel(Object self, Object arg1, int arg2) throws Throwable {
        ((api.android.view.AbsSavedState) self).$parent$writeToParcel(arg1, arg2);
        arg2 = Float.floatToRawIntBits(((api.com.google.android.material.slider.RangeSlider$RangeSliderState) self).minSeparation);
        ((api.android.os.Parcel) arg1).writeFloat(Float.intBitsToFloat(arg2));
        arg2 = ((api.com.google.android.material.slider.RangeSlider$RangeSliderState) self).separationUnit;
        ((api.android.os.Parcel) arg1).writeInt(arg2);
        return;
    }
}
