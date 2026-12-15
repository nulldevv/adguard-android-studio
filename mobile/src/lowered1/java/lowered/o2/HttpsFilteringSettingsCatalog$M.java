package lowered.o2;

/** HttpsFilteringSettingsCatalog.kt (o2.M) */
public final class HttpsFilteringSettingsCatalog$M {
    public static int attentionPaint;
    public static int descriptionPaint;
    /** Lo2/F0$a; */
    public static Object personalNotInstalled;
    /** Lo2/F0$a; */
    public static Object intermediateNotInstalled;
    /** Lo2/F0$a; */
    public static Object personalRequiresReinstall;
    /** Lo2/F0$a; */
    public static Object intermediateRequiresReinstall;
    /** LC3/a; */
    public static Object LOG;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0;
        i0 = api.e.b.E;
        api.o2.HttpsFilteringSettingsCatalog$M.attentionPaint = i0;
        i1 = api.e.b.C;
        api.o2.HttpsFilteringSettingsCatalog$M.descriptionPaint = i1;
        o1 = api.o2.SettingText$a.$allocate();
        o2 = api.o2.SettingText$g.$allocate();
        i3 = api.e.l.Fk;
        i4 = 0;
        o4 = null;
        i5 = 2;
        ((api.o2.SettingText$g) o2).$init(i3, o4, i5, o4);
        ((api.o2.SettingText$a) o1).$init(i0, o2);
        api.o2.HttpsFilteringSettingsCatalog$M.personalNotInstalled = o1;
        o1 = api.o2.SettingText$a.$allocate();
        o2 = api.o2.SettingText$g.$allocate();
        i3 = api.e.l.Bk;
        ((api.o2.SettingText$g) o2).$init(i3, o4, i5, o4);
        ((api.o2.SettingText$a) o1).$init(i0, o2);
        api.o2.HttpsFilteringSettingsCatalog$M.intermediateNotInstalled = o1;
        o1 = api.o2.SettingText$a.$allocate();
        o2 = api.o2.SettingText$g.$allocate();
        i3 = api.e.l.Gk;
        ((api.o2.SettingText$g) o2).$init(i3, o4, i5, o4);
        ((api.o2.SettingText$a) o1).$init(i0, o2);
        api.o2.HttpsFilteringSettingsCatalog$M.personalRequiresReinstall = o1;
        o1 = api.o2.SettingText$a.$allocate();
        o2 = api.o2.SettingText$g.$allocate();
        i3 = api.e.l.Ck;
        ((api.o2.SettingText$g) o2).$init(i3, o4, i5, o4);
        ((api.o2.SettingText$a) o1).$init(i0, o2);
        api.o2.HttpsFilteringSettingsCatalog$M.intermediateRequiresReinstall = o1;
        o0 = api.C3.AsyncLoggerDecorator.$allocate();
        o1 = api.C3.LoggerFactory.a;
        o2 = api.o2.HttpsFilteringSettingsCatalog$L.class;
        o2 = api.kotlin.jvm.internal.Reflection.b(o2);
        o1 = ((api.C3.LoggerFactory) o1).b(o2);
        ((api.C3.AsyncLoggerDecorator) o0).$init(o1);
        api.o2.HttpsFilteringSettingsCatalog$M.LOG = o0;
        return;
    }

    /** a(LJ/l;LI5/b;I)Lo2/p; */
    public static Object a(Object arg1, Object arg2, int arg3) throws Throwable {
        arg1 = api.o2.HttpsFilteringSettingsCatalog$M.b(arg1, arg2, arg3);
        return arg1;
    }

    /** b(LJ/l;LI5/b;I)Lo2/p; */
    public static Object b(Object state, Object rootState, int magiskVersion) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, oA2 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, iA0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    state = ((api.J.HttpsFilteringState) state).getCertificateInfo();
                    i0 = 0;
                    o0 = null;
                    if (state == null) { block = 2; continue; }
                case 1:
                    o1 = ((api.J.CertificateInfo) state).f();
                    block = 3; continue;
                case 2:
                    o1 = o0;
                case 3:
                    if (state == null) { block = 5; continue; }
                case 4:
                    o2 = ((api.J.CertificateInfo) state).d();
                    block = 6; continue;
                case 5:
                    o2 = o0;
                case 6:
                    if (state == null) { block = 8; continue; }
                case 7:
                    state = ((api.J.CertificateInfo) state).g();
                    block = 9; continue;
                case 8:
                    state = o0;
                case 9:
                    if (state != null) { block = 11; continue; }
                case 10:
                    i3 = -1;
                    block = 12; continue;
                case 11:
                    o3 = api.o2.HttpsFilteringSettingsCatalog$a$M$a.b;
                    i4 = ((api.java.lang.Enum) state).ordinal();
                    i3 = ((int[]) o3)[i4];
                case 12:
                    i4 = 2;
                    switch (i3) {
                        case -1: block = 100; continue;
                        case 0: block = 13; continue;
                        case 1: block = 100; continue;
                        case 2: block = 89; continue;
                        case 3: block = 84; continue;
                        case 4: block = 84; continue;
                        case 5: block = 77; continue;
                        case 6: block = 63; continue;
                        case 7: block = 54; continue;
                        case 8: block = 39; continue;
                        case 9: block = 32; continue;
                        case 10: block = 32; continue;
                        case 11: block = 23; continue;
                        case 12: block = 23; continue;
                        case 13: block = 14; continue;
                        case 14: block = 14; continue;
                        case 15: block = 14; continue;
                        case 16: block = 14; continue;
                    }
                case 13:
                    state = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) state).$init();
                    throw (Throwable) state;
                case 14:
                    magiskVersion = (rootState instanceof api.I5.RootState$a ? 1 : 0);
                    if (magiskVersion == 0) { block = 16; continue; }
                case 15:
                    state = api.o2.HttpsFilteringSettingsCatalog$M.g(state);
                    block = 104; continue;
                case 16:
                    iA0 = (rootState instanceof api.I5.RootState$c ? 1 : 0);
                    if (iA0 == 0) { block = 22; continue; }
                case 17:
                    if (o1 == null) { block = 21; continue; }
                case 18:
                    if (o2 != null) { block = 20; continue; }
                case 19:
                    block = 21; continue;
                case 20:
                    state = api.o2.HttpsFilteringSettingsCatalog$p.$allocate();
                    rootState = api.o2.HttpsFilteringSettingsCatalog$M.personalRequiresReinstall;
                    oA2 = api.o2.HttpsFilteringSettingsCatalog$M.intermediateRequiresReinstall;
                    ((api.o2.HttpsFilteringSettingsCatalog$p) state).$init(rootState, oA2);
                    block = 104; continue;
                case 21:
                    state = api.o2.HttpsFilteringSettingsCatalog$p.$allocate();
                    rootState = api.o2.HttpsFilteringSettingsCatalog$M.personalNotInstalled;
                    oA2 = api.o2.HttpsFilteringSettingsCatalog$M.intermediateNotInstalled;
                    ((api.o2.HttpsFilteringSettingsCatalog$p) state).$init(rootState, oA2);
                    block = 104; continue;
                case 22:
                    state = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) state).$init();
                    throw (Throwable) state;
                case 23:
                    magiskVersion = (rootState instanceof api.I5.RootState$a ? 1 : 0);
                    if (magiskVersion == 0) { block = 25; continue; }
                case 24:
                    state = api.o2.HttpsFilteringSettingsCatalog$M.g(state);
                    block = 104; continue;
                case 25:
                    iA0 = (rootState instanceof api.I5.RootState$c ? 1 : 0);
                    if (iA0 == 0) { block = 31; continue; }
                case 26:
                    if (o1 == null) { block = 30; continue; }
                case 27:
                    if (o2 != null) { block = 29; continue; }
                case 28:
                    block = 30; continue;
                case 29:
                    state = api.o2.HttpsFilteringSettingsCatalog$p.$allocate();
                    rootState = api.o2.HttpsFilteringSettingsCatalog$M.f(o1);
                    oA2 = api.o2.HttpsFilteringSettingsCatalog$M.intermediateRequiresReinstall;
                    ((api.o2.HttpsFilteringSettingsCatalog$p) state).$init(rootState, oA2);
                    block = 104; continue;
                case 30:
                    state = api.o2.HttpsFilteringSettingsCatalog$p.$allocate();
                    rootState = api.o2.HttpsFilteringSettingsCatalog$M.personalNotInstalled;
                    oA2 = api.o2.HttpsFilteringSettingsCatalog$M.intermediateNotInstalled;
                    ((api.o2.HttpsFilteringSettingsCatalog$p) state).$init(rootState, oA2);
                    block = 104; continue;
                case 31:
                    state = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) state).$init();
                    throw (Throwable) state;
                case 32:
                    magiskVersion = (rootState instanceof api.I5.RootState$a ? 1 : 0);
                    if (magiskVersion == 0) { block = 34; continue; }
                case 33:
                    state = api.o2.HttpsFilteringSettingsCatalog$M.g(state);
                    block = 104; continue;
                case 34:
                    iA0 = (rootState instanceof api.I5.RootState$c ? 1 : 0);
                    if (iA0 == 0) { block = 38; continue; }
                case 35:
                    if (o2 != null) { block = 37; continue; }
                case 36:
                    state = api.o2.HttpsFilteringSettingsCatalog$p.$allocate();
                    rootState = api.o2.HttpsFilteringSettingsCatalog$M.personalNotInstalled;
                    oA2 = api.o2.HttpsFilteringSettingsCatalog$M.intermediateNotInstalled;
                    ((api.o2.HttpsFilteringSettingsCatalog$p) state).$init(rootState, oA2);
                    block = 104; continue;
                case 37:
                    state = api.o2.HttpsFilteringSettingsCatalog$p.$allocate();
                    rootState = api.o2.HttpsFilteringSettingsCatalog$M.personalNotInstalled;
                    oA2 = api.o2.HttpsFilteringSettingsCatalog$M.intermediateRequiresReinstall;
                    ((api.o2.HttpsFilteringSettingsCatalog$p) state).$init(rootState, oA2);
                    block = 104; continue;
                case 38:
                    state = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) state).$init();
                    throw (Throwable) state;
                case 39:
                    i0 = (rootState instanceof api.I5.RootState$a ? 1 : 0);
                    if (i0 == 0) { block = 41; continue; }
                case 40:
                    state = api.o2.HttpsFilteringSettingsCatalog$M.g(state);
                    block = 104; continue;
                case 41:
                    iA0 = (rootState instanceof api.I5.RootState$c ? 1 : 0);
                    if (iA0 == 0) { block = 53; continue; }
                case 42:
                    if (o1 == null) { block = 52; continue; }
                case 43:
                    if (o2 != null) { block = 45; continue; }
                case 44:
                    block = 52; continue;
                case 45:
                    state = api.J.RootGeneration.Companion;
                    rootState = bridge.Runtime.cast(rootState, api.I5.RootState$c.class);
                    rootState = ((api.I5.RootState$c) rootState).a();
                    state = ((api.J.RootGeneration$a) state).a(rootState, magiskVersion);
                    rootState = api.o2.HttpsFilteringSettingsCatalog$a$M$a.a;
                    iA0 = ((api.java.lang.Enum) state).ordinal();
                    iA0 = ((int[]) rootState)[iA0];
                    iA1 = 1;
                    if (iA0 == iA1) { block = 51; continue; }
                case 46:
                    if (iA0 == i4) { block = 50; continue; }
                case 47:
                    iA1 = 3;
                    if (iA0 != iA1) { block = 49; continue; }
                case 48:
                    block = 50; continue;
                case 49:
                    state = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) state).$init();
                    throw (Throwable) state;
                case 50:
                    state = api.o2.HttpsFilteringSettingsCatalog$p.$allocate();
                    rootState = api.o2.HttpsFilteringSettingsCatalog$M.d(o2);
                    oA2 = api.o2.HttpsFilteringSettingsCatalog$M.personalRequiresReinstall;
                    ((api.o2.HttpsFilteringSettingsCatalog$p) state).$init(rootState, oA2);
                    block = 104; continue;
                case 51:
                    state = api.o2.HttpsFilteringSettingsCatalog$p.$allocate();
                    rootState = api.o2.HttpsFilteringSettingsCatalog$M.f(o1);
                    oA2 = api.o2.HttpsFilteringSettingsCatalog$M.d(o2);
                    ((api.o2.HttpsFilteringSettingsCatalog$p) state).$init(rootState, oA2);
                    block = 104; continue;
                case 52:
                    state = api.o2.HttpsFilteringSettingsCatalog$p.$allocate();
                    rootState = api.o2.HttpsFilteringSettingsCatalog$M.personalNotInstalled;
                    oA2 = api.o2.HttpsFilteringSettingsCatalog$M.intermediateNotInstalled;
                    ((api.o2.HttpsFilteringSettingsCatalog$p) state).$init(rootState, oA2);
                    block = 104; continue;
                case 53:
                    state = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) state).$init();
                    throw (Throwable) state;
                case 54:
                    magiskVersion = (rootState instanceof api.I5.RootState$a ? 1 : 0);
                    if (magiskVersion == 0) { block = 56; continue; }
                case 55:
                    state = api.o2.HttpsFilteringSettingsCatalog$M.g(state);
                    block = 104; continue;
                case 56:
                    iA0 = (rootState instanceof api.I5.RootState$c ? 1 : 0);
                    if (iA0 == 0) { block = 62; continue; }
                case 57:
                    if (o1 == null) { block = 61; continue; }
                case 58:
                    if (o2 != null) { block = 60; continue; }
                case 59:
                    block = 61; continue;
                case 60:
                    state = api.o2.HttpsFilteringSettingsCatalog$p.$allocate();
                    rootState = api.o2.HttpsFilteringSettingsCatalog$M.f(o1);
                    oA2 = api.o2.HttpsFilteringSettingsCatalog$M.d(o2);
                    ((api.o2.HttpsFilteringSettingsCatalog$p) state).$init(rootState, oA2);
                    block = 104; continue;
                case 61:
                    state = api.o2.HttpsFilteringSettingsCatalog$p.$allocate();
                    rootState = api.o2.HttpsFilteringSettingsCatalog$M.personalNotInstalled;
                    oA2 = api.o2.HttpsFilteringSettingsCatalog$M.intermediateNotInstalled;
                    ((api.o2.HttpsFilteringSettingsCatalog$p) state).$init(rootState, oA2);
                    block = 104; continue;
                case 62:
                    state = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) state).$init();
                    throw (Throwable) state;
                case 63:
                    iA0 = (rootState instanceof api.I5.RootState$a ? 1 : 0);
                    if (iA0 == 0) { block = 67; continue; }
                case 64:
                    if (o1 != null) { block = 66; continue; }
                case 65:
                    state = api.o2.HttpsFilteringSettingsCatalog$p.$allocate();
                    rootState = api.o2.HttpsFilteringSettingsCatalog$M.personalNotInstalled;
                    ((api.o2.HttpsFilteringSettingsCatalog$p) state).$init(rootState, o0);
                    block = 104; continue;
                case 66:
                    state = api.o2.HttpsFilteringSettingsCatalog$p.$allocate();
                    rootState = api.o2.HttpsFilteringSettingsCatalog$M.f(o1);
                    ((api.o2.HttpsFilteringSettingsCatalog$p) state).$init(rootState, o0);
                    block = 104; continue;
                case 67:
                    iA0 = (rootState instanceof api.I5.RootState$c ? 1 : 0);
                    if (iA0 == 0) { block = 76; continue; }
                case 68:
                    if (o1 == null) { block = 75; continue; }
                case 69:
                    if (o2 != null) { block = 71; continue; }
                case 70:
                    block = 75; continue;
                case 71:
                    iA0 = api.o2.HttpsFilteringSettingsCatalog$M.e(o1);
                    if (iA0 == 0) { block = 73; continue; }
                case 72:
                    state = api.o2.HttpsFilteringSettingsCatalog$M.personalRequiresReinstall;
                    block = 74; continue;
                case 73:
                    state = api.o2.SettingText$a.$allocate();
                    iA1 = api.o2.HttpsFilteringSettingsCatalog$M.attentionPaint;
                    oA2 = api.o2.SettingText$g.$allocate();
                    i1 = api.e.l.Dk;
                    ((api.o2.SettingText$g) oA2).$init(i1, o0, i4, o0);
                    ((api.o2.SettingText$a) state).$init(iA1, oA2);
                case 74:
                    rootState = api.o2.HttpsFilteringSettingsCatalog$p.$allocate();
                    oA2 = api.o2.HttpsFilteringSettingsCatalog$M.d(o2);
                    ((api.o2.HttpsFilteringSettingsCatalog$p) rootState).$init(oA2, state);
                    state = rootState;
                    block = 104; continue;
                case 75:
                    state = api.o2.HttpsFilteringSettingsCatalog$p.$allocate();
                    rootState = api.o2.HttpsFilteringSettingsCatalog$M.personalNotInstalled;
                    oA2 = api.o2.HttpsFilteringSettingsCatalog$M.intermediateNotInstalled;
                    ((api.o2.HttpsFilteringSettingsCatalog$p) state).$init(rootState, oA2);
                    block = 104; continue;
                case 76:
                    state = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) state).$init();
                    throw (Throwable) state;
                case 77:
                    magiskVersion = (rootState instanceof api.I5.RootState$a ? 1 : 0);
                    if (magiskVersion == 0) { block = 79; continue; }
                case 78:
                    state = api.o2.HttpsFilteringSettingsCatalog$M.g(state);
                    block = 104; continue;
                case 79:
                    iA0 = (rootState instanceof api.I5.RootState$c ? 1 : 0);
                    if (iA0 == 0) { block = 83; continue; }
                case 80:
                    if (o2 != null) { block = 82; continue; }
                case 81:
                    state = api.o2.HttpsFilteringSettingsCatalog$p.$allocate();
                    rootState = api.o2.HttpsFilteringSettingsCatalog$M.personalNotInstalled;
                    oA2 = api.o2.HttpsFilteringSettingsCatalog$M.intermediateNotInstalled;
                    ((api.o2.HttpsFilteringSettingsCatalog$p) state).$init(rootState, oA2);
                    block = 104; continue;
                case 82:
                    state = api.o2.HttpsFilteringSettingsCatalog$p.$allocate();
                    iA1 = api.e.l.Ak;
                    magiskVersion = api.e.l.Gk;
                    rootState = api.o2.HttpsFilteringSettingsCatalog$M.c(iA1, magiskVersion, o2);
                    oA2 = api.o2.HttpsFilteringSettingsCatalog$M.personalNotInstalled;
                    ((api.o2.HttpsFilteringSettingsCatalog$p) state).$init(rootState, oA2);
                    block = 104; continue;
                case 83:
                    state = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) state).$init();
                    throw (Throwable) state;
                case 84:
                    magiskVersion = (rootState instanceof api.I5.RootState$a ? 1 : 0);
                    if (magiskVersion == 0) { block = 86; continue; }
                case 85:
                    state = api.o2.HttpsFilteringSettingsCatalog$M.g(state);
                    block = 104; continue;
                case 86:
                    iA0 = (rootState instanceof api.I5.RootState$c ? 1 : 0);
                    if (iA0 == 0) { block = 88; continue; }
                case 87:
                    state = api.o2.HttpsFilteringSettingsCatalog$p.$allocate();
                    rootState = api.o2.HttpsFilteringSettingsCatalog$M.personalRequiresReinstall;
                    oA2 = api.o2.HttpsFilteringSettingsCatalog$M.intermediateNotInstalled;
                    ((api.o2.HttpsFilteringSettingsCatalog$p) state).$init(rootState, oA2);
                    block = 104; continue;
                case 88:
                    state = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) state).$init();
                    throw (Throwable) state;
                case 89:
                    iA0 = (rootState instanceof api.I5.RootState$a ? 1 : 0);
                    if (iA0 == 0) { block = 94; continue; }
                case 90:
                    state = api.o2.HttpsFilteringSettingsCatalog$p.$allocate();
                    if (o1 != null) { block = 92; continue; }
                case 91:
                    rootState = api.o2.HttpsFilteringSettingsCatalog$M.personalNotInstalled;
                    block = 93; continue;
                case 92:
                    rootState = api.o2.HttpsFilteringSettingsCatalog$M.f(o1);
                case 93:
                    ((api.o2.HttpsFilteringSettingsCatalog$p) state).$init(rootState, o0);
                    block = 104; continue;
                case 94:
                    iA0 = (rootState instanceof api.I5.RootState$c ? 1 : 0);
                    if (iA0 == 0) { block = 99; continue; }
                case 95:
                    state = api.o2.HttpsFilteringSettingsCatalog$p.$allocate();
                    if (o1 != null) { block = 97; continue; }
                case 96:
                    rootState = api.o2.HttpsFilteringSettingsCatalog$M.personalNotInstalled;
                    block = 98; continue;
                case 97:
                    rootState = api.o2.HttpsFilteringSettingsCatalog$M.f(o1);
                case 98:
                    oA2 = api.o2.HttpsFilteringSettingsCatalog$M.intermediateNotInstalled;
                    ((api.o2.HttpsFilteringSettingsCatalog$p) state).$init(rootState, oA2);
                    block = 104; continue;
                case 99:
                    state = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) state).$init();
                    throw (Throwable) state;
                case 100:
                    iA0 = (rootState instanceof api.I5.RootState$a ? 1 : 0);
                    if (iA0 == 0) { block = 102; continue; }
                case 101:
                    state = api.o2.HttpsFilteringSettingsCatalog$p.$allocate();
                    rootState = api.o2.HttpsFilteringSettingsCatalog$M.personalNotInstalled;
                    ((api.o2.HttpsFilteringSettingsCatalog$p) state).$init(rootState, o0);
                    block = 104; continue;
                case 102:
                    iA0 = (rootState instanceof api.I5.RootState$c ? 1 : 0);
                    if (iA0 == 0) { block = 105; continue; }
                case 103:
                    state = api.o2.HttpsFilteringSettingsCatalog$p.$allocate();
                    rootState = api.o2.HttpsFilteringSettingsCatalog$M.personalNotInstalled;
                    oA2 = api.o2.HttpsFilteringSettingsCatalog$M.intermediateNotInstalled;
                    ((api.o2.HttpsFilteringSettingsCatalog$p) state).$init(rootState, oA2);
                case 104:
                    return state;
                case 105:
                    state = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) state).$init();
                    throw (Throwable) state;
            }
        }
    }

    /** c(IILjava/util/Date;)Lo2/F0; */
    public static Object c(int installedResId, int reinstallResId, Object date) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA0 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.o2.HttpsFilteringSettingsCatalog$M.e(date);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    oA0 = api.o2.SettingText$a.$allocate();
                    iA2 = api.o2.HttpsFilteringSettingsCatalog$M.attentionPaint;
                    o0 = api.o2.SettingText$g.$allocate();
                    i1 = 2;
                    i2 = 0;
                    o2 = null;
                    ((api.o2.SettingText$g) o0).$init(reinstallResId, o2, i1, o2);
                    ((api.o2.SettingText$a) oA0).$init(iA2, o0);
                    block = 3; continue;
                case 2:
                    oA1 = api.o2.SettingText$a.$allocate();
                    i0 = api.o2.HttpsFilteringSettingsCatalog$M.descriptionPaint;
                    o1 = api.o2.SettingText$b.$allocate();
                    ((api.o2.SettingText$b) o1).$init(installedResId, date);
                    ((api.o2.SettingText$a) oA1).$init(i0, o1);
                    oA0 = oA1;
                case 3:
                    return oA0;
            }
        }
    }

    /** d(Ljava/util/Date;)Lo2/F0; */
    public static Object d(Object date) throws Throwable {
        int i0 = 0, i1 = 0;
        i0 = api.e.l.Ak;
        i1 = api.e.l.Ck;
        date = api.o2.HttpsFilteringSettingsCatalog$M.c(i0, i1, date);
        return date;
    }

    /** e(Ljava/util/Date;)Z */
    public static int e(Object arg1) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        o0 = api.java.util.Date.$allocate();
        ((api.java.util.Date) o0).$init();
        iA0 = ((api.java.util.Date) arg1).before(o0);
        return iA0;
    }

    /** f(Ljava/util/Date;)Lo2/F0; */
    public static Object f(Object date) throws Throwable {
        int i0 = 0, i1 = 0;
        i0 = api.e.l.Ek;
        i1 = api.e.l.Gk;
        date = api.o2.HttpsFilteringSettingsCatalog$M.c(i0, i1, date);
        return date;
    }

    /** g(LJ/c;)Lo2/p; */
    public static Object g(Object certificateState) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        o0 = api.o2.HttpsFilteringSettingsCatalog$M.LOG;
        certificateState = ((api.java.lang.Enum) certificateState).name();
        o1 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o1).$init();
        o2 = "Suspicious configuration was received with state =[";
        ((api.java.lang.StringBuilder) o1).append(o2);
        ((api.java.lang.StringBuilder) o1).append(certificateState);
        certificateState = "]";
        ((api.java.lang.StringBuilder) o1).append(certificateState);
        certificateState = ((api.java.lang.StringBuilder) o1).$toString();
        ((api.C3.AsyncLoggerDecorator) o0).info(certificateState);
        certificateState = api.o2.HttpsFilteringSettingsCatalog$p.$allocate();
        o0 = api.o2.HttpsFilteringSettingsCatalog$M.personalNotInstalled;
        i1 = 0;
        o1 = null;
        ((api.o2.HttpsFilteringSettingsCatalog$p) certificateState).$init(o0, o1);
        return certificateState;
    }
}
