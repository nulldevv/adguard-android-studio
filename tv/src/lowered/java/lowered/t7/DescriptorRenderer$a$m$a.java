package lowered.t7;

/** DescriptorRenderer.kt (t7.m$a) */
public final class DescriptorRenderer$a$m$a {

    /** <init>(Ljava/lang/String;I)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.t7.DescriptorRenderer$m) self).$init(arg1, arg2, o0);
        return;
    }

    /** escape(Ljava/lang/String;)Ljava/lang/String; */
    public static Object escape(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o12 = null;
        int i4 = 0, i5 = 0, i6 = 0, i10 = 0, i11 = 0, i12 = 0;
        o0 = "string";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        i5 = 4;
        i6 = 0;
        o6 = null;
        o2 = "<";
        o3 = "&lt;";
        i4 = 0;
        o4 = null;
        o1 = arg1;
        o7 = api.V7.o.E(o1, o2, o3, i4, i5, o6);
        i11 = 4;
        i12 = 0;
        o12 = null;
        o8 = ">";
        o9 = "&gt;";
        i10 = 0;
        o10 = null;
        arg1 = api.V7.o.E(o7, o8, o9, i10, i11, o12);
        return arg1;
    }
}
