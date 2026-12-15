package lowered.kotlinx.datetime.internal.format;

/** FieldFormatDirective.kt (kotlinx.datetime.internal.format.NamedUnsignedIntFieldFormatDirective$AssignableString) */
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
    public static Object trySetWithoutReassigning2(Object self, Object container, Object newValue) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "newValue";
                    api.kotlin.jvm.internal.Intrinsics.g(newValue, o0);
                    o0 = ((api.kotlinx.datetime.internal.format.NamedUnsignedIntFieldFormatDirective$AssignableString) self).this$0;
                    o0 = ((api.kotlinx.datetime.internal.format.NamedUnsignedIntFieldFormatDirective) o0).getField();
                    o0 = ((api.kotlinx.datetime.internal.format.UnsignedFieldSpec) o0).getAccessor();
                    o1 = ((api.kotlinx.datetime.internal.format.NamedUnsignedIntFieldFormatDirective$AssignableString) self).this$0;
                    o1 = api.kotlinx.datetime.internal.format.NamedUnsignedIntFieldFormatDirective.access$getValues$p(o1);
                    iA2 = ((api.java.util.List) o1).indexOf(newValue);
                    o1 = ((api.kotlinx.datetime.internal.format.NamedUnsignedIntFieldFormatDirective$AssignableString) self).this$0;
                    o1 = ((api.kotlinx.datetime.internal.format.NamedUnsignedIntFieldFormatDirective) o1).getField();
                    i1 = ((api.kotlinx.datetime.internal.format.UnsignedFieldSpec) o1).getMinValue();
                    iA2 = iA2 + i1;
                    newValue = api.java.lang.Integer.valueOf(iA2);
                    container = ((api.kotlinx.datetime.internal.format.parser.AssignableField) o0).trySetWithoutReassigning(container, newValue);
                    container = bridge.Runtime.cast(container, api.java.lang.Integer.class);
                    if (container == null) { block = 2; continue; }
                case 1:
                    newValue = ((api.kotlinx.datetime.internal.format.NamedUnsignedIntFieldFormatDirective$AssignableString) self).this$0;
                    iA1 = ((api.java.lang.Number) container).intValue();
                    o0 = api.kotlinx.datetime.internal.format.NamedUnsignedIntFieldFormatDirective.access$getValues$p(newValue);
                    newValue = ((api.kotlinx.datetime.internal.format.NamedUnsignedIntFieldFormatDirective) newValue).getField();
                    iA2 = ((api.kotlinx.datetime.internal.format.UnsignedFieldSpec) newValue).getMinValue();
                    iA1 = iA1 - iA2;
                    container = ((api.java.util.List) o0).get(iA1);
                    container = bridge.Runtime.cast(container, api.java.lang.String.class);
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    container = null;
                case 3:
                    return container;
            }
        }
    }
}
