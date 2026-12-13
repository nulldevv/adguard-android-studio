package p382k0;

import android.net.Uri;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import kotlin.Logger2;
import kotlin.LoggerFactory;
import p110L.ImpExMigrationStorage;
import p397l4.InterfaceC9494c;
import p397l4.InterfaceC9496e;
import p419n4.TimelinePoint;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: k0.a, reason: use source file name */
/* JADX INFO: compiled from: BaseTimelineTerminal.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b&\u0018\u0000 \u00152\u00020\u0001:\u0001\u000bB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ'\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0010H\u0004¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH$¢\u0006\u0004\b\u0015\u0010\fR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u001b¨\u0006\u001c"}, m34209d2 = {"Lk0/a;", "Lk0/b;", "", "id", "Ln4/n;", "point", "<init>", "(ILn4/n;)V", "Landroid/net/Uri;", "uri", "LL/j;", "a", "(Landroid/net/Uri;)LL/j;", "", "path", "content", "Ll4/c;", "fsAdapter", "", DateTokenConverter.CONVERTER_KEY, "(Ljava/lang/String;Ljava/lang/String;Ll4/c;)Z", "c", "I", "getId", "()I", "b", "Ln4/n;", "()Ln4/n;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public abstract class BaseTimelineTerminal implements TimelineTerminal {

    /* JADX INFO: renamed from: d */
    public static final Logger2 f36178d = LoggerFactory.f756a.m1215b(Reflection.m34216b(TimelineTerminal.class));

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final int id;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final TimelinePoint point;

    public BaseTimelineTerminal(int i10, TimelinePoint point) {
        Intrinsics3.m34267g(point, "point");
        this.id = i10;
        this.point = point;
    }

    @Override // p382k0.TimelineTerminal
    /* JADX INFO: renamed from: a */
    public ImpExMigrationStorage mo33256a(Uri uri) {
        Intrinsics3.m34267g(uri, "uri");
        Logger2 logger2 = f36178d;
        try {
            return mo33258c(uri);
        } catch (Throwable th) {
            logger2.error("The error occurred while loading the cross dimensional ImpEx space, Terminal ID: " + getId() + ", Timeline point ID: " + getPoint().getId(), th);
            return null;
        }
    }

    @Override // p382k0.TimelineTerminal
    /* JADX INFO: renamed from: b, reason: from getter */
    public TimelinePoint getPoint() {
        return this.point;
    }

    /* JADX INFO: renamed from: c */
    public abstract ImpExMigrationStorage mo33258c(Uri uri);

    /* JADX INFO: renamed from: d */
    public final boolean m33259d(String path, String content, InterfaceC9494c fsAdapter) {
        Intrinsics3.m34267g(path, "path");
        Intrinsics3.m34267g(content, "content");
        Intrinsics3.m34267g(fsAdapter, "fsAdapter");
        InterfaceC9496e interfaceC9496eMo34367b = fsAdapter.getVirtualRootDir().mo34367b(path);
        if (!fsAdapter.mo9418o(interfaceC9496eMo34367b)) {
            fsAdapter.mo9410g(interfaceC9496eMo34367b);
        }
        return fsAdapter.mo9413j(interfaceC9496eMo34367b, content);
    }

    @Override // p382k0.TimelineTerminal
    public int getId() {
        return this.id;
    }
}
