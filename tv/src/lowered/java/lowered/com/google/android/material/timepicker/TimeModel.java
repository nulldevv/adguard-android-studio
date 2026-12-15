package lowered.com.google.android.material.timepicker;

/** TimeModel.java (com.google.android.material.timepicker.TimeModel) */
public final class TimeModel {
    /** Landroid/os/Parcelable$Creator; */
    public static Object CREATOR;
    public static final String NUMBER_FORMAT = "%d";
    public static final String ZERO_LEADING_NUMBER_FORMAT = "%02d";
    public int format;
    public int hour;
    /** Lcom/google/android/material/timepicker/MaxInputValidator; */
    public Object hourInputValidator;
    public int minute;
    /** Lcom/google/android/material/timepicker/MaxInputValidator; */
    public Object minuteInputValidator;
    public int period;
    public int selection;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.com.google.android.material.timepicker.TimeModel$1.$allocate();
        ((api.com.google.android.material.timepicker.TimeModel$1) o0).$init();
        api.com.google.android.material.timepicker.TimeModel.CREATOR = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.com.google.android.material.timepicker.TimeModel) self).$init(i0);
        return;
    }

    /** <init>(I)V */
    public static void initialize$2(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        i0 = 0;
        o0 = null;
        i1 = 10;
        ((api.com.google.android.material.timepicker.TimeModel) self).$init(i0, i0, i1, arg1);
        return;
    }

    /** <init>(IIII)V */
    public static void initialize$3(Object self, int arg1, int arg2, int arg3, int arg4) throws Throwable {
        Object oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    ((api.com.google.android.material.timepicker.TimeModel) self).hour = arg1;
                    ((api.com.google.android.material.timepicker.TimeModel) self).minute = arg2;
                    ((api.com.google.android.material.timepicker.TimeModel) self).selection = arg3;
                    ((api.com.google.android.material.timepicker.TimeModel) self).format = arg4;
                    arg1 = api.com.google.android.material.timepicker.TimeModel.getPeriod(arg1);
                    ((api.com.google.android.material.timepicker.TimeModel) self).period = arg1;
                    oA1 = api.com.google.android.material.timepicker.MaxInputValidator.$allocate();
                    arg2 = 59;
                    ((api.com.google.android.material.timepicker.MaxInputValidator) oA1).$init(arg2);
                    ((api.com.google.android.material.timepicker.TimeModel) self).minuteInputValidator = oA1;
                    oA1 = api.com.google.android.material.timepicker.MaxInputValidator.$allocate();
                    arg2 = 1;
                    if (arg4 != arg2) { block = 2; continue; }
                case 1:
                    arg2 = 23;
                    block = 3; continue;
                case 2:
                    arg2 = 12;
                case 3:
                    ((api.com.google.android.material.timepicker.MaxInputValidator) oA1).$init(arg2);
                    ((api.com.google.android.material.timepicker.TimeModel) self).hourInputValidator = oA1;
                    return;
            }
        }
    }

    /** <init>(Landroid/os/Parcel;)V */
    public static void initialize$4(Object self, Object arg1) throws Throwable {
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        i0 = ((api.android.os.Parcel) arg1).readInt();
        i1 = ((api.android.os.Parcel) arg1).readInt();
        i2 = ((api.android.os.Parcel) arg1).readInt();
        iA1 = ((api.android.os.Parcel) arg1).readInt();
        ((api.com.google.android.material.timepicker.TimeModel) self).$init(i0, i1, i2, iA1);
        return;
    }

    /** formatText(Landroid/content/res/Resources;Ljava/lang/CharSequence;)Ljava/lang/String; */
    public static Object formatText(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "%02d";
        arg1 = api.com.google.android.material.timepicker.TimeModel.formatText(arg1, arg2, o0);
        return arg1;
    }

    /** formatText(Landroid/content/res/Resources;Ljava/lang/CharSequence;Ljava/lang/String;)Ljava/lang/String; */
    public static Object formatText$2(Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA0 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        arg1 = ((api.android.content.res.Resources) arg1).getConfiguration();
                        arg1 = ((api.android.content.res.Configuration) arg1).locale;
                        arg2 = api.java.lang.String.valueOf(arg2);
                        iA1 = api.java.lang.Integer.parseInt(arg2);
                        arg2 = api.java.lang.Integer.valueOf(iA1);
                        arg2 = new api.java.lang.Object[] {(api.java.lang.Object) arg2};
                        arg1 = api.java.lang.String.format(arg1, arg3, arg2);
                    } catch (caught.api.java.lang.NumberFormatException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return arg1;
                case 2:
                    iA0 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** getPeriod(I)I */
    public static int getPeriod(int arg1) throws Throwable {
        Object oA0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 12;
                    if (arg1 < i0) { block = 2; continue; }
                case 1:
                    arg1 = 1;
                    block = 3; continue;
                case 2:
                    arg1 = 0;
                    oA0 = null;
                case 3:
                    return arg1;
            }
        }
    }

    /** describeContents()I */
    public static int describeContents(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        Object o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (self != arg1) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i1 = (arg1 instanceof api.com.google.android.material.timepicker.TimeModel ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    arg1 = bridge.Runtime.cast(arg1, api.com.google.android.material.timepicker.TimeModel.class);
                    i1 = ((api.com.google.android.material.timepicker.TimeModel) self).hour;
                    i3 = ((api.com.google.android.material.timepicker.TimeModel) arg1).hour;
                    if (i1 != i3) { block = 9; continue; }
                case 5:
                    i1 = ((api.com.google.android.material.timepicker.TimeModel) self).minute;
                    i3 = ((api.com.google.android.material.timepicker.TimeModel) arg1).minute;
                    if (i1 != i3) { block = 9; continue; }
                case 6:
                    i1 = ((api.com.google.android.material.timepicker.TimeModel) self).format;
                    i3 = ((api.com.google.android.material.timepicker.TimeModel) arg1).format;
                    if (i1 != i3) { block = 9; continue; }
                case 7:
                    i1 = ((api.com.google.android.material.timepicker.TimeModel) self).selection;
                    iA1 = ((api.com.google.android.material.timepicker.TimeModel) arg1).selection;
                    if (i1 != iA1) { block = 9; continue; }
                case 8:
                    block = 10; continue;
                case 9:
                    i0 = i2;
                case 10:
                    return i0;
            }
        }
    }

    /** getHourContentDescriptionResId()I */
    public static int getHourContentDescriptionResId(Object self) throws Throwable {
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.timepicker.TimeModel) self).format;
                    i1 = 1;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    i0 = api.com.google.android.material.R$string.material_hour_24h_suffix;
                    block = 3; continue;
                case 2:
                    i0 = api.com.google.android.material.R$string.material_hour_suffix;
                case 3:
                    return i0;
            }
        }
    }

    /** getHourForDisplay()I */
    public static int getHourForDisplay(Object self) throws Throwable {
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.timepicker.TimeModel) self).format;
                    i1 = 1;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    i0 = ((api.com.google.android.material.timepicker.TimeModel) self).hour;
                    i0 = i0 % 24;
                    return i0;
                case 2:
                    i0 = ((api.com.google.android.material.timepicker.TimeModel) self).hour;
                    i2 = i0 % 12;
                    i3 = 12;
                    if (i2 != 0) { block = 4; continue; }
                case 3:
                    return i3;
                case 4:
                    i2 = ((api.com.google.android.material.timepicker.TimeModel) self).period;
                    if (i2 != i1) { block = 6; continue; }
                case 5:
                    i0 = i0 - i3;
                case 6:
                    return i0;
            }
        }
    }

    /** getHourInputValidator()Lcom/google/android/material/timepicker/MaxInputValidator; */
    public static Object getHourInputValidator(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.timepicker.TimeModel) self).hourInputValidator;
        return o0;
    }

    /** getMinuteInputValidator()Lcom/google/android/material/timepicker/MaxInputValidator; */
    public static Object getMinuteInputValidator(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.timepicker.TimeModel) self).minuteInputValidator;
        return o0;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        i0 = ((api.com.google.android.material.timepicker.TimeModel) self).format;
        o0 = api.java.lang.Integer.valueOf(i0);
        i1 = ((api.com.google.android.material.timepicker.TimeModel) self).hour;
        o1 = api.java.lang.Integer.valueOf(i1);
        i2 = ((api.com.google.android.material.timepicker.TimeModel) self).minute;
        o2 = api.java.lang.Integer.valueOf(i2);
        i3 = ((api.com.google.android.material.timepicker.TimeModel) self).selection;
        o3 = api.java.lang.Integer.valueOf(i3);
        o0 = new api.java.lang.Object[] {(api.java.lang.Object) o0, (api.java.lang.Object) o1, (api.java.lang.Object) o2, (api.java.lang.Object) o3};
        i0 = api.java.util.Arrays.$hashCode(o0);
        return i0;
    }

    /** setHour(I)V */
    public static void setHour(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.timepicker.TimeModel) self).format;
                    i1 = 1;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.timepicker.TimeModel) self).hour = arg1;
                    return;
                case 2:
                    i0 = 12;
                    arg1 = arg1 % i0;
                    i2 = ((api.com.google.android.material.timepicker.TimeModel) self).period;
                    if (i2 != i1) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    i0 = 0;
                    o0 = null;
                case 5:
                    arg1 = arg1 + i0;
                    ((api.com.google.android.material.timepicker.TimeModel) self).hour = arg1;
                    return;
            }
        }
    }

    /** setHourOfDay(I)V */
    public static void setHourOfDay(Object self, int arg1) throws Throwable {
        int i0 = 0;
        i0 = api.com.google.android.material.timepicker.TimeModel.getPeriod(arg1);
        ((api.com.google.android.material.timepicker.TimeModel) self).period = i0;
        ((api.com.google.android.material.timepicker.TimeModel) self).hour = arg1;
        return;
    }

    /** setMinute(I)V */
    public static void setMinute(Object self, int arg1) throws Throwable {
        arg1 = arg1 % 60;
        ((api.com.google.android.material.timepicker.TimeModel) self).minute = arg1;
        return;
    }

    /** setPeriod(I)V */
    public static void setPeriod(Object self, int arg1) throws Throwable {
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.timepicker.TimeModel) self).period;
                    if (arg1 == i0) { block = 7; continue; }
                case 1:
                    ((api.com.google.android.material.timepicker.TimeModel) self).period = arg1;
                    i0 = ((api.com.google.android.material.timepicker.TimeModel) self).hour;
                    i1 = 12;
                    if (i0 >= i1) { block = 4; continue; }
                case 2:
                    i2 = 1;
                    if (arg1 != i2) { block = 4; continue; }
                case 3:
                    i0 = i0 + i1;
                    ((api.com.google.android.material.timepicker.TimeModel) self).hour = i0;
                    block = 7; continue;
                case 4:
                    if (i0 < i1) { block = 7; continue; }
                case 5:
                    if (arg1 != 0) { block = 7; continue; }
                case 6:
                    i0 = i0 - i1;
                    ((api.com.google.android.material.timepicker.TimeModel) self).hour = i0;
                case 7:
                    return;
            }
        }
    }

    /** writeToParcel(Landroid/os/Parcel;I)V */
    public static void writeToParcel(Object self, Object arg1, int arg2) throws Throwable {
        arg2 = ((api.com.google.android.material.timepicker.TimeModel) self).hour;
        ((api.android.os.Parcel) arg1).writeInt(arg2);
        arg2 = ((api.com.google.android.material.timepicker.TimeModel) self).minute;
        ((api.android.os.Parcel) arg1).writeInt(arg2);
        arg2 = ((api.com.google.android.material.timepicker.TimeModel) self).selection;
        ((api.android.os.Parcel) arg1).writeInt(arg2);
        arg2 = ((api.com.google.android.material.timepicker.TimeModel) self).format;
        ((api.android.os.Parcel) arg1).writeInt(arg2);
        return;
    }
}
