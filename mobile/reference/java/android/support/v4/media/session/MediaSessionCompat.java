package android.support.v4.media.session;

import android.annotation.SuppressLint;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.media.MediaMetadata;
import android.media.Rating;
import android.media.session.MediaSession;
import android.media.session.PlaybackState;
import android.net.Uri;
import android.os.BadParcelableException;
import android.os.Binder;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteCallbackList;
import android.os.RemoteException;
import android.os.ResultReceiver;
import android.os.SystemClock;
import android.support.v4.media.MediaDescriptionCompat;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.RatingCompat;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.app.BundleCompat;
import androidx.media.MediaSessionManager;
import androidx.media.session.MediaButtonReceiver;
import androidx.versionedparcelable.ParcelUtils;
import androidx.versionedparcelable.VersionedParcelable;
import io.sentry.android.core.SentryLogcatAdapter;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class MediaSessionCompat {

    /* JADX INFO: renamed from: d */
    public static int f13117d;

    /* JADX INFO: renamed from: a */
    public final InterfaceC2821c f13118a;

    /* JADX INFO: renamed from: b */
    public final MediaControllerCompat f13119b;

    /* JADX INFO: renamed from: c */
    public final ArrayList<InterfaceC2825g> f13120c;

    @SuppressLint({"BanParcelableUsage"})
    public static final class ResultReceiverWrapper implements Parcelable {
        public static final Parcelable.Creator<ResultReceiverWrapper> CREATOR = new C2817a();

        /* JADX INFO: renamed from: e */
        public ResultReceiver f13124e;

        /* JADX INFO: renamed from: android.support.v4.media.session.MediaSessionCompat$ResultReceiverWrapper$a */
        public class C2817a implements Parcelable.Creator<ResultReceiverWrapper> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public ResultReceiverWrapper createFromParcel(Parcel parcel) {
                return new ResultReceiverWrapper(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public ResultReceiverWrapper[] newArray(int i10) {
                return new ResultReceiverWrapper[i10];
            }
        }

        public ResultReceiverWrapper(Parcel parcel) {
            this.f13124e = (ResultReceiver) ResultReceiver.CREATOR.createFromParcel(parcel);
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            this.f13124e.writeToParcel(parcel, i10);
        }
    }

    @SuppressLint({"BanParcelableUsage"})
    public static final class Token implements Parcelable {
        public static final Parcelable.Creator<Token> CREATOR = new C2818a();

        /* JADX INFO: renamed from: e */
        public final Object f13125e;

        /* JADX INFO: renamed from: i */
        public final Object f13126i;

        /* JADX INFO: renamed from: j */
        @GuardedBy("mLock")
        public IMediaSession f13127j;

        /* JADX INFO: renamed from: k */
        @GuardedBy("mLock")
        public VersionedParcelable f13128k;

        /* JADX INFO: renamed from: android.support.v4.media.session.MediaSessionCompat$Token$a */
        public class C2818a implements Parcelable.Creator<Token> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Token createFromParcel(Parcel parcel) {
                return new Token(parcel.readParcelable(null));
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public Token[] newArray(int i10) {
                return new Token[i10];
            }
        }

        public Token(Object obj) {
            this(obj, null, null);
        }

        /* JADX INFO: renamed from: a */
        public static Token m14677a(Object obj) {
            return m14678b(obj, null);
        }

        @RestrictTo({RestrictTo.Scope.LIBRARY})
        /* JADX INFO: renamed from: b */
        public static Token m14678b(Object obj, IMediaSession iMediaSession) {
            if (obj == null) {
                return null;
            }
            if (obj instanceof MediaSession.Token) {
                return new Token(obj, iMediaSession);
            }
            throw new IllegalArgumentException("token is not a valid MediaSession.Token object");
        }

        @RestrictTo({RestrictTo.Scope.LIBRARY})
        /* JADX INFO: renamed from: d */
        public IMediaSession m14679d() {
            IMediaSession iMediaSession;
            synchronized (this.f13125e) {
                iMediaSession = this.f13127j;
            }
            return iMediaSession;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
        /* JADX INFO: renamed from: e */
        public VersionedParcelable m14680e() {
            VersionedParcelable versionedParcelable;
            synchronized (this.f13125e) {
                versionedParcelable = this.f13128k;
            }
            return versionedParcelable;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Token)) {
                return false;
            }
            Token token = (Token) obj;
            Object obj2 = this.f13126i;
            if (obj2 == null) {
                return token.f13126i == null;
            }
            Object obj3 = token.f13126i;
            if (obj3 == null) {
                return false;
            }
            return obj2.equals(obj3);
        }

        /* JADX INFO: renamed from: f */
        public Object m14681f() {
            return this.f13126i;
        }

        @RestrictTo({RestrictTo.Scope.LIBRARY})
        /* JADX INFO: renamed from: g */
        public void m14682g(IMediaSession iMediaSession) {
            synchronized (this.f13125e) {
                this.f13127j = iMediaSession;
            }
        }

        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
        /* JADX INFO: renamed from: h */
        public void m14683h(VersionedParcelable versionedParcelable) {
            synchronized (this.f13125e) {
                this.f13128k = versionedParcelable;
            }
        }

        public int hashCode() {
            Object obj = this.f13126i;
            if (obj == null) {
                return 0;
            }
            return obj.hashCode();
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            parcel.writeParcelable((Parcelable) this.f13126i, i10);
        }

        public Token(Object obj, IMediaSession iMediaSession) {
            this(obj, iMediaSession, null);
        }

        public Token(Object obj, IMediaSession iMediaSession, VersionedParcelable versionedParcelable) {
            this.f13125e = new Object();
            this.f13126i = obj;
            this.f13127j = iMediaSession;
            this.f13128k = versionedParcelable;
        }
    }

    /* JADX INFO: renamed from: android.support.v4.media.session.MediaSessionCompat$a */
    public class C2819a extends AbstractC2820b {
        public C2819a() {
        }
    }

    /* JADX INFO: renamed from: android.support.v4.media.session.MediaSessionCompat$c */
    public interface InterfaceC2821c {
        /* JADX INFO: renamed from: a */
        Token mo14719a();

        /* JADX INFO: renamed from: b */
        PlaybackStateCompat mo14720b();

        /* JADX INFO: renamed from: c */
        void mo14721c();

        /* JADX INFO: renamed from: d */
        void mo14722d(AbstractC2820b abstractC2820b, Handler handler);

        /* JADX INFO: renamed from: e */
        AbstractC2820b mo14723e();

        /* JADX INFO: renamed from: f */
        void mo14724f(MediaMetadataCompat mediaMetadataCompat);

        /* JADX INFO: renamed from: g */
        void mo14725g(PendingIntent pendingIntent);

        /* JADX INFO: renamed from: h */
        void mo14726h(boolean z9);

        /* JADX INFO: renamed from: i */
        void mo14727i(MediaSessionManager.RemoteUserInfo remoteUserInfo);

        /* JADX INFO: renamed from: j */
        void mo14728j(PlaybackStateCompat playbackStateCompat);
    }

    /* JADX INFO: renamed from: android.support.v4.media.session.MediaSessionCompat$f */
    @RequiresApi(ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_HORIZONTAL_BIAS)
    public static class C2824f extends C2823e {
        public C2824f(MediaSession mediaSession, VersionedParcelable versionedParcelable, Bundle bundle) {
            super(mediaSession, versionedParcelable, bundle);
        }
    }

    /* JADX INFO: renamed from: android.support.v4.media.session.MediaSessionCompat$g */
    public interface InterfaceC2825g {
        /* JADX INFO: renamed from: a */
        void m14773a();
    }

    public MediaSessionCompat(@NonNull Context context, @NonNull String str) {
        this(context, str, null, null);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    /* JADX INFO: renamed from: b */
    public static void m14658b(@Nullable Bundle bundle) {
        if (bundle != null) {
            bundle.setClassLoader(MediaSessionCompat.class.getClassLoader());
        }
    }

    /* JADX INFO: renamed from: e */
    public static PlaybackStateCompat m14659e(PlaybackStateCompat playbackStateCompat, MediaMetadataCompat mediaMetadataCompat) {
        long j10;
        if (playbackStateCompat == null) {
            return playbackStateCompat;
        }
        long jM14615d = -1;
        if (playbackStateCompat.m14782g() == -1) {
            return playbackStateCompat;
        }
        if (playbackStateCompat.m14783h() != 3 && playbackStateCompat.m14783h() != 4 && playbackStateCompat.m14783h() != 5) {
            return playbackStateCompat;
        }
        long jM14779d = playbackStateCompat.m14779d();
        if (jM14779d <= 0) {
            return playbackStateCompat;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long jM14780e = ((long) (playbackStateCompat.m14780e() * (jElapsedRealtime - jM14779d))) + playbackStateCompat.m14782g();
        if (mediaMetadataCompat != null && mediaMetadataCompat.m14614a("android.media.metadata.DURATION")) {
            jM14615d = mediaMetadataCompat.m14615d("android.media.metadata.DURATION");
        }
        if (jM14615d < 0 || jM14780e <= jM14615d) {
            j10 = jM14780e < 0 ? 0L : jM14780e;
        } else {
            j10 = jM14615d;
        }
        return new PlaybackStateCompat.C2830b(playbackStateCompat).m14795e(playbackStateCompat.m14783h(), j10, playbackStateCompat.m14780e(), jElapsedRealtime).m14792b();
    }

    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    /* JADX INFO: renamed from: l */
    public static Bundle m14660l(@Nullable Bundle bundle) {
        if (bundle == null) {
            return null;
        }
        m14658b(bundle);
        try {
            bundle.isEmpty();
            return bundle;
        } catch (BadParcelableException unused) {
            SentryLogcatAdapter.m31125d("MediaSessionCompat", "Could not unparcel the data.");
            return null;
        }
    }

    @RequiresApi(21)
    /* JADX INFO: renamed from: a */
    public final MediaSession m14661a(Context context, String str, Bundle bundle) {
        return Build.VERSION.SDK_INT >= 29 ? C2833c.m14800a(context, str, bundle) : new MediaSession(context, str);
    }

    /* JADX INFO: renamed from: c */
    public MediaControllerCompat m14662c() {
        return this.f13119b;
    }

    /* JADX INFO: renamed from: d */
    public Token m14663d() {
        return this.f13118a.mo14719a();
    }

    /* JADX INFO: renamed from: f */
    public void m14664f() {
        this.f13118a.mo14721c();
    }

    /* JADX INFO: renamed from: g */
    public void m14665g(boolean z9) {
        this.f13118a.mo14726h(z9);
        Iterator<InterfaceC2825g> it = this.f13120c.iterator();
        while (it.hasNext()) {
            it.next().m14773a();
        }
    }

    /* JADX INFO: renamed from: h */
    public void m14666h(AbstractC2820b abstractC2820b) {
        m14667i(abstractC2820b, null);
    }

    /* JADX INFO: renamed from: i */
    public void m14667i(AbstractC2820b abstractC2820b, Handler handler) {
        if (abstractC2820b == null) {
            this.f13118a.mo14722d(null, null);
            return;
        }
        InterfaceC2821c interfaceC2821c = this.f13118a;
        if (handler == null) {
            handler = new Handler();
        }
        interfaceC2821c.mo14722d(abstractC2820b, handler);
    }

    /* JADX INFO: renamed from: j */
    public void m14668j(MediaMetadataCompat mediaMetadataCompat) {
        this.f13118a.mo14724f(mediaMetadataCompat);
    }

    /* JADX INFO: renamed from: k */
    public void m14669k(PlaybackStateCompat playbackStateCompat) {
        this.f13118a.mo14728j(playbackStateCompat);
    }

    public MediaSessionCompat(@NonNull Context context, @NonNull String str, @Nullable ComponentName componentName, @Nullable PendingIntent pendingIntent) {
        this(context, str, componentName, pendingIntent, null);
    }

    public MediaSessionCompat(@NonNull Context context, @NonNull String str, @Nullable ComponentName componentName, @Nullable PendingIntent pendingIntent, @Nullable Bundle bundle) {
        this(context, str, componentName, pendingIntent, bundle, null);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public MediaSessionCompat(@NonNull Context context, @NonNull String str, @Nullable ComponentName componentName, @Nullable PendingIntent pendingIntent, @Nullable Bundle bundle, @Nullable VersionedParcelable versionedParcelable) {
        this.f13120c = new ArrayList<>();
        if (context != null) {
            if (!TextUtils.isEmpty(str)) {
                if (componentName == null && (componentName = MediaButtonReceiver.getMediaButtonReceiverComponent(context)) == null) {
                    SentryLogcatAdapter.m31127f("MediaSessionCompat", "Couldn't find a unique registered media button receiver in the given context.");
                }
                if (componentName != null && pendingIntent == null) {
                    Intent intent = new Intent("android.intent.action.MEDIA_BUTTON");
                    intent.setComponent(componentName);
                    pendingIntent = PendingIntent.getBroadcast(context, 0, intent, 0);
                }
                int i10 = Build.VERSION.SDK_INT;
                MediaSession mediaSessionM14661a = m14661a(context, str, bundle);
                if (i10 >= 29) {
                    this.f13118a = new C2824f(mediaSessionM14661a, versionedParcelable, bundle);
                } else {
                    this.f13118a = new C2823e(mediaSessionM14661a, versionedParcelable, bundle);
                }
                m14667i(new C2819a(), new Handler(Looper.myLooper() != null ? Looper.myLooper() : Looper.getMainLooper()));
                this.f13118a.mo14725g(pendingIntent);
                this.f13119b = new MediaControllerCompat(context, this);
                if (f13117d == 0) {
                    f13117d = (int) (TypedValue.applyDimension(1, 320.0f, context.getResources().getDisplayMetrics()) + 0.5f);
                    return;
                }
                return;
            }
            throw new IllegalArgumentException("tag must not be null or empty");
        }
        throw new IllegalArgumentException("context must not be null");
    }

    @SuppressLint({"BanParcelableUsage"})
    public static final class QueueItem implements Parcelable {
        public static final Parcelable.Creator<QueueItem> CREATOR = new C2816a();

        /* JADX INFO: renamed from: e */
        public final MediaDescriptionCompat f13121e;

        /* JADX INFO: renamed from: i */
        public final long f13122i;

        /* JADX INFO: renamed from: j */
        public MediaSession.QueueItem f13123j;

        /* JADX INFO: renamed from: android.support.v4.media.session.MediaSessionCompat$QueueItem$a */
        public class C2816a implements Parcelable.Creator<QueueItem> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public QueueItem createFromParcel(Parcel parcel) {
                return new QueueItem(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public QueueItem[] newArray(int i10) {
                return new QueueItem[i10];
            }
        }

        public QueueItem(MediaSession.QueueItem queueItem, MediaDescriptionCompat mediaDescriptionCompat, long j10) {
            if (mediaDescriptionCompat == null) {
                throw new IllegalArgumentException("Description cannot be null");
            }
            if (j10 == -1) {
                throw new IllegalArgumentException("Id cannot be QueueItem.UNKNOWN_ID");
            }
            this.f13121e = mediaDescriptionCompat;
            this.f13122i = j10;
            this.f13123j = queueItem;
        }

        /* JADX INFO: renamed from: a */
        public static QueueItem m14670a(Object obj) {
            if (obj == null) {
                return null;
            }
            MediaSession.QueueItem queueItem = (MediaSession.QueueItem) obj;
            return new QueueItem(queueItem, MediaDescriptionCompat.m14599a(queueItem.getDescription()), queueItem.getQueueId());
        }

        /* JADX INFO: renamed from: b */
        public static List<QueueItem> m14671b(List<?> list) {
            if (list == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            Iterator<?> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(m14670a(it.next()));
            }
            return arrayList;
        }

        /* JADX INFO: renamed from: d */
        public MediaDescriptionCompat m14672d() {
            return this.f13121e;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public String toString() {
            return "MediaSession.QueueItem {Description=" + this.f13121e + ", Id=" + this.f13122i + " }";
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            this.f13121e.writeToParcel(parcel, i10);
            parcel.writeLong(this.f13122i);
        }

        public QueueItem(Parcel parcel) {
            this.f13121e = MediaDescriptionCompat.CREATOR.createFromParcel(parcel);
            this.f13122i = parcel.readLong();
        }
    }

    /* JADX INFO: renamed from: android.support.v4.media.session.MediaSessionCompat$b */
    public static abstract class AbstractC2820b {

        /* JADX INFO: renamed from: c */
        public boolean f13132c;

        /* JADX INFO: renamed from: e */
        @GuardedBy("mLock")
        public a f13134e;

        /* JADX INFO: renamed from: a */
        public final Object f13130a = new Object();

        /* JADX INFO: renamed from: b */
        public final MediaSession.Callback f13131b = new b();

        /* JADX INFO: renamed from: d */
        @GuardedBy("mLock")
        public WeakReference<InterfaceC2821c> f13133d = new WeakReference<>(null);

        /* JADX INFO: renamed from: android.support.v4.media.session.MediaSessionCompat$b$a */
        public class a extends Handler {
            public a(Looper looper) {
                super(looper);
            }

            @Override // android.os.Handler
            public void handleMessage(Message message) {
                InterfaceC2821c interfaceC2821c;
                AbstractC2820b abstractC2820b;
                a aVar;
                if (message.what == 1) {
                    synchronized (AbstractC2820b.this.f13130a) {
                        interfaceC2821c = AbstractC2820b.this.f13133d.get();
                        abstractC2820b = AbstractC2820b.this;
                        aVar = abstractC2820b.f13134e;
                    }
                    if (interfaceC2821c == null || abstractC2820b != interfaceC2821c.mo14723e() || aVar == null) {
                        return;
                    }
                    interfaceC2821c.mo14727i((MediaSessionManager.RemoteUserInfo) message.obj);
                    AbstractC2820b.this.m14690a(interfaceC2821c, aVar);
                    interfaceC2821c.mo14727i(null);
                }
            }
        }

        /* JADX INFO: renamed from: D */
        public void m14689D(InterfaceC2821c interfaceC2821c, Handler handler) {
            synchronized (this.f13130a) {
                try {
                    this.f13133d = new WeakReference<>(interfaceC2821c);
                    a aVar = this.f13134e;
                    a aVar2 = null;
                    if (aVar != null) {
                        aVar.removeCallbacksAndMessages(null);
                    }
                    if (interfaceC2821c != null && handler != null) {
                        aVar2 = new a(handler.getLooper());
                    }
                    this.f13134e = aVar2;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        /* JADX INFO: renamed from: a */
        public void m14690a(InterfaceC2821c interfaceC2821c, Handler handler) {
            if (this.f13132c) {
                this.f13132c = false;
                handler.removeMessages(1);
                PlaybackStateCompat playbackStateCompatMo14720b = interfaceC2821c.mo14720b();
                long jM14778b = playbackStateCompatMo14720b == null ? 0L : playbackStateCompatMo14720b.m14778b();
                boolean z9 = playbackStateCompatMo14720b != null && playbackStateCompatMo14720b.m14783h() == 3;
                boolean z10 = (516 & jM14778b) != 0;
                boolean z11 = (jM14778b & 514) != 0;
                if (z9 && z11) {
                    mo14697h();
                } else {
                    if (z9 || !z10) {
                        return;
                    }
                    mo14698i();
                }
            }
        }

        /* JADX INFO: renamed from: g */
        public boolean m14696g(Intent intent) {
            return false;
        }

        /* JADX INFO: renamed from: A */
        public void m14686A() {
        }

        /* JADX INFO: renamed from: C */
        public void m14688C() {
        }

        /* JADX INFO: renamed from: f */
        public void m14695f() {
        }

        /* JADX INFO: renamed from: h */
        public void mo14697h() {
        }

        /* JADX INFO: renamed from: i */
        public void mo14698i() {
        }

        /* JADX INFO: renamed from: m */
        public void m14702m() {
        }

        /* JADX INFO: renamed from: r */
        public void m14707r() {
        }

        /* JADX INFO: renamed from: z */
        public void m14715z() {
        }

        /* JADX INFO: renamed from: android.support.v4.media.session.MediaSessionCompat$b$b */
        @RequiresApi(21)
        public class b extends MediaSession.Callback {
            public b() {
            }

            /* JADX INFO: renamed from: a */
            public final void m14716a(InterfaceC2821c interfaceC2821c) {
                interfaceC2821c.mo14727i(null);
            }

            /* JADX INFO: renamed from: b */
            public final C2822d m14717b() {
                C2822d c2822d;
                synchronized (AbstractC2820b.this.f13130a) {
                    c2822d = (C2822d) AbstractC2820b.this.f13133d.get();
                }
                if (AbstractC2820b.this == c2822d.mo14723e()) {
                    return c2822d;
                }
                return null;
            }

            @Override // android.media.session.MediaSession.Callback
            public void onCommand(String str, Bundle bundle, ResultReceiver resultReceiver) {
                C2822d c2822dM14717b = m14717b();
                if (c2822dM14717b == null) {
                    return;
                }
                MediaSessionCompat.m14658b(bundle);
                m14718c(c2822dM14717b);
                try {
                    QueueItem queueItem = null;
                    IBinder iBinderAsBinder = null;
                    queueItem = null;
                    if (str.equals("android.support.v4.media.session.command.GET_EXTRA_BINDER")) {
                        Bundle bundle2 = new Bundle();
                        Token tokenMo14719a = c2822dM14717b.mo14719a();
                        IMediaSession iMediaSessionM14679d = tokenMo14719a.m14679d();
                        if (iMediaSessionM14679d != null) {
                            iBinderAsBinder = iMediaSessionM14679d.asBinder();
                        }
                        BundleCompat.putBinder(bundle2, "android.support.v4.media.session.EXTRA_BINDER", iBinderAsBinder);
                        ParcelUtils.putVersionedParcelable(bundle2, "android.support.v4.media.session.SESSION_TOKEN2", tokenMo14719a.m14680e());
                        resultReceiver.send(0, bundle2);
                    } else if (str.equals("android.support.v4.media.session.command.ADD_QUEUE_ITEM")) {
                        AbstractC2820b.this.m14691b((MediaDescriptionCompat) bundle.getParcelable("android.support.v4.media.session.command.ARGUMENT_MEDIA_DESCRIPTION"));
                    } else if (str.equals("android.support.v4.media.session.command.ADD_QUEUE_ITEM_AT")) {
                        AbstractC2820b.this.m14692c((MediaDescriptionCompat) bundle.getParcelable("android.support.v4.media.session.command.ARGUMENT_MEDIA_DESCRIPTION"), bundle.getInt("android.support.v4.media.session.command.ARGUMENT_INDEX"));
                    } else if (str.equals("android.support.v4.media.session.command.REMOVE_QUEUE_ITEM")) {
                        AbstractC2820b.this.m14706q((MediaDescriptionCompat) bundle.getParcelable("android.support.v4.media.session.command.ARGUMENT_MEDIA_DESCRIPTION"));
                    } else if (!str.equals("android.support.v4.media.session.command.REMOVE_QUEUE_ITEM_AT")) {
                        AbstractC2820b.this.m14693d(str, bundle, resultReceiver);
                    } else if (c2822dM14717b.f13144h != null) {
                        int i10 = bundle.getInt("android.support.v4.media.session.command.ARGUMENT_INDEX", -1);
                        if (i10 >= 0 && i10 < c2822dM14717b.f13144h.size()) {
                            queueItem = c2822dM14717b.f13144h.get(i10);
                        }
                        if (queueItem != null) {
                            AbstractC2820b.this.m14706q(queueItem.m14672d());
                        }
                    }
                } catch (BadParcelableException unused) {
                    SentryLogcatAdapter.m31125d("MediaSessionCompat", "Could not unparcel the extra data.");
                }
                m14716a(c2822dM14717b);
            }

            @Override // android.media.session.MediaSession.Callback
            public void onCustomAction(String str, Bundle bundle) {
                C2822d c2822dM14717b = m14717b();
                if (c2822dM14717b == null) {
                    return;
                }
                MediaSessionCompat.m14658b(bundle);
                m14718c(c2822dM14717b);
                try {
                    if (str.equals("android.support.v4.media.session.action.PLAY_FROM_URI")) {
                        Uri uri = (Uri) bundle.getParcelable("android.support.v4.media.session.action.ARGUMENT_URI");
                        Bundle bundle2 = bundle.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS");
                        MediaSessionCompat.m14658b(bundle2);
                        AbstractC2820b.this.m14701l(uri, bundle2);
                    } else if (str.equals("android.support.v4.media.session.action.PREPARE")) {
                        AbstractC2820b.this.m14702m();
                    } else if (str.equals("android.support.v4.media.session.action.PREPARE_FROM_MEDIA_ID")) {
                        String string = bundle.getString("android.support.v4.media.session.action.ARGUMENT_MEDIA_ID");
                        Bundle bundle3 = bundle.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS");
                        MediaSessionCompat.m14658b(bundle3);
                        AbstractC2820b.this.m14703n(string, bundle3);
                    } else if (str.equals("android.support.v4.media.session.action.PREPARE_FROM_SEARCH")) {
                        String string2 = bundle.getString("android.support.v4.media.session.action.ARGUMENT_QUERY");
                        Bundle bundle4 = bundle.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS");
                        MediaSessionCompat.m14658b(bundle4);
                        AbstractC2820b.this.m14704o(string2, bundle4);
                    } else if (str.equals("android.support.v4.media.session.action.PREPARE_FROM_URI")) {
                        Uri uri2 = (Uri) bundle.getParcelable("android.support.v4.media.session.action.ARGUMENT_URI");
                        Bundle bundle5 = bundle.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS");
                        MediaSessionCompat.m14658b(bundle5);
                        AbstractC2820b.this.m14705p(uri2, bundle5);
                    } else if (str.equals("android.support.v4.media.session.action.SET_CAPTIONING_ENABLED")) {
                        AbstractC2820b.this.m14709t(bundle.getBoolean("android.support.v4.media.session.action.ARGUMENT_CAPTIONING_ENABLED"));
                    } else if (str.equals("android.support.v4.media.session.action.SET_REPEAT_MODE")) {
                        AbstractC2820b.this.m14713x(bundle.getInt("android.support.v4.media.session.action.ARGUMENT_REPEAT_MODE"));
                    } else if (str.equals("android.support.v4.media.session.action.SET_SHUFFLE_MODE")) {
                        AbstractC2820b.this.m14714y(bundle.getInt("android.support.v4.media.session.action.ARGUMENT_SHUFFLE_MODE"));
                    } else if (str.equals("android.support.v4.media.session.action.SET_RATING")) {
                        RatingCompat ratingCompat = (RatingCompat) bundle.getParcelable("android.support.v4.media.session.action.ARGUMENT_RATING");
                        Bundle bundle6 = bundle.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS");
                        MediaSessionCompat.m14658b(bundle6);
                        AbstractC2820b.this.m14712w(ratingCompat, bundle6);
                    } else if (str.equals("android.support.v4.media.session.action.SET_PLAYBACK_SPEED")) {
                        AbstractC2820b.this.m14710u(bundle.getFloat("android.support.v4.media.session.action.ARGUMENT_PLAYBACK_SPEED", 1.0f));
                    } else {
                        AbstractC2820b.this.mo14694e(str, bundle);
                    }
                } catch (BadParcelableException unused) {
                    SentryLogcatAdapter.m31125d("MediaSessionCompat", "Could not unparcel the data.");
                }
                m14716a(c2822dM14717b);
            }

            @Override // android.media.session.MediaSession.Callback
            public void onFastForward() {
                C2822d c2822dM14717b = m14717b();
                if (c2822dM14717b == null) {
                    return;
                }
                m14718c(c2822dM14717b);
                AbstractC2820b.this.m14695f();
                m14716a(c2822dM14717b);
            }

            @Override // android.media.session.MediaSession.Callback
            public boolean onMediaButtonEvent(Intent intent) {
                C2822d c2822dM14717b = m14717b();
                if (c2822dM14717b == null) {
                    return false;
                }
                m14718c(c2822dM14717b);
                boolean zM14696g = AbstractC2820b.this.m14696g(intent);
                m14716a(c2822dM14717b);
                return zM14696g || super.onMediaButtonEvent(intent);
            }

            @Override // android.media.session.MediaSession.Callback
            public void onPause() {
                C2822d c2822dM14717b = m14717b();
                if (c2822dM14717b == null) {
                    return;
                }
                m14718c(c2822dM14717b);
                AbstractC2820b.this.mo14697h();
                m14716a(c2822dM14717b);
            }

            @Override // android.media.session.MediaSession.Callback
            public void onPlay() {
                C2822d c2822dM14717b = m14717b();
                if (c2822dM14717b == null) {
                    return;
                }
                m14718c(c2822dM14717b);
                AbstractC2820b.this.mo14698i();
                m14716a(c2822dM14717b);
            }

            @Override // android.media.session.MediaSession.Callback
            public void onPlayFromMediaId(String str, Bundle bundle) {
                C2822d c2822dM14717b = m14717b();
                if (c2822dM14717b == null) {
                    return;
                }
                MediaSessionCompat.m14658b(bundle);
                m14718c(c2822dM14717b);
                AbstractC2820b.this.m14699j(str, bundle);
                m14716a(c2822dM14717b);
            }

            @Override // android.media.session.MediaSession.Callback
            public void onPlayFromSearch(String str, Bundle bundle) {
                C2822d c2822dM14717b = m14717b();
                if (c2822dM14717b == null) {
                    return;
                }
                MediaSessionCompat.m14658b(bundle);
                m14718c(c2822dM14717b);
                AbstractC2820b.this.m14700k(str, bundle);
                m14716a(c2822dM14717b);
            }

            @Override // android.media.session.MediaSession.Callback
            @RequiresApi(23)
            public void onPlayFromUri(Uri uri, Bundle bundle) {
                C2822d c2822dM14717b = m14717b();
                if (c2822dM14717b == null) {
                    return;
                }
                MediaSessionCompat.m14658b(bundle);
                m14718c(c2822dM14717b);
                AbstractC2820b.this.m14701l(uri, bundle);
                m14716a(c2822dM14717b);
            }

            @Override // android.media.session.MediaSession.Callback
            @RequiresApi(24)
            public void onPrepare() {
                C2822d c2822dM14717b = m14717b();
                if (c2822dM14717b == null) {
                    return;
                }
                m14718c(c2822dM14717b);
                AbstractC2820b.this.m14702m();
                m14716a(c2822dM14717b);
            }

            @Override // android.media.session.MediaSession.Callback
            @RequiresApi(24)
            public void onPrepareFromMediaId(String str, Bundle bundle) {
                C2822d c2822dM14717b = m14717b();
                if (c2822dM14717b == null) {
                    return;
                }
                MediaSessionCompat.m14658b(bundle);
                m14718c(c2822dM14717b);
                AbstractC2820b.this.m14703n(str, bundle);
                m14716a(c2822dM14717b);
            }

            @Override // android.media.session.MediaSession.Callback
            @RequiresApi(24)
            public void onPrepareFromSearch(String str, Bundle bundle) {
                C2822d c2822dM14717b = m14717b();
                if (c2822dM14717b == null) {
                    return;
                }
                MediaSessionCompat.m14658b(bundle);
                m14718c(c2822dM14717b);
                AbstractC2820b.this.m14704o(str, bundle);
                m14716a(c2822dM14717b);
            }

            @Override // android.media.session.MediaSession.Callback
            @RequiresApi(24)
            public void onPrepareFromUri(Uri uri, Bundle bundle) {
                C2822d c2822dM14717b = m14717b();
                if (c2822dM14717b == null) {
                    return;
                }
                MediaSessionCompat.m14658b(bundle);
                m14718c(c2822dM14717b);
                AbstractC2820b.this.m14705p(uri, bundle);
                m14716a(c2822dM14717b);
            }

            @Override // android.media.session.MediaSession.Callback
            public void onRewind() {
                C2822d c2822dM14717b = m14717b();
                if (c2822dM14717b == null) {
                    return;
                }
                m14718c(c2822dM14717b);
                AbstractC2820b.this.m14707r();
                m14716a(c2822dM14717b);
            }

            @Override // android.media.session.MediaSession.Callback
            public void onSeekTo(long j10) {
                C2822d c2822dM14717b = m14717b();
                if (c2822dM14717b == null) {
                    return;
                }
                m14718c(c2822dM14717b);
                AbstractC2820b.this.mo14708s(j10);
                m14716a(c2822dM14717b);
            }

            @Override // android.media.session.MediaSession.Callback
            @RequiresApi(ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_HORIZONTAL_BIAS)
            public void onSetPlaybackSpeed(float f10) {
                C2822d c2822dM14717b = m14717b();
                if (c2822dM14717b == null) {
                    return;
                }
                m14718c(c2822dM14717b);
                AbstractC2820b.this.m14710u(f10);
                m14716a(c2822dM14717b);
            }

            @Override // android.media.session.MediaSession.Callback
            public void onSetRating(Rating rating) {
                C2822d c2822dM14717b = m14717b();
                if (c2822dM14717b == null) {
                    return;
                }
                m14718c(c2822dM14717b);
                AbstractC2820b.this.m14711v(RatingCompat.m14623a(rating));
                m14716a(c2822dM14717b);
            }

            @Override // android.media.session.MediaSession.Callback
            public void onSkipToNext() {
                C2822d c2822dM14717b = m14717b();
                if (c2822dM14717b == null) {
                    return;
                }
                m14718c(c2822dM14717b);
                AbstractC2820b.this.m14715z();
                m14716a(c2822dM14717b);
            }

            @Override // android.media.session.MediaSession.Callback
            public void onSkipToPrevious() {
                C2822d c2822dM14717b = m14717b();
                if (c2822dM14717b == null) {
                    return;
                }
                m14718c(c2822dM14717b);
                AbstractC2820b.this.m14686A();
                m14716a(c2822dM14717b);
            }

            @Override // android.media.session.MediaSession.Callback
            public void onSkipToQueueItem(long j10) {
                C2822d c2822dM14717b = m14717b();
                if (c2822dM14717b == null) {
                    return;
                }
                m14718c(c2822dM14717b);
                AbstractC2820b.this.m14687B(j10);
                m14716a(c2822dM14717b);
            }

            @Override // android.media.session.MediaSession.Callback
            public void onStop() {
                C2822d c2822dM14717b = m14717b();
                if (c2822dM14717b == null) {
                    return;
                }
                m14718c(c2822dM14717b);
                AbstractC2820b.this.m14688C();
                m14716a(c2822dM14717b);
            }

            /* JADX INFO: renamed from: c */
            public final void m14718c(InterfaceC2821c interfaceC2821c) {
            }
        }

        /* JADX INFO: renamed from: B */
        public void m14687B(long j10) {
        }

        /* JADX INFO: renamed from: b */
        public void m14691b(MediaDescriptionCompat mediaDescriptionCompat) {
        }

        /* JADX INFO: renamed from: q */
        public void m14706q(MediaDescriptionCompat mediaDescriptionCompat) {
        }

        /* JADX INFO: renamed from: s */
        public void mo14708s(long j10) {
        }

        /* JADX INFO: renamed from: t */
        public void m14709t(boolean z9) {
        }

        /* JADX INFO: renamed from: u */
        public void m14710u(float f10) {
        }

        /* JADX INFO: renamed from: v */
        public void m14711v(RatingCompat ratingCompat) {
        }

        /* JADX INFO: renamed from: x */
        public void m14713x(int i10) {
        }

        /* JADX INFO: renamed from: y */
        public void m14714y(int i10) {
        }

        /* JADX INFO: renamed from: c */
        public void m14692c(MediaDescriptionCompat mediaDescriptionCompat, int i10) {
        }

        /* JADX INFO: renamed from: e */
        public void mo14694e(String str, Bundle bundle) {
        }

        /* JADX INFO: renamed from: j */
        public void m14699j(String str, Bundle bundle) {
        }

        /* JADX INFO: renamed from: k */
        public void m14700k(String str, Bundle bundle) {
        }

        /* JADX INFO: renamed from: l */
        public void m14701l(Uri uri, Bundle bundle) {
        }

        /* JADX INFO: renamed from: n */
        public void m14703n(String str, Bundle bundle) {
        }

        /* JADX INFO: renamed from: o */
        public void m14704o(String str, Bundle bundle) {
        }

        /* JADX INFO: renamed from: p */
        public void m14705p(Uri uri, Bundle bundle) {
        }

        /* JADX INFO: renamed from: w */
        public void m14712w(RatingCompat ratingCompat, Bundle bundle) {
        }

        /* JADX INFO: renamed from: d */
        public void m14693d(String str, Bundle bundle, ResultReceiver resultReceiver) {
        }
    }

    /* JADX INFO: renamed from: android.support.v4.media.session.MediaSessionCompat$d */
    @RequiresApi(21)
    public static class C2822d implements InterfaceC2821c {

        /* JADX INFO: renamed from: a */
        public final MediaSession f13137a;

        /* JADX INFO: renamed from: b */
        public final Token f13138b;

        /* JADX INFO: renamed from: d */
        public Bundle f13140d;

        /* JADX INFO: renamed from: g */
        public PlaybackStateCompat f13143g;

        /* JADX INFO: renamed from: h */
        public List<QueueItem> f13144h;

        /* JADX INFO: renamed from: i */
        public MediaMetadataCompat f13145i;

        /* JADX INFO: renamed from: j */
        public int f13146j;

        /* JADX INFO: renamed from: k */
        public boolean f13147k;

        /* JADX INFO: renamed from: l */
        public int f13148l;

        /* JADX INFO: renamed from: m */
        public int f13149m;

        /* JADX INFO: renamed from: n */
        @GuardedBy("mLock")
        public AbstractC2820b f13150n;

        /* JADX INFO: renamed from: o */
        @GuardedBy("mLock")
        public MediaSessionManager.RemoteUserInfo f13151o;

        /* JADX INFO: renamed from: c */
        public final Object f13139c = new Object();

        /* JADX INFO: renamed from: e */
        public boolean f13141e = false;

        /* JADX INFO: renamed from: f */
        public final RemoteCallbackList<IMediaControllerCallback> f13142f = new RemoteCallbackList<>();

        public C2822d(MediaSession mediaSession, VersionedParcelable versionedParcelable, Bundle bundle) {
            this.f13137a = mediaSession;
            this.f13138b = new Token(mediaSession.getSessionToken(), new a(), versionedParcelable);
            this.f13140d = bundle;
            m14729k(3);
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.InterfaceC2821c
        /* JADX INFO: renamed from: a */
        public Token mo14719a() {
            return this.f13138b;
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.InterfaceC2821c
        /* JADX INFO: renamed from: b */
        public PlaybackStateCompat mo14720b() {
            return this.f13143g;
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.InterfaceC2821c
        /* JADX INFO: renamed from: c */
        public void mo14721c() {
            this.f13141e = true;
            this.f13142f.kill();
            this.f13137a.setCallback(null);
            this.f13137a.release();
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.InterfaceC2821c
        /* JADX INFO: renamed from: d */
        public void mo14722d(AbstractC2820b abstractC2820b, Handler handler) {
            synchronized (this.f13139c) {
                try {
                    this.f13150n = abstractC2820b;
                    this.f13137a.setCallback(abstractC2820b == null ? null : abstractC2820b.f13131b, handler);
                    if (abstractC2820b != null) {
                        abstractC2820b.m14689D(this, handler);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.InterfaceC2821c
        /* JADX INFO: renamed from: e */
        public AbstractC2820b mo14723e() {
            AbstractC2820b abstractC2820b;
            synchronized (this.f13139c) {
                abstractC2820b = this.f13150n;
            }
            return abstractC2820b;
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.InterfaceC2821c
        /* JADX INFO: renamed from: f */
        public void mo14724f(MediaMetadataCompat mediaMetadataCompat) {
            this.f13145i = mediaMetadataCompat;
            this.f13137a.setMetadata(mediaMetadataCompat == null ? null : (MediaMetadata) mediaMetadataCompat.m14616e());
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.InterfaceC2821c
        /* JADX INFO: renamed from: g */
        public void mo14725g(PendingIntent pendingIntent) {
            this.f13137a.setMediaButtonReceiver(pendingIntent);
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.InterfaceC2821c
        /* JADX INFO: renamed from: h */
        public void mo14726h(boolean z9) {
            this.f13137a.setActive(z9);
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.InterfaceC2821c
        /* JADX INFO: renamed from: i */
        public void mo14727i(MediaSessionManager.RemoteUserInfo remoteUserInfo) {
            synchronized (this.f13139c) {
                this.f13151o = remoteUserInfo;
            }
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.InterfaceC2821c
        /* JADX INFO: renamed from: j */
        public void mo14728j(PlaybackStateCompat playbackStateCompat) {
            this.f13143g = playbackStateCompat;
            for (int iBeginBroadcast = this.f13142f.beginBroadcast() - 1; iBeginBroadcast >= 0; iBeginBroadcast--) {
                try {
                    ((IMediaControllerCallback) this.f13142f.getBroadcastItem(iBeginBroadcast)).mo14655j0(playbackStateCompat);
                } catch (RemoteException unused) {
                }
            }
            this.f13142f.finishBroadcast();
            this.f13137a.setPlaybackState(playbackStateCompat == null ? null : (PlaybackState) playbackStateCompat.m14781f());
        }

        @SuppressLint({"WrongConstant"})
        /* JADX INFO: renamed from: k */
        public void m14729k(int i10) {
            this.f13137a.setFlags(i10 | 3);
        }

        /* JADX INFO: renamed from: android.support.v4.media.session.MediaSessionCompat$d$a */
        public class a extends IMediaSession.a {
            public a() {
            }

            @Override // android.support.v4.media.session.IMediaSession
            /* JADX INFO: renamed from: A */
            public void mo14730A(IMediaControllerCallback iMediaControllerCallback) {
                C2822d.this.f13142f.unregister(iMediaControllerCallback);
            }

            @Override // android.support.v4.media.session.IMediaSession
            /* JADX INFO: renamed from: B */
            public void mo14731B(String str, Bundle bundle) {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            /* JADX INFO: renamed from: C */
            public void mo14732C(String str, Bundle bundle) {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            /* JADX INFO: renamed from: D */
            public void mo14733D() {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            /* JADX INFO: renamed from: F */
            public void mo14734F(Uri uri, Bundle bundle) {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            /* JADX INFO: renamed from: G */
            public void mo14735G(long j10) {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            /* JADX INFO: renamed from: I */
            public void mo14736I(float f10) {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            /* JADX INFO: renamed from: J */
            public boolean mo14737J(KeyEvent keyEvent) {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            /* JADX INFO: renamed from: N */
            public void mo14738N(int i10, int i11, String str) {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            /* JADX INFO: renamed from: O */
            public void mo14739O(RatingCompat ratingCompat, Bundle bundle) {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            /* JADX INFO: renamed from: Q */
            public void mo14740Q(MediaDescriptionCompat mediaDescriptionCompat, int i10) {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            /* JADX INFO: renamed from: S */
            public void mo14741S(boolean z9) {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            /* JADX INFO: renamed from: U */
            public int mo14742U() {
                return C2822d.this.f13149m;
            }

            @Override // android.support.v4.media.session.IMediaSession
            /* JADX INFO: renamed from: V */
            public void mo14743V(int i10) {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            /* JADX INFO: renamed from: W */
            public boolean mo14744W() {
                return C2822d.this.f13147k;
            }

            @Override // android.support.v4.media.session.IMediaSession
            /* JADX INFO: renamed from: Z */
            public void mo14745Z(String str, Bundle bundle, ResultReceiverWrapper resultReceiverWrapper) {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            /* JADX INFO: renamed from: a */
            public void mo14746a() {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            /* JADX INFO: renamed from: a0 */
            public List<QueueItem> mo14747a0() {
                return null;
            }

            @Override // android.support.v4.media.session.IMediaSession
            /* JADX INFO: renamed from: b */
            public PlaybackStateCompat mo14748b() {
                C2822d c2822d = C2822d.this;
                return MediaSessionCompat.m14659e(c2822d.f13143g, c2822d.f13145i);
            }

            @Override // android.support.v4.media.session.IMediaSession
            /* JADX INFO: renamed from: b0 */
            public void mo14749b0(int i10) {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            /* JADX INFO: renamed from: c */
            public void mo14750c() {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            /* JADX INFO: renamed from: c0 */
            public void mo14751c0() {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            /* JADX INFO: renamed from: d */
            public void mo14752d(String str, Bundle bundle) {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            /* JADX INFO: renamed from: d0 */
            public int mo14753d0() {
                return C2822d.this.f13148l;
            }

            @Override // android.support.v4.media.session.IMediaSession
            /* JADX INFO: renamed from: e */
            public void mo14754e(IMediaControllerCallback iMediaControllerCallback) {
                if (C2822d.this.f13141e) {
                    return;
                }
                C2822d.this.f13142f.register(iMediaControllerCallback, new MediaSessionManager.RemoteUserInfo(MediaSessionManager.RemoteUserInfo.LEGACY_CONTROLLER, Binder.getCallingPid(), Binder.getCallingUid()));
            }

            @Override // android.support.v4.media.session.IMediaSession
            /* JADX INFO: renamed from: e0 */
            public void mo14755e0(long j10) {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            /* JADX INFO: renamed from: g */
            public boolean mo14757g() {
                return false;
            }

            @Override // android.support.v4.media.session.IMediaSession
            /* JADX INFO: renamed from: g0 */
            public ParcelableVolumeInfo mo14758g0() {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            public Bundle getExtras() {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            public long getFlags() {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            public MediaMetadataCompat getMetadata() {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            public String getPackageName() {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            public String getTag() {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            /* JADX INFO: renamed from: h */
            public void mo14759h(RatingCompat ratingCompat) {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            /* JADX INFO: renamed from: i0 */
            public void mo14760i0(int i10) {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            /* JADX INFO: renamed from: j */
            public void mo14761j(int i10, int i11, String str) {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            /* JADX INFO: renamed from: k */
            public void mo14762k(Uri uri, Bundle bundle) {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            /* JADX INFO: renamed from: l */
            public void mo14763l(MediaDescriptionCompat mediaDescriptionCompat) {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            /* JADX INFO: renamed from: m */
            public boolean mo14764m() {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            /* JADX INFO: renamed from: n */
            public void mo14765n(MediaDescriptionCompat mediaDescriptionCompat) {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void next() {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            /* JADX INFO: renamed from: o */
            public PendingIntent mo14766o() {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            /* JADX INFO: renamed from: p */
            public int mo14767p() {
                return C2822d.this.f13146j;
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void previous() {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            /* JADX INFO: renamed from: r */
            public void mo14768r(String str, Bundle bundle) {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            /* JADX INFO: renamed from: s */
            public void mo14769s() {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void stop() {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            /* JADX INFO: renamed from: w */
            public CharSequence mo14770w() {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            /* JADX INFO: renamed from: y */
            public void mo14771y(String str, Bundle bundle) {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            /* JADX INFO: renamed from: z */
            public Bundle mo14772z() {
                if (C2822d.this.f13140d == null) {
                    return null;
                }
                return new Bundle(C2822d.this.f13140d);
            }

            @Override // android.support.v4.media.session.IMediaSession
            /* JADX INFO: renamed from: f0 */
            public void mo14756f0(boolean z9) {
            }
        }
    }

    /* JADX INFO: renamed from: android.support.v4.media.session.MediaSessionCompat$e */
    @RequiresApi(28)
    public static class C2823e extends C2822d {
        public C2823e(MediaSession mediaSession, VersionedParcelable versionedParcelable, Bundle bundle) {
            super(mediaSession, versionedParcelable, bundle);
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.C2822d, android.support.v4.media.session.MediaSessionCompat.InterfaceC2821c
        /* JADX INFO: renamed from: i */
        public void mo14727i(MediaSessionManager.RemoteUserInfo remoteUserInfo) {
        }
    }
}
