package androidx.fragment.app;

/** FragmentManager.kt */
public final class FragmentManagerKt {
    private FragmentManagerKt() {}

    public static final void commit(androidx.fragment.app.FragmentManager fragmentManager, boolean flag, kotlin.jvm.functions.Function1 body) {
        kotlin.jvm.internal.p.f((Object) fragmentManager, "<this>");
        kotlin.jvm.internal.p.f((Object) body, "body");
        androidx.fragment.app.FragmentTransaction fragmentTransaction = fragmentManager.beginTransaction();
        kotlin.jvm.internal.p.e((Object) fragmentTransaction, "beginTransaction()");
        body.invoke((Object) fragmentTransaction);
        if (!flag) {
            fragmentTransaction.commit();
            return;
        }
        fragmentTransaction.commitAllowingStateLoss();
    }

    public static void commit$default(androidx.fragment.app.FragmentManager fragmentManager, boolean flag, kotlin.jvm.functions.Function1 body, int value, Object object) {
        int value2 = (value & 1);
        if (value2 == 0) {
            kotlin.jvm.internal.p.f((Object) fragmentManager, "<this>");
            kotlin.jvm.internal.p.f((Object) body, "body");
            androidx.fragment.app.FragmentTransaction fragmentTransaction = fragmentManager.beginTransaction();
            kotlin.jvm.internal.p.e((Object) fragmentTransaction, "beginTransaction()");
            body.invoke((Object) fragmentTransaction);
            if (!flag) {
                fragmentTransaction.commit();
                return;
            }
            fragmentTransaction.commitAllowingStateLoss();
            return;
        }
        kotlin.jvm.internal.p.f((Object) fragmentManager, "<this>");
        kotlin.jvm.internal.p.f((Object) body, "body");
        androidx.fragment.app.FragmentTransaction fragmentTransaction2 = fragmentManager.beginTransaction();
        kotlin.jvm.internal.p.e((Object) fragmentTransaction2, "beginTransaction()");
        body.invoke((Object) fragmentTransaction2);
        if (0 == 0) {
            fragmentTransaction2.commit();
            return;
        }
        fragmentTransaction2.commitAllowingStateLoss();
    }

    public static final void commitNow(androidx.fragment.app.FragmentManager fragmentManager, boolean flag, kotlin.jvm.functions.Function1 body) {
        kotlin.jvm.internal.p.f((Object) fragmentManager, "<this>");
        kotlin.jvm.internal.p.f((Object) body, "body");
        androidx.fragment.app.FragmentTransaction fragmentTransaction = fragmentManager.beginTransaction();
        kotlin.jvm.internal.p.e((Object) fragmentTransaction, "beginTransaction()");
        body.invoke((Object) fragmentTransaction);
        if (!flag) {
            fragmentTransaction.commitNow();
            return;
        }
        fragmentTransaction.commitNowAllowingStateLoss();
    }

    public static void commitNow$default(androidx.fragment.app.FragmentManager fragmentManager, boolean flag, kotlin.jvm.functions.Function1 body, int value, Object object) {
        int value2 = (value & 1);
        if (value2 == 0) {
            kotlin.jvm.internal.p.f((Object) fragmentManager, "<this>");
            kotlin.jvm.internal.p.f((Object) body, "body");
            androidx.fragment.app.FragmentTransaction fragmentTransaction = fragmentManager.beginTransaction();
            kotlin.jvm.internal.p.e((Object) fragmentTransaction, "beginTransaction()");
            body.invoke((Object) fragmentTransaction);
            if (!flag) {
                fragmentTransaction.commitNow();
                return;
            }
            fragmentTransaction.commitNowAllowingStateLoss();
            return;
        }
        kotlin.jvm.internal.p.f((Object) fragmentManager, "<this>");
        kotlin.jvm.internal.p.f((Object) body, "body");
        androidx.fragment.app.FragmentTransaction fragmentTransaction2 = fragmentManager.beginTransaction();
        kotlin.jvm.internal.p.e((Object) fragmentTransaction2, "beginTransaction()");
        body.invoke((Object) fragmentTransaction2);
        if (0 == 0) {
            fragmentTransaction2.commitNow();
            return;
        }
        fragmentTransaction2.commitNowAllowingStateLoss();
    }

