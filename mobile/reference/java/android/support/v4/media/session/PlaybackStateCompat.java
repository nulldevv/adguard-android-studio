package android.support.v4.media.session;

import android.annotation.SuppressLint;
import android.media.session.PlaybackState;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"BanParcelableUsage"})
public final class PlaybackStateCompat implements Parcelable {
    public static final Parcelable.Creator<PlaybackStateCompat> CREATOR = new C2829a();

    /* JADX INFO: renamed from: e */
    public final int f13158e;

    /* JADX INFO: renamed from: i */
    public final long f13159i;

    /* JADX INFO: renamed from: j */
    public final long f13160j;

    /* JADX INFO: renamed from: k */
    public final float f13161k;

    /* JADX INFO: renamed from: l */
    public final long f13162l;

    /* JADX INFO: renamed from: m */
    public final int f13163m;

    /* JADX INFO: renamed from: n */
    public final CharSequence f13164n;

    /* JADX INFO: renamed from: o */
    public final long f13165o;

    /* JADX INFO: renamed from: p */
    public List<CustomAction> f13166p;

    /* JADX INFO: renamed from: q */
    public final long f13167q;

    /* JADX INFO: renamed from: r */
    public final Bundle f13168r;

    /* JADX INFO: renamed from: s */
    public PlaybackState f13169s;

    /* JADX INFO: renamed from: android.support.v4.media.session.PlaybackStateCompat$a */
    public class C2829a implements Parcelable.Creator<PlaybackStateCompat> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public PlaybackStateCompat createFromParcel(Parcel parcel) {
            return new PlaybackStateCompat(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public PlaybackStateCompat[] newArray(int i10) {
            return new PlaybackStateCompat[i10];
        }
    }

    public PlaybackStateCompat(int i10, long j10, long j11, float f10, long j12, int i11, CharSequence charSequence, long j13, List<CustomAction> list, long j14, Bundle bundle) {
        this.f13158e = i10;
        this.f13159i = j10;
        this.f13160j = j11;
        this.f13161k = f10;
        this.f13162l = j12;
        this.f13163m = i11;
        this.f13164n = charSequence;
        this.f13165o = j13;
        this.f13166p = new ArrayList(list);
        this.f13167q = j14;
        this.f13168r = bundle;
    }

    /* JADX INFO: renamed from: a */
    public static PlaybackStateCompat m14776a(Object obj) {
        ArrayList arrayList = null;
        if (obj == null) {
            return null;
        }
        PlaybackState playbackState = (PlaybackState) obj;
        List<PlaybackState.CustomAction> customActions = playbackState.getCustomActions();
        if (customActions != null) {
            arrayList = new ArrayList(customActions.size());
            Iterator<PlaybackState.CustomAction> it = customActions.iterator();
            while (it.hasNext()) {
                arrayList.add(CustomAction.m14784a(it.next()));
            }
        }
        Bundle extras = playbackState.getExtras();
        MediaSessionCompat.m14658b(extras);
        PlaybackStateCompat playbackStateCompat = new PlaybackStateCompat(playbackState.getState(), playbackState.getPosition(), playbackState.getBufferedPosition(), playbackState.getPlaybackSpeed(), playbackState.getActions(), 0, playbackState.getErrorMessage(), playbackState.getLastPositionUpdateTime(), arrayList, playbackState.getActiveQueueItemId(), extras);
        playbackStateCompat.f13169s = playbackState;
        return playbackStateCompat;
    }

    /* JADX INFO: renamed from: i */
    public static int m14777i(long j10) {
        if (j10 == 4) {
            return 126;
        }
        if (j10 == 2) {
            return 127;
        }
        if (j10 == 32) {
            return 87;
        }
        if (j10 == 16) {
            return 88;
        }
        if (j10 == 1) {
            return 86;
        }
        if (j10 == 64) {
            return 90;
        }
        if (j10 == 8) {
            return 89;
        }
        return j10 == 512 ? 85 : 0;
    }

    /* JADX INFO: renamed from: b */
    public long m14778b() {
        return this.f13162l;
    }

