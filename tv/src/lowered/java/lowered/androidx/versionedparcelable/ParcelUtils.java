package lowered.androidx.versionedparcelable;

/** ParcelUtils.java (androidx.versionedparcelable.ParcelUtils) */
public final class ParcelUtils {
    public static final String INNER_BUNDLE_KEY = "a";

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** fromInputStream(Ljava/io/InputStream;)Landroidx/versionedparcelable/VersionedParcelable; */
    public static Object fromInputStream(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.androidx.versionedparcelable.VersionedParcelStream.$allocate();
        i1 = 0;
        o1 = null;
        ((api.androidx.versionedparcelable.VersionedParcelStream) o0).$init(arg1, o1);
        arg1 = ((api.androidx.versionedparcelable.VersionedParcel) o0).readVersionedParcelable();
        return arg1;
    }

    /** fromParcelable(Landroid/os/Parcelable;)Landroidx/versionedparcelable/VersionedParcelable; */
    public static Object fromParcelable(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.androidx.versionedparcelable.ParcelImpl ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.versionedparcelable.ParcelImpl.class);
                    arg1 = ((api.androidx.versionedparcelable.ParcelImpl) arg1).getVersionedParcel();
                    return arg1;
                case 2:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = "Invalid parcel";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** getVersionedParcelable(Landroid/os/Bundle;Ljava/lang/String;)Landroidx/versionedparcelable/VersionedParcelable; */
    public static Object getVersionedParcelable(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                case 1:
                    try {
                        arg1 = ((api.android.os.Bundle) arg1).getParcelable(arg2);
                        arg1 = bridge.Runtime.cast(arg1, api.android.os.Bundle.class);
                        if (arg1 != null) { block = 3; continue; }
                    } catch (caught.api.java.lang.RuntimeException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 2:
                    try {
                        return o0;
                    } catch (caught.api.java.lang.RuntimeException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 3:
                    try {
                        arg2 = api.androidx.versionedparcelable.ParcelUtils.class;
                        arg2 = ((api.java.lang.Class) arg2).getClassLoader();
                        ((api.android.os.Bundle) arg1).setClassLoader(arg2);
                        arg2 = "a";
                        arg1 = ((api.android.os.Bundle) arg1).getParcelable(arg2);
                        arg1 = api.androidx.versionedparcelable.ParcelUtils.fromParcelable(arg1);
                    } catch (caught.api.java.lang.RuntimeException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    return arg1;
                case 5:
                    return o0;
            }
        }
    }

    /** getVersionedParcelableList(Landroid/os/Bundle;Ljava/lang/String;)Ljava/util/List; */
    public static Object getVersionedParcelableList(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA0 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                case 1:
                    try {
                        arg1 = ((api.android.os.Bundle) arg1).getParcelable(arg2);
                        arg1 = bridge.Runtime.cast(arg1, api.android.os.Bundle.class);
                        arg2 = api.androidx.versionedparcelable.ParcelUtils.class;
                        arg2 = ((api.java.lang.Class) arg2).getClassLoader();
                        ((api.android.os.Bundle) arg1).setClassLoader(arg2);
                        arg2 = "a";
                        arg1 = ((api.android.os.Bundle) arg1).getParcelableArrayList(arg2);
                        arg1 = ((api.java.util.ArrayList) arg1).iterator();
                    } catch (caught.api.java.lang.RuntimeException error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 2:
                    try {
                        iA1 = ((api.java.util.Iterator) arg1).hasNext();
                        if (iA1 == 0) { block = 5; continue; }
                    } catch (caught.api.java.lang.RuntimeException error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 3:
                    try {
                        arg2 = ((api.java.util.Iterator) arg1).next();
                        arg2 = bridge.Runtime.cast(arg2, api.android.os.Parcelable.class);
                        arg2 = api.androidx.versionedparcelable.ParcelUtils.fromParcelable(arg2);
                        ((api.java.util.List) o0).add(arg2);
                    } catch (caught.api.java.lang.RuntimeException error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 4:
                    block = 2; continue;
                case 5:
                    return o0;
                case 6:
                    iA0 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** putVersionedParcelable(Landroid/os/Bundle;Ljava/lang/String;Landroidx/versionedparcelable/VersionedParcelable;)V */
    public static void putVersionedParcelable(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg3 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = api.android.os.Bundle.$allocate();
                    ((api.android.os.Bundle) o0).$init();
                    o1 = "a";
                    arg3 = api.androidx.versionedparcelable.ParcelUtils.toParcelable(arg3);
                    ((api.android.os.Bundle) o0).putParcelable(o1, arg3);
                    ((api.android.os.Bundle) arg1).putParcelable(arg2, o0);
                    return;
            }
        }
    }

    /** putVersionedParcelableList(Landroid/os/Bundle;Ljava/lang/String;Ljava/util/List;)V */
    public static void putVersionedParcelableList(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.android.os.Bundle.$allocate();
                    ((api.android.os.Bundle) o0).$init();
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    arg3 = ((api.java.util.List) arg3).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) arg3).hasNext();
                    if (i2 == 0) { block = 3; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) arg3).next();
                    o2 = bridge.Runtime.cast(o2, api.androidx.versionedparcelable.VersionedParcelable.class);
                    o2 = api.androidx.versionedparcelable.ParcelUtils.toParcelable(o2);
                    ((api.java.util.ArrayList) o1).add(o2);
                    block = 1; continue;
                case 3:
                    arg3 = "a";
                    ((api.android.os.Bundle) o0).putParcelableArrayList(arg3, o1);
                    ((api.android.os.Bundle) arg1).putParcelable(arg2, o0);
                    return;
            }
        }
    }

    /** toOutputStream(Landroidx/versionedparcelable/VersionedParcelable;Ljava/io/OutputStream;)V */
    public static void toOutputStream(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.androidx.versionedparcelable.VersionedParcelStream.$allocate();
        i1 = 0;
        o1 = null;
        ((api.androidx.versionedparcelable.VersionedParcelStream) o0).$init(o1, arg2);
        ((api.androidx.versionedparcelable.VersionedParcel) o0).writeVersionedParcelable(arg1);
        ((api.androidx.versionedparcelable.VersionedParcelStream) o0).closeField();
        return;
    }

    /** toParcelable(Landroidx/versionedparcelable/VersionedParcelable;)Landroid/os/Parcelable; */
    public static Object toParcelable(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.versionedparcelable.ParcelImpl.$allocate();
        ((api.androidx.versionedparcelable.ParcelImpl) o0).$init(arg1);
        return o0;
    }
}
