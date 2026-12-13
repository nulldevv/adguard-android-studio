package android.support.v4.app;

import android.app.Notification;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.RestrictTo;
import ch.qos.logback.core.CoreConstants;

/* JADX INFO: renamed from: android.support.v4.app.a, reason: use source file name */
/* JADX INFO: compiled from: INotificationSideChannel.java */
/* JADX INFO: loaded from: classes.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public interface INotificationSideChannel extends IInterface {

    /* JADX INFO: renamed from: a */
    public static final String f7198a = "android$support$v4$app$INotificationSideChannel".replace(CoreConstants.DOLLAR, CoreConstants.DOT);

    /* JADX INFO: renamed from: android.support.v4.app.a$b */
    /* JADX INFO: compiled from: INotificationSideChannel.java */
    public static class b {
        /* JADX INFO: renamed from: c */
        public static <T> T m8995c(Parcel parcel, Parcelable.Creator<T> creator) {
            if (parcel.readInt() != 0) {
                return creator.createFromParcel(parcel);
            }
            return null;
        }

        /* JADX INFO: renamed from: d */
        public static <T extends Parcelable> void m8996d(Parcel parcel, T t9, int i9) {
            if (t9 == null) {
                parcel.writeInt(0);
            } else {
                parcel.writeInt(1);
                t9.writeToParcel(parcel, i9);
            }
        }
    }

    void cancel(String str, int i9, String str2);

    void cancelAll(String str);

    void notify(String str, int i9, String str2, Notification notification);

    /* JADX INFO: renamed from: android.support.v4.app.a$a */
    /* JADX INFO: compiled from: INotificationSideChannel.java */
    public static abstract class a extends Binder implements INotificationSideChannel {
        static final int TRANSACTION_cancel = 2;
        static final int TRANSACTION_cancelAll = 3;
        static final int TRANSACTION_notify = 1;

        /* JADX INFO: renamed from: android.support.v4.app.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: INotificationSideChannel.java */
        public static class C7745a implements INotificationSideChannel {

            /* JADX INFO: renamed from: c */
            public IBinder f7199c;

            public C7745a(IBinder iBinder) {
                this.f7199c = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f7199c;
            }

            @Override // android.support.v4.app.INotificationSideChannel
            public void cancel(String str, int i9, String str2) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(INotificationSideChannel.f7198a);
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(i9);
                    parcelObtain.writeString(str2);
                    this.f7199c.transact(2, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // android.support.v4.app.INotificationSideChannel
            public void cancelAll(String str) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(INotificationSideChannel.f7198a);
                    parcelObtain.writeString(str);
                    this.f7199c.transact(3, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // android.support.v4.app.INotificationSideChannel
            public void notify(String str, int i9, String str2, Notification notification) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(INotificationSideChannel.f7198a);
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(i9);
                    parcelObtain.writeString(str2);
                    b.m8996d(parcelObtain, notification, 0);
                    this.f7199c.transact(1, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }
        }

        public a() {
            attachInterface(this, INotificationSideChannel.f7198a);
        }

        public static INotificationSideChannel asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(INotificationSideChannel.f7198a);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof INotificationSideChannel)) ? new C7745a(iBinder) : (INotificationSideChannel) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i9, Parcel parcel, Parcel parcel2, int i10) {
            String str = INotificationSideChannel.f7198a;
            if (i9 >= 1 && i9 <= 16777215) {
                parcel.enforceInterface(str);
            }
            if (i9 == 1598968902) {
                parcel2.writeString(str);
                return true;
            }
            if (i9 == 1) {
                notify(parcel.readString(), parcel.readInt(), parcel.readString(), (Notification) b.m8995c(parcel, Notification.CREATOR));
            } else if (i9 == 2) {
                cancel(parcel.readString(), parcel.readInt(), parcel.readString());
            } else {
                if (i9 != 3) {
                    return super.onTransact(i9, parcel, parcel2, i10);
                }
                cancelAll(parcel.readString());
            }
            return true;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }
    }
}
