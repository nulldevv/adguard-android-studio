package lowered.androidx.core.view;

/** androidx.core.view.WindowInsetsCompat$TypeImpl30 */
public final class WindowInsetsCompat$TypeImpl30 {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** toPlatformType(I)I */
    public static int toPlatformType(int arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    i1 = 1;
                    i2 = i1;
                case 1:
                    i3 = 256;
                    if (i2 > i3) { block = 22; continue; }
                case 2:
                    i3 = arg1 & i2;
                    if (i3 == 0) { block = 21; continue; }
                case 3:
                    if (i2 == i1) { block = 20; continue; }
                case 4:
                    i3 = 2;
                    if (i2 == i3) { block = 19; continue; }
                case 5:
                    i3 = 4;
                    if (i2 == i3) { block = 18; continue; }
                case 6:
                    i3 = 8;
                    if (i2 == i3) { block = 17; continue; }
                case 7:
                    i3 = 16;
                    if (i2 == i3) { block = 16; continue; }
                case 8:
                    i3 = 32;
                    if (i2 == i3) { block = 15; continue; }
                case 9:
                    i3 = 64;
                    if (i2 == i3) { block = 14; continue; }
                case 10:
                    i3 = 128;
                    if (i2 == i3) { block = 12; continue; }
                case 11:
                    block = 21; continue;
                case 12:
                    i3 = api.androidx.core.view.F0.a();
                case 13:
                    i0 = i0 | i3;
                    block = 21; continue;
                case 14:
                    i3 = api.androidx.core.view.E0.a();
                    block = 13; continue;
                case 15:
                    i3 = api.androidx.core.view.D0.a();
                    block = 13; continue;
                case 16:
                    i3 = api.androidx.core.view.C0.a();
                    block = 13; continue;
                case 17:
                    i3 = api.androidx.core.view.x.a();
                    block = 13; continue;
                case 18:
                    i3 = api.androidx.core.view.B0.a();
                    block = 13; continue;
                case 19:
                    i3 = api.androidx.core.view.A0.a();
                    block = 13; continue;
                case 20:
                    i3 = api.androidx.core.view.z0.a();
                    block = 13; continue;
                case 21:
                    i2 = i2 << 1;
                    block = 1; continue;
                case 22:
                    return i0;
            }
        }
    }
}
