package android.support.v4.media.session;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.support.v4.media.MediaMetadataCompat;
import android.text.TextUtils;
import java.util.List;

/* JADX INFO: renamed from: android.support.v4.media.session.a, reason: use source file name */
/* JADX INFO: compiled from: IMediaControllerCallback.java */
/* JADX INFO: loaded from: classes.dex */
public interface IMediaControllerCallback extends IInterface {
    /* JADX INFO: renamed from: H */
    void mo14651H(boolean z9);

    /* JADX INFO: renamed from: K */
    void mo14652K(boolean z9);

    /* JADX INFO: renamed from: M */
    void mo14636M(CharSequence charSequence);

    /* JADX INFO: renamed from: P */
    void mo14637P();

    /* JADX INFO: renamed from: R */
    void mo14638R(MediaMetadataCompat mediaMetadataCompat);

    /* JADX INFO: renamed from: T */
    void mo14653T(int i10);

    /* JADX INFO: renamed from: Y */
    void mo14654Y(int i10);

    /* JADX INFO: renamed from: j0 */
    void mo14655j0(PlaybackStateCompat playbackStateCompat);

    /* JADX INFO: renamed from: k0 */
    void mo14656k0(String str, Bundle bundle);

    /* JADX INFO: renamed from: m0 */
    void mo14639m0(ParcelableVolumeInfo parcelableVolumeInfo);

    /* JADX INFO: renamed from: t */
    void mo14657t();

    /* JADX INFO: renamed from: u */
    void mo14640u(Bundle bundle);

    /* JADX INFO: renamed from: v */
    void mo14641v(List<MediaSessionCompat.QueueItem> list);

    /* JADX INFO: renamed from: android.support.v4.media.session.a$a */
    /* JADX INFO: compiled from: IMediaControllerCallback.java */
    public static abstract class a extends Binder implements IMediaControllerCallback {

        /* JADX INFO: renamed from: android.support.v4.media.session.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: IMediaControllerCallback.java */
        public static class C11027a implements IMediaControllerCallback {

            /* JADX INFO: renamed from: d */
            public static IMediaControllerCallback f13190d;

            /* JADX INFO: renamed from: c */
            public IBinder f13191c;

            public C11027a(IBinder iBinder) {
                this.f13191c = iBinder;
            }

            @Override // android.support.v4.media.session.IMediaControllerCallback
            /* JADX INFO: renamed from: P */
            public void mo14637P() {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("android.support.v4.media.session.IMediaControllerCallback");
                    if (this.f13191c.transact(2, parcelObtain, null, 1) || a.m14797o0() == null) {
                        return;
                    }
                    a.m14797o0().mo14637P();
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // android.support.v4.media.session.IMediaControllerCallback
            /* JADX INFO: renamed from: R */
            public void mo14638R(MediaMetadataCompat mediaMetadataCompat) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("android.support.v4.media.session.IMediaControllerCallback");
                    if (mediaMetadataCompat != null) {
                        parcelObtain.writeInt(1);
                        mediaMetadataCompat.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    if (this.f13191c.transact(4, parcelObtain, null, 1) || a.m14797o0() == null) {
                        return;
                    }
                    a.m14797o0().mo14638R(mediaMetadataCompat);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f13191c;
            }

            @Override // android.support.v4.media.session.IMediaControllerCallback
            /* JADX INFO: renamed from: j0 */
            public void mo14655j0(PlaybackStateCompat playbackStateCompat) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("android.support.v4.media.session.IMediaControllerCallback");
                    if (playbackStateCompat != null) {
                        parcelObtain.writeInt(1);
                        playbackStateCompat.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    if (this.f13191c.transact(3, parcelObtain, null, 1) || a.m14797o0() == null) {
                        return;
                    }
                    a.m14797o0().mo14655j0(playbackStateCompat);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // android.support.v4.media.session.IMediaControllerCallback
            /* JADX INFO: renamed from: m0 */
            public void mo14639m0(ParcelableVolumeInfo parcelableVolumeInfo) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("android.support.v4.media.session.IMediaControllerCallback");
                    if (parcelableVolumeInfo != null) {
                        parcelObtain.writeInt(1);
                        parcelableVolumeInfo.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    if (this.f13191c.transact(8, parcelObtain, null, 1) || a.m14797o0() == null) {
                        return;
                    }
                    a.m14797o0().mo14639m0(parcelableVolumeInfo);
                } finally {
                    parcelObtain.recycle();
                }
            }
        }

        public a() {
            attachInterface(this, "android.support.v4.media.session.IMediaControllerCallback");
        }

        /* JADX INFO: renamed from: n0 */
        public static IMediaControllerCallback m14796n0(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("android.support.v4.media.session.IMediaControllerCallback");
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IMediaControllerCallback)) ? new C11027a(iBinder) : (IMediaControllerCallback) iInterfaceQueryLocalInterface;
        }

        /* JADX INFO: renamed from: o0 */
        public static IMediaControllerCallback m14797o0() {
            return C11027a.f13190d;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i10, Parcel parcel, Parcel parcel2, int i11) {
            if (i10 == 1598968902) {
                parcel2.writeString("android.support.v4.media.session.IMediaControllerCallback");
                return true;
            }
            switch (i10) {
                case 1:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaControllerCallback");
                    mo14656k0(parcel.readString(), parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null);
                    return true;
                case 2:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaControllerCallback");
                    mo14637P();
                    return true;
                case 3:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaControllerCallback");
                    mo14655j0(parcel.readInt() != 0 ? PlaybackStateCompat.CREATOR.createFromParcel(parcel) : null);
                    return true;
                case 4:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaControllerCallback");
                    mo14638R(parcel.readInt() != 0 ? MediaMetadataCompat.CREATOR.createFromParcel(parcel) : null);
                    return true;
                case 5:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaControllerCallback");
                    mo14641v(parcel.createTypedArrayList(MediaSessionCompat.QueueItem.CREATOR));
                    return true;
                case 6:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaControllerCallback");
                    mo14636M(parcel.readInt() != 0 ? (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel) : null);
                    return true;
                case 7:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaControllerCallback");
                    mo14640u(parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null);
                    return true;
                case 8:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaControllerCallback");
                    mo14639m0(parcel.readInt() != 0 ? ParcelableVolumeInfo.CREATOR.createFromParcel(parcel) : null);
                    return true;
                case 9:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaControllerCallback");
                    mo14653T(parcel.readInt());
                    return true;
                case 10:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaControllerCallback");
                    mo14652K(parcel.readInt() != 0);
                    return true;
                case 11:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaControllerCallback");
                    mo14651H(parcel.readInt() != 0);
                    return true;
                case 12:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaControllerCallback");
                    mo14654Y(parcel.readInt());
                    return true;
                case 13:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaControllerCallback");
                    mo14657t();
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
