package lowered.e7;

/** LazyJavaAnnotationDescriptor.kt (e7.e$c) */
public final class LazyJavaAnnotationDescriptor$c {
    /** Le7/e; */
    public Object e;

    /** <init>(Le7/e;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.e7.LazyJavaAnnotationDescriptor$c) self).e = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a()LI7/O; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i1 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.e7.LazyJavaAnnotationDescriptor$c) self).e;
                    o0 = ((api.e7.LazyJavaAnnotationDescriptor) o0).d();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.K7.ErrorTypeKind.NOT_FOUND_FQNAME_FOR_JAVA_ANNOTATION;
                    o1 = ((api.e7.LazyJavaAnnotationDescriptor$c) self).e;
                    o1 = api.e7.LazyJavaAnnotationDescriptor.e(o1);
                    o1 = ((api.java.lang.Object) o1).$toString();
                    o1 = new api.java.lang.String[] {(api.java.lang.String) o1};
                    o0 = api.K7.ErrorUtils.d(o0, o1);
                    return o0;
                case 2:
                    o1 = api.Q6.JavaToKotlinClassMapper.a;
                    o2 = ((api.e7.LazyJavaAnnotationDescriptor$c) self).e;
                    o2 = api.e7.LazyJavaAnnotationDescriptor.c(o2);
                    o2 = ((api.d7.g) o2).d();
                    o3 = ((api.R6.ModuleDescriptor) o2).n();
                    i5 = 4;
                    i6 = 0;
                    o6 = null;
                    i4 = 0;
                    o4 = null;
                    o2 = o0;
                    o1 = api.Q6.JavaToKotlinClassMapper.f(o1, o2, o3, o4, i5, o6);
                    if (o1 != null) { block = 8; continue; }
                case 3:
                    o1 = ((api.e7.LazyJavaAnnotationDescriptor$c) self).e;
                    o1 = api.e7.LazyJavaAnnotationDescriptor.e(o1);
                    o1 = ((api.h7.a) o1).a();
                    if (o1 == null) { block = 5; continue; }
                case 4:
                    o2 = ((api.e7.LazyJavaAnnotationDescriptor$c) self).e;
                    o2 = api.e7.LazyJavaAnnotationDescriptor.c(o2);
                    o2 = ((api.d7.g) o2).a();
                    o2 = ((api.d7.b) o2).n();
                    o1 = ((api.d7.ModuleClassResolver$i) o2).a(o1);
                    block = 6; continue;
                case 5:
                    i1 = 0;
                    o1 = null;
                case 6:
                    if (o1 != null) { block = 8; continue; }
                case 7:
                    o1 = ((api.e7.LazyJavaAnnotationDescriptor$c) self).e;
                    o1 = api.e7.LazyJavaAnnotationDescriptor.b(o1, o0);
                case 8:
                    o0 = ((api.R6.ClassDescriptor) o1).r();
                    return o0;
            }
        }
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.e7.LazyJavaAnnotationDescriptor$c) self).a();
        return o0;
    }
}
