package com.adguard.kit.integration;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes2.dex */
public interface Megazord extends IInterface {

    /* JADX INFO: renamed from: com.adguard.kit.integration.Megazord$b */
    public static class C6776b {
        /* JADX INFO: renamed from: c */
        public static <T> T m23694c(Parcel parcel, Parcelable.Creator<T> creator) {
            if (parcel.readInt() != 0) {
                return creator.createFromParcel(parcel);
            }
            return null;
        }

        /* JADX INFO: renamed from: d */
        public static <T extends Parcelable> void m23695d(Parcel parcel, T t10, int i10) {
            if (t10 == null) {
                parcel.writeInt(0);
            } else {
                parcel.writeInt(1);
                t10.writeToParcel(parcel, i10);
            }
        }
    }

    /* JADX INFO: renamed from: E */
    void m23686E(byte b10);

    /* JADX INFO: renamed from: L */
    Bundle mo23687L(byte b10);

    /* JADX INFO: renamed from: X */
    boolean mo23688X(MegazordListener megazordListener);

    /* JADX INFO: renamed from: f */
    boolean mo23689f(MegazordListener megazordListener);

    /* JADX INFO: renamed from: q */
    Bundle m23690q(byte b10);

    /* JADX INFO: renamed from: com.adguard.kit.integration.Megazord$a */
    public static abstract class AbstractBinderC6775a extends Binder implements Megazord {

        /* JADX INFO: renamed from: com.adguard.kit.integration.Megazord$a$a */
        public static class a implements Megazord {

            /* JADX INFO: renamed from: c */
            public IBinder f25004c;

            public a(IBinder iBinder) {
                this.f25004c = iBinder;
            }

            @Override // com.adguard.kit.integration.Megazord
            /* JADX INFO: renamed from: L */
            public Bundle mo23687L(byte b10) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.adguard.kit.integration.Megazord");
                    parcelObtain.writeByte(b10);
                    this.f25004c.transact(4, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return (Bundle) C6776b.m23694c(parcelObtain2, Bundle.CREATOR);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.adguard.kit.integration.Megazord
            /* JADX INFO: renamed from: X */
            public boolean mo23688X(MegazordListener megazordListener) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.adguard.kit.integration.Megazord");
                    parcelObtain.writeStrongInterface(megazordListener);
                    this.f25004c.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f25004c;
            }

            @Override // com.adguard.kit.integration.Megazord
            /* JADX INFO: renamed from: f */
            public boolean mo23689f(MegazordListener megazordListener) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.adguard.kit.integration.Megazord");
                    parcelObtain.writeStrongInterface(megazordListener);
                    this.f25004c.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        public AbstractBinderC6775a() {
            attachInterface(this, "com.adguard.kit.integration.Megazord");
        }

        /* JADX INFO: renamed from: n0 */
        public static Megazord m23691n0(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.adguard.kit.integration.Megazord");
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof Megazord)) ? new a(iBinder) : (Megazord) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i10, Parcel parcel, Parcel parcel2, int i11) {
            if (i10 >= 1 && i10 <= 16777215) {
                parcel.enforceInterface("com.adguard.kit.integration.Megazord");
            }
            if (i10 == 1598968902) {
                parcel2.writeString("com.adguard.kit.integration.Megazord");
                return true;
            }
            if (i10 == 1) {
                boolean zMo23688X = mo23688X(MegazordListener.a.m23720n0(parcel.readStrongBinder()));
                parcel2.writeNoException();
                parcel2.writeInt(zMo23688X ? 1 : 0);
            } else if (i10 == 2) {
                boolean zMo23689f = mo23689f(MegazordListener.a.m23720n0(parcel.readStrongBinder()));
                parcel2.writeNoException();
                parcel2.writeInt(zMo23689f ? 1 : 0);
            } else if (i10 == 3) {
                Bundle bundleM23690q = m23690q(parcel.readByte());
                parcel2.writeNoException();
                C6776b.m23695d(parcel2, bundleM23690q, 1);
            } else if (i10 == 4) {
                Bundle bundleMo23687L = mo23687L(parcel.readByte());
                parcel2.writeNoException();
                C6776b.m23695d(parcel2, bundleMo23687L, 1);
            } else {
                if (i10 != 5) {
                    return super.onTransact(i10, parcel, parcel2, i11);
                }
                m23686E(parcel.readByte());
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
