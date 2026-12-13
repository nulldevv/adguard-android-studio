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
    public static final String f13201b = "android$support$v4$os$IResultReceiver".replace(CoreConstants.DOLLAR, CoreConstants.DOT);

    /* JADX INFO: renamed from: android.support.v4.os.a$b */
    /* JADX INFO: compiled from: IResultReceiver.java */
    public static class b {
        /* JADX INFO: renamed from: c */
        public static <T> T m14808c(Parcel parcel, Parcelable.Creator<T> creator) {
            if (parcel.readInt() != 0) {
                return creator.createFromParcel(parcel);
            }
            return null;
        }

        /* JADX INFO: renamed from: d */
        public static <T extends Parcelable> void m14809d(Parcel parcel, T t10, int i10) {
            if (t10 == null) {
                parcel.writeInt(0);
            } else {
                parcel.writeInt(1);
                t10.writeToParcel(parcel, i10);
            }
        }
    }

    /* JADX INFO: renamed from: l0 */
    void mo14804l0(int i10, Bundle bundle);

    /* JADX INFO: renamed from: android.support.v4.os.a$a */
    /* JADX INFO: compiled from: IResultReceiver.java */
    public static abstract class a extends Binder implements IResultReceiver {

        /* JADX INFO: renamed from: android.support.v4.os.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: IResultReceiver.java */
        public static class C11029a implements IResultReceiver {

            /* JADX INFO: renamed from: c */
            public IBinder f13202c;

            public C11029a(IBinder iBinder) {
                this.f13202c = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f13202c;
            }

            @Override // android.support.v4.os.IResultReceiver
            /* JADX INFO: renamed from: l0 */
            public void mo14804l0(int i10, Bundle bundle) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IResultReceiver.f13201b);
                    parcelObtain.writeInt(i10);
                    b.m14809d(parcelObtain, bundle, 0);
                    this.f13202c.transact(1, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }
        }

        public a() {
            attachInterface(this, IResultReceiver.f13201b);
        }

        /* JADX INFO: renamed from: n0 */
        public static IResultReceiver m14805n0(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(IResultReceiver.f13201b);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IResultReceiver)) ? new C11029a(iBinder) : (IResultReceiver) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i10, Parcel parcel, Parcel parcel2, int i11) {
            String str = IResultReceiver.f13201b;
            if (i10 >= 1 && i10 <= 16777215) {
                parcel.enforceInterface(str);
            }
            if (i10 == 1598968902) {
                parcel2.writeString(str);
                return true;
            }
            if (i10 != 1) {
                return super.onTransact(i10, parcel, parcel2, i11);
            }
            mo14804l0(parcel.readInt(), (Bundle) b.m14808c(parcel, Bundle.CREATOR));
            return true;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }
    }
}
