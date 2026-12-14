package lowered.com.google.android.material.internal;

/** com.google.android.material.internal.ParcelableSparseBooleanArray$1 */
public final class ParcelableSparseBooleanArray$1 {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** createFromParcel(Landroid/os/Parcel;)Lcom/google/android/material/internal/ParcelableSparseBooleanArray; */
    public static Object createFromParcel(Object self, Object arg1) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i4 = 0, i5 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.os.Parcel) arg1).readInt();
                    o1 = api.com.google.android.material.internal.ParcelableSparseBooleanArray.$allocate();
                    ((api.com.google.android.material.internal.ParcelableSparseBooleanArray) o1).$init(i0);
                    o2 = new int[i0];
                    o3 = new boolean[i0];
                    ((api.android.os.Parcel) arg1).readIntArray(o2);
                    ((api.android.os.Parcel) arg1).readBooleanArray(o3);
                    iA1 = 0;
                    arg1 = null;
                case 1:
                    if (iA1 >= i0) { block = 3; continue; }
                case 2:
                    i4 = ((int[]) o2)[iA1];
                    i5 = ((byte[]) o3)[iA1];
                    ((api.android.util.SparseBooleanArray) o1).put(i4, i5);
                    iA1 = iA1 + 1;
                    block = 1; continue;
                case 3:
                    return o1;
            }
        }
    }

    /** createFromParcel(Landroid/os/Parcel;)Ljava/lang/Object; */
    public static Object createFromParcel$2(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.google.android.material.internal.ParcelableSparseBooleanArray$1) self).createFromParcel(arg1);
        return arg1;
    }

    /** newArray(I)[Lcom/google/android/material/internal/ParcelableSparseBooleanArray; */
    public static Object newArray(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        oA1 = new api.com.google.android.material.internal.ParcelableSparseBooleanArray[arg1];
        return oA1;
    }

    /** newArray(I)[Ljava/lang/Object; */
    public static Object newArray$2(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        oA1 = ((api.com.google.android.material.internal.ParcelableSparseBooleanArray$1) self).newArray(arg1);
        return oA1;
    }
}
