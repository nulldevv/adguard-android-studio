package lowered.com.squareup.wire;

/** AndroidMessage.kt (com.squareup.wire.AndroidMessage) */
public final class AndroidMessage {
    /** Lcom/squareup/wire/AndroidMessage$a; */
    public static Object e;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.com.squareup.wire.AndroidMessage$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.squareup.wire.AndroidMessage$a) o0).$init(o1);
        api.com.squareup.wire.AndroidMessage.e = o0;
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

    /** writeToParcel(Landroid/os/Parcel;I)V */
    public static void writeToParcel(Object self, Object dest, int flags) throws Throwable {
        Object oA2 = null;
        oA2 = "dest";
        api.kotlin.jvm.internal.Intrinsics.f(dest, oA2);
        oA2 = ((api.com.squareup.wire.Message) self).encode();
        ((api.android.os.Parcel) dest).writeByteArray(oA2);
        return;
    }
}
