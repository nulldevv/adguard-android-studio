package lowered.androidx.core.view;

/** View.kt (androidx.core.view.ViewKt$allViews$1) */
public final class ViewKt$allViews$1 {
    /** Landroid/view/View; */
    public Object $this_allViews;
    /** Ljava/lang/Object; */
    public Object L$0;
    public int label;

    /** <init>(Landroid/view/View;Lj7/d;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.androidx.core.view.ViewKt$allViews$1) self).$this_allViews = arg1;
        iA1 = 2;
        ((api.l7.ContinuationImpl$k) self).$init(iA1, arg2);
        return;
    }

    /** create(Ljava/lang/Object;Lj7/d;)Lj7/d; */
    public static Object create(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.androidx.core.view.ViewKt$allViews$1.$allocate();
        o1 = ((api.androidx.core.view.ViewKt$allViews$1) self).$this_allViews;
        ((api.androidx.core.view.ViewKt$allViews$1) o0).$init(o1, arg2);
        ((api.androidx.core.view.ViewKt$allViews$1) o0).L$0 = arg1;
        return o0;
    }

    /** invoke(LM8/j;Lj7/d;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.androidx.core.view.ViewKt$allViews$1) self).create(arg1, arg2);
        arg1 = bridge.Runtime.cast(arg1, api.androidx.core.view.ViewKt$allViews$1.class);
        arg2 = api.e7.Unit.a;
        arg1 = ((api.androidx.core.view.ViewKt$allViews$1) arg1).invokeSuspend(arg2);
        return arg1;
    }

    /** invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke$2(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.M8.SequenceBuilder$j.class);
        arg2 = bridge.Runtime.cast(arg2, api.j7.Continuation$d.class);
        arg1 = ((api.androidx.core.view.ViewKt$allViews$1) self).invoke(arg1, arg2);
        return arg1;
    }

    /** invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invokeSuspend(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.k7.b.d();
                    i1 = ((api.androidx.core.view.ViewKt$allViews$1) self).label;
                    i2 = 2;
                    i3 = 1;
                    if (i1 == 0) { block = 6; continue; }
                case 1:
                    if (i1 == i3) { block = 5; continue; }
                case 2:
                    if (i1 != i2) { block = 4; continue; }
                case 3:
                    api.e7.Result$p.b(arg1);
                    block = 11; continue;
                case 4:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    o0 = "call to \'resume\' before \'invoke\' with coroutine";
                    ((api.java.lang.IllegalStateException) arg1).$init(o0);
                    throw (Throwable) arg1;
                case 5:
                    o1 = ((api.androidx.core.view.ViewKt$allViews$1) self).L$0;
                    o1 = bridge.Runtime.cast(o1, api.M8.SequenceBuilder$j.class);
                    api.e7.Result$p.b(arg1);
                    block = 8; continue;
                case 6:
                    api.e7.Result$p.b(arg1);
                    arg1 = ((api.androidx.core.view.ViewKt$allViews$1) self).L$0;
                    o1 = arg1;
                    o1 = bridge.Runtime.cast(o1, api.M8.SequenceBuilder$j.class);
                    arg1 = ((api.androidx.core.view.ViewKt$allViews$1) self).$this_allViews;
                    ((api.androidx.core.view.ViewKt$allViews$1) self).L$0 = o1;
                    ((api.androidx.core.view.ViewKt$allViews$1) self).label = i3;
                    arg1 = ((api.M8.SequenceBuilder$j) o1).a(arg1, self);
                    if (arg1 != o0) { block = 8; continue; }
                case 7:
                    return o0;
                case 8:
                    arg1 = ((api.androidx.core.view.ViewKt$allViews$1) self).$this_allViews;
                    i3 = (arg1 instanceof api.android.view.ViewGroup ? 1 : 0);
                    if (i3 == 0) { block = 11; continue; }
                case 9:
                    arg1 = bridge.Runtime.cast(arg1, api.android.view.ViewGroup.class);
                    arg1 = api.androidx.core.view.ViewGroupKt.getDescendants(arg1);
                    i3 = 0;
                    o3 = null;
                    ((api.androidx.core.view.ViewKt$allViews$1) self).L$0 = o3;
                    ((api.androidx.core.view.ViewKt$allViews$1) self).label = i2;
                    arg1 = ((api.M8.SequenceBuilder$j) o1).b(arg1, self);
                    if (arg1 != o0) { block = 11; continue; }
                case 10:
                    return o0;
                case 11:
                    arg1 = api.e7.Unit.a;
                    return arg1;
            }
        }
    }
}
