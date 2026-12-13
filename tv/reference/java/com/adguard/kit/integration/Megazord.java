package com.adguard.kit.integration;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public interface Megazord extends IInterface {

    /* JADX INFO: renamed from: com.adguard.kit.integration.Megazord$b */
    public static class C4188b {
        /* JADX INFO: renamed from: c */
        public static <T> T m11771c(Parcel parcel, Parcelable.Creator<T> creator) {
            if (parcel.readInt() != 0) {
                return creator.createFromParcel(parcel);
            }
            return null;
        }

        /* JADX INFO: renamed from: d */
        public static <T extends Parcelable> void m11772d(Parcel parcel, T t9, int i9) {
            if (t9 == null) {
                parcel.writeInt(0);
            } else {
                parcel.writeInt(1);
                t9.writeToParcel(parcel, i9);
            }
        }
    }

    /* JADX INFO: renamed from: C */
    void m11763C(byte b9);

    /* JADX INFO: renamed from: J */
    Bundle mo11764J(byte b9);

    /* JADX INFO: renamed from: W */
    boolean mo11765W(MegazordListener megazordListener);

    /* JADX INFO: renamed from: d */
    boolean mo11766d(MegazordListener megazordListener);

    /* JADX INFO: renamed from: o */
    Bundle m11767o(byte b9);

    /* JADX INFO: renamed from: com.adguard.kit.integration.Megazord$a */
    public static abstract class AbstractBinderC4187a extends Binder implements Megazord {

        /* JADX INFO: renamed from: com.adguard.kit.integration.Megazord$a$a */
        public static class a implements Megazord {

            /* JADX INFO: renamed from: c */
            public IBinder f10688c;

            public a(IBinder iBinder) {
                this.f10688c = iBinder;
            }

            @Override // com.adguard.kit.integration.Megazord
            /* JADX INFO: renamed from: J */
            public Bundle mo11764J(byte b9) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.adguard.kit.integration.Megazord");
                    parcelObtain.writeByte(b9);
                    this.f10688c.transact(4, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return (Bundle) C4188b.m11771c(parcelObtain2, Bundle.CREATOR);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.adguard.kit.integration.Megazord
            /* JADX INFO: renamed from: W */
            public boolean mo11765W(MegazordListener megazordListener) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.adguard.kit.integration.Megazord");
                    parcelObtain.writeStrongInterface(megazordListener);
                    this.f10688c.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f10688c;
            }

            @Override // com.adguard.kit.integration.Megazord
            /* JADX INFO: renamed from: d */
            public boolean mo11766d(MegazordListener megazordListener) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.adguard.kit.integration.Megazord");
                    parcelObtain.writeStrongInterface(megazordListener);
                    this.f10688c.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        public AbstractBinderC4187a() {
            attachInterface(this, "com.adguard.kit.integration.Megazord");
        }

        /* JADX INFO: renamed from: n0 */
        public static Megazord m11768n0(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.adguard.kit.integration.Megazord");
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof Megazord)) ? new a(iBinder) : (Megazord) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i9, Parcel parcel, Parcel parcel2, int i10) {
            if (i9 >= 1 && i9 <= 16777215) {
                parcel.enforceInterface("com.adguard.kit.integration.Megazord");
            }
            if (i9 == 1598968902) {
                parcel2.writeString("com.adguard.kit.integration.Megazord");
                return true;
            }
            if (i9 == 1) {
                boolean zMo11765W = mo11765W(MegazordListener.a.m11797n0(parcel.readStrongBinder()));
                parcel2.writeNoException();
                parcel2.writeInt(zMo11765W ? 1 : 0);
            } else if (i9 == 2) {
                boolean zMo11766d = mo11766d(MegazordListener.a.m11797n0(parcel.readStrongBinder()));
                parcel2.writeNoException();
                parcel2.writeInt(zMo11766d ? 1 : 0);
            } else if (i9 == 3) {
                Bundle bundleM11767o = m11767o(parcel.readByte());
                parcel2.writeNoException();
                C4188b.m11772d(parcel2, bundleM11767o, 1);
            } else if (i9 == 4) {
                Bundle bundleMo11764J = mo11764J(parcel.readByte());
                parcel2.writeNoException();
                C4188b.m11772d(parcel2, bundleMo11764J, 1);
            } else {
                if (i9 != 5) {
                    return super.onTransact(i9, parcel, parcel2, i10);
                }
                m11763C(parcel.readByte());
                parcel2.writeNoException();
            }
            return true;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }
    }
}
