package lowered.kotlinx.datetime.internal.format;

/** kotlinx.datetime.internal.format.NamedUnsignedIntFieldFormatDirective$AssignableString */
public final class NamedUnsignedIntFieldFormatDirective$AssignableString {
    /** Lkotlinx/datetime/internal/format/NamedUnsignedIntFieldFormatDirective; */
    public Object this$0;

    /** <init>(Lkotlinx/datetime/internal/format/NamedUnsignedIntFieldFormatDirective;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.kotlinx.datetime.internal.format.NamedUnsignedIntFieldFormatDirective$AssignableString) self).this$0 = arg1;
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** getName()Ljava/lang/String; */
    public static Object getName(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.kotlinx.datetime.internal.format.NamedUnsignedIntFieldFormatDirective$AssignableString) self).this$0;
        o0 = api.kotlinx.datetime.internal.format.NamedUnsignedIntFieldFormatDirective.access$getName$p(o0);
        return o0;
    }

    /** trySetWithoutReassigning(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object trySetWithoutReassigning(Object self, Object arg1, Object arg2) throws Throwable {
        arg2 = bridge.Runtime.cast(arg2, api.java.lang.String.class);
        arg1 = ((api.kotlinx.datetime.internal.format.NamedUnsignedIntFieldFormatDirective$AssignableString) self).trySetWithoutReassigning(arg1, arg2);
        return arg1;
    }

    /** trySetWithoutReassigning(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/String; */
    public static Object trySetWithoutReassigning$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "newValue";
                    api.kotlin.jvm.internal.p.f(arg2, o0);
                    o0 = ((api.kotlinx.datetime.internal.format.NamedUnsignedIntFieldFormatDirective$AssignableString) self).this$0;
                    o0 = ((api.kotlinx.datetime.internal.format.NamedUnsignedIntFieldFormatDirective) o0).getField();
                    o0 = ((api.kotlinx.datetime.internal.format.UnsignedFieldSpec) o0).getAccessor();
                    o1 = ((api.kotlinx.datetime.internal.format.NamedUnsignedIntFieldFormatDirective$AssignableString) self).this$0;
                    o1 = api.kotlinx.datetime.internal.format.NamedUnsignedIntFieldFormatDirective.access$getValues$p(o1);
                    iA2 = ((api.java.util.List) o1).indexOf(arg2);
                    o1 = ((api.kotlinx.datetime.internal.format.NamedUnsignedIntFieldFormatDirective$AssignableString) self).this$0;
                    o1 = ((api.kotlinx.datetime.internal.format.NamedUnsignedIntFieldFormatDirective) o1).getField();
                    i1 = ((api.kotlinx.datetime.internal.format.UnsignedFieldSpec) o1).getMinValue();
                    iA2 = iA2 + i1;
                    arg2 = api.java.lang.Integer.valueOf(iA2);
                    arg1 = ((api.kotlinx.datetime.internal.format.parser.AssignableField) o0).trySetWithoutReassigning(arg1, arg2);
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Integer.class);
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    arg2 = ((api.kotlinx.datetime.internal.format.NamedUnsignedIntFieldFormatDirective$AssignableString) self).this$0;
                    iA1 = ((api.java.lang.Number) arg1).intValue();
                    o0 = api.kotlinx.datetime.internal.format.NamedUnsignedIntFieldFormatDirective.access$getValues$p(arg2);
                    arg2 = ((api.kotlinx.datetime.internal.format.NamedUnsignedIntFieldFormatDirective) arg2).getField();
                    iA2 = ((api.kotlinx.datetime.internal.format.UnsignedFieldSpec) arg2).getMinValue();
                    iA1 = iA1 - iA2;
                    arg1 = ((api.java.util.List) o0).get(iA1);
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.String.class);
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                case 3:
                    return arg1;
            }
        }
    }
}
