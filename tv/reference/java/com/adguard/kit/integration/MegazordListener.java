package com.adguard.kit.integration;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: com.adguard.kit.integration.c, reason: use source file name */
/* JADX INFO: compiled from: MegazordListener.java */
/* JADX INFO: loaded from: classes.dex */
public interface MegazordListener extends IInterface {

    /* JADX INFO: renamed from: com.adguard.kit.integration.c$b */
    /* JADX INFO: compiled from: MegazordListener.java */
    public static class b {
        /* JADX INFO: renamed from: c */
        public static <T> T m11800c(Parcel parcel, Parcelable.Creator<T> creator) {
            if (parcel.readInt() != 0) {
                return creator.createFromParcel(parcel);
            }
            return null;
        }

        /* JADX INFO: renamed from: d */
        public static <T extends Parcelable> void m11801d(Parcel parcel, T t9, int i9) {
            if (t9 == null) {
                parcel.writeInt(0);
            } else {
                parcel.writeInt(1);
                t9.writeToParcel(parcel, i9);
            }
        }
    }

    /* JADX INFO: renamed from: g */
    Bundle mo11778g(byte b9);

    /* JADX INFO: renamed from: h0 */
    void mo11779h0(byte b9);

    /* JADX INFO: renamed from: v */
    void mo11780v(byte b9, Bundle bundle);

    /* JADX INFO: renamed from: com.adguard.kit.integration.c$a */
    /* JADX INFO: compiled from: MegazordListener.java */
    public static abstract class a extends Binder implements MegazordListener {

        /* JADX INFO: renamed from: com.adguard.kit.integration.c$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MegazordListener.java */
        public static class C7788a implements MegazordListener {

            /* JADX INFO: renamed from: c */
            public IBinder f10720c;

            public C7788a(IBinder iBinder) {
                this.f10720c = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f10720c;
            }
        }

        public a() {
            attachInterface(this, "com.adguard.kit.integration.MegazordListener");
        }

        /* JADX INFO: renamed from: n0 */
        public static MegazordListener m11797n0(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.adguard.kit.integration.MegazordListener");
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof MegazordListener)) ? new C7788a(iBinder) : (MegazordListener) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i9, Parcel parcel, Parcel parcel2, int i10) {
            if (i9 >= 1 && i9 <= 16777215) {
                parcel.enforceInterface("com.adguard.kit.integration.MegazordListener");
            }
            if (i9 == 1598968902) {
                parcel2.writeString("com.adguard.kit.integration.MegazordListener");
                return true;
            }
            if (i9 == 1) {
                Bundle bundleMo11778g = mo11778g(parcel.readByte());
                parcel2.writeNoException();
                b.m11801d(parcel2, bundleMo11778g, 1);
            } else if (i9 == 2) {
                mo11779h0(parcel.readByte());
                parcel2.writeNoException();
            } else {
                if (i9 != 3) {
                    return super.onTransact(i9, parcel, parcel2, i10);
                }
                byte b9 = parcel.readByte();
                Bundle bundle = (Bundle) b.m11800c(parcel, Bundle.CREATOR);
                mo11780v(b9, bundle);
                parcel2.writeNoException();
                b.m11801d(parcel2, bundle, 1);
            }
            return true;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }
    }
}