    /* JADX INFO: renamed from: d */
    public long m14779d() {
        return this.f13165o;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* JADX INFO: renamed from: e */
    public float m14780e() {
        return this.f13161k;
    }

    /* JADX INFO: renamed from: f */
    public Object m14781f() {
        if (this.f13169s == null) {
            PlaybackState.Builder builder = new PlaybackState.Builder();
            builder.setState(this.f13158e, this.f13159i, this.f13161k, this.f13165o);
            builder.setBufferedPosition(this.f13160j);
            builder.setActions(this.f13162l);
            builder.setErrorMessage(this.f13164n);
            Iterator<CustomAction> it = this.f13166p.iterator();
            while (it.hasNext()) {
                builder.addCustomAction((PlaybackState.CustomAction) it.next().m14785b());
            }
            builder.setActiveQueueItemId(this.f13167q);
            builder.setExtras(this.f13168r);
            this.f13169s = builder.build();
        }
        return this.f13169s;
    }

    /* JADX INFO: renamed from: g */
    public long m14782g() {
        return this.f13159i;
    }

    /* JADX INFO: renamed from: h */
    public int m14783h() {
        return this.f13158e;
    }

    public String toString() {
        return "PlaybackState {state=" + this.f13158e + ", position=" + this.f13159i + ", buffered position=" + this.f13160j + ", speed=" + this.f13161k + ", updated=" + this.f13165o + ", actions=" + this.f13162l + ", error code=" + this.f13163m + ", error message=" + this.f13164n + ", custom actions=" + this.f13166p + ", active item id=" + this.f13167q + "}";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.f13158e);
        parcel.writeLong(this.f13159i);
        parcel.writeFloat(this.f13161k);
        parcel.writeLong(this.f13165o);
        parcel.writeLong(this.f13160j);
        parcel.writeLong(this.f13162l);
        TextUtils.writeToParcel(this.f13164n, parcel, i10);
        parcel.writeTypedList(this.f13166p);
        parcel.writeLong(this.f13167q);
        parcel.writeBundle(this.f13168r);
        parcel.writeInt(this.f13163m);
    }

    /* JADX INFO: renamed from: android.support.v4.media.session.PlaybackStateCompat$b */
    public static final class C2830b {

        /* JADX INFO: renamed from: a */
        public final List<CustomAction> f13179a;

        /* JADX INFO: renamed from: b */
        public int f13180b;

        /* JADX INFO: renamed from: c */
        public long f13181c;

        /* JADX INFO: renamed from: d */
        public long f13182d;

        /* JADX INFO: renamed from: e */
        public float f13183e;

        /* JADX INFO: renamed from: f */
        public long f13184f;

        /* JADX INFO: renamed from: g */
        public int f13185g;

        /* JADX INFO: renamed from: h */
        public CharSequence f13186h;

        /* JADX INFO: renamed from: i */
        public long f13187i;

        /* JADX INFO: renamed from: j */
        public long f13188j;

        /* JADX INFO: renamed from: k */
        public Bundle f13189k;

        public C2830b() {
            this.f13179a = new ArrayList();
            this.f13188j = -1L;
        }

        /* JADX INFO: renamed from: a */
        public C2830b m14791a(CustomAction customAction) {
            if (customAction == null) {
                throw new IllegalArgumentException("You may not add a null CustomAction to PlaybackStateCompat");
            }
            this.f13179a.add(customAction);
            return this;
        }

        /* JADX INFO: renamed from: b */
        public PlaybackStateCompat m14792b() {
            return new PlaybackStateCompat(this.f13180b, this.f13181c, this.f13182d, this.f13183e, this.f13184f, this.f13185g, this.f13186h, this.f13187i, this.f13179a, this.f13188j, this.f13189k);
        }

        /* JADX INFO: renamed from: c */
        public C2830b m14793c(long j10) {
            this.f13184f = j10;
            return this;
        }

        /* JADX INFO: renamed from: d */
        public C2830b m14794d(int i10, long j10, float f10) {
            return m14795e(i10, j10, f10, SystemClock.elapsedRealtime());
        }

        /* JADX INFO: renamed from: e */
        public C2830b m14795e(int i10, long j10, float f10, long j11) {
            this.f13180b = i10;
            this.f13181c = j10;
            this.f13187i = j11;
            this.f13183e = f10;
            return this;
        }

        public C2830b(PlaybackStateCompat playbackStateCompat) {
            ArrayList arrayList = new ArrayList();
            this.f13179a = arrayList;
            this.f13188j = -1L;
            this.f13180b = playbackStateCompat.f13158e;
            this.f13181c = playbackStateCompat.f13159i;
            this.f13183e = playbackStateCompat.f13161k;
            this.f13187i = playbackStateCompat.f13165o;
            this.f13182d = playbackStateCompat.f13160j;
            this.f13184f = playbackStateCompat.f13162l;
            this.f13185g = playbackStateCompat.f13163m;
            this.f13186h = playbackStateCompat.f13164n;
            List<CustomAction> list = playbackStateCompat.f13166p;
            if (list != null) {
                arrayList.addAll(list);
            }
            this.f13188j = playbackStateCompat.f13167q;
            this.f13189k = playbackStateCompat.f13168r;
        }
    }

