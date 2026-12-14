package lowered.com.google.android.material.internal;

/** com.google.android.material.internal.ParcelableSparseBooleanArray */
public final class ParcelableSparseBooleanArray {
    /** Landroid/os/Parcelable$Creator; */
    public static Object CREATOR;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.com.google.android.material.internal.ParcelableSparseBooleanArray$1.$allocate();
        ((api.com.google.android.material.internal.ParcelableSparseBooleanArray$1) o0).$init();
        api.com.google.android.material.internal.ParcelableSparseBooleanArray.CREATOR = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.android.util.SparseBooleanArray) self).$init();
        return;
    }

    /** <init>(I)V */
    public static void initialize$2(Object self, int arg1) throws Throwable {
        ((api.android.util.SparseBooleanArray) self).$init(arg1);
        return;
    }

    /** <init>(Landroid/util/SparseBooleanArray;)V */
    public static void initialize$3(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.util.SparseBooleanArray) arg1).size();
                    ((api.android.util.SparseBooleanArray) self).$init(i0);
                    i0 = 0;
                    o0 = null;
                case 1:
                    i1 = ((api.android.util.SparseBooleanArray) arg1).size();
                    if (i0 >= i1) { block = 3; continue; }
                case 2:
                    i1 = ((api.android.util.SparseBooleanArray) arg1).keyAt(i0);
                    i2 = ((api.android.util.SparseBooleanArray) arg1).valueAt(i0);
                    ((api.android.util.SparseBooleanArray) self).put(i1, i2);
                    i0 = i0 + 1;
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
        Object o0 = null, o1 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = ((api.android.util.SparseBooleanArray) self).size();
                    oA2 = new int[arg2];
                    i0 = ((api.android.util.SparseBooleanArray) self).size();
                    o0 = new boolean[i0];
                    i1 = 0;
                    o1 = null;
                case 1:
                    i2 = ((api.android.util.SparseBooleanArray) self).size();
                    if (i1 >= i2) { block = 3; continue; }
                case 2:
                    i2 = ((api.android.util.SparseBooleanArray) self).keyAt(i1);
                    ((int[]) oA2)[i1] = i2;
                    i2 = ((api.android.util.SparseBooleanArray) self).valueAt(i1);
                    ((byte[]) o0)[i1] = (byte) i2;
                    i1 = i1 + 1;
                    block = 1; continue;
                case 3:
                    i1 = ((api.android.util.SparseBooleanArray) self).size();
                    ((api.android.os.Parcel) arg1).writeInt(i1);
                    ((api.android.os.Parcel) arg1).writeIntArray(oA2);
                    ((api.android.os.Parcel) arg1).writeBooleanArray(o0);
                    return;
            }
        }
    }
}
