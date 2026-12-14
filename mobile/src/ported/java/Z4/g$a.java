package Z4;

/** NavigationCommand.kt */
public final class g$a {
    public g$a() {}

    public g$a(kotlin.jvm.internal.h item) {
        this();
    }

    public final Z4.g a(android.content.Intent intent) {
        if (intent != null) {
            boolean flag = intent.hasExtra("destination extra");
            if (flag) {
                android.os.Bundle bundle = intent.getExtras();
                if (bundle != null) {
                    int value = ((android.os.BaseBundle) bundle).getInt("destination extra");
                    int[] array = ((android.os.BaseBundle) bundle).getIntArray("intermediate way points");
                    if (array != null) {
                        bundle.remove("destination extra");
                        bundle.remove("intermediate way points");
                        intent.removeExtra("destination extra");
                        intent.removeExtra("intermediate way points");
                        return new Z4.g(value, array, bundle);
                    }
                    int[] array2 = new int[0];
                    bundle.remove("destination extra");
                    bundle.remove("intermediate way points");
                    intent.removeExtra("destination extra");
                    intent.removeExtra("intermediate way points");
                    return new Z4.g(value, array2, bundle);
                }
                return null;
            }
            return null;
        }
        return null;
    }
}
