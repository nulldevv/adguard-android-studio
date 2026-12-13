package p382k0;

import android.net.Uri;
import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.fasterxml.jackson.core.JsonPointer;
import java.util.ArrayList;
import java.util.List;
import kotlin.Logger2;
import kotlin.LoggerFactory;
import p139N8.Strings2;
import p139N8.StringsJVM;
import p334f7.Collections4;
import p393l0.ZipStructure;
import p419n4.TimelinePoint;
import p463r4.ZipEntryInfo;
import p463r4.Zipper;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: k0.g, reason: use source file name */
/* JADX INFO: compiled from: TimelineZipTerminal.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\b&\u0018\u0000 \"2\u00020\u0001:\u0001+B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0004¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0004¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0013\u001a\u00020\u0012H\u0004¢\u0006\u0004\b\u0015\u0010\u0016J\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0013\u001a\u00020\u0012H\u0004¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0019H\u0004¢\u0006\u0004\b\u001b\u0010\u001cJ)\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00192\u0012\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\f0\u001dH\u0004¢\u0006\u0004\b\u001f\u0010 J\u001d\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00192\u0006\u0010!\u001a\u00020\u0012H\u0004¢\u0006\u0004\b\"\u0010#R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010$R(\u0010*\u001a\u0004\u0018\u00010%2\b\u0010&\u001a\u0004\u0018\u00010%8\u0004@BX\u0084\u000e¢\u0006\f\n\u0004\b\u001f\u0010'\u001a\u0004\b(\u0010)¨\u0006,"}, m34209d2 = {"Lk0/g;", "Lk0/a;", "", "id", "Ln4/n;", "point", "Lr4/m;", "zipper", "<init>", "(ILn4/n;Lr4/m;)V", "Landroid/net/Uri;", "uri", "", IntegerTokenConverter.CONVERTER_KEY, "(Landroid/net/Uri;)Z", "Le7/E;", "e", "()V", "", "relativePath", "", "j", "(Ljava/lang/String;)[B", "k", "(Ljava/lang/String;)Ljava/lang/String;", "", "Lr4/i;", "h", "()Ljava/util/List;", "Lkotlin/Function1;", "predicate", "f", "(Lkotlin/jvm/functions/Function1;)Ljava/util/List;", "dirPath", "g", "(Ljava/lang/String;)Ljava/util/List;", "Lr4/m;", "Ll0/a;", "<set-?>", "Ll0/a;", "getZipStructure", "()Ll0/a;", "zipStructure", "a", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public abstract class TimelineZipTerminal extends BaseTimelineTerminal {

    /* JADX INFO: renamed from: h */
    public static final Logger2 f36413h = LoggerFactory.f756a.m1215b(Reflection.m34216b(TimelineZipTerminal.class));

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final Zipper zipper;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public ZipStructure zipStructure;

    /* JADX INFO: renamed from: k0.g$b */
    /* JADX INFO: compiled from: TimelineZipTerminal.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lr4/i;", "it", "", "a", "(Lr4/i;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class b extends Lambda implements Function1<ZipEntryInfo, Boolean> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Function1<ZipEntryInfo, Boolean> f36416e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(Function1<? super ZipEntryInfo, Boolean> function1) {
            super(1);
            this.f36416e = function1;
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(ZipEntryInfo it) {
            Intrinsics3.m34267g(it, "it");
            return Boolean.valueOf(!it.getIsDirectory() && this.f36416e.invoke(it).booleanValue());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TimelineZipTerminal(int i10, TimelinePoint point, Zipper zipper) {
        super(i10, point);
        Intrinsics3.m34267g(point, "point");
        Intrinsics3.m34267g(zipper, "zipper");
        this.zipper = zipper;
    }

    /* JADX INFO: renamed from: e */
    public final void m33703e() {
        this.zipStructure = null;
        f36413h.debug("ZIP structure cleared");
    }

    /* JADX INFO: renamed from: f */
    public final List<ZipEntryInfo> m33704f(Function1<? super ZipEntryInfo, Boolean> predicate) {
        List<ZipEntryInfo> listM34296b;
        Intrinsics3.m34267g(predicate, "predicate");
        ZipStructure zipStructure = this.zipStructure;
        return (zipStructure == null || (listM34296b = zipStructure.m34296b(new b(predicate))) == null) ? Collections4.m28624m() : listM34296b;
    }

    /* JADX INFO: renamed from: g */
    public final List<ZipEntryInfo> m33705g(String dirPath) {
        List<ZipEntryInfo> listM34297c;
        Intrinsics3.m34267g(dirPath, "dirPath");
        ZipStructure zipStructure = this.zipStructure;
        if (zipStructure == null || (listM34297c = zipStructure.m34297c(dirPath)) == null) {
            return Collections4.m28624m();
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : listM34297c) {
            if (!((ZipEntryInfo) obj).getIsDirectory()) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: h */
    public final List<ZipEntryInfo> m33706h() {
        List<ZipEntryInfo> listM34299e;
        ZipStructure zipStructure = this.zipStructure;
        return (zipStructure == null || (listM34299e = zipStructure.m34299e()) == null) ? Collections4.m28624m() : listM34299e;
    }

    /* JADX INFO: renamed from: i */
    public final boolean m33707i(Uri uri) {
        String string;
        Intrinsics3.m34267g(uri, "uri");
        String scheme = uri.getScheme();
        if (scheme == null || scheme.hashCode() != 3143036 || !scheme.equals(Action.FILE_ATTRIBUTE) || (string = uri.getPath()) == null) {
            string = uri.toString();
        }
        Intrinsics3.m34264d(string);
        ZipStructure zipStructureM34303b = ZipStructure.INSTANCE.m34303b(this.zipper, string);
        this.zipStructure = zipStructureM34303b;
        if (zipStructureM34303b == null) {
            f36413h.error("Failed to load ZIP structure from URI: " + uri);
            return false;
        }
        f36413h.info("Loaded ZIP structure: " + (zipStructureM34303b != null ? Integer.valueOf(zipStructureM34303b.m34300f()) : null) + " entries");
        return true;
    }

    /* JADX INFO: renamed from: j */
    public final byte[] m33708j(String relativePath) {
        Intrinsics3.m34267g(relativePath, "relativePath");
        ZipStructure zipStructure = this.zipStructure;
        if (zipStructure == null) {
            f36413h.warn("ZIP structure not loaded, call loadZipStructure() first");
            return null;
        }
        String strM9053g1 = Strings2.m9053g1(relativePath, JsonPointer.SEPARATOR);
        ZipEntryInfo zipEntryInfoM34298d = zipStructure.m34298d(strM9053g1);
        if (zipEntryInfoM34298d == null) {
            f36413h.debug("File not found in ZIP: " + strM9053g1);
            return null;
        }
        byte[] bArrMo37747a = this.zipper.mo37747a(zipStructure.getZipPath(), zipEntryInfoM34298d.getPath());
        if (bArrMo37747a != null) {
            f36413h.debug("Read file " + zipEntryInfoM34298d.getPath() + " (" + bArrMo37747a.length + " bytes)");
        } else {
            f36413h.warn("Failed to read file '" + zipEntryInfoM34298d.getPath() + "' from ZIP");
        }
        return bArrMo37747a;
    }

    /* JADX INFO: renamed from: k */
    public final String m33709k(String relativePath) {
        Intrinsics3.m34267g(relativePath, "relativePath");
        byte[] bArrM33708j = m33708j(relativePath);
        if (bArrM33708j != null) {
            return StringsJVM.m8990r(bArrM33708j);
        }
        return null;
    }
}
