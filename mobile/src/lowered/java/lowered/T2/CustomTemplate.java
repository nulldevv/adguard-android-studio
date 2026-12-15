package lowered.T2;

/** CustomTemplate.kt (T2.b) */
public final class CustomTemplate {
    public String templateString;

    /** <init>(Ljava/lang/String;)V */
    public static void initialize(Object self, Object templateString) throws Throwable {
        Object o0 = null;
        o0 = "templateString";
        api.kotlin.jvm.internal.Intrinsics.g(templateString, o0);
        ((api.java.lang.Object) self).$init();
        ((api.T2.CustomTemplate) self).templateString = templateString;
        return;
    }

    /** a()Ljava/lang/String; */
    public static Object getTemplateString(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.T2.CustomTemplate) self).templateString;
        return o0;
    }

    /** b(Ljava/util/Collection;)Ljava/lang/String; */
    public static Object b(Object self, Object options) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o9 = null;
        int i0 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "options";
                    api.kotlin.jvm.internal.Intrinsics.g(options, o0);
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    options = ((api.java.lang.Iterable) options).iterator();
                case 1:
                    i0 = ((api.java.util.Iterator) options).hasNext();
                    if (i0 == 0) { block = 4; continue; }
                case 2:
                    o0 = ((api.java.util.Iterator) options).next();
                    o0 = bridge.Runtime.cast(o0, api.T2.RuleModifier.class);
                    o0 = ((api.T2.CustomTemplate) self).c(o0);
                    if (o0 == null) { block = 1; continue; }
                case 3:
                    ((api.java.util.Collection) o1).add(o0);
                    block = 1; continue;
                case 4:
                    i8 = 62;
                    i9 = 0;
                    o9 = null;
                    o2 = ",";
                    i3 = 0;
                    o3 = null;
                    i4 = 0;
                    o4 = null;
                    i5 = 0;
                    o5 = null;
                    i6 = 0;
                    o6 = null;
                    i7 = 0;
                    o7 = null;
                    options = api.f7.q.u0(o1, o2, o3, o4, i5, o6, o7, i8, o9);
                    options = api.x3.StringExtensions.e(options);
                    options = bridge.Runtime.cast(options, api.java.lang.String.class);
                    if (options == null) { block = 7; continue; }
                case 5:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "$";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(options);
                    options = ((api.java.lang.StringBuilder) o0).$toString();
                    if (options == null) { block = 7; continue; }
                case 6:
                    o0 = ((api.T2.CustomTemplate) self).getTemplateString();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    ((api.java.lang.StringBuilder) o1).append(options);
                    options = ((api.java.lang.StringBuilder) o1).$toString();
                    return options;
                case 7:
                    options = ((api.T2.CustomTemplate) self).getTemplateString();
                    return options;
            }
        }
    }

    /** c(LT2/i;)Ljava/lang/String; */
    public static Object c(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.T2.RuleModifier$a ? 1 : 0);
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 5; continue; }
                case 1:
                    i0 = ((api.T2.RuleModifier) arg1).a();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    block = 17; continue;
                case 3:
                    arg1 = bridge.Runtime.cast(arg1, api.T2.RuleModifier$a.class);
                    o0 = ((api.T2.RuleModifier$a) arg1).getDomain();
                    if (o0 == null) { block = 17; continue; }
                case 4:
                    arg1 = ((api.T2.RuleModifier$a) arg1).getDomain();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "domain=";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    o1 = ((api.java.lang.StringBuilder) o0).$toString();
                    block = 17; continue;
                case 5:
                    i0 = (arg1 instanceof api.T2.RuleModifier$b ? 1 : 0);
                    if (i0 == 0) { block = 8; continue; }
                case 6:
                    i0 = ((api.T2.RuleModifier) arg1).a();
                    if (i0 == 0) { block = 17; continue; }
                case 7:
                    arg1 = bridge.Runtime.cast(arg1, api.T2.RuleModifier$b.class);
                    arg1 = ((api.T2.RuleModifier$b) arg1).getAppName();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "app=";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    o1 = ((api.java.lang.StringBuilder) o0).$toString();
                    block = 17; continue;
                case 8:
                    i0 = (arg1 instanceof api.T2.RuleModifier$c ? 1 : 0);
                    if (i0 == 0) { block = 11; continue; }
                case 9:
                    iA1 = ((api.T2.RuleModifier) arg1).a();
                    if (iA1 == 0) { block = 17; continue; }
                case 10:
                    o1 = "important";
                    block = 17; continue;
                case 11:
                    i0 = (arg1 instanceof api.T2.RuleModifier$d ? 1 : 0);
                    if (i0 == 0) { block = 14; continue; }
                case 12:
                    iA1 = ((api.T2.RuleModifier) arg1).a();
                    if (iA1 == 0) { block = 17; continue; }
                case 13:
                    o1 = "removeparam";
                    block = 17; continue;
                case 14:
                    i0 = (arg1 instanceof api.T2.RuleModifier$e ? 1 : 0);
                    if (i0 == 0) { block = 18; continue; }
                case 15:
                    iA1 = ((api.T2.RuleModifier) arg1).a();
                    if (iA1 == 0) { block = 17; continue; }
                case 16:
                    o1 = "third-party";
                case 17:
                    return o1;
                case 18:
                    arg1 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) arg1).$init();
                    throw (Throwable) arg1;
            }
        }
    }
}