    public static final void transaction(androidx.fragment.app.FragmentManager fragmentManager, boolean flag, boolean flag2, kotlin.jvm.functions.Function1 body) {
        kotlin.jvm.internal.p.f((Object) fragmentManager, "<this>");
        kotlin.jvm.internal.p.f((Object) body, "body");
        androidx.fragment.app.FragmentTransaction fragmentTransaction = fragmentManager.beginTransaction();
        kotlin.jvm.internal.p.e((Object) fragmentTransaction, "beginTransaction()");
        body.invoke((Object) fragmentTransaction);
        if (!flag) {
            if (!flag2) {
                fragmentTransaction.commit();
                return;
            }
            fragmentTransaction.commitAllowingStateLoss();
            return;
        }
        if (!flag2) {
            fragmentTransaction.commitNow();
            return;
        }
        fragmentTransaction.commitNowAllowingStateLoss();
    }

    public static void transaction$default(androidx.fragment.app.FragmentManager fragmentManager, boolean flag, boolean flag2, kotlin.jvm.functions.Function1 body, int value, Object object) {
        int value2 = (value & 1);
        if (value2 == 0) {
            int value3 = (value & 2);
            if (value3 == 0) {
                kotlin.jvm.internal.p.f((Object) fragmentManager, "<this>");
                kotlin.jvm.internal.p.f((Object) body, "body");
                androidx.fragment.app.FragmentTransaction fragmentTransaction = fragmentManager.beginTransaction();
                kotlin.jvm.internal.p.e((Object) fragmentTransaction, "beginTransaction()");
                body.invoke((Object) fragmentTransaction);
                if (!flag) {
                    if (!flag2) {
                        fragmentTransaction.commit();
                        return;
                    }
                    fragmentTransaction.commitAllowingStateLoss();
                    return;
                }
                if (!flag2) {
                    fragmentTransaction.commitNow();
                    return;
                }
                fragmentTransaction.commitNowAllowingStateLoss();
                return;
            }
            kotlin.jvm.internal.p.f((Object) fragmentManager, "<this>");
            kotlin.jvm.internal.p.f((Object) body, "body");
            androidx.fragment.app.FragmentTransaction fragmentTransaction2 = fragmentManager.beginTransaction();
            kotlin.jvm.internal.p.e((Object) fragmentTransaction2, "beginTransaction()");
            body.invoke((Object) fragmentTransaction2);
            if (!flag) {
                if (0 == 0) {
                    fragmentTransaction2.commit();
                    return;
                }
                fragmentTransaction2.commitAllowingStateLoss();
                return;
            }
            if (0 == 0) {
                fragmentTransaction2.commitNow();
                return;
            }
            fragmentTransaction2.commitNowAllowingStateLoss();
            return;
        }
        int value4 = (value & 2);
        if (value4 == 0) {
            kotlin.jvm.internal.p.f((Object) fragmentManager, "<this>");
            kotlin.jvm.internal.p.f((Object) body, "body");
            androidx.fragment.app.FragmentTransaction fragmentTransaction3 = fragmentManager.beginTransaction();
            kotlin.jvm.internal.p.e((Object) fragmentTransaction3, "beginTransaction()");
            body.invoke((Object) fragmentTransaction3);
            if (0 == 0) {
                if (!flag2) {
                    fragmentTransaction3.commit();
                    return;
                }
                fragmentTransaction3.commitAllowingStateLoss();
                return;
            }
            if (!flag2) {
                fragmentTransaction3.commitNow();
                return;
            }
            fragmentTransaction3.commitNowAllowingStateLoss();
            return;
        }
        kotlin.jvm.internal.p.f((Object) fragmentManager, "<this>");
        kotlin.jvm.internal.p.f((Object) body, "body");
        androidx.fragment.app.FragmentTransaction fragmentTransaction4 = fragmentManager.beginTransaction();
        kotlin.jvm.internal.p.e((Object) fragmentTransaction4, "beginTransaction()");
        body.invoke((Object) fragmentTransaction4);
        if (0 == 0) {
            if (0 == 0) {
                fragmentTransaction4.commit();
                return;
            }
            fragmentTransaction4.commitAllowingStateLoss();
            return;
        }
        if (0 == 0) {
            fragmentTransaction4.commitNow();
            return;
        }
        fragmentTransaction4.commitNowAllowingStateLoss();
    }
}
