package io.sentry.android.replay;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import io.sentry.DateUtils2;
import io.sentry.ReplayRecording;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.SentryReplayEvent;
import io.sentry.android.replay.video.MuxerConfig;
import io.sentry.android.replay.video.SimpleVideoEncoder2;
import io.sentry.protocol.SentryId;
import io.sentry.rrweb.RRWebEvent;
import io.sentry.util.FileUtils;
import java.io.BufferedReader;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FilenameFilter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.Reader;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import p129M8.Sequence2;
import p139N8.Charsets;
import p139N8.StringNumberConversions;
import p139N8.Strings2;
import p139N8.StringsJVM;
import p323e7.Lazy5;
import p323e7.LazyJVM;
import p323e7.Tuples;
import p323e7.Tuples3;
import p323e7.Unit;
import p334f7.Collections4;
import p334f7.MutableCollections;
import p334f7.MutableCollectionsJVM;
import p334f7._Collections;
import p367i7.Comparisons;
import p455q7.FileReadWrite2;
import p455q7.ReadWrite2;
import p455q7.Utils4;
import p488t7.InterfaceC10177a;
import p552z7.Progressions3;
import p552z7._Ranges;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.functions.Function2;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Ref4;

/* JADX INFO: renamed from: io.sentry.android.replay.h, reason: use source file name */
/* JADX INFO: compiled from: ReplayCache.kt */
/* JADX INFO: loaded from: classes3.dex */
@StabilityInferred(parameters = 0)
@Metadata(m34208d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010!\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 V2\u00020\u0001:\u0001WB\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ+\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0000¢\u0006\u0004\b\u0011\u0010\u0012J)\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\r\u001a\u00020\f2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0015\u0010\u0016JA\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u00192\b\b\u0002\u0010\u001d\u001a\u00020\u0013¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010\"\u001a\u0004\u0018\u00010\u000e2\u0006\u0010!\u001a\u00020\f¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u0010H\u0016¢\u0006\u0004\b$\u0010%J\u001f\u0010(\u001a\u00020\u00102\u0006\u0010&\u001a\u00020\u000e2\b\u0010'\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b(\u0010)J\u0017\u0010-\u001a\u00020,2\u0006\u0010+\u001a\u00020*H\u0002¢\u0006\u0004\b-\u0010.J\u0017\u00100\u001a\u00020\u00102\u0006\u0010/\u001a\u00020\u0013H\u0002¢\u0006\u0004\b0\u00101R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107R\u0014\u0010;\u001a\u0002088\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:R\u0014\u0010?\u001a\u00020<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010>R\u0018\u0010C\u001a\u0004\u0018\u00010@8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010BR\u001d\u0010H\u001a\u0004\u0018\u00010\u00138@X\u0080\u0084\u0002¢\u0006\f\n\u0004\bD\u0010E\u001a\u0004\bF\u0010GR \u0010N\u001a\b\u0012\u0004\u0012\u00020*0I8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bJ\u0010K\u001a\u0004\bL\u0010MR0\u0010R\u001a\u001e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0Oj\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e`P8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010QR\u001d\u0010U\u001a\u0004\u0018\u00010\u00138BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bS\u0010E\u001a\u0004\bT\u0010G¨\u0006X"}, m34209d2 = {"Lio/sentry/android/replay/h;", "Ljava/io/Closeable;", "Lio/sentry/q2;", "options", "Lio/sentry/protocol/r;", "replayId", "Lio/sentry/android/replay/s;", "recorderConfig", "<init>", "(Lio/sentry/q2;Lio/sentry/protocol/r;Lio/sentry/android/replay/s;)V", "Landroid/graphics/Bitmap;", "bitmap", "", "frameTimestamp", "", "screen", "Le7/E;", "D", "(Landroid/graphics/Bitmap;JLjava/lang/String;)V", "Ljava/io/File;", "screenshot", "p", "(Ljava/io/File;JLjava/lang/String;)V", "duration", "from", "", "segmentId", "height", "width", "videoFile", "Lio/sentry/android/replay/b;", "K", "(JJIIILjava/io/File;)Lio/sentry/android/replay/b;", "until", "x0", "(J)Ljava/lang/String;", "close", "()V", Action.KEY_ATTRIBUTE, "value", "s0", "(Ljava/lang/String;Ljava/lang/String;)V", "Lio/sentry/android/replay/i;", TypedValues.Attributes.S_FRAME, "", "X", "(Lio/sentry/android/replay/i;)Z", Action.FILE_ATTRIBUTE, "R", "(Ljava/io/File;)V", "e", "Lio/sentry/q2;", IntegerTokenConverter.CONVERTER_KEY, "Lio/sentry/protocol/r;", "j", "Lio/sentry/android/replay/s;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "k", "Ljava/util/concurrent/atomic/AtomicBoolean;", "isClosed", "", "l", "Ljava/lang/Object;", "encoderLock", "Lio/sentry/android/replay/video/c;", "m", "Lio/sentry/android/replay/video/c;", "encoder", "n", "Le7/g;", "p0", "()Ljava/io/File;", "replayCacheDir", "", "o", "Ljava/util/List;", "f0", "()Ljava/util/List;", "frames", "Ljava/util/LinkedHashMap;", "Lkotlin/collections/LinkedHashMap;", "Ljava/util/LinkedHashMap;", "ongoingSegment", "q", "l0", "ongoingSegmentFile", "r", "a", "sentry-android-replay_release"}, m34210k = 1, m34211mv = {1, 8, 0})
public final class ReplayCache3 implements Closeable {

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: s */
    public static final int f34953s = 8;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final SentryOptions options;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final SentryId replayId;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final ScreenshotRecorderConfig recorderConfig;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final AtomicBoolean isClosed;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final Object encoderLock;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public SimpleVideoEncoder2 encoder;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public final Lazy5 replayCacheDir;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public final List<ReplayFrame> frames;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public final LinkedHashMap<String, String> ongoingSegment;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public final Lazy5 ongoingSegmentFile;

    /* JADX INFO: renamed from: io.sentry.android.replay.h$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: ReplayCache.kt */
    @Metadata(m34208d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\r\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ?\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u001c\b\u0002\u0010\u000e\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r\u0018\u00010\u000bH\u0000¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0013\u001a\u00020\u00128\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0015\u001a\u00020\u00128\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0015\u0010\u0014R\u0014\u0010\u0016\u001a\u00020\u00128\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0016\u0010\u0014R\u0014\u0010\u0017\u001a\u00020\u00128\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0017\u0010\u0014R\u0014\u0010\u0018\u001a\u00020\u00128\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0018\u0010\u0014R\u0014\u0010\u0019\u001a\u00020\u00128\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0019\u0010\u0014R\u0014\u0010\u001a\u001a\u00020\u00128\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u001a\u0010\u0014R\u0014\u0010\u001b\u001a\u00020\u00128\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u001b\u0010\u0014R\u0014\u0010\u001c\u001a\u00020\u00128\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u001c\u0010\u0014R\u0014\u0010\u001d\u001a\u00020\u00128\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u001d\u0010\u0014R\u0014\u0010\u001e\u001a\u00020\u00128\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u001e\u0010\u0014¨\u0006\u001f"}, m34209d2 = {"Lio/sentry/android/replay/h$a;", "", "<init>", "()V", "Lio/sentry/q2;", "options", "Lio/sentry/protocol/r;", "replayId", "Ljava/io/File;", DateTokenConverter.CONVERTER_KEY, "(Lio/sentry/q2;Lio/sentry/protocol/r;)Ljava/io/File;", "Lkotlin/Function2;", "Lio/sentry/android/replay/s;", "Lio/sentry/android/replay/h;", "replayCacheProvider", "Lio/sentry/android/replay/c;", "c", "(Lio/sentry/q2;Lio/sentry/protocol/r;Lkotlin/jvm/functions/Function2;)Lio/sentry/android/replay/c;", "", "ONGOING_SEGMENT", "Ljava/lang/String;", "SEGMENT_KEY_BIT_RATE", "SEGMENT_KEY_FRAME_RATE", "SEGMENT_KEY_HEIGHT", "SEGMENT_KEY_ID", "SEGMENT_KEY_REPLAY_ID", "SEGMENT_KEY_REPLAY_RECORDING", "SEGMENT_KEY_REPLAY_SCREEN_AT_START", "SEGMENT_KEY_REPLAY_TYPE", "SEGMENT_KEY_TIMESTAMP", "SEGMENT_KEY_WIDTH", "sentry-android-replay_release"}, m34210k = 1, m34211mv = {1, 8, 0})
    public static final class Companion {

        /* JADX INFO: renamed from: io.sentry.android.replay.h$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Comparisons.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u00002\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00018\u00008\u00002\u000e\u0010\u0003\u001a\n \u0001*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"T", "kotlin.jvm.PlatformType", "a", "b", "", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "<anonymous>"}, m34210k = 3, m34211mv = {1, 8, 0})
        public static final class C11595a<T> implements Comparator {
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t10, T t11) {
                return Comparisons.m29845d(Long.valueOf(((ReplayFrame) t10).getTimestamp()), Long.valueOf(((ReplayFrame) t11).getTimestamp()));
            }
        }

        /* JADX INFO: renamed from: io.sentry.android.replay.h$a$b */
        /* JADX INFO: compiled from: Comparisons.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u00002\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00018\u00008\u00002\u000e\u0010\u0003\u001a\n \u0001*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"T", "kotlin.jvm.PlatformType", "a", "b", "", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "<anonymous>"}, m34210k = 3, m34211mv = {1, 8, 0})
        public static final class b<T> implements Comparator {
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t10, T t11) {
                return Comparisons.m29845d(Long.valueOf(((RRWebEvent) t10).m32395e()), Long.valueOf(((RRWebEvent) t11).m32395e()));
            }
        }

        public Companion() {
        }

        /* JADX INFO: renamed from: b */
        public static final boolean m31333b(ReplayCache3 cache, File file, String name) {
            Intrinsics3.m34267g(cache, "$cache");
            Intrinsics3.m34266f(name, "name");
            if (StringsJVM.m8995w(name, ".jpg", false, 2, null)) {
                File file2 = new File(file, name);
                Long lM8976o = StringNumberConversions.m8976o(Utils4.m37618n(file2));
                if (lM8976o != null) {
                    ReplayCache3.m31321v(cache, file2, lM8976o.longValue(), null, 4, null);
                }
            }
            return false;
        }

        /* JADX WARN: Code duplicated, block: B:92:0x020d  */
        /* JADX INFO: renamed from: c */
        public final LastSegmentData m31334c(SentryOptions options, SentryId replayId, Function2<? super SentryId, ? super ScreenshotRecorderConfig, ReplayCache3> replayCacheProvider) throws IOException {
            Date dateM31812d;
            SentryReplayEvent.b bVarValueOf;
            final ReplayCache3 replayCache3;
            String str = "";
            Intrinsics3.m34267g(options, "options");
            Intrinsics3.m34267g(replayId, "replayId");
            File fileM31335d = m31335d(options, replayId);
            File file = new File(fileM31335d, ".ongoing_segment");
            List listM28624m = null;
            if (!file.exists()) {
                options.getLogger().mo30037c(SentryLevel.DEBUG, "No ongoing segment found for replay: %s", replayId);
                FileUtils.m32714a(fileM31335d);
                return null;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Reader inputStreamReader = new InputStreamReader(new FileInputStream(file), Charsets.UTF_8);
            BufferedReader bufferedReader = inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192);
            try {
                Iterator<String> it = ReadWrite2.m37624d(bufferedReader).iterator();
                while (it.hasNext()) {
                    List listM9002D0 = Strings2.m9002D0(it.next(), new String[]{"="}, false, 2, 2, null);
                    Tuples tuplesM27680a = Tuples3.m27680a((String) listM9002D0.get(0), (String) listM9002D0.get(1));
                    linkedHashMap.put(tuplesM27680a.m27666c(), tuplesM27680a.m27667d());
                }
                p455q7.Closeable.m37581a(bufferedReader, null);
                String str2 = (String) linkedHashMap.get("config.height");
                Integer numM8974m = str2 != null ? StringNumberConversions.m8974m(str2) : null;
                String str3 = (String) linkedHashMap.get("config.width");
                Integer numM8974m2 = str3 != null ? StringNumberConversions.m8974m(str3) : null;
                String str4 = (String) linkedHashMap.get("config.frame-rate");
                Integer numM8974m3 = str4 != null ? StringNumberConversions.m8974m(str4) : null;
                String str5 = (String) linkedHashMap.get("config.bit-rate");
                Integer numM8974m4 = str5 != null ? StringNumberConversions.m8974m(str5) : null;
                String str6 = (String) linkedHashMap.get("segment.id");
                Integer numM8974m5 = str6 != null ? StringNumberConversions.m8974m(str6) : null;
                try {
                    String str7 = (String) linkedHashMap.get("segment.timestamp");
                    if (str7 == null) {
                        str7 = "";
                    }
                    dateM31812d = DateUtils2.m31813e(str7);
                } catch (Throwable unused) {
                    dateM31812d = null;
                }
                try {
                    String str8 = (String) linkedHashMap.get("replay.type");
                    if (str8 != null) {
                        str = str8;
                    }
                    bVarValueOf = SentryReplayEvent.b.valueOf(str);
                } catch (Throwable unused2) {
                    bVarValueOf = null;
                }
                if (numM8974m == null || numM8974m2 == null || numM8974m3 == null || numM8974m4 == null || numM8974m5 == null || numM8974m5.intValue() == -1 || dateM31812d == null || bVarValueOf == null) {
                    options.getLogger().mo30037c(SentryLevel.DEBUG, "Incorrect segment values found for replay: %s, deleting the replay", replayId);
                    FileUtils.m32714a(fileM31335d);
                    return null;
                }
                ScreenshotRecorderConfig screenshotRecorderConfig = new ScreenshotRecorderConfig(numM8974m2.intValue(), numM8974m.intValue(), 1.0f, 1.0f, numM8974m3.intValue(), numM8974m4.intValue());
                if (replayCacheProvider == null || (replayCache3 = replayCacheProvider.mo40893invoke(replayId, screenshotRecorderConfig)) == null) {
                    replayCache3 = new ReplayCache3(options, replayId, screenshotRecorderConfig);
                }
                File fileM31329p0 = replayCache3.m31329p0();
                if (fileM31329p0 != null) {
                    fileM31329p0.listFiles(new FilenameFilter() { // from class: io.sentry.android.replay.g
                        @Override // java.io.FilenameFilter
                        public final boolean accept(File file2, String str9) {
                            return ReplayCache3.Companion.m31333b(replayCache3, file2, str9);
                        }
                    });
                }
                if (replayCache3.m31326f0().isEmpty()) {
                    options.getLogger().mo30037c(SentryLevel.DEBUG, "No frames found for replay: %s, deleting the replay", replayId);
                    FileUtils.m32714a(fileM31335d);
                    return null;
                }
                List<ReplayFrame> listM31326f0 = replayCache3.m31326f0();
                if (listM31326f0.size() > 1) {
                    MutableCollectionsJVM.m28639B(listM31326f0, new C11595a());
                }
                SentryReplayEvent.b bVar = SentryReplayEvent.b.SESSION;
                int iIntValue = bVarValueOf == bVar ? numM8974m5.intValue() : 0;
                if (bVarValueOf != bVar) {
                    dateM31812d = DateUtils2.m31812d(((ReplayFrame) _Collections.m28214l0(replayCache3.m31326f0())).getTimestamp());
                    Intrinsics3.m34266f(dateM31812d, "{\n                // in ….timestamp)\n            }");
                }
                Date date = dateM31812d;
                long timestamp = (((ReplayFrame) _Collections.m28225w0(replayCache3.m31326f0())).getTimestamp() - date.getTime()) + ((long) (1000 / numM8974m3.intValue()));
                String str9 = (String) linkedHashMap.get("replay.recording");
                if (str9 != null) {
                    ReplayRecording replayRecording = (ReplayRecording) options.getSerializer().mo30181c(new StringReader(str9), ReplayRecording.class);
                    if ((replayRecording != null ? replayRecording.m30574a() : null) != null) {
                        List<? extends RRWebEvent> listM30574a = replayRecording.m30574a();
                        Intrinsics3.m34264d(listM30574a);
                        listM28624m = new LinkedList(listM30574a);
                    }
                    if (listM28624m == null) {
                        listM28624m = Collections4.m28624m();
                    }
                } else {
                    listM28624m = Collections4.m28624m();
                }
                return new LastSegmentData(screenshotRecorderConfig, replayCache3, date, iIntValue, timestamp, bVarValueOf, (String) linkedHashMap.get("replay.screen-at-start"), _Collections.m28185S0(listM28624m, new b()));
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    p455q7.Closeable.m37581a(bufferedReader, th);
                    throw th2;
                }
            }
        }

        /* JADX INFO: renamed from: d */
        public final File m31335d(SentryOptions options, SentryId replayId) {
            Intrinsics3.m34267g(options, "options");
            Intrinsics3.m34267g(replayId, "replayId");
            String cacheDirPath = options.getCacheDirPath();
            if (cacheDirPath == null || cacheDirPath.length() == 0) {
                options.getLogger().mo30037c(SentryLevel.WARNING, "SentryOptions.cacheDirPath is not set, session replay is no-op", new Object[0]);
                return null;
            }
            String cacheDirPath2 = options.getCacheDirPath();
            Intrinsics3.m34264d(cacheDirPath2);
            File file = new File(cacheDirPath2, "replay_" + replayId);
            file.mkdirs();
            return file;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: io.sentry.android.replay.h$b */
    /* JADX INFO: compiled from: ReplayCache.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Ljava/io/File;", "a", "()Ljava/io/File;"}, m34210k = 3, m34211mv = {1, 8, 0})
    public static final class b extends Lambda implements InterfaceC10177a<File> {
        public b() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final File invoke() throws IOException {
            if (ReplayCache3.this.m31329p0() == null) {
                return null;
            }
            File file = new File(ReplayCache3.this.m31329p0(), ".ongoing_segment");
            if (!file.exists()) {
                file.createNewFile();
            }
            return file;
        }
    }

    /* JADX INFO: renamed from: io.sentry.android.replay.h$c */
    /* JADX INFO: compiled from: ReplayCache.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0010'\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\r\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"", "", "<name for destructuring parameter 0>", "", "a", "(Ljava/util/Map$Entry;)Ljava/lang/CharSequence;"}, m34210k = 3, m34211mv = {1, 8, 0})
    public static final class c extends Lambda implements Function1<Map.Entry<String, String>, CharSequence> {

        /* JADX INFO: renamed from: e */
        public static final c f34965e = new c();

        public c() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final CharSequence invoke(Map.Entry<String, String> entry) {
            Intrinsics3.m34267g(entry, "<name for destructuring parameter 0>");
            return entry.getKey() + '=' + entry.getValue();
        }
    }

    /* JADX INFO: renamed from: io.sentry.android.replay.h$d */
    /* JADX INFO: compiled from: ReplayCache.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Ljava/io/File;", "a", "()Ljava/io/File;"}, m34210k = 3, m34211mv = {1, 8, 0})
    public static final class d extends Lambda implements InterfaceC10177a<File> {
        public d() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final File invoke() {
            return ReplayCache3.INSTANCE.m31335d(ReplayCache3.this.options, ReplayCache3.this.replayId);
        }
    }

    /* JADX INFO: renamed from: io.sentry.android.replay.h$e */
    /* JADX INFO: compiled from: ReplayCache.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lio/sentry/android/replay/i;", "it", "", "a", "(Lio/sentry/android/replay/i;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 8, 0})
    public static final class e extends Lambda implements Function1<ReplayFrame, Boolean> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ long f34967e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ ReplayCache3 f34968i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ Ref4<String> f34969j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(long j10, ReplayCache3 replayCache3, Ref4<String> ref4) {
            super(1);
            this.f34967e = j10;
            this.f34968i = replayCache3;
            this.f34969j = ref4;
        }

        /* JADX WARN: Type inference failed for: r5v2, types: [T, java.lang.String] */
        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(ReplayFrame it) {
            Intrinsics3.m34267g(it, "it");
            if (it.getTimestamp() < this.f34967e) {
                this.f34968i.m31324R(it.getScreenshot());
                return Boolean.TRUE;
            }
            Ref4<String> ref4 = this.f34969j;
            if (ref4.f36707e == null) {
                ref4.f36707e = it.getScreen();
            }
            return Boolean.FALSE;
        }
    }

    public ReplayCache3(SentryOptions options, SentryId replayId, ScreenshotRecorderConfig recorderConfig) {
        Intrinsics3.m34267g(options, "options");
        Intrinsics3.m34267g(replayId, "replayId");
        Intrinsics3.m34267g(recorderConfig, "recorderConfig");
        this.options = options;
        this.replayId = replayId;
        this.recorderConfig = recorderConfig;
        this.isClosed = new AtomicBoolean(false);
        this.encoderLock = new Object();
        this.replayCacheDir = LazyJVM.m27662b(new d());
        this.frames = new ArrayList();
        this.ongoingSegment = new LinkedHashMap<>();
        this.ongoingSegmentFile = LazyJVM.m27662b(new b());
    }

    /* JADX INFO: renamed from: N */
    public static /* synthetic */ GeneratedVideo m31317N(ReplayCache3 replayCache3, long j10, long j11, int i10, int i11, int i12, File file, int i13, Object obj) {
        File file2;
        if ((i13 & 32) != 0) {
            file2 = new File(replayCache3.m31329p0(), i10 + ".mp4");
        } else {
            file2 = file;
        }
        return replayCache3.m31323K(j10, j11, i10, i11, i12, file2);
    }

    /* JADX INFO: renamed from: v */
    public static /* synthetic */ void m31321v(ReplayCache3 replayCache3, File file, long j10, String str, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            str = null;
        }
        replayCache3.m31328p(file, j10, str);
    }

    /* JADX INFO: renamed from: D */
    public final void m31322D(Bitmap bitmap, long frameTimestamp, String screen) throws IOException {
        Intrinsics3.m34267g(bitmap, "bitmap");
        if (m31329p0() == null || bitmap.isRecycled()) {
            return;
        }
        File fileM31329p0 = m31329p0();
        if (fileM31329p0 != null) {
            fileM31329p0.mkdirs();
        }
        File file = new File(m31329p0(), frameTimestamp + ".jpg");
        file.createNewFile();
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        try {
            bitmap.compress(Bitmap.CompressFormat.JPEG, 80, fileOutputStream);
            fileOutputStream.flush();
            Unit unit = Unit.f31232a;
            p455q7.Closeable.m37581a(fileOutputStream, null);
            m31328p(file, frameTimestamp, screen);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                p455q7.Closeable.m37581a(fileOutputStream, th);
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: K */
    public final GeneratedVideo m31323K(long duration, long from, int segmentId, int height, int width, File videoFile) throws Throwable {
        Object obj;
        int i10;
        SimpleVideoEncoder2 simpleVideoEncoder2;
        long jM31465c;
        Intrinsics3.m34267g(videoFile, "videoFile");
        if (videoFile.exists() && videoFile.length() > 0) {
            videoFile.delete();
        }
        if (this.frames.isEmpty()) {
            this.options.getLogger().mo30037c(SentryLevel.DEBUG, "No captured frames, skipping generating a video segment", new Object[0]);
            return null;
        }
        Object obj2 = this.encoderLock;
        synchronized (obj2) {
            try {
                obj = obj2;
                try {
                    SimpleVideoEncoder2 simpleVideoEncoder3 = new SimpleVideoEncoder2(this.options, new MuxerConfig(videoFile, width, height, this.recorderConfig.getFrameRate(), this.recorderConfig.getBitRate(), null, 32, null), null, 4, null);
                    simpleVideoEncoder3.m31472j();
                    this.encoder = simpleVideoEncoder3;
                    long frameRate = ((long) 1000) / ((long) this.recorderConfig.getFrameRate());
                    ReplayFrame replayFrame = (ReplayFrame) _Collections.m28214l0(this.frames);
                    long j10 = from + duration;
                    Progressions3 progressions3M40832p = _Ranges.m40832p(_Ranges.m40834r(from, j10), frameRate);
                    long first = progressions3M40832p.getFirst();
                    long last = progressions3M40832p.getLast();
                    long step = progressions3M40832p.getStep();
                    if ((step <= 0 || first > last) && (step >= 0 || last > first)) {
                        i10 = 0;
                    } else {
                        int i11 = 0;
                        while (true) {
                            for (ReplayFrame replayFrame2 : this.frames) {
                                long j11 = first + frameRate;
                                long timestamp = replayFrame2.getTimestamp();
                                if (first <= timestamp && timestamp <= j11) {
                                    replayFrame = replayFrame2;
                                    break;
                                }
                                if (replayFrame2.getTimestamp() > j11) {
                                    break;
                                }
                            }
                            if (m31325X(replayFrame)) {
                                i11++;
                            }
                            if (first == last) {
                                break;
                            }
                            first += step;
                        }
                        i10 = i11;
                    }
                    if (i10 == 0) {
                        this.options.getLogger().mo30037c(SentryLevel.DEBUG, "Generated a video with no frames, not capturing a replay segment", new Object[0]);
                        m31324R(videoFile);
                        return null;
                    }
                    synchronized (this.encoderLock) {
                        try {
                            SimpleVideoEncoder2 simpleVideoEncoder4 = this.encoder;
                            if (simpleVideoEncoder4 != null) {
                                simpleVideoEncoder4.m31471i();
                            }
                            SimpleVideoEncoder2 simpleVideoEncoder5 = this.encoder;
                            if (simpleVideoEncoder5 != null) {
                                jM31465c = simpleVideoEncoder5.m31465c();
                                simpleVideoEncoder2 = null;
                            } else {
                                simpleVideoEncoder2 = null;
                                jM31465c = 0;
                            }
                            this.encoder = simpleVideoEncoder2;
                            Unit unit = Unit.f31232a;
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    m31331x0(j10);
                    return new GeneratedVideo(videoFile, i10, jM31465c);
                } catch (Throwable th2) {
                    th = th2;
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                obj = obj2;
            }
        }
    }

    /* JADX INFO: renamed from: R */
    public final void m31324R(File file) {
        try {
            if (file.delete()) {
                return;
            }
            this.options.getLogger().mo30037c(SentryLevel.ERROR, "Failed to delete replay frame: %s", file.getAbsolutePath());
        } catch (Throwable th) {
            this.options.getLogger().mo30035a(SentryLevel.ERROR, th, "Failed to delete replay frame: %s", file.getAbsolutePath());
        }
    }

    /* JADX INFO: renamed from: X */
    public final boolean m31325X(ReplayFrame frame) {
        try {
            Bitmap bitmap = BitmapFactory.decodeFile(frame.getScreenshot().getAbsolutePath());
            synchronized (this.encoderLock) {
                SimpleVideoEncoder2 simpleVideoEncoder2 = this.encoder;
                if (simpleVideoEncoder2 != null) {
                    Intrinsics3.m34266f(bitmap, "bitmap");
                    simpleVideoEncoder2.m31464b(bitmap);
                    Unit unit = Unit.f31232a;
                }
            }
            bitmap.recycle();
            return true;
        } catch (Throwable th) {
            this.options.getLogger().mo30036b(SentryLevel.WARNING, "Unable to decode bitmap and encode it into a video, skipping frame", th);
            return false;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        synchronized (this.encoderLock) {
            try {
                SimpleVideoEncoder2 simpleVideoEncoder2 = this.encoder;
                if (simpleVideoEncoder2 != null) {
                    simpleVideoEncoder2.m31471i();
                }
                this.encoder = null;
                Unit unit = Unit.f31232a;
            } catch (Throwable th) {
                throw th;
            }
        }
        this.isClosed.set(true);
    }

    /* JADX INFO: renamed from: f0 */
    public final List<ReplayFrame> m31326f0() {
        return this.frames;
    }

    /* JADX INFO: renamed from: l0 */
    public final File m31327l0() {
        return (File) this.ongoingSegmentFile.getValue();
    }

    /* JADX INFO: renamed from: p */
    public final void m31328p(File screenshot, long frameTimestamp, String screen) {
        Intrinsics3.m34267g(screenshot, "screenshot");
        this.frames.add(new ReplayFrame(screenshot, frameTimestamp, screen));
    }

    /* JADX INFO: renamed from: p0 */
    public final File m31329p0() {
        return (File) this.replayCacheDir.getValue();
    }

    /* JADX INFO: renamed from: s0 */
    public final synchronized void m31330s0(String key, String value) {
        File fileM31327l0;
        try {
            Intrinsics3.m34267g(key, "key");
            if (this.isClosed.get()) {
                return;
            }
            if (this.ongoingSegment.isEmpty() && (fileM31327l0 = m31327l0()) != null) {
                Reader inputStreamReader = new InputStreamReader(new FileInputStream(fileM31327l0), Charsets.UTF_8);
                BufferedReader bufferedReader = inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192);
                try {
                    Sequence2<String> sequence2M37624d = ReadWrite2.m37624d(bufferedReader);
                    LinkedHashMap<String, String> linkedHashMap = this.ongoingSegment;
                    Iterator<String> it = sequence2M37624d.iterator();
                    while (it.hasNext()) {
                        List listM9002D0 = Strings2.m9002D0(it.next(), new String[]{"="}, false, 2, 2, null);
                        Tuples tuplesM27680a = Tuples3.m27680a((String) listM9002D0.get(0), (String) listM9002D0.get(1));
                        linkedHashMap.put((String) tuplesM27680a.m27666c(), (String) tuplesM27680a.m27667d());
                    }
                    p455q7.Closeable.m37581a(bufferedReader, null);
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        p455q7.Closeable.m37581a(bufferedReader, th);
                        throw th2;
                    }
                }
            }
            if (value == null) {
                this.ongoingSegment.remove(key);
            } else {
                this.ongoingSegment.put(key, value);
            }
            File fileM31327l1 = m31327l0();
            if (fileM31327l1 != null) {
                Set<Map.Entry<String, String>> setEntrySet = this.ongoingSegment.entrySet();
                Intrinsics3.m34266f(setEntrySet, "ongoingSegment.entries");
                FileReadWrite2.m37612i(fileM31327l1, _Collections.m28223u0(setEntrySet, "\n", null, null, 0, null, c.f34965e, 30, null), null, 2, null);
            }
        } catch (Throwable th3) {
            throw th3;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: x0 */
    public final String m31331x0(long until) {
        Ref4 ref4 = new Ref4();
        MutableCollections.m28646I(this.frames, new e(until, this, ref4));
        return (String) ref4.f36707e;
    }
}
