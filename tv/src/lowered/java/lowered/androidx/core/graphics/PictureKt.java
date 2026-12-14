package lowered.androidx.core.graphics;

/** androidx.core.graphics.PictureKt */
public final class PictureKt {

    /** record(Landroid/graphics/Picture;IILkotlin/jvm/functions/Function1;)Landroid/graphics/Picture; */
    public static Object $record(Object arg1, int arg2, int arg3, Object arg4) throws Throwable {
        Object oA1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    oA1 = ((api.android.graphics.Picture) arg1).beginRecording(arg2, arg3);
                    arg3 = 1;
                case 1:
                    try {
                        ((api.kotlin.jvm.functions.Function1) arg4).invoke(oA1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    api.kotlin.jvm.internal.o.b(arg3);
                    ((api.android.graphics.Picture) arg1).endRecording();
                    api.kotlin.jvm.internal.o.a(arg3);
                    return arg1;
                case 3:
                    oA1 = caughtError;
                    api.kotlin.jvm.internal.o.b(arg3);
                    ((api.android.graphics.Picture) arg1).endRecording();
                    api.kotlin.jvm.internal.o.a(arg3);
                    throw (Throwable) oA1;
            }
        }
    }
}
