package lowered.androidx.lifecycle.viewmodel;

/** androidx.lifecycle.viewmodel.InitializerViewModelFactory */
public final class InitializerViewModelFactory {
    /** [Landroidx/lifecycle/viewmodel/ViewModelInitializer; */
    public Object[] initializers;

    /** <init>([Landroidx/lifecycle/viewmodel/ViewModelInitializer;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "initializers";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        ((api.java.lang.Object) self).$init();
        ((api.androidx.lifecycle.viewmodel.InitializerViewModelFactory) self).initializers = arg1;
        return;
    }

    /** create(Ljava/lang/Class;Landroidx/lifecycle/viewmodel/CreationExtras;)Landroidx/lifecycle/ViewModel; */
    public static Object create(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i1 = 0, i2 = 0, i3 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "modelClass";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = "extras";
                    api.kotlin.jvm.internal.p.f(arg2, o0);
                    o0 = ((api.androidx.lifecycle.viewmodel.InitializerViewModelFactory) self).initializers;
                    i1 = java.lang.reflect.Array.getLength(o0);
                    i2 = 0;
                    o2 = null;
                    i3 = 0;
                    o3 = null;
                    o4 = o2;
                case 1:
                    if (i3 >= i1) { block = 7; continue; }
                case 2:
                    o5 = ((Object[]) o0)[i3];
                    o6 = ((api.androidx.lifecycle.viewmodel.ViewModelInitializer) o5).getClazz$lifecycle_viewmodel_release();
                    i6 = api.kotlin.jvm.internal.p.a(o6, arg1);
                    if (i6 == 0) { block = 6; continue; }
                case 3:
                    o4 = ((api.androidx.lifecycle.viewmodel.ViewModelInitializer) o5).getInitializer$lifecycle_viewmodel_release();
                    o4 = ((api.kotlin.jvm.functions.Function1) o4).invoke(arg2);
                    i5 = (o4 instanceof api.androidx.lifecycle.ViewModel ? 1 : 0);
                    if (i5 == 0) { block = 5; continue; }
                case 4:
                    o4 = bridge.Runtime.cast(o4, api.androidx.lifecycle.ViewModel.class);
                    block = 6; continue;
                case 5:
                    o4 = o2;
                case 6:
                    i3 = i3 + 1;
                    block = 1; continue;
                case 7:
                    if (o4 == null) { block = 9; continue; }
                case 8:
                    return o4;
                case 9:
                    arg2 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "No initializer set for given class ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    arg1 = ((api.java.lang.Class) arg1).getName();
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.lang.IllegalArgumentException) arg2).$init(arg1);
                    throw (Throwable) arg2;
            }
        }
    }
}
