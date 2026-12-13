package p341g3;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.Iterator;
import kotlin.Logger2;
import kotlin.LoggerFactory;
import p323e7.Lazy5;
import p323e7.LazyJVM;
import p323e7.Unit;
import p369i9.Jsoup;
import p402l9.Document2;
import p402l9.Element;
import p407m3.SerialWorkExecutor;
import p407m3.Threading;
import p413m9.Elements;
import p455q7.Closeable;
import p488t7.InterfaceC10177a;
import p506v3.DI;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: g3.h, reason: use source file name */
/* JADX INFO: compiled from: YouTubeMetaParser.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ'\u0010\f\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\f\u0010\u000bJ\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\r\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0013\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0012R\u001b\u0010\u0018\u001a\u00020\u00148BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017¨\u0006\u0019"}, m34209d2 = {"Lg3/h;", "", "<init>", "()V", "", "videoId", "locale", "Lg3/g;", "listener", "Le7/E;", "e", "(Ljava/lang/String;Ljava/lang/String;Lg3/g;)V", DateTokenConverter.CONVERTER_KEY, "src", "Landroid/graphics/Bitmap;", "b", "(Ljava/lang/String;)Landroid/graphics/Bitmap;", "LC3/n;", "LC3/n;", "LOG", "Lm3/L;", "c", "Le7/g;", "()Lm3/L;", "serial", "adguard_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class YouTubeMetaParser {

    /* JADX INFO: renamed from: a */
    public static final YouTubeMetaParser f32225a = new YouTubeMetaParser();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final Logger2 LOG = LoggerFactory.f756a.m1215b(Reflection.m34216b(YouTubeMetaParser.class));

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public static final Lazy5 serial = LazyJVM.m27662b(b.f32231e);

    /* JADX INFO: renamed from: g3.h$a */
    /* JADX INFO: compiled from: YouTubeMetaParser.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class a extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f32228e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ String f32229i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ VideoMetaListener f32230j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, String str2, VideoMetaListener videoMetaListener) {
            super(0);
            this.f32228e = str;
            this.f32229i = str2;
            this.f32230j = videoMetaListener;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            YouTubeMetaParser.f32225a.m28967d(this.f32228e, this.f32229i, this.f32230j);
        }
    }

    /* JADX INFO: renamed from: g3.h$b */
    /* JADX INFO: compiled from: YouTubeMetaParser.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Lm3/L;", "a", "()Lm3/L;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class b extends Lambda implements InterfaceC10177a<SerialWorkExecutor> {

        /* JADX INFO: renamed from: e */
        public static final b f32231e = new b();

        public b() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final SerialWorkExecutor invoke() {
            return ((Threading) DI.f41138a.m39276f(Reflection.m34216b(Threading.class), null)).mo34954b("youtube-meta-parser");
        }
    }

    /* JADX INFO: renamed from: b */
    public final Bitmap m28965b(String src) {
        try {
            URLConnection uRLConnectionOpenConnection = new URL(src).openConnection();
            Intrinsics3.m34265e(uRLConnectionOpenConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
            HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
            httpURLConnection.setDoInput(true);
            httpURLConnection.connect();
            InputStream inputStream = httpURLConnection.getInputStream();
            try {
                Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(inputStream);
                Closeable.m37581a(inputStream, null);
                return bitmapDecodeStream;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    Closeable.m37581a(inputStream, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            LOG.warn("Error loading bitmap from " + src, th3);
            return null;
        }
    }

    /* JADX INFO: renamed from: c */
    public final SerialWorkExecutor m28966c() {
        return (SerialWorkExecutor) serial.getValue();
    }

    /* JADX INFO: renamed from: d */
    public final void m28967d(String videoId, String locale, VideoMetaListener listener) {
        String strMo34701c;
        try {
            Document2 document2 = Jsoup.m29971a("https://www.youtube.com/watch?v=" + videoId + "&hl=" + locale).mo29942a("Mozilla/5.0 (Windows NT 10.0; WOW64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/85.0.4183.121 Safari/537.36").get();
            LOG.info("Video page title: " + document2.m34719W0());
            String strMo34701c2 = null;
            String strMo34701c3 = null;
            Bitmap bitmapM28965b = null;
            for (Element element : document2.m34772l0("meta")) {
                if (Intrinsics3.m34262b(element.mo34701c("property"), "og:title")) {
                    strMo34701c3 = element.mo34701c("content");
                } else if (Intrinsics3.m34262b(element.mo34701c("property"), "og:image") && (strMo34701c = element.mo34701c("content")) != null) {
                    bitmapM28965b = m28965b(strMo34701c);
                }
            }
            Iterator<Element> it = document2.m34770k0("itemprop", "author").iterator();
            while (it.hasNext()) {
                Elements elementsM34770k0 = it.next().m34770k0("itemprop", Action.NAME_ATTRIBUTE);
                Intrinsics3.m34264d(elementsM34770k0);
                if (!elementsM34770k0.isEmpty()) {
                    strMo34701c2 = elementsM34770k0.get(0).mo34701c("content");
                }
            }
            listener.mo28946f(strMo34701c3, strMo34701c2, bitmapM28965b);
        } catch (Throwable th) {
            LOG.warn("Error fetching video page!", th);
            listener.mo28947g(th);
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m28968e(String videoId, String locale, VideoMetaListener listener) {
        Intrinsics3.m34267g(videoId, "videoId");
        Intrinsics3.m34267g(locale, "locale");
        Intrinsics3.m34267g(listener, "listener");
        m28966c().mo34931d(new a(videoId, locale, listener));
    }
}
