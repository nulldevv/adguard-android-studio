package androidx.navigation;

/** NavArgument.kt */
public final class NavArgument$Builder {
    private Object defaultValue;
    private boolean defaultValuePresent;
    private boolean isNullable;
    private androidx.navigation.NavType type;

    public NavArgument$Builder() {}

    public final androidx.navigation.NavArgument build() {
        androidx.navigation.NavType navType = this.type;
        if (navType != null) {
            boolean flag = this.isNullable;
            Object object = this.defaultValue;
            boolean flag2 = this.defaultValuePresent;
            return new androidx.navigation.NavArgument(navType, flag, object, flag2);
        }
        androidx.navigation.NavType$Companion companion = androidx.navigation.NavType.Companion;
        Object object2 = this.defaultValue;
        androidx.navigation.NavType navType2 = companion.inferFromValueType(object2);
        kotlin.jvm.internal.p.e((Object) navType2, "null cannot be cast to non-null type androidx.navigation.NavType<kotlin.Any?>");
        boolean flag3 = this.isNullable;
        Object object3 = this.defaultValue;
        boolean flag4 = this.defaultValuePresent;
        return new androidx.navigation.NavArgument(navType2, flag3, object3, flag4);
    }

    public final androidx.navigation.NavArgument$Builder setDefaultValue(Object object) {
        this.defaultValue = object;
        this.defaultValuePresent = true;
        return this;
    }

    public final androidx.navigation.NavArgument$Builder setIsNullable(boolean flag) {
        this.isNullable = flag;
        return this;
    }

    public final androidx.navigation.NavArgument$Builder setType(androidx.navigation.NavType type) {
        kotlin.jvm.internal.p.g((Object) type, "type");
        this.type = type;
        return this;
    }
}
