package lowered.androidx.lifecycle;

/** Lifecycle.kt (androidx.lifecycle.Lifecycle$Event$Companion) */
public final class Lifecycle$Event$Companion {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** <init>(Lkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.androidx.lifecycle.Lifecycle$Event$Companion) self).$init();
        return;
    }

    /** downFrom(Landroidx/lifecycle/Lifecycle$State;)Landroidx/lifecycle/Lifecycle$Event; */
    public static Object downFrom(Object self, Object state) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "state";
                    api.kotlin.jvm.internal.Intrinsics.f(state, o0);
                    o0 = api.androidx.lifecycle.Lifecycle$Event$Companion$WhenMappings.$EnumSwitchMapping$0;
                    iA1 = ((api.java.lang.Enum) state).ordinal();
                    iA1 = ((int[]) o0)[iA1];
                    i0 = 1;
                    if (iA1 == i0) { block = 6; continue; }
                case 1:
                    i0 = 2;
                    if (iA1 == i0) { block = 5; continue; }
                case 2:
                    i0 = 3;
                    if (iA1 == i0) { block = 4; continue; }
                case 3:
                    iA1 = 0;
                    state = null;
                    block = 7; continue;
                case 4:
                    state = api.androidx.lifecycle.Lifecycle$Event.ON_PAUSE;
                    block = 7; continue;
                case 5:
                    state = api.androidx.lifecycle.Lifecycle$Event.ON_STOP;
                    block = 7; continue;
                case 6:
                    state = api.androidx.lifecycle.Lifecycle$Event.ON_DESTROY;
                case 7:
                    return state;
            }
        }
    }

    /** downTo(Landroidx/lifecycle/Lifecycle$State;)Landroidx/lifecycle/Lifecycle$Event; */
    public static Object downTo(Object self, Object state) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "state";
                    api.kotlin.jvm.internal.Intrinsics.f(state, o0);
                    o0 = api.androidx.lifecycle.Lifecycle$Event$Companion$WhenMappings.$EnumSwitchMapping$0;
                    iA1 = ((api.java.lang.Enum) state).ordinal();
                    iA1 = ((int[]) o0)[iA1];
                    i0 = 1;
                    if (iA1 == i0) { block = 6; continue; }
                case 1:
                    i0 = 2;
                    if (iA1 == i0) { block = 5; continue; }
                case 2:
                    i0 = 4;
                    if (iA1 == i0) { block = 4; continue; }
                case 3:
                    iA1 = 0;
                    state = null;
                    block = 7; continue;
                case 4:
                    state = api.androidx.lifecycle.Lifecycle$Event.ON_DESTROY;
                    block = 7; continue;
                case 5:
                    state = api.androidx.lifecycle.Lifecycle$Event.ON_PAUSE;
                    block = 7; continue;
                case 6:
                    state = api.androidx.lifecycle.Lifecycle$Event.ON_STOP;
                case 7:
                    return state;
            }
        }
    }

    /** upFrom(Landroidx/lifecycle/Lifecycle$State;)Landroidx/lifecycle/Lifecycle$Event; */
    public static Object upFrom(Object self, Object state) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "state";
                    api.kotlin.jvm.internal.Intrinsics.f(state, o0);
                    o0 = api.androidx.lifecycle.Lifecycle$Event$Companion$WhenMappings.$EnumSwitchMapping$0;
                    iA1 = ((api.java.lang.Enum) state).ordinal();
                    iA1 = ((int[]) o0)[iA1];
                    i0 = 1;
                    if (iA1 == i0) { block = 6; continue; }
                case 1:
                    i0 = 2;
                    if (iA1 == i0) { block = 5; continue; }
                case 2:
                    i0 = 5;
                    if (iA1 == i0) { block = 4; continue; }
                case 3:
                    iA1 = 0;
                    state = null;
                    block = 7; continue;
                case 4:
                    state = api.androidx.lifecycle.Lifecycle$Event.ON_CREATE;
                    block = 7; continue;
                case 5:
                    state = api.androidx.lifecycle.Lifecycle$Event.ON_RESUME;
                    block = 7; continue;
                case 6:
                    state = api.androidx.lifecycle.Lifecycle$Event.ON_START;
                case 7:
                    return state;
            }
        }
    }

    /** upTo(Landroidx/lifecycle/Lifecycle$State;)Landroidx/lifecycle/Lifecycle$Event; */
    public static Object upTo(Object self, Object state) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "state";
                    api.kotlin.jvm.internal.Intrinsics.f(state, o0);
                    o0 = api.androidx.lifecycle.Lifecycle$Event$Companion$WhenMappings.$EnumSwitchMapping$0;
                    iA1 = ((api.java.lang.Enum) state).ordinal();
                    iA1 = ((int[]) o0)[iA1];
                    i0 = 1;
                    if (iA1 == i0) { block = 6; continue; }
                case 1:
                    i0 = 2;
                    if (iA1 == i0) { block = 5; continue; }
                case 2:
                    i0 = 3;
                    if (iA1 == i0) { block = 4; continue; }
                case 3:
                    iA1 = 0;
                    state = null;
                    block = 7; continue;
                case 4:
                    state = api.androidx.lifecycle.Lifecycle$Event.ON_RESUME;
                    block = 7; continue;
                case 5:
                    state = api.androidx.lifecycle.Lifecycle$Event.ON_START;
                    block = 7; continue;
                case 6:
                    state = api.androidx.lifecycle.Lifecycle$Event.ON_CREATE;
                case 7:
                    return state;
            }
        }
    }
}
