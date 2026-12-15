package lowered.kotlinx.datetime.internal.format;

/** FieldSpec.kt (kotlinx.datetime.internal.format.AbstractFieldSpec) */
public final class AbstractFieldSpec {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "The field ";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.kotlinx.datetime.internal.format.FieldSpec) self).getName();
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = " (default value is ";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.kotlinx.datetime.internal.format.FieldSpec) self).getDefaultValue();
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        i1 = 41;
        ((api.java.lang.StringBuilder) o0).append$3(i1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }
}
