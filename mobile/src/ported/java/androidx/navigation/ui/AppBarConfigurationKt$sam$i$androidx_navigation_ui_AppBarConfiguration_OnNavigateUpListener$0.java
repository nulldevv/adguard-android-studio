package androidx.navigation.ui;

/** AppBarConfiguration.kt */
public final class AppBarConfigurationKt$sam$i$androidx_navigation_ui_AppBarConfiguration_OnNavigateUpListener$0 implements androidx.navigation.ui.AppBarConfiguration$OnNavigateUpListener, kotlin.jvm.internal.k {
    private final t7.a function;

    public AppBarConfigurationKt$sam$i$androidx_navigation_ui_AppBarConfiguration_OnNavigateUpListener$0(t7.a function) {
        kotlin.jvm.internal.p.g((Object) function, "function");
        this.function = function;
    }

    public final boolean equals(Object object) {
        boolean flag = object instanceof androidx.navigation.ui.AppBarConfiguration$OnNavigateUpListener;
        if (!flag) {
            return false;
        }
        boolean flag2 = object instanceof kotlin.jvm.internal.k;
        if (!flag2) {
            return false;
        }
        kotlin.Function function = this.getFunctionDelegate();
        kotlin.jvm.internal.k item = (kotlin.jvm.internal.k) object;
        kotlin.Function function2 = item.getFunctionDelegate();
        return kotlin.jvm.internal.p.b((Object) function, (Object) function2);
    }

    public final kotlin.Function getFunctionDelegate() {
        t7.a item = this.function;
        return item;
    }

    public final int hashCode() {
        kotlin.Function function = this.getFunctionDelegate();
        return function.hashCode();
    }

    public final boolean onNavigateUp() {
        t7.a item = this.function;
        Object object = item.invoke();
        Boolean item2 = (Boolean) object;
        return item2.booleanValue();
    }
}