    public static final class CustomAction implements Parcelable {
        public static final Parcelable.Creator<CustomAction> CREATOR = new C2827a();

        /* JADX INFO: renamed from: e */
        public final String f13170e;

        /* JADX INFO: renamed from: i */
        public final CharSequence f13171i;

        /* JADX INFO: renamed from: j */
        public final int f13172j;

        /* JADX INFO: renamed from: k */
        public final Bundle f13173k;

        /* JADX INFO: renamed from: l */
        public PlaybackState.CustomAction f13174l;

        /* JADX INFO: renamed from: android.support.v4.media.session.PlaybackStateCompat$CustomAction$a */
        public class C2827a implements Parcelable.Creator<CustomAction> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public CustomAction createFromParcel(Parcel parcel) {
                return new CustomAction(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public CustomAction[] newArray(int i10) {
                return new CustomAction[i10];
            }
        }

        /* JADX INFO: renamed from: android.support.v4.media.session.PlaybackStateCompat$CustomAction$b */
        public static final class C2828b {

            /* JADX INFO: renamed from: a */
            public final String f13175a;

            /* JADX INFO: renamed from: b */
            public final CharSequence f13176b;

            /* JADX INFO: renamed from: c */
            public final int f13177c;

            /* JADX INFO: renamed from: d */
            public Bundle f13178d;

            public C2828b(String str, CharSequence charSequence, int i10) {
                if (TextUtils.isEmpty(str)) {
                    throw new IllegalArgumentException("You must specify an action to build a CustomAction");
                }
                if (TextUtils.isEmpty(charSequence)) {
                    throw new IllegalArgumentException("You must specify a name to build a CustomAction");
                }
                if (i10 == 0) {
                    throw new IllegalArgumentException("You must specify an icon resource id to build a CustomAction");
                }
                this.f13175a = str;
                this.f13176b = charSequence;
                this.f13177c = i10;
            }

            /* JADX INFO: renamed from: a */
            public CustomAction m14788a() {
                return new CustomAction(this.f13175a, this.f13176b, this.f13177c, this.f13178d);
            }
        }

        public CustomAction(String str, CharSequence charSequence, int i10, Bundle bundle) {
            this.f13170e = str;
            this.f13171i = charSequence;
            this.f13172j = i10;
            this.f13173k = bundle;
        }

        /* JADX INFO: renamed from: a */
        public static CustomAction m14784a(Object obj) {
            if (obj == null) {
                return null;
            }
            PlaybackState.CustomAction customAction = (PlaybackState.CustomAction) obj;
            Bundle extras = customAction.getExtras();
            MediaSessionCompat.m14658b(extras);
            CustomAction customAction2 = new CustomAction(customAction.getAction(), customAction.getName(), customAction.getIcon(), extras);
            customAction2.f13174l = customAction;
            return customAction2;
        }

        /* JADX INFO: renamed from: b */
        public Object m14785b() {
            PlaybackState.CustomAction customAction = this.f13174l;
            if (customAction != null) {
                return customAction;
            }
            PlaybackState.CustomAction.Builder builder = new PlaybackState.CustomAction.Builder(this.f13170e, this.f13171i, this.f13172j);
            builder.setExtras(this.f13173k);
            return builder.build();
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public String toString() {
            return "Action:mName='" + ((Object) this.f13171i) + ", mIcon=" + this.f13172j + ", mExtras=" + this.f13173k;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            parcel.writeString(this.f13170e);
            TextUtils.writeToParcel(this.f13171i, parcel, i10);
            parcel.writeInt(this.f13172j);
            parcel.writeBundle(this.f13173k);
        }

        public CustomAction(Parcel parcel) {
            this.f13170e = parcel.readString();
            this.f13171i = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
            this.f13172j = parcel.readInt();
            this.f13173k = parcel.readBundle(MediaSessionCompat.class.getClassLoader());
        }
    }

    public PlaybackStateCompat(Parcel parcel) {
        this.f13158e = parcel.readInt();
        this.f13159i = parcel.readLong();
        this.f13161k = parcel.readFloat();
        this.f13165o = parcel.readLong();
        this.f13160j = parcel.readLong();
        this.f13162l = parcel.readLong();
        this.f13164n = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        this.f13166p = parcel.createTypedArrayList(CustomAction.CREATOR);
        this.f13167q = parcel.readLong();
        this.f13168r = parcel.readBundle(MediaSessionCompat.class.getClassLoader());
        this.f13163m = parcel.readInt();
    }
}
