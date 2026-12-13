package android.support.v4.media.session;

import android.app.PendingIntent;
import android.net.Uri;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.support.v4.media.MediaDescriptionCompat;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.RatingCompat;
import android.text.TextUtils;
import android.view.KeyEvent;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.List;

/* JADX INFO: renamed from: android.support.v4.media.session.b, reason: use source file name */
/* JADX INFO: compiled from: IMediaSession.java */
/* JADX INFO: loaded from: classes.dex */
public interface IMediaSession extends IInterface {
    /* JADX INFO: renamed from: A */
    void m9106A(String str, Bundle bundle);

    /* JADX INFO: renamed from: B */
    void m9107B();

    /* JADX INFO: renamed from: D */
    void m9108D(Uri uri, Bundle bundle);

    /* JADX INFO: renamed from: E */
    void m9109E(long j9);

    /* JADX INFO: renamed from: G */
    void m9110G(float f9);

    /* JADX INFO: renamed from: H */
    boolean mo9111H(KeyEvent keyEvent);

    /* JADX INFO: renamed from: L */
    void m9112L(int i9, int i10, String str);

    /* JADX INFO: renamed from: M */
    void m9113M(RatingCompat ratingCompat, Bundle bundle);

    /* JADX INFO: renamed from: O */
    void m9114O(MediaDescriptionCompat mediaDescriptionCompat, int i9);

    /* JADX INFO: renamed from: Q */
    void m9115Q(boolean z9);

    /* JADX INFO: renamed from: S */
    PlaybackStateCompat m9116S();

    /* JADX INFO: renamed from: T */
    int m9117T();

    /* JADX INFO: renamed from: U */
    void m9118U(int i9);

    /* JADX INFO: renamed from: V */
    boolean m9119V();

    /* JADX INFO: renamed from: Y */
    void m9120Y();

    /* JADX INFO: renamed from: Z */
    void m9121Z(String str, Bundle bundle, MediaSessionCompat.ResultReceiverWrapper resultReceiverWrapper);

    /* JADX INFO: renamed from: a */
    void m9122a();

    /* JADX INFO: renamed from: a0 */
    List<MediaSessionCompat.QueueItem> m9123a0();

    /* JADX INFO: renamed from: b */
    void m9124b(String str, Bundle bundle);

    /* JADX INFO: renamed from: b0 */
    void m9125b0(int i9);

    /* JADX INFO: renamed from: c */
    void mo9126c(IMediaControllerCallback iMediaControllerCallback);

    /* JADX INFO: renamed from: c0 */
    void m9127c0();

    /* JADX INFO: renamed from: d0 */
    int m9128d0();

    /* JADX INFO: renamed from: e */
    boolean m9129e();

    /* JADX INFO: renamed from: e0 */
    void m9130e0(long j9);

    /* JADX INFO: renamed from: f */
    void m9131f(RatingCompat ratingCompat);

    /* JADX INFO: renamed from: f0 */
    void m9132f0(boolean z9);

    /* JADX INFO: renamed from: g0 */
    ParcelableVolumeInfo m9133g0();

    Bundle getExtras();

    long getFlags();

    MediaMetadataCompat getMetadata();

    String getPackageName();

    String getTag();

    /* JADX INFO: renamed from: h */
    void m9134h(int i9, int i10, String str);

    /* JADX INFO: renamed from: i */
    void m9135i(Uri uri, Bundle bundle);

    /* JADX INFO: renamed from: i0 */
    void m9136i0(int i9);

    /* JADX INFO: renamed from: j */
    void m9137j(MediaDescriptionCompat mediaDescriptionCompat);

    /* JADX INFO: renamed from: k */
    boolean m9138k();

    /* JADX INFO: renamed from: l */
    void m9139l(MediaDescriptionCompat mediaDescriptionCompat);

    /* JADX INFO: renamed from: m */
    PendingIntent m9140m();

    /* JADX INFO: renamed from: n */
    int m9141n();

    void next();

    /* JADX INFO: renamed from: p */
    void m9142p(String str, Bundle bundle);

    void previous();

    /* JADX INFO: renamed from: q */
    void m9143q();

    void stop();

    /* JADX INFO: renamed from: u */
    CharSequence m9144u();

    /* JADX INFO: renamed from: w */
    void m9145w(String str, Bundle bundle);

    /* JADX INFO: renamed from: x */
    Bundle m9146x();

    /* JADX INFO: renamed from: y */
    void m9147y(IMediaControllerCallback iMediaControllerCallback);

    /* JADX INFO: renamed from: z */
    void m9148z(String str, Bundle bundle);

    /* JADX INFO: renamed from: android.support.v4.media.session.b$a */
    /* JADX INFO: compiled from: IMediaSession.java */
    public static abstract class a extends Binder implements IMediaSession {

        /* JADX INFO: renamed from: android.support.v4.media.session.b$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: IMediaSession.java */
        public static class C7747a implements IMediaSession {

            /* JADX INFO: renamed from: d */
            public static IMediaSession f7311d;

            /* JADX INFO: renamed from: c */
            public IBinder f7312c;

            public C7747a(IBinder iBinder) {
                this.f7312c = iBinder;
            }

