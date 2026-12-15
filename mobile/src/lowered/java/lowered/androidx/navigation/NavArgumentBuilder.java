package lowered.androidx.navigation;

/** NavDestinationBuilder.kt (androidx.navigation.NavArgumentBuilder) */
public final class NavArgumentBuilder {
    /** Landroidx/navigation/NavType; */
    public Object _type;
    /** Landroidx/navigation/NavArgument$Builder; */
    public Object builder;
    /** Ljava/lang/Object; */
    public Object defaultValue;
    public boolean nullable;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        ((api.java.lang.Object) self).$init();
        o0 = api.androidx.navigation.NavArgument$Builder.$allocate();
        ((api.androidx.navigation.NavArgument$Builder) o0).$init();
        ((api.androidx.navigation.NavArgumentBuilder) self).builder = o0;
        return;
    }

    /** build()Landroidx/navigation/NavArgument; */
    public static Object build(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.navigation.NavArgumentBuilder) self).builder;
        o0 = ((api.androidx.navigation.NavArgument$Builder) o0).build();
        return o0;
    }

    /** getDefaultValue()Ljava/lang/Object; */
    public static Object getDefaultValue(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.navigation.NavArgumentBuilder) self).defaultValue;
        return o0;
    }

    /** getNullable()Z */
    public static int getNullable(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.navigation.NavArgumentBuilder) self).nullable;
        return i0;
    }

    /** getType()Landroidx/navigation/NavType; */
    public static Object getType(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.navigation.NavArgumentBuilder) self)._type;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = "NavType has not been set on this builder.";
                    ((api.java.lang.IllegalStateException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** setDefaultValue(Ljava/lang/Object;)V */
    public static void setDefaultValue(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        ((api.androidx.navigation.NavArgumentBuilder) self).defaultValue = arg1;
        o0 = ((api.androidx.navigation.NavArgumentBuilder) self).builder;
        ((api.androidx.navigation.NavArgument$Builder) o0).setDefaultValue(arg1);
        return;
    }

    /** setNullable(Z)V */
    public static void setNullable(Object self, int arg1) throws Throwable {
        Object o0 = null;
        ((api.androidx.navigation.NavArgumentBuilder) self).nullable = arg1;
        o0 = ((api.androidx.navigation.NavArgumentBuilder) self).builder;
        ((api.androidx.navigation.NavArgument$Builder) o0).setIsNullable(arg1);
        return;
    }

    /** setType(Landroidx/navigation/NavType;)V */
    public static void setType(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "value";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        ((api.androidx.navigation.NavArgumentBuilder) self)._type = arg1;
        o0 = ((api.androidx.navigation.NavArgumentBuilder) self).builder;
        ((api.androidx.navigation.NavArgument$Builder) o0).setType(arg1);
        return;
    }
}
