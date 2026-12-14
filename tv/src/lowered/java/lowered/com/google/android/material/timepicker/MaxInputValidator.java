package lowered.com.google.android.material.timepicker;

/** com.google.android.material.timepicker.MaxInputValidator */
public final class MaxInputValidator {
    public int max;

    /** <init>(I)V */
    public static void initialize(Object self, int arg1) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.com.google.android.material.timepicker.MaxInputValidator) self).max = arg1;
        return;
    }

    /** filter(Ljava/lang/CharSequence;IILandroid/text/Spanned;II)Ljava/lang/CharSequence; */
    public static Object filter(Object self, Object arg1, int arg2, int arg3, Object arg4, int arg5, int arg6) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o0).$init(arg4);
                        arg1 = ((api.java.lang.CharSequence) arg1).subSequence(arg2, arg3);
                        arg1 = ((api.java.lang.CharSequence) arg1).$toString();
                        ((api.java.lang.StringBuilder) o0).replace(arg5, arg6, arg1);
                        arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                        iA1 = api.java.lang.Integer.parseInt(arg1);
                        arg2 = ((api.com.google.android.material.timepicker.MaxInputValidator) self).max;
                    } catch (caught.api.java.lang.NumberFormatException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 1:
                    if (iA1 > arg2) { block = 3; continue; }
                case 2:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
                case 3:
                    arg1 = "";
                    return arg1;
            }
        }
    }

    /** getMax()I */
    public static int getMax(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.timepicker.MaxInputValidator) self).max;
        return i0;
    }

    /** setMax(I)V */
    public static void setMax(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.timepicker.MaxInputValidator) self).max = arg1;
        return;
    }
}
