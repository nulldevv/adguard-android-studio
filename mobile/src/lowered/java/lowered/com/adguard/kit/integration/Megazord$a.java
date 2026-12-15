package lowered.com.adguard.kit.integration;

/** Megazord.java (com.adguard.kit.integration.Megazord$a) */
public final class Megazord$a {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        ((api.android.os.Binder) self).$init();
        o0 = "com.adguard.kit.integration.Megazord";
        ((api.android.os.Binder) self).attachInterface(self, o0);
        return;
    }

    /** n0(Landroid/os/IBinder;)Lcom/adguard/kit/integration/Megazord; */
    public static Object n0(Object arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA0 = 0;
                    arg1 = null;
                    return arg1;
                case 2:
                    o0 = "com.adguard.kit.integration.Megazord";
                    o0 = ((api.android.os.IBinder) arg1).queryLocalInterface(o0);
                    if (o0 == null) { block = 5; continue; }
                case 3:
                    i1 = (o0 instanceof api.com.adguard.kit.integration.Megazord ? 1 : 0);
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    o0 = bridge.Runtime.cast(o0, api.com.adguard.kit.integration.Megazord.class);
                    return o0;
                case 5:
                    o0 = api.com.adguard.kit.integration.Megazord$a$a.$allocate();
                    ((api.com.adguard.kit.integration.Megazord$a$a) o0).$init(arg1);
                    return o0;
            }
        }
    }

    /** asBinder()Landroid/os/IBinder; */
    public static Object asBinder(Object self) throws Throwable {
        return self;
    }

    /** onTransact(ILandroid/os/Parcel;Landroid/os/Parcel;I)Z */
    public static int onTransact(Object self, int arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "com.adguard.kit.integration.Megazord";
                    i1 = 1;
                    if (arg1 < i1) { block = 3; continue; }
                case 1:
                    i2 = 0xffffff;
                    if (arg1 > i2) { block = 3; continue; }
                case 2:
                    ((api.android.os.Parcel) arg2).enforceInterface(o0);
                case 3:
                    i2 = 0x5f4e5446;
                    if (arg1 == i2) { block = 16; continue; }
                case 4:
                    if (arg1 == i1) { block = 14; continue; }
                case 5:
                    i0 = 2;
                    if (arg1 == i0) { block = 13; continue; }
                case 6:
                    i0 = 3;
                    if (arg1 == i0) { block = 12; continue; }
                case 7:
                    i0 = 4;
                    if (arg1 == i0) { block = 11; continue; }
                case 8:
                    i0 = 5;
                    if (arg1 == i0) { block = 10; continue; }
                case 9:
                    arg1 = ((api.android.os.Binder) self).$parent$onTransact(arg1, arg2, arg3, arg4);
                    return arg1;
                case 10:
                    arg1 = ((api.android.os.Parcel) arg2).readByte();
                    ((api.com.adguard.kit.integration.Megazord) self).E(arg1);
                    ((api.android.os.Parcel) arg3).writeNoException();
                    block = 15; continue;
                case 11:
                    arg1 = ((api.android.os.Parcel) arg2).readByte();
                    oA1 = ((api.com.adguard.kit.integration.Megazord) self).L(arg1);
                    ((api.android.os.Parcel) arg3).writeNoException();
                    api.com.adguard.kit.integration.Megazord$b.b(arg3, oA1, i1);
                    block = 15; continue;
                case 12:
                    arg1 = ((api.android.os.Parcel) arg2).readByte();
                    oA1 = ((api.com.adguard.kit.integration.Megazord) self).q(arg1);
                    ((api.android.os.Parcel) arg3).writeNoException();
                    api.com.adguard.kit.integration.Megazord$b.b(arg3, oA1, i1);
                    block = 15; continue;
                case 13:
                    oA1 = ((api.android.os.Parcel) arg2).readStrongBinder();
                    oA1 = api.com.adguard.kit.integration.MegazordListener$a.n0(oA1);
                    arg1 = ((api.com.adguard.kit.integration.Megazord) self).f(oA1);
                    ((api.android.os.Parcel) arg3).writeNoException();
                    ((api.android.os.Parcel) arg3).writeInt(arg1);
                    block = 15; continue;
                case 14:
                    oA1 = ((api.android.os.Parcel) arg2).readStrongBinder();
                    oA1 = api.com.adguard.kit.integration.MegazordListener$a.n0(oA1);
                    arg1 = ((api.com.adguard.kit.integration.Megazord) self).X(oA1);
                    ((api.android.os.Parcel) arg3).writeNoException();
                    ((api.android.os.Parcel) arg3).writeInt(arg1);
                case 15:
                    return i1;
                case 16:
                    ((api.android.os.Parcel) arg3).writeString(o0);
                    return i1;
            }
        }
    }
}
