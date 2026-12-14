package androidx.navigation;

/** NavOptions.kt */
public final class NavOptions$Builder {
    private int enterAnim;
    private int exitAnim;
    private int popEnterAnim;
    private int popExitAnim;
    private int popUpToId;
    private boolean popUpToInclusive;
    private String popUpToRoute;
    private boolean popUpToSaveState;
    private boolean restoreState;
    private boolean singleTop;

    public NavOptions$Builder() {
        this.popUpToId = -1;
        this.enterAnim = -1;
        this.exitAnim = -1;
        this.popEnterAnim = -1;
        this.popExitAnim = -1;
    }

    public static androidx.navigation.NavOptions$Builder setPopUpTo$default(androidx.navigation.NavOptions$Builder builder, int value, boolean flag, boolean flag2, int value2, Object object) {
        int value3 = (value2 & 4);
        if (value3 == 0) {
            return builder.setPopUpTo(value, flag, flag2);
        }
        return builder.setPopUpTo(value, flag, false);
    }

    public static androidx.navigation.NavOptions$Builder setPopUpTo$default(androidx.navigation.NavOptions$Builder builder, String text, boolean flag, boolean flag2, int value, Object object) {
        int value2 = (value & 4);
        if (value2 == 0) {
            return builder.setPopUpTo(text, flag, flag2);
        }
        return builder.setPopUpTo(text, flag, false);
    }

    public final androidx.navigation.NavOptions build() {
        String text = this.popUpToRoute;
        if (text == null) {
            boolean flag = this.singleTop;
            boolean flag2 = this.restoreState;
            int value = this.popUpToId;
            boolean flag3 = this.popUpToInclusive;
            boolean flag4 = this.popUpToSaveState;
            int value2 = this.enterAnim;
            int value3 = this.exitAnim;
            int value4 = this.popEnterAnim;
            int value5 = this.popExitAnim;
            androidx.navigation.NavOptions navOptions = new androidx.navigation.NavOptions(flag, flag2, value, flag3, flag4, value2, value3, value4, value5);
            return navOptions;
        }
        boolean flag5 = this.singleTop;
        boolean flag6 = this.restoreState;
        boolean flag7 = this.popUpToInclusive;
        boolean flag8 = this.popUpToSaveState;
        int value6 = this.enterAnim;
        int value7 = this.exitAnim;
        int value8 = this.popEnterAnim;
        int value9 = this.popExitAnim;
        androidx.navigation.NavOptions navOptions2 = new androidx.navigation.NavOptions(flag5, flag6, text, flag7, flag8, value6, value7, value8, value9);
        return navOptions2;
    }

    public final androidx.navigation.NavOptions$Builder setEnterAnim(int value) {
        this.enterAnim = value;
        return this;
    }

    public final androidx.navigation.NavOptions$Builder setExitAnim(int value) {
        this.exitAnim = value;
        return this;
    }

    public final androidx.navigation.NavOptions$Builder setLaunchSingleTop(boolean flag) {
        this.singleTop = flag;
        return this;
    }

    public final androidx.navigation.NavOptions$Builder setPopEnterAnim(int value) {
        this.popEnterAnim = value;
        return this;
    }

    public final androidx.navigation.NavOptions$Builder setPopExitAnim(int value) {
        this.popExitAnim = value;
        return this;
    }

    public final androidx.navigation.NavOptions$Builder setPopUpTo(int value, boolean flag) {
        return androidx.navigation.NavOptions$Builder.setPopUpTo$default(this, value, flag, false, 4, (Object) null);
    }

    public final androidx.navigation.NavOptions$Builder setPopUpTo(int value, boolean flag, boolean flag2) {
        this.popUpToId = value;
        this.popUpToRoute = null;
        this.popUpToInclusive = flag;
        this.popUpToSaveState = flag2;
        return this;
    }

    public final androidx.navigation.NavOptions$Builder setPopUpTo(String text, boolean flag) {
        return androidx.navigation.NavOptions$Builder.setPopUpTo$default(this, text, flag, false, 4, (Object) null);
    }

    public final androidx.navigation.NavOptions$Builder setPopUpTo(String text, boolean flag, boolean flag2) {
        this.popUpToRoute = text;
        this.popUpToId = -1;
        this.popUpToInclusive = flag;
        this.popUpToSaveState = flag2;
        return this;
    }

    public final androidx.navigation.NavOptions$Builder setRestoreState(boolean flag) {
        this.restoreState = flag;
        return this;
    }
}