            @Override // android.support.v4.media.session.IMediaSession
            /* JADX INFO: renamed from: H */
            public boolean mo9111H(KeyEvent keyEvent) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
                    if (keyEvent != null) {
                        parcelObtain.writeInt(1);
                        keyEvent.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    if (!this.f7312c.transact(2, parcelObtain, parcelObtain2, 0) && a.m9150o0() != null) {
                        return a.m9150o0().mo9111H(keyEvent);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f7312c;
            }

            @Override // android.support.v4.media.session.IMediaSession
            /* JADX INFO: renamed from: c */
            public void mo9126c(IMediaControllerCallback iMediaControllerCallback) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
                    parcelObtain.writeStrongBinder(iMediaControllerCallback != null ? iMediaControllerCallback.asBinder() : null);
                    if (this.f7312c.transact(3, parcelObtain, parcelObtain2, 0) || a.m9150o0() == null) {
                        parcelObtain2.readException();
                    } else {
                        a.m9150o0().mo9126c(iMediaControllerCallback);
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        public a() {
            attachInterface(this, "android.support.v4.media.session.IMediaSession");
        }

        /* JADX INFO: renamed from: n0 */
        public static IMediaSession m9149n0(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("android.support.v4.media.session.IMediaSession");
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IMediaSession)) ? new C7747a(iBinder) : (IMediaSession) iInterfaceQueryLocalInterface;
        }

