package lowered.com.google.android.material.internal;

/** ParcelableSparseArray.java (com.google.android.material.internal.ParcelableSparseArray) */
public final class ParcelableSparseArray {
    /** Landroid/os/Parcelable$Creator; */
    public static Object CREATOR;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.com.google.android.material.internal.ParcelableSparseArray$1.$allocate();
        ((api.com.google.android.material.internal.ParcelableSparseArray$1) o0).$init();
        api.com.google.android.material.internal.ParcelableSparseArray.CREATOR = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.android.util.SparseArray) self).$init();
        return;
    }

    /** <init>(Landroid/os/Parcel;Ljava/lang/ClassLoader;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o1 = null, o3 = null;
        int i0 = 0, i2 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.util.SparseArray) self).$init();
                    i0 = ((api.android.os.Parcel) arg1).readInt();
                    o1 = new int[i0];
                    ((api.android.os.Parcel) arg1).readIntArray(o1);
                    arg1 = ((api.android.os.Parcel) arg1).readParcelableArray(arg2);
                    iA2 = 0;
                    arg2 = null;
                case 1:
                    if (iA2 >= i0) { block = 3; continue; }
                case 2:
                    i2 = ((int[]) o1)[iA2];
                    o3 = ((Object[]) arg1)[iA2];
                    ((api.android.util.SparseArray) self).put(i2, o3);
                    iA2 = iA2 + 1;
                    block = 1; continue;
                case 3:
                    return;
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

    /** writeToParcel(Landroid/os/Parcel;I)V */
    public static void writeToParcel(Object self, Object arg1, int arg2) throws Throwable {
        Object o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.util.SparseArray) self).size();
                    o1 = new int[i0];
                    o2 = new api.android.os.Parcelable[i0];
                    i3 = 0;
                    o3 = null;
                case 1:
                    if (i3 >= i0) { block = 3; continue; }
                case 2:
                    i4 = ((api.android.util.SparseArray) self).keyAt(i3);
                    ((int[]) o1)[i3] = i4;
                    o4 = ((api.android.util.SparseArray) self).valueAt(i3);
                    o4 = bridge.Runtime.cast(o4, api.android.os.Parcelable.class);
                    ((Object[]) o2)[i3] = o4;
                    i3 = i3 + 1;
                    block = 1; continue;
                case 3:
                    ((api.android.os.Parcel) arg1).writeInt(i0);
                    ((api.android.os.Parcel) arg1).writeIntArray(o1);
                    ((api.android.os.Parcel) arg1).writeParcelableArray(o2, arg2);
                    return;
            }
        }
    }
}
