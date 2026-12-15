package lowered.androidx.appcompat.app;

/** AlertController.java (androidx.appcompat.app.AlertController$1) */
public final class AlertController$1 {
    /** Landroidx/appcompat/app/AlertController; */
    public Object this$0;

    /** <init>(Landroidx/appcompat/app/AlertController;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.androidx.appcompat.app.AlertController$1) self).this$0 = arg1;
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** onClick(Landroid/view/View;)V */
    public static void onClick(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.app.AlertController$1) self).this$0;
                    o1 = ((api.androidx.appcompat.app.AlertController) o0).mButtonPositive;
                    if (arg1 != o1) { block = 3; continue; }
                case 1:
                    o1 = ((api.androidx.appcompat.app.AlertController) o0).mButtonPositiveMessage;
                    if (o1 == null) { block = 3; continue; }
                case 2:
                    arg1 = api.android.os.Message.obtain(o1);
                    block = 10; continue;
                case 3:
                    o1 = ((api.androidx.appcompat.app.AlertController) o0).mButtonNegative;
                    if (arg1 != o1) { block = 6; continue; }
                case 4:
                    o1 = ((api.androidx.appcompat.app.AlertController) o0).mButtonNegativeMessage;
                    if (o1 == null) { block = 6; continue; }
                case 5:
                    arg1 = api.android.os.Message.obtain(o1);
                    block = 10; continue;
                case 6:
                    o1 = ((api.androidx.appcompat.app.AlertController) o0).mButtonNeutral;
                    if (arg1 != o1) { block = 9; continue; }
                case 7:
                    arg1 = ((api.androidx.appcompat.app.AlertController) o0).mButtonNeutralMessage;
                    if (arg1 == null) { block = 9; continue; }
                case 8:
                    arg1 = api.android.os.Message.obtain(arg1);
                    block = 10; continue;
                case 9:
                    iA1 = 0;
                    arg1 = null;
                case 10:
                    if (arg1 == null) { block = 12; continue; }
                case 11:
                    ((api.android.os.Message) arg1).sendToTarget();
                case 12:
                    arg1 = ((api.androidx.appcompat.app.AlertController$1) self).this$0;
                    o0 = ((api.androidx.appcompat.app.AlertController) arg1).mHandler;
                    i1 = 1;
                    arg1 = ((api.androidx.appcompat.app.AlertController) arg1).mDialog;
                    arg1 = ((api.android.os.Handler) o0).obtainMessage(i1, arg1);
                    ((api.android.os.Message) arg1).sendToTarget();
                    return;
            }
        }
    }
}