        /* JADX INFO: renamed from: o0 */
        public static IMediaSession m9150o0() {
            return C7747a.f7311d;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i9, Parcel parcel, Parcel parcel2, int i10) {
            if (i9 == 1598968902) {
                parcel2.writeString("android.support.v4.media.session.IMediaSession");
                return true;
            }
            switch (i9) {
                case 1:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    m9121Z(parcel.readString(), parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null, parcel.readInt() != 0 ? MediaSessionCompat.ResultReceiverWrapper.CREATOR.createFromParcel(parcel) : null);
                    parcel2.writeNoException();
                    return true;
                case 2:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    boolean zMo9111H = mo9111H(parcel.readInt() != 0 ? (KeyEvent) KeyEvent.CREATOR.createFromParcel(parcel) : null);
                    parcel2.writeNoException();
                    parcel2.writeInt(zMo9111H ? 1 : 0);
                    return true;
                case 3:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    mo9126c(IMediaControllerCallback.a.m9105n0(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 4:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    m9147y(IMediaControllerCallback.a.m9105n0(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 5:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    boolean zM9138k = m9138k();
                    parcel2.writeNoException();
                    parcel2.writeInt(zM9138k ? 1 : 0);
                    return true;
                case 6:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    String packageName = getPackageName();
                    parcel2.writeNoException();
                    parcel2.writeString(packageName);
                    return true;
                case 7:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    String tag = getTag();
                    parcel2.writeNoException();
                    parcel2.writeString(tag);
                    return true;
                case 8:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    PendingIntent pendingIntentM9140m = m9140m();
                    parcel2.writeNoException();
                    if (pendingIntentM9140m != null) {
                        parcel2.writeInt(1);
                        pendingIntentM9140m.writeToParcel(parcel2, 1);
                    } else {
                        parcel2.writeInt(0);
                    }
                    return true;
                case 9:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    long flags = getFlags();
                    parcel2.writeNoException();
                    parcel2.writeLong(flags);
                    return true;
                case 10:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    ParcelableVolumeInfo parcelableVolumeInfoM9133g0 = m9133g0();
                    parcel2.writeNoException();
                    if (parcelableVolumeInfoM9133g0 != null) {
                        parcel2.writeInt(1);
                        parcelableVolumeInfoM9133g0.writeToParcel(parcel2, 1);
                    } else {
                        parcel2.writeInt(0);
                    }
                    return true;
                case 11:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    m9112L(parcel.readInt(), parcel.readInt(), parcel.readString());
                    parcel2.writeNoException();
                    return true;
                case 12:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    m9134h(parcel.readInt(), parcel.readInt(), parcel.readString());
                    parcel2.writeNoException();
                    return true;
                case 13:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    m9120Y();
                    parcel2.writeNoException();
                    return true;
                case 14:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    m9148z(parcel.readString(), parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null);
                    parcel2.writeNoException();
                    return true;
                case 15:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    m9106A(parcel.readString(), parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null);
                    parcel2.writeNoException();
                    return true;
                case 16:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    m9108D(parcel.readInt() != 0 ? (Uri) Uri.CREATOR.createFromParcel(parcel) : null, parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null);
                    parcel2.writeNoException();
                    return true;
                case 17:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    m9130e0(parcel.readLong());
                    parcel2.writeNoException();
                    return true;
                case 18:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    m9122a();
                    parcel2.writeNoException();
                    return true;
                case 19:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    stop();
                    parcel2.writeNoException();
                    return true;
                case 20:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    next();
                    parcel2.writeNoException();
                    return true;
                case 21:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    previous();
                    parcel2.writeNoException();
                    return true;
                case 22:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    m9107B();
                    parcel2.writeNoException();
                    return true;
                case 23:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    m9127c0();
                    parcel2.writeNoException();
                    return true;
                case 24:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    m9109E(parcel.readLong());
                    parcel2.writeNoException();
                    return true;
                case 25:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    m9131f(parcel.readInt() != 0 ? RatingCompat.CREATOR.createFromParcel(parcel) : null);
                    parcel2.writeNoException();
                    return true;
                case 26:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    m9124b(parcel.readString(), parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null);
                    parcel2.writeNoException();
                    return true;
                case 27:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    MediaMetadataCompat metadata = getMetadata();
                    parcel2.writeNoException();
                    if (metadata != null) {
                        parcel2.writeInt(1);
                        metadata.writeToParcel(parcel2, 1);
                    } else {
                        parcel2.writeInt(0);
                    }
                    return true;
                case 28:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    PlaybackStateCompat playbackStateCompatM9116S = m9116S();
                    parcel2.writeNoException();
                    if (playbackStateCompatM9116S != null) {
                        parcel2.writeInt(1);
                        playbackStateCompatM9116S.writeToParcel(parcel2, 1);
                    } else {
                        parcel2.writeInt(0);
                    }
                    return true;
                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_HORIZONTAL_BIAS /* 29 */:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    List<MediaSessionCompat.QueueItem> listM9123a0 = m9123a0();
                    parcel2.writeNoException();
                    parcel2.writeTypedList(listM9123a0);
                    return true;
                case 30:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    CharSequence charSequenceM9144u = m9144u();
                    parcel2.writeNoException();
                    if (charSequenceM9144u != null) {
                        parcel2.writeInt(1);
                        TextUtils.writeToParcel(charSequenceM9144u, parcel2, 1);
                    } else {
                        parcel2.writeInt(0);
                    }
                    return true;
                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_WIDTH_DEFAULT /* 31 */:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    Bundle extras = getExtras();
                    parcel2.writeNoException();
                    if (extras != null) {
                        parcel2.writeInt(1);
                        extras.writeToParcel(parcel2, 1);
                    } else {
                        parcel2.writeInt(0);
                    }
                    return true;
                case 32:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    int iM9141n = m9141n();
                    parcel2.writeNoException();
                    parcel2.writeInt(iM9141n);
                    return true;
                case 33:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    m9143q();
                    parcel2.writeNoException();
                    return true;
                case 34:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    m9145w(parcel.readString(), parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null);
                    parcel2.writeNoException();
                    return true;
                case 35:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    m9142p(parcel.readString(), parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null);
                    parcel2.writeNoException();
                    return true;
                case 36:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    m9135i(parcel.readInt() != 0 ? (Uri) Uri.CREATOR.createFromParcel(parcel) : null, parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null);
                    parcel2.writeNoException();
                    return true;
                case 37:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    int iM9128d0 = m9128d0();
                    parcel2.writeNoException();
                    parcel2.writeInt(iM9128d0);
                    return true;
                case 38:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    boolean zM9129e = m9129e();
                    parcel2.writeNoException();
                    parcel2.writeInt(zM9129e ? 1 : 0);
                    return true;
                case 39:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    m9125b0(parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 40:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    m9132f0(parcel.readInt() != 0);
                    parcel2.writeNoException();
                    return true;
                case 41:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    m9139l(parcel.readInt() != 0 ? MediaDescriptionCompat.CREATOR.createFromParcel(parcel) : null);
                    parcel2.writeNoException();
                    return true;
                case 42:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    m9114O(parcel.readInt() != 0 ? MediaDescriptionCompat.CREATOR.createFromParcel(parcel) : null, parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 43:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    m9137j(parcel.readInt() != 0 ? MediaDescriptionCompat.CREATOR.createFromParcel(parcel) : null);
                    parcel2.writeNoException();
                    return true;
                case 44:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    m9118U(parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 45:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    boolean zM9119V = m9119V();
                    parcel2.writeNoException();
                    parcel2.writeInt(zM9119V ? 1 : 0);
                    return true;
                case 46:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    m9115Q(parcel.readInt() != 0);
                    parcel2.writeNoException();
                    return true;
                case 47:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    int iM9117T = m9117T();
                    parcel2.writeNoException();
                    parcel2.writeInt(iM9117T);
                    return true;
                case 48:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    m9136i0(parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case ConstraintLayout.LayoutParams.Table.LAYOUT_EDITOR_ABSOLUTEX /* 49 */:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    m9110G(parcel.readFloat());
                    parcel2.writeNoException();
                    return true;
                case 50:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    Bundle bundleM9146x = m9146x();
                    parcel2.writeNoException();
                    if (bundleM9146x != null) {
                        parcel2.writeInt(1);
                        bundleM9146x.writeToParcel(parcel2, 1);
                    } else {
                        parcel2.writeInt(0);
                    }
                    return true;
                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_TAG /* 51 */:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    m9113M(parcel.readInt() != 0 ? RatingCompat.CREATOR.createFromParcel(parcel) : null, parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null);
                    parcel2.writeNoException();
                    return true;
                default:
                    return super.onTransact(i9, parcel, parcel2, i10);
            }
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }
    }
}
