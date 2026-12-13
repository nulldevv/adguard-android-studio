package com.adguard.kit.integration;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: com.adguard.kit.integration.c, reason: use source file name */
/* JADX INFO: compiled from: MegazordListener.java */
/* JADX INFO: loaded from: classes2.dex */
public interface MegazordListener extends IInterface {

    /* JADX INFO: renamed from: com.adguard.kit.integration.c$b */
    /* JADX INFO: compiled from: MegazordListener.java */
    public static class b {
        /* JADX INFO: renamed from: c */
        public static <T> T m23723c(Parcel parcel, Parcelable.Creator<T> creator) {
            if (parcel.readInt() != 0) {
                return creator.createFromParcel(parcel);
            }
            return null;
        }

        /* JADX INFO: renamed from: d */
        public static <T extends Parcelable> void m23724d(Parcel parcel, T t10, int i10) {
            if (t10 == null) {
                parcel.writeInt(0);
            } else {
                parcel.writeInt(1);
                t10.writeToParcel(parcel, i10);
            }
        }
    }

    /* JADX INFO: renamed from: h0 */
    void mo23701h0(byte b10);

    /* JADX INFO: renamed from: i */
    Bundle mo23702i(byte b10);

    /* JADX INFO: renamed from: x */
    void mo23703x(byte b10, Bundle bundle);

    /* JADX INFO: renamed from: com.adguard.kit.integration.c$a */
    /* JADX INFO: compiled from: MegazordListener.java */
    public static abstract class a extends Binder implements MegazordListener {

        /* JADX INFO: renamed from: com.adguard.kit.integration.c$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MegazordListener.java */
        public static class C11552a implements MegazordListener {

            /* JADX INFO: renamed from: c */
            public IBinder f25036c;

            public C11552a(IBinder iBinder) {
                this.f25036c = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f25036c;
            }
        }

        public a() {
            attachInterface(this, "com.adguard.kit.integration.MegazordListener");
        }

        /* JADX INFO: renamed from: n0 */
        public static MegazordListener m23720n0(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.adguard.kit.integration.MegazordListener");
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof MegazordListener)) ? new C11552a(iBinder) : (MegazordListener) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i10, Parcel parcel, Parcel parcel2, int i11) {
            if (i10 >= 1 && i10 <= 16777215) {
                parcel.enforceInterface("com.adguard.kit.integration.MegazordListener");
            }
            if (i10 == 1598968902) {
                parcel2.writeString("com.adguard.kit.integration.MegazordListener");
                return true;
            }
            if (i10 == 1) {
                Bundle bundleMo23702i = mo23702i(parcel.readByte());
                parcel2.writeNoException();
                b.m23724d(parcel2, bundleMo23702i, 1);
            } else if (i10 == 2) {
                mo23701h0(parcel.readByte());
                parcel2.writeNoException();
            } else {
                if (i10 != 3) {
                    return super.onTransact(i10, parcel, parcel2, i11);
                }
                byte b10 = parcel.readByte();
                Bundle bundle = (Bundle) b.m23723c(parcel, Bundle.CREATOR);
                mo23703x(b10, bundle);
                parcel2.writeNoException();
                b.m23724d(parcel2, bundle, 1);
            }
            return true;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }
    }
}
