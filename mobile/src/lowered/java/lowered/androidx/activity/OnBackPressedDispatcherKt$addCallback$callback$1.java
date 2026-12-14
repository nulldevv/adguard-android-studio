package lowered.androidx.activity;

/** androidx.activity.OnBackPressedDispatcherKt$addCallback$callback$1 */
public final class OnBackPressedDispatcherKt$addCallback$callback$1 {
    /** Lkotlin/jvm/functions/Function1; */
    public Object $onBackPressed;

    /** <init>(ZLkotlin/jvm/functions/Function1;)V */
    public static void initialize(Object self, int arg1, Object arg2) throws Throwable {
        ((api.androidx.activity.OnBackPressedDispatcherKt$addCallback$callback$1) self).$onBackPressed = arg2;
        ((api.androidx.activity.OnBackPressedCallback) self).$init(arg1);
        return;
    }

    /** handleOnBackPressed()V */
    public static void handleOnBackPressed(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.activity.OnBackPressedDispatcherKt$addCallback$callback$1) self).$onBackPressed;
        ((api.kotlin.jvm.functions.Function1) o0).invoke(self);
        return;
    }
}
