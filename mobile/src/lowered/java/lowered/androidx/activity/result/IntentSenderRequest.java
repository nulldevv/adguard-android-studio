package lowered.androidx.activity.result;

/** IntentSenderRequest.kt (androidx.activity.result.IntentSenderRequest) */
public final class IntentSenderRequest {
    /** Landroid/os/Parcelable$Creator; */
    public static Object CREATOR;
    /** Landroidx/activity/result/IntentSenderRequest$Companion; */
    public static Object Companion;
    /** Landroid/content/Intent; */
    public Object fillInIntent;
    public int flagsMask;
    public int flagsValues;
    /** Landroid/content/IntentSender; */
    public Object intentSender;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.androidx.activity.result.IntentSenderRequest$Companion.$allocate();
        i1 = 0;
        o1 = null;
        ((api.androidx.activity.result.IntentSenderRequest$Companion) o0).$init(o1);
        api.androidx.activity.result.IntentSenderRequest.Companion = o0;
        o0 = api.androidx.activity.result.IntentSenderRequest$Companion$CREATOR$1.$allocate();
        ((api.androidx.activity.result.IntentSenderRequest$Companion$CREATOR$1) o0).$init();
        api.androidx.activity.result.IntentSenderRequest.CREATOR = o0;
        return;
    }

    /** <init>(Landroid/content/IntentSender;Landroid/content/Intent;II)V */
    public static void initialize(Object self, Object intentSender, Object fillInIntent, int flagsMask, int flagsValues) throws Throwable {
        Object o0 = null;
        o0 = "intentSender";
        api.kotlin.jvm.internal.Intrinsics.g(intentSender, o0);
        ((api.java.lang.Object) self).$init();
        ((api.androidx.activity.result.IntentSenderRequest) self).intentSender = intentSender;
        ((api.androidx.activity.result.IntentSenderRequest) self).fillInIntent = fillInIntent;
        ((api.androidx.activity.result.IntentSenderRequest) self).flagsMask = flagsMask;
        ((api.androidx.activity.result.IntentSenderRequest) self).flagsValues = flagsValues;
        return;
    }

    /** <init>(Landroid/content/IntentSender;Landroid/content/Intent;IIILkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, int arg3, int arg4, int arg5, Object arg6) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA2 = 0, iA6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA6 = arg5 & 2;
                    if (iA6 == 0) { block = 2; continue; }
                case 1:
                    iA2 = 0;
                    arg2 = null;
                case 2:
                    iA6 = arg5 & 4;
                    i0 = 0;
                    o0 = null;
                    if (iA6 == 0) { block = 4; continue; }
                case 3:
                    arg3 = i0;
                case 4:
                    arg5 = arg5 & 8;
                    if (arg5 == 0) { block = 6; continue; }
                case 5:
                    arg4 = i0;
                case 6:
                    ((api.androidx.activity.result.IntentSenderRequest) self).$init(arg1, arg2, arg3, arg4);
                    return;
            }
        }
    }

    /** <init>(Landroid/os/Parcel;)V */
    public static void initialize$3(Object self, Object parcel) throws Throwable {
        Object o0 = null, o1 = null;
        int i2 = 0, iA1 = 0;
        o0 = "parcel";
        api.kotlin.jvm.internal.Intrinsics.g(parcel, o0);
        o0 = api.android.content.IntentSender.class;
        o0 = ((api.java.lang.Class) o0).getClassLoader();
        o0 = ((api.android.os.Parcel) parcel).readParcelable(o0);
        api.kotlin.jvm.internal.Intrinsics.d(o0);
        o0 = bridge.Runtime.cast(o0, api.android.content.IntentSender.class);
        o1 = api.android.content.Intent.class;
        o1 = ((api.java.lang.Class) o1).getClassLoader();
        o1 = ((api.android.os.Parcel) parcel).readParcelable(o1);
        o1 = bridge.Runtime.cast(o1, api.android.content.Intent.class);
        i2 = ((api.android.os.Parcel) parcel).readInt();
        iA1 = ((api.android.os.Parcel) parcel).readInt();
        ((api.androidx.activity.result.IntentSenderRequest) self).$init(o0, o1, i2, iA1);
        return;
    }

    /** describeContents()I */
    public static int describeContents(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }

    /** getFillInIntent()Landroid/content/Intent; */
    public static Object getFillInIntent(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.activity.result.IntentSenderRequest) self).fillInIntent;
        return o0;
    }

    /** getFlagsMask()I */
    public static int getFlagsMask(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.activity.result.IntentSenderRequest) self).flagsMask;
        return i0;
    }

    /** getFlagsValues()I */
    public static int getFlagsValues(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.activity.result.IntentSenderRequest) self).flagsValues;
        return i0;
    }

    /** getIntentSender()Landroid/content/IntentSender; */
    public static Object getIntentSender(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.activity.result.IntentSenderRequest) self).intentSender;
        return o0;
    }

    /** writeToParcel(Landroid/os/Parcel;I)V */
    public static void writeToParcel(Object self, Object dest, int flags) throws Throwable {
        Object o0 = null;
        o0 = "dest";
        api.kotlin.jvm.internal.Intrinsics.g(dest, o0);
        o0 = ((api.androidx.activity.result.IntentSenderRequest) self).intentSender;
        ((api.android.os.Parcel) dest).writeParcelable(o0, flags);
        o0 = ((api.androidx.activity.result.IntentSenderRequest) self).fillInIntent;
        ((api.android.os.Parcel) dest).writeParcelable(o0, flags);
        flags = ((api.androidx.activity.result.IntentSenderRequest) self).flagsMask;
        ((api.android.os.Parcel) dest).writeInt(flags);
        flags = ((api.androidx.activity.result.IntentSenderRequest) self).flagsValues;
        ((api.android.os.Parcel) dest).writeInt(flags);
        return;
    }
}
