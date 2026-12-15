package lowered.androidx.preference;

/** PreferenceGroup.kt (androidx.preference.PreferenceGroupKt) */
public final class PreferenceGroupKt {

    /** contains(Landroidx/preference/PreferenceGroup;Landroidx/preference/Preference;)Z */
    public static int contains(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "preference";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    i0 = ((api.androidx.preference.PreferenceGroup) arg1).getPreferenceCount();
                    i1 = 0;
                    o1 = null;
                    i2 = i1;
                case 1:
                    if (i2 >= i0) { block = 5; continue; }
                case 2:
                    i3 = i2 + 1;
                    o2 = ((api.androidx.preference.PreferenceGroup) arg1).getPreference(i2);
                    i2 = api.kotlin.jvm.internal.Intrinsics.a(o2, arg2);
                    if (i2 == 0) { block = 4; continue; }
                case 3:
                    iA0 = 1;
                    return iA0;
                case 4:
                    i2 = i3;
                    block = 1; continue;
                case 5:
                    return i1;
            }
        }
    }

    /** forEach(Landroidx/preference/PreferenceGroup;Lkotlin/jvm/functions/Function1;)V */
    public static void forEach(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "action";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    i0 = ((api.androidx.preference.PreferenceGroup) arg1).getPreferenceCount();
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 3; continue; }
                case 2:
                    i2 = i1 + 1;
                    o1 = api.androidx.preference.PreferenceGroupKt.get(arg1, i1);
                    ((api.kotlin.jvm.functions.Function1) arg2).invoke(o1);
                    i1 = i2;
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** forEachIndexed(Landroidx/preference/PreferenceGroup;Lkotlin/jvm/functions/Function2;)V */
    public static void forEachIndexed(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "action";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    i0 = ((api.androidx.preference.PreferenceGroup) arg1).getPreferenceCount();
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 3; continue; }
                case 2:
                    i2 = i1 + 1;
                    o3 = api.java.lang.Integer.valueOf(i1);
                    o1 = api.androidx.preference.PreferenceGroupKt.get(arg1, i1);
                    ((api.kotlin.jvm.functions.Function2) arg2).invoke(o3, o1);
                    i1 = i2;
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** get(Landroidx/preference/PreferenceGroup;I)Landroidx/preference/Preference; */
    public static Object get(Object arg1, int arg2) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        arg1 = ((api.androidx.preference.PreferenceGroup) arg1).getPreference(arg2);
        oA1 = "getPreference(index)";
        api.kotlin.jvm.internal.Intrinsics.e(arg1, oA1);
        return arg1;
    }

    /** get(Landroidx/preference/PreferenceGroup;Ljava/lang/CharSequence;)Landroidx/preference/Preference; */
    public static Object get2(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = "key";
        api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
        arg1 = ((api.androidx.preference.PreferenceGroup) arg1).findPreference(arg2);
        return arg1;
    }

    /** getChildren(Landroidx/preference/PreferenceGroup;)LU7/h; */
    public static Object getChildren(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = api.androidx.preference.PreferenceGroupKt$children$1.$allocate();
        ((api.androidx.preference.PreferenceGroupKt$children$1) o0).$init(arg1);
        return o0;
    }

    /** getSize(Landroidx/preference/PreferenceGroup;)I */
    public static int getSize(Object arg1) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        iA0 = ((api.androidx.preference.PreferenceGroup) arg1).getPreferenceCount();
        return iA0;
    }

    /** isEmpty(Landroidx/preference/PreferenceGroup;)Z */
    public static int isEmpty(Object arg1) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    iA0 = ((api.androidx.preference.PreferenceGroup) arg1).getPreferenceCount();
                    if (iA0 != 0) { block = 2; continue; }
                case 1:
                    iA0 = 1;
                    block = 3; continue;
                case 2:
                    iA0 = 0;
                    arg1 = null;
                case 3:
                    return iA0;
            }
        }
    }

    /** isNotEmpty(Landroidx/preference/PreferenceGroup;)Z */
    public static int isNotEmpty(Object arg1) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    iA0 = ((api.androidx.preference.PreferenceGroup) arg1).getPreferenceCount();
                    if (iA0 == 0) { block = 2; continue; }
                case 1:
                    iA0 = 1;
                    block = 3; continue;
                case 2:
                    iA0 = 0;
                    arg1 = null;
                case 3:
                    return iA0;
            }
        }
    }

    /** iterator(Landroidx/preference/PreferenceGroup;)Ljava/util/Iterator; */
    public static Object iterator(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = api.androidx.preference.PreferenceGroupKt$iterator$1.$allocate();
        ((api.androidx.preference.PreferenceGroupKt$iterator$1) o0).$init(arg1);
        return o0;
    }

    /** minusAssign(Landroidx/preference/PreferenceGroup;Landroidx/preference/Preference;)V */
    public static void minusAssign(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = "preference";
        api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
        ((api.androidx.preference.PreferenceGroup) arg1).removePreference(arg2);
        return;
    }

    /** plusAssign(Landroidx/preference/PreferenceGroup;Landroidx/preference/Preference;)V */
    public static void plusAssign(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = "preference";
        api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
        ((api.androidx.preference.PreferenceGroup) arg1).addPreference(arg2);
        return;
    }
}
