package lowered.androidx.navigation;

/** androidx.navigation.ActivityKt */
public final class ActivityKt {

    /** findNavController(Landroid/app/Activity;I)Landroidx/navigation/NavController; */
    public static Object findNavController(Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        o0 = "<this>";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        arg1 = api.androidx.navigation.Navigation.findNavController(arg1, arg2);
        return arg1;
    }
}
