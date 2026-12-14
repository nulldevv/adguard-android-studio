package lowered.androidx.lifecycle.viewmodel;

/** androidx.lifecycle.viewmodel.MutableCreationExtras */
public final class MutableCreationExtras {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        i0 = 0;
        o0 = null;
        i1 = 1;
        ((api.androidx.lifecycle.viewmodel.MutableCreationExtras) self).$init(o0, i1, o0);
        return;
    }

    /** <init>(Landroidx/lifecycle/viewmodel/CreationExtras;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "initialExtras";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        ((api.androidx.lifecycle.viewmodel.CreationExtras) self).$init();
        o0 = ((api.androidx.lifecycle.viewmodel.CreationExtras) self).getMap$lifecycle_viewmodel_release();
        arg1 = ((api.androidx.lifecycle.viewmodel.CreationExtras) arg1).getMap$lifecycle_viewmodel_release();
        ((api.java.util.Map) o0).putAll(arg1);
        return;
    }

    /** <init>(Landroidx/lifecycle/viewmodel/CreationExtras;ILkotlin/jvm/internal/h;)V */
    public static void initialize$3(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = arg2 & 1;
                    if (arg2 == 0) { block = 2; continue; }
                case 1:
                    arg1 = api.androidx.lifecycle.viewmodel.CreationExtras$Empty.INSTANCE;
                case 2:
                    ((api.androidx.lifecycle.viewmodel.MutableCreationExtras) self).$init(arg1);
                    return;
            }
        }
    }

    /** get(Landroidx/lifecycle/viewmodel/CreationExtras$Key;)Ljava/lang/Object; */
    public static Object get(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "key";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = ((api.androidx.lifecycle.viewmodel.CreationExtras) self).getMap$lifecycle_viewmodel_release();
        arg1 = ((api.java.util.Map) o0).get(arg1);
        return arg1;
    }

    /** set(Landroidx/lifecycle/viewmodel/CreationExtras$Key;Ljava/lang/Object;)V */
    public static void set(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "key";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = ((api.androidx.lifecycle.viewmodel.CreationExtras) self).getMap$lifecycle_viewmodel_release();
        ((api.java.util.Map) o0).put(arg1, arg2);
        return;
    }
}
