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
    void mo14730A(IMediaControllerCallback iMediaControllerCallback);

    /* JADX INFO: renamed from: B */
    void mo14731B(String str, Bundle bundle);

    /* JADX INFO: renamed from: C */
    void mo14732C(String str, Bundle bundle);

    /* JADX INFO: renamed from: D */
    void mo14733D();

    /* JADX INFO: renamed from: F */
    void mo14734F(Uri uri, Bundle bundle);

    /* JADX INFO: renamed from: G */
    void mo14735G(long j10);

    /* JADX INFO: renamed from: I */
    void mo14736I(float f10);

    /* JADX INFO: renamed from: J */
    boolean mo14737J(KeyEvent keyEvent);

    /* JADX INFO: renamed from: N */
    void mo14738N(int i10, int i11, String str);

    /* JADX INFO: renamed from: O */
    void mo14739O(RatingCompat ratingCompat, Bundle bundle);

    /* JADX INFO: renamed from: Q */
    void mo14740Q(MediaDescriptionCompat mediaDescriptionCompat, int i10);

    /* JADX INFO: renamed from: S */
    void mo14741S(boolean z9);

    /* JADX INFO: renamed from: U */
    int mo14742U();

    /* JADX INFO: renamed from: V */
    void mo14743V(int i10);

    /* JADX INFO: renamed from: W */
    boolean mo14744W();

    /* JADX INFO: renamed from: Z */
    void mo14745Z(String str, Bundle bundle, MediaSessionCompat.ResultReceiverWrapper resultReceiverWrapper);

    /* JADX INFO: renamed from: a */
    void mo14746a();

    /* JADX INFO: renamed from: a0 */
    List<MediaSessionCompat.QueueItem> mo14747a0();

    /* JADX INFO: renamed from: b */
    PlaybackStateCompat mo14748b();

    /* JADX INFO: renamed from: b0 */
    void mo14749b0(int i10);

    /* JADX INFO: renamed from: c */
    void mo14750c();

    /* JADX INFO: renamed from: c0 */
    void mo14751c0();

    /* JADX INFO: renamed from: d */
    void mo14752d(String str, Bundle bundle);

    /* JADX INFO: renamed from: d0 */
    int mo14753d0();

    /* JADX INFO: renamed from: e */
    void mo14754e(IMediaControllerCallback iMediaControllerCallback);

    /* JADX INFO: renamed from: e0 */
    void mo14755e0(long j10);

    /* JADX INFO: renamed from: f0 */
    void mo14756f0(boolean z9);

    /* JADX INFO: renamed from: g */
    boolean mo14757g();

    /* JADX INFO: renamed from: g0 */
    ParcelableVolumeInfo mo14758g0();

    Bundle getExtras();

    long getFlags();

    MediaMetadataCompat getMetadata();

    String getPackageName();

    String getTag();

    /* JADX INFO: renamed from: h */
    void mo14759h(RatingCompat ratingCompat);

    /* JADX INFO: renamed from: i0 */
    void mo14760i0(int i10);

    /* JADX INFO: renamed from: j */
    void mo14761j(int i10, int i11, String str);

    /* JADX INFO: renamed from: k */
    void mo14762k(Uri uri, Bundle bundle);

    /* JADX INFO: renamed from: l */
    void mo14763l(MediaDescriptionCompat mediaDescriptionCompat);

    /* JADX INFO: renamed from: m */
    boolean mo14764m();

    /* JADX INFO: renamed from: n */
    void mo14765n(MediaDescriptionCompat mediaDescriptionCompat);

    void next();

    /* JADX INFO: renamed from: o */
    PendingIntent mo14766o();

    /* JADX INFO: renamed from: p */
    int mo14767p();

    void previous();

    /* JADX INFO: renamed from: r */
    void mo14768r(String str, Bundle bundle);

    /* JADX INFO: renamed from: s */
    void mo14769s();

    void stop();

    /* JADX INFO: renamed from: w */
    CharSequence mo14770w();

    /* JADX INFO: renamed from: y */
    void mo14771y(String str, Bundle bundle);

    /* JADX INFO: renamed from: z */
    Bundle mo14772z();

    /* JADX INFO: renamed from: android.support.v4.media.session.b$a */
    /* JADX INFO: compiled from: IMediaSession.java */
    public static abstract class a extends Binder implements IMediaSession {

        /* JADX INFO: renamed from: android.support.v4.media.session.b$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: IMediaSession.java */
        public static class C11028a implements IMediaSession {

            /* JADX INFO: renamed from: d */
            public static IMediaSession f13192d;

            /* JADX INFO: renamed from: c */
            public IBinder f13193c;

            public C11028a(IBinder iBinder) {
                this.f13193c = iBinder;
            }

            @Override // android.support.v4.media.session.IMediaSession
            /* JADX INFO: renamed from: J */
            public boolean mo14737J(KeyEvent keyEvent) {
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
                    if (!this.f13193c.transact(2, parcelObtain, parcelObtain2, 0) && a.m14799o0() != null) {
                        return a.m14799o0().mo14737J(keyEvent);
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
                return this.f13193c;
            }

            @Override // android.support.v4.media.session.IMediaSession
            /* JADX INFO: renamed from: e */
            public void mo14754e(IMediaControllerCallback iMediaControllerCallback) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
                    parcelObtain.writeStrongBinder(iMediaControllerCallback != null ? iMediaControllerCallback.asBinder() : null);
                    if (this.f13193c.transact(3, parcelObtain, parcelObtain2, 0) || a.m14799o0() == null) {
                        parcelObtain2.readException();
                    } else {
                        a.m14799o0().mo14754e(iMediaControllerCallback);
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
        public static IMediaSession m14798n0(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("android.support.v4.media.session.IMediaSession");
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IMediaSession)) ? new C11028a(iBinder) : (IMediaSession) iInterfaceQueryLocalInterface;
        }

        /* JADX INFO: renamed from: o0 */
        public static IMediaSession m14799o0() {
            return C11028a.f13192d;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i10, Parcel parcel, Parcel parcel2, int i11) {
            if (i10 == 1598968902) {
                parcel2.writeString("android.support.v4.media.session.IMediaSession");
                return true;
            }
            switch (i10) {
                case 1:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    mo14745Z(parcel.readString(), parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null, parcel.readInt() != 0 ? MediaSessionCompat.ResultReceiverWrapper.CREATOR.createFromParcel(parcel) : null);
                    parcel2.writeNoException();
                    return true;
                case 2:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    boolean zMo14737J = mo14737J(parcel.readInt() != 0 ? (KeyEvent) KeyEvent.CREATOR.createFromParcel(parcel) : null);
                    parcel2.writeNoException();
                    parcel2.writeInt(zMo14737J ? 1 : 0);
                    return true;
                case 3:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    mo14754e(IMediaControllerCallback.a.m14796n0(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 4:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    mo14730A(IMediaControllerCallback.a.m14796n0(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 5:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    boolean zMo14764m = mo14764m();
                    parcel2.writeNoException();
                    parcel2.writeInt(zMo14764m ? 1 : 0);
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
                    PendingIntent pendingIntentMo14766o = mo14766o();
                    parcel2.writeNoException();
                    if (pendingIntentMo14766o != null) {
                        parcel2.writeInt(1);
                        pendingIntentMo14766o.writeToParcel(parcel2, 1);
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
                    ParcelableVolumeInfo parcelableVolumeInfoMo14758g0 = mo14758g0();
                    parcel2.writeNoException();
                    if (parcelableVolumeInfoMo14758g0 != null) {
                        parcel2.writeInt(1);
                        parcelableVolumeInfoMo14758g0.writeToParcel(parcel2, 1);
                    } else {
                        parcel2.writeInt(0);
                    }
                    return true;
                case 11:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    mo14738N(parcel.readInt(), parcel.readInt(), parcel.readString());
                    parcel2.writeNoException();
                    return true;
                case 12:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    mo14761j(parcel.readInt(), parcel.readInt(), parcel.readString());
                    parcel2.writeNoException();
                    return true;
                case 13:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    mo14750c();
                    parcel2.writeNoException();
                    return true;
                case 14:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    mo14731B(parcel.readString(), parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null);
                    parcel2.writeNoException();
                    return true;
                case 15:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    mo14732C(parcel.readString(), parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null);
                    parcel2.writeNoException();
                    return true;
                case 16:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    mo14734F(parcel.readInt() != 0 ? (Uri) Uri.CREATOR.createFromParcel(parcel) : null, parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null);
                    parcel2.writeNoException();
                    return true;
                case 17:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    mo14755e0(parcel.readLong());
                    parcel2.writeNoException();
                    return true;
                case 18:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    mo14746a();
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
                    mo14733D();
                    parcel2.writeNoException();
                    return true;
                case 23:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    mo14751c0();
                    parcel2.writeNoException();
                    return true;
                case 24:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    mo14735G(parcel.readLong());
                    parcel2.writeNoException();
                    return true;
                case 25:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    mo14759h(parcel.readInt() != 0 ? RatingCompat.CREATOR.createFromParcel(parcel) : null);
                    parcel2.writeNoException();
                    return true;
                case 26:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    mo14752d(parcel.readString(), parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null);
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
                    PlaybackStateCompat playbackStateCompatMo14748b = mo14748b();
                    parcel2.writeNoException();
                    if (playbackStateCompatMo14748b != null) {
                        parcel2.writeInt(1);
                        playbackStateCompatMo14748b.writeToParcel(parcel2, 1);
                    } else {
                        parcel2.writeInt(0);
                    }
                    return true;
                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_HORIZONTAL_BIAS /* 29 */:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    List<MediaSessionCompat.QueueItem> listMo14747a0 = mo14747a0();
                    parcel2.writeNoException();
                    parcel2.writeTypedList(listMo14747a0);
                    return true;
                case 30:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    CharSequence charSequenceMo14770w = mo14770w();
                    parcel2.writeNoException();
                    if (charSequenceMo14770w != null) {
                        parcel2.writeInt(1);
                        TextUtils.writeToParcel(charSequenceMo14770w, parcel2, 1);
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
                    int iMo14767p = mo14767p();
                    parcel2.writeNoException();
                    parcel2.writeInt(iMo14767p);
                    return true;
                case 33:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    mo14769s();
                    parcel2.writeNoException();
                    return true;
                case 34:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    mo14771y(parcel.readString(), parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null);
                    parcel2.writeNoException();
                    return true;
                case 35:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    mo14768r(parcel.readString(), parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null);
                    parcel2.writeNoException();
                    return true;
                case 36:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    mo14762k(parcel.readInt() != 0 ? (Uri) Uri.CREATOR.createFromParcel(parcel) : null, parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null);
                    parcel2.writeNoException();
                    return true;
                case 37:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    int iMo14753d0 = mo14753d0();
                    parcel2.writeNoException();
                    parcel2.writeInt(iMo14753d0);
                    return true;
                case 38:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    boolean zMo14757g = mo14757g();
                    parcel2.writeNoException();
                    parcel2.writeInt(zMo14757g ? 1 : 0);
                    return true;
                case 39:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    mo14749b0(parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 40:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    mo14756f0(parcel.readInt() != 0);
                    parcel2.writeNoException();
                    return true;
                case 41:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    mo14765n(parcel.readInt() != 0 ? MediaDescriptionCompat.CREATOR.createFromParcel(parcel) : null);
                    parcel2.writeNoException();
                    return true;
                case 42:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    mo14740Q(parcel.readInt() != 0 ? MediaDescriptionCompat.CREATOR.createFromParcel(parcel) : null, parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 43:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    mo14763l(parcel.readInt() != 0 ? MediaDescriptionCompat.CREATOR.createFromParcel(parcel) : null);
                    parcel2.writeNoException();
                    return true;
                case 44:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    mo14743V(parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 45:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    boolean zMo14744W = mo14744W();
                    parcel2.writeNoException();
                    parcel2.writeInt(zMo14744W ? 1 : 0);
                    return true;
                case 46:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    mo14741S(parcel.readInt() != 0);
                    parcel2.writeNoException();
                    return true;
                case 47:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    int iMo14742U = mo14742U();
                    parcel2.writeNoException();
                    parcel2.writeInt(iMo14742U);
                    return true;
                case 48:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    mo14760i0(parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case ConstraintLayout.LayoutParams.Table.LAYOUT_EDITOR_ABSOLUTEX /* 49 */:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    mo14736I(parcel.readFloat());
                    parcel2.writeNoException();
                    return true;
                case 50:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    Bundle bundleMo14772z = mo14772z();
                    parcel2.writeNoException();
                    if (bundleMo14772z != null) {
                        parcel2.writeInt(1);
                        bundleMo14772z.writeToParcel(parcel2, 1);
                    } else {
                        parcel2.writeInt(0);
                    }
                    return true;
                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_TAG /* 51 */:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    mo14739O(parcel.readInt() != 0 ? RatingCompat.CREATOR.createFromParcel(parcel) : null, parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null);
                    parcel2.writeNoException();
                    return true;
                default:
                    return super.onTransact(i10, parcel, parcel2, i11);
            }
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }
    }
}
