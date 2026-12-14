package lowered.com.google.android.material.color;

/** com.google.android.material.color.a */
public final class a {

    /** a(Ljava/lang/String;I)Ljava/io/FileDescriptor; */
    public static Object a(Object arg1, int arg2) throws Throwable {
        arg1 = api.android.system.Os.memfd_create(arg1, arg2);
        return arg1;
    }
}
