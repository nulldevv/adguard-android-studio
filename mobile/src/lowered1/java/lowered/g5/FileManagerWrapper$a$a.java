package lowered.g5;

/** FileManagerWrapper.kt (g5.b$a$a) */
public final class FileManagerWrapper$a$a {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** <init>(Lkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.g5.FileManagerWrapper$a$a) self).$init();
        return;
    }

    /** a(I)Lg5/b$a; */
    public static Object a(Object self, int requestCode) throws Throwable {
        Object o0 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.g5.FileManagerWrapper$a.values();
                    i1 = java.lang.reflect.Array.getLength(o0);
                    i2 = 0;
                    o2 = null;
                case 1:
                    if (i2 >= i1) { block = 5; continue; }
                case 2:
                    o3 = ((Object[]) o0)[i2];
                    i4 = ((api.g5.FileManagerWrapper$a) o3).getRequestCode$common_release();
                    if (i4 != requestCode) { block = 4; continue; }
                case 3:
                    block = 6; continue;
                case 4:
                    i2 = i2 + 1;
                    block = 1; continue;
                case 5:
                    i3 = 0;
                    o3 = null;
                case 6:
                    return o3;
            }
        }
    }
}
