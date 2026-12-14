package lowered.android.support.v4.app;

/** android.support.v4.app.a$b */
public final class a$b {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Ljava/lang/Object; */
    public static Object a(Object arg1, Object arg2) throws Throwable {
        arg1 = api.android.support.v4.app.a$b.c(arg1, arg2);
        return arg1;
    }

    /** b(Landroid/os/Parcel;Landroid/os/Parcelable;I)V */
    public static void b(Object arg1, Object arg2, int arg3) throws Throwable {
        api.android.support.v4.app.a$b.d(arg1, arg2, arg3);
        return;
    }

    /** c(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Ljava/lang/Object; */
    public static Object c(Object arg1, Object arg2) throws Throwable {
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.os.Parcel) arg1).readInt();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.android.os.Parcelable$Creator) arg2).createFromParcel(arg1);
                    return arg1;
                case 2:
                    iA0 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** d(Landroid/os/Parcel;Landroid/os/Parcelable;I)V */
    public static void d(Object arg1, Object arg2, int arg3) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 == null) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    ((api.android.os.Parcel) arg1).writeInt(i0);
                    ((api.android.os.Parcelable) arg2).writeToParcel(arg1, arg3);
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    arg2 = null;
                    ((api.android.os.Parcel) arg1).writeInt(iA1);
                case 3:
                    return;
            }
        }
    }
}
