package android.support.v4.os;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.RestrictTo;
import ch.qos.logback.core.CoreConstants;

/* JADX INFO: renamed from: android.support.v4.os.a, reason: use source file name */
/* JADX INFO: compiled from: IResultReceiver.java */
/* JADX INFO: loaded from: classes.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public interface IResultReceiver extends IInterface {

    /* JADX INFO: renamed from: b */
    public static final String f7320b = "android$support$v4$os$IResultReceiver".replace(CoreConstants.DOLLAR, CoreConstants.DOT);

    /* JADX INFO: renamed from: android.support.v4.os.a$b */
    /* JADX INFO: compiled from: IResultReceiver.java */
    public static class b {
        /* JADX INFO: renamed from: c */
        public static <T> T m9158c(Parcel parcel, Parcelable.Creator<T> creator) {
            if (parcel.readInt() != 0) {
                return creator.createFromParcel(parcel);
            }
            return null;
        }

        /* JADX INFO: renamed from: d */
        public static <T extends Parcelable> void m9159d(Parcel parcel, T t9, int i9) {
            if (t9 == null) {
                parcel.writeInt(0);
            } else {
                parcel.writeInt(1);
                t9.writeToParcel(parcel, i9);
            }
        }
    }

    /* JADX INFO: renamed from: l0 */
    void mo9154l0(int i9, Bundle bundle);

    /* JADX INFO: renamed from: android.support.v4.os.a$a */
    /* JADX INFO: compiled from: IResultReceiver.java */
    public static abstract class a extends Binder implements IResultReceiver {

        /* JADX INFO: renamed from: android.support.v4.os.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: IResultReceiver.java */
        public static class C7748a implements IResultReceiver {

            /* JADX INFO: renamed from: c */
            public IBinder f7321c;

            public C7748a(IBinder iBinder) {
                this.f7321c = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f7321c;
            }

            @Override // android.support.v4.os.IResultReceiver
            /* JADX INFO: renamed from: l0 */
            public void mo9154l0(int i9, Bundle bundle) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IResultReceiver.f7320b);
                    parcelObtain.writeInt(i9);
                    b.m9159d(parcelObtain, bundle, 0);
                    this.f7321c.transact(1, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }
        }

        public a() {
            attachInterface(this, IResultReceiver.f7320b);
        }

        /* JADX INFO: renamed from: n0 */
        public static IResultReceiver m9155n0(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(IResultReceiver.f7320b);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IResultReceiver)) ? new C7748a(iBinder) : (IResultReceiver) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i9, Parcel parcel, Parcel parcel2, int i10) {
            String str = IResultReceiver.f7320b;
            if (i9 >= 1 && i9 <= 16777215) {
                parcel.enforceInterface(str);
            }
            if (i9 == 1598968902) {
                parcel2.writeString(str);
                return true;
            }
            if (i9 != 1) {
                return super.onTransact(i9, parcel, parcel2, i10);
            }
            mo9154l0(parcel.readInt(), (Bundle) b.m9158c(parcel, Bundle.CREATOR));
            return true;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }
    }
}
