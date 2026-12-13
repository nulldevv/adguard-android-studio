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
    /* JADX INFO: renamed from: F */
    void mo9072F(boolean z9);

    /* JADX INFO: renamed from: I */
    void mo9073I(boolean z9);

    /* JADX INFO: renamed from: K */
    void mo9057K(CharSequence charSequence);

    /* JADX INFO: renamed from: N */
    void mo9058N();

    /* JADX INFO: renamed from: P */
    void mo9059P(MediaMetadataCompat mediaMetadataCompat);

    /* JADX INFO: renamed from: R */
    void mo9074R(int i9);

    /* JADX INFO: renamed from: X */
    void mo9075X(int i9);

    /* JADX INFO: renamed from: j0 */
    void mo9076j0(PlaybackStateCompat playbackStateCompat);

    /* JADX INFO: renamed from: k0 */
    void mo9077k0(String str, Bundle bundle);

    /* JADX INFO: renamed from: m0 */
    void mo9060m0(ParcelableVolumeInfo parcelableVolumeInfo);

    /* JADX INFO: renamed from: r */
    void mo9078r();

    /* JADX INFO: renamed from: s */
    void mo9061s(Bundle bundle);

    /* JADX INFO: renamed from: t */
    void mo9062t(List<MediaSessionCompat.QueueItem> list);

    /* JADX INFO: renamed from: android.support.v4.media.session.a$a */
    /* JADX INFO: compiled from: IMediaControllerCallback.java */
    public static abstract class a extends Binder implements IMediaControllerCallback {

        /* JADX INFO: renamed from: android.support.v4.media.session.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: IMediaControllerCallback.java */
        public static class C7746a implements IMediaControllerCallback {

            /* JADX INFO: renamed from: c */
            public IBinder f7310c;

            public C7746a(IBinder iBinder) {
                this.f7310c = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f7310c;
            }
        }

        public a() {
            attachInterface(this, "android.support.v4.media.session.IMediaControllerCallback");
        }

        /* JADX INFO: renamed from: n0 */
        public static IMediaControllerCallback m9105n0(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("android.support.v4.media.session.IMediaControllerCallback");
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IMediaControllerCallback)) ? new C7746a(iBinder) : (IMediaControllerCallback) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i9, Parcel parcel, Parcel parcel2, int i10) {
            if (i9 == 1598968902) {
                parcel2.writeString("android.support.v4.media.session.IMediaControllerCallback");
                return true;
            }
            switch (i9) {
                case 1:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaControllerCallback");
                    mo9077k0(parcel.readString(), parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null);
                    return true;
                case 2:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaControllerCallback");
                    mo9058N();
                    return true;
                case 3:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaControllerCallback");
                    mo9076j0(parcel.readInt() != 0 ? PlaybackStateCompat.CREATOR.createFromParcel(parcel) : null);
                    return true;
                case 4:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaControllerCallback");
                    mo9059P(parcel.readInt() != 0 ? MediaMetadataCompat.CREATOR.createFromParcel(parcel) : null);
                    return true;
                case 5:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaControllerCallback");
                    mo9062t(parcel.createTypedArrayList(MediaSessionCompat.QueueItem.CREATOR));
                    return true;
                case 6:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaControllerCallback");
                    mo9057K(parcel.readInt() != 0 ? (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel) : null);
                    return true;
                case 7:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaControllerCallback");
                    mo9061s(parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null);
                    return true;
                case 8:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaControllerCallback");
                    mo9060m0(parcel.readInt() != 0 ? ParcelableVolumeInfo.CREATOR.createFromParcel(parcel) : null);
                    return true;
                case 9:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaControllerCallback");
                    mo9074R(parcel.readInt());
                    return true;
                case 10:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaControllerCallback");
                    mo9073I(parcel.readInt() != 0);
                    return true;
                case 11:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaControllerCallback");
                    mo9072F(parcel.readInt() != 0);
                    return true;
                case 12:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaControllerCallback");
                    mo9075X(parcel.readInt());
                    return true;
                case 13:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaControllerCallback");
                    mo9078r();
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
