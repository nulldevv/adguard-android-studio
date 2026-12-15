package lowered.Q1;

/** AssistantWebsiteTabFragment.kt (Q1.p$e$b) */
public final class AssistantWebsiteTabFragment$e$b {
    /** Ljava/util/List; */
    public Object e;
    /** LN4/J; */
    public Object i;
    /** LQ1/p; */
    public Object j;

    /** <init>(Ljava/util/List;LN4/J;LQ1/p;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA1 = 0;
        ((api.Q1.AssistantWebsiteTabFragment$e$b) self).e = arg1;
        ((api.Q1.AssistantWebsiteTabFragment$e$b) self).i = arg2;
        ((api.Q1.AssistantWebsiteTabFragment$e$b) self).j = arg3;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.java.util.List.class);
        ((api.Q1.AssistantWebsiteTabFragment$e$b) self).invoke(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }

    /** invoke(Ljava/util/List;)V */
    public static void invoke$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$this$entities";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = ((api.Q1.AssistantWebsiteTabFragment$e$b) self).e;
                    o1 = ((api.Q1.AssistantWebsiteTabFragment$e$b) self).j;
                    o2 = api.java.util.ArrayList.$allocate();
                    i3 = 10;
                    i3 = api.f7.q.x(o0, i3);
                    ((api.java.util.ArrayList) o2).$init(i3);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i3 = ((api.java.util.Iterator) o0).hasNext();
                    if (i3 == 0) { block = 3; continue; }
                case 2:
                    o3 = ((api.java.util.Iterator) o0).next();
                    o3 = bridge.Runtime.cast(o3, api.I2.AssistantViewModel$c.class);
                    o4 = api.Q1.AssistantWebsiteTabFragment$b.$allocate();
                    ((api.Q1.AssistantWebsiteTabFragment$b) o4).$init(o1, o3);
                    ((api.java.util.Collection) o2).add(o4);
                    block = 1; continue;
                case 3:
                    ((api.java.util.List) arg1).addAll(o2);
                    arg1 = ((api.Q1.AssistantWebsiteTabFragment$e$b) self).i;
                    o0 = api.Q1.AssistantWebsiteTabFragment$a.$allocate();
                    o1 = ((api.Q1.AssistantWebsiteTabFragment$e$b) self).j;
                    ((api.Q1.AssistantWebsiteTabFragment$a) o0).$init(o1);
                    o1 = api.Q1.AssistantWebsiteTabFragment$e$b$a.e;
                    ((api.N4.AbstractRecyclerPackager) arg1).x(o0, o1);
                    return;
            }
        }
    }
}
