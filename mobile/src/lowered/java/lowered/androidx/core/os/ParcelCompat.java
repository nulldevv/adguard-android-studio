package lowered.androidx.core.os;

/** ParcelCompat.java (androidx.core.os.ParcelCompat) */
public final class ParcelCompat {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** readArray(Landroid/os/Parcel;Ljava/lang/ClassLoader;Ljava/lang/Class;)[Ljava/lang/Object; */
    public static Object readArray(Object arg1, Object arg2, Object arg3) throws Throwable {
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = 34;
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    arg1 = api.androidx.core.os.ParcelCompat$Api33Impl.readArray(arg1, arg2, arg3);
                    return arg1;
                case 2:
                    arg1 = ((api.android.os.Parcel) arg1).readArray(arg2);
                    return arg1;
            }
        }
    }

    /** readArrayList(Landroid/os/Parcel;Ljava/lang/ClassLoader;Ljava/lang/Class;)Ljava/util/ArrayList; */
    public static Object readArrayList(Object arg1, Object arg2, Object arg3) throws Throwable {
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = 34;
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    arg1 = api.androidx.core.os.ParcelCompat$Api33Impl.readArrayList(arg1, arg2, arg3);
                    return arg1;
                case 2:
                    arg1 = ((api.android.os.Parcel) arg1).readArrayList(arg2);
                    return arg1;
            }
        }
    }

    /** readBoolean(Landroid/os/Parcel;)Z */
    public static int readBoolean(Object arg1) throws Throwable {
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA0 = ((api.android.os.Parcel) arg1).readInt();
                    if (iA0 == 0) { block = 2; continue; }
                case 1:
                    iA0 = 1;
                    block = 3; continue;
                case 2:
                    iA0 = 0;
                    arg1 = null;
                case 3:
                    return iA0;
            }
        }
    }

    /** readHashMap(Landroid/os/Parcel;Ljava/lang/ClassLoader;Ljava/lang/Class;Ljava/lang/Class;)Ljava/util/HashMap; */
    public static Object readHashMap(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = 34;
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    arg1 = api.androidx.core.os.ParcelCompat$Api33Impl.readHashMap(arg1, arg2, arg3, arg4);
                    return arg1;
                case 2:
                    arg1 = ((api.android.os.Parcel) arg1).readHashMap(arg2);
                    return arg1;
            }
        }
    }

    /** readList(Landroid/os/Parcel;Ljava/util/List;Ljava/lang/ClassLoader;Ljava/lang/Class;)V */
    public static void readList(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = 34;
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    api.androidx.core.os.ParcelCompat$Api33Impl.readList(arg1, arg2, arg3, arg4);
                    block = 3; continue;
                case 2:
                    ((api.android.os.Parcel) arg1).readList(arg2, arg3);
                case 3:
                    return;
            }
        }
    }

    /** readMap(Landroid/os/Parcel;Ljava/util/Map;Ljava/lang/ClassLoader;Ljava/lang/Class;Ljava/lang/Class;)V */
    public static void readMap(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = 34;
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    api.androidx.core.os.ParcelCompat$Api33Impl.readMap(arg1, arg2, arg3, arg4, arg5);
                    block = 3; continue;
                case 2:
                    ((api.android.os.Parcel) arg1).readMap(arg2, arg3);
                case 3:
                    return;
            }
        }
    }

    /** readParcelable(Landroid/os/Parcel;Ljava/lang/ClassLoader;Ljava/lang/Class;)Landroid/os/Parcelable; */
    public static Object readParcelable(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = 34;
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    arg1 = api.androidx.core.os.ParcelCompat$Api33Impl.readParcelable(arg1, arg2, arg3);
                    return arg1;
                case 2:
                    arg1 = ((api.android.os.Parcel) arg1).readParcelable(arg2);
                    if (arg1 == null) { block = 6; continue; }
                case 3:
                    iA1 = ((api.java.lang.Class) arg3).isInstance(arg1);
                    if (iA1 == 0) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    arg2 = api.android.os.BadParcelableException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Parcelable ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    arg1 = ((api.java.lang.Object) arg1).$getClass();
                    ((api.java.lang.StringBuilder) o0).append$2(arg1);
                    arg1 = " is not a subclass of required class ";
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = ((api.java.lang.Class) arg3).getName();
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = " provided in the parameter";
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.android.os.BadParcelableException) arg2).$init(arg1);
                    throw (Throwable) arg2;
                case 6:
                    return arg1;
            }
        }
    }

    /** readParcelableArray(Landroid/os/Parcel;Ljava/lang/ClassLoader;Ljava/lang/Class;)[Ljava/lang/Object; */
    public static Object readParcelableArray(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = 34;
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    arg1 = api.androidx.core.os.ParcelCompat$Api33Impl.readParcelableArray(arg1, arg2, arg3);
                    return arg1;
                case 2:
                    arg1 = ((api.android.os.Parcel) arg1).readParcelableArray(arg2);
                    arg2 = api.android.os.Parcelable.class;
                    iA1 = ((api.java.lang.Class) arg3).isAssignableFrom(arg2);
                    if (iA1 == 0) { block = 4; continue; }
                case 3:
                    return arg1;
                case 4:
                    iA1 = java.lang.reflect.Array.getLength(arg1);
                    arg2 = api.java.lang.reflect.Array.newInstance(arg3, iA1);
                    arg2 = bridge.Runtime.cast(arg2, api.java.lang.Object[].class);
                    i0 = 0;
                    o0 = null;
                case 5:
                    i1 = java.lang.reflect.Array.getLength(arg1);
                    if (i0 >= i1) { block = 9; continue; }
                case 6:
                    try {
                        o1 = ((Object[]) arg1)[i0];
                        o1 = ((api.java.lang.Class) arg3).cast(o1);
                        ((Object[]) arg2)[i0] = o1;
                    } catch (caught.api.java.lang.ClassCastException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 7:
                    i0 = i0 + 1;
                    block = 5; continue;
                case 8:
                    arg1 = api.android.os.BadParcelableException.$allocate();
                    arg2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg2).$init();
                    o1 = "Parcelable at index ";
                    ((api.java.lang.StringBuilder) arg2).append(o1);
                    ((api.java.lang.StringBuilder) arg2).append(i0);
                    o0 = " is not a subclass of required class ";
                    ((api.java.lang.StringBuilder) arg2).append(o0);
                    arg3 = ((api.java.lang.Class) arg3).getName();
                    ((api.java.lang.StringBuilder) arg2).append(arg3);
                    arg3 = " provided in the parameter";
                    ((api.java.lang.StringBuilder) arg2).append(arg3);
                    arg2 = ((api.java.lang.StringBuilder) arg2).$toString();
                    ((api.android.os.BadParcelableException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 9:
                    return arg2;
            }
        }
    }

    /** readParcelableArrayTyped(Landroid/os/Parcel;Ljava/lang/ClassLoader;Ljava/lang/Class;)[Landroid/os/Parcelable; */
    public static Object readParcelableArrayTyped(Object arg1, Object arg2, Object arg3) throws Throwable {
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = 34;
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    arg1 = api.androidx.core.os.ParcelCompat$Api33Impl.readParcelableArray(arg1, arg2, arg3);
                    arg1 = bridge.Runtime.cast(arg1, api.android.os.Parcelable[].class);
                    return arg1;
                case 2:
                    arg1 = ((api.android.os.Parcel) arg1).readParcelableArray(arg2);
                    return arg1;
            }
        }
    }

    /** readParcelableCreator(Landroid/os/Parcel;Ljava/lang/ClassLoader;Ljava/lang/Class;)Landroid/os/Parcelable$Creator; */
    public static Object readParcelableCreator(Object arg1, Object arg2, Object arg3) throws Throwable {
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = 34;
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    arg1 = api.androidx.core.os.ParcelCompat$Api33Impl.readParcelableCreator(arg1, arg2, arg3);
                    return arg1;
                case 2:
                    arg1 = api.androidx.core.os.ParcelCompat$Api30Impl.readParcelableCreator(arg1, arg2);
                    return arg1;
            }
        }
    }

    /** readParcelableList(Landroid/os/Parcel;Ljava/util/List;Ljava/lang/ClassLoader;Ljava/lang/Class;)Ljava/util/List; */
    public static Object readParcelableList(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = 34;
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    arg1 = api.androidx.core.os.ParcelCompat$Api33Impl.readParcelableList(arg1, arg2, arg3, arg4);
                    return arg1;
                case 2:
                    arg1 = api.androidx.core.os.ParcelCompat$Api29Impl.readParcelableList(arg1, arg2, arg3);
                    return arg1;
            }
        }
    }

    /** readSerializable(Landroid/os/Parcel;Ljava/lang/ClassLoader;Ljava/lang/Class;)Ljava/io/Serializable; */
    public static Object readSerializable(Object arg1, Object arg2, Object arg3) throws Throwable {
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = 33;
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    arg1 = api.androidx.core.os.ParcelCompat$Api33Impl.readSerializable(arg1, arg2, arg3);
                    return arg1;
                case 2:
                    arg1 = ((api.android.os.Parcel) arg1).readSerializable();
                    return arg1;
            }
        }
    }

    /** readSparseArray(Landroid/os/Parcel;Ljava/lang/ClassLoader;Ljava/lang/Class;)Landroid/util/SparseArray; */
    public static Object readSparseArray(Object arg1, Object arg2, Object arg3) throws Throwable {
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = 34;
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    arg1 = api.androidx.core.os.ParcelCompat$Api33Impl.readSparseArray(arg1, arg2, arg3);
                    return arg1;
                case 2:
                    arg1 = ((api.android.os.Parcel) arg1).readSparseArray(arg2);
                    return arg1;
            }
        }
    }

    /** writeBoolean(Landroid/os/Parcel;Z)V */
    public static void writeBoolean(Object arg1, int arg2) throws Throwable {
        ((api.android.os.Parcel) arg1).writeInt(arg2);
        return;
    }
}
