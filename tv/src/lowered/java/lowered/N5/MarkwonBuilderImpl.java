package lowered.N5;

/** MarkwonBuilderImpl.java (N5.f) */
public final class MarkwonBuilderImpl {
    /** Landroid/content/Context; */
    public Object a;
    /** Ljava/util/List; */
    public Object b;
    /** Landroid/widget/TextView$BufferType; */
    public Object c;
    public boolean d;

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        ((api.java.lang.Object) self).$init();
        o0 = api.java.util.ArrayList.$allocate();
        i1 = 3;
        ((api.java.util.ArrayList) o0).$init(i1);
        ((api.N5.MarkwonBuilderImpl) self).b = o0;
        o0 = api.android.widget.TextView$BufferType.SPANNABLE;
        ((api.N5.MarkwonBuilderImpl) self).c = o0;
        i0 = 1;
        ((api.N5.MarkwonBuilderImpl) self).d = i0;
        ((api.N5.MarkwonBuilderImpl) self).a = arg1;
        return;
    }

    /** b(Ljava/util/List;)Ljava/util/List; */
    public static Object b(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.N5.RegistryImpl.$allocate();
        ((api.N5.RegistryImpl) o0).$init(arg1);
        arg1 = ((api.N5.RegistryImpl) o0).b();
        return arg1;
    }

    /** a(LN5/i;)LN5/e$a; */
    public static Object a(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.N5.MarkwonBuilderImpl) self).b;
        ((api.java.util.List) o0).add(arg1);
        return self;
    }

    /** build()LN5/e; */
    public static Object build(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null;
        int i0 = 0, i7 = 0, i8 = 0, i13 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.N5.MarkwonBuilderImpl) self).b;
                    i0 = ((api.java.util.List) o0).isEmpty();
                    if (i0 != 0) { block = 5; continue; }
                case 1:
                    o0 = ((api.N5.MarkwonBuilderImpl) self).b;
                    o0 = api.N5.MarkwonBuilderImpl.b(o0);
                    o1 = api.n8.Parser$b.$allocate();
                    ((api.n8.Parser$b) o1).$init();
                    o2 = ((api.N5.MarkwonBuilderImpl) self).a;
                    o2 = api.O5.MarkwonTheme.i(o2);
                    o3 = api.N5.MarkwonConfiguration$b.$allocate();
                    ((api.N5.MarkwonConfiguration$b) o3).$init();
                    o4 = api.N5.MarkwonVisitorImpl$a.$allocate();
                    ((api.N5.MarkwonVisitorImpl$a) o4).$init();
                    o5 = api.N5.MarkwonSpansFactoryImpl$a.$allocate();
                    ((api.N5.MarkwonSpansFactoryImpl$a) o5).$init();
                    o6 = ((api.java.util.List) o0).iterator();
                case 2:
                    i7 = ((api.java.util.Iterator) o6).hasNext();
                    if (i7 == 0) { block = 4; continue; }
                case 3:
                    o7 = ((api.java.util.Iterator) o6).next();
                    o7 = bridge.Runtime.cast(o7, api.N5.MarkwonPlugin.class);
                    ((api.N5.MarkwonPlugin) o7).i(o1);
                    ((api.N5.MarkwonPlugin) o7).g(o2);
                    ((api.N5.MarkwonPlugin) o7).c(o3);
                    ((api.N5.MarkwonPlugin) o7).f(o4);
                    ((api.N5.MarkwonPlugin) o7).a(o5);
                    block = 2; continue;
                case 4:
                    o2 = ((api.O5.MarkwonTheme$a) o2).z();
                    o5 = ((api.N5.MarkwonSpansFactory$a) o5).build();
                    o11 = ((api.N5.MarkwonConfiguration$b) o3).h(o2, o5);
                    o10 = api.N5.MarkwonVisitorFactory.b(o4, o11);
                    o2 = api.N5.MarkwonImpl.$allocate();
                    o7 = ((api.N5.MarkwonBuilderImpl) self).c;
                    o9 = ((api.n8.Parser$b) o1).f();
                    o12 = api.java.util.Collections.unmodifiableList(o0);
                    i13 = ((api.N5.MarkwonBuilderImpl) self).d;
                    i8 = 0;
                    o8 = null;
                    o6 = o2;
                    ((api.N5.MarkwonImpl) o6).$init(o7, o8, o9, o10, o11, o12, i13);
                    return o2;
                case 5:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = "No plugins were added to this builder. Use #usePlugin method to add them";
                    ((api.java.lang.IllegalStateException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }
}
