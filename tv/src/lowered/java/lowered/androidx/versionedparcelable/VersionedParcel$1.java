package lowered.androidx.versionedparcelable;

/** androidx.versionedparcelable.VersionedParcel$1 */
public final class VersionedParcel$1 {
    /** Landroidx/versionedparcelable/VersionedParcel; */
    public Object this$0;

    /** <init>(Landroidx/versionedparcelable/VersionedParcel;Ljava/io/InputStream;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.androidx.versionedparcelable.VersionedParcel$1) self).this$0 = arg1;
        ((api.java.io.ObjectInputStream) self).$init(arg2);
        return;
    }

    /** resolveClass(Ljava/io/ObjectStreamClass;)Ljava/lang/Class; */
    public static Object resolveClass(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.java.io.ObjectStreamClass) arg1).getName();
                    o1 = ((api.java.lang.Object) self).$getClass();
                    o1 = ((api.java.lang.Class) o1).getClassLoader();
                    i2 = 0;
                    o2 = null;
                    o0 = api.java.lang.Class.forName(o0, i2, o1);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    arg1 = ((api.java.io.ObjectInputStream) self).$parent$resolveClass(arg1);
                    return arg1;
            }
        }
    }
}
