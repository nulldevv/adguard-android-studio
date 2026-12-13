package p393l0;

import android.net.Uri;
import ch.qos.logback.core.joran.action.Action;
import kotlin.Logger2;
import p463r4.ZipEntryInfo;
import p463r4.Zipper;
import p488t7.InterfaceC10177a;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function2;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Ref4;

/* JADX INFO: renamed from: l0.b, reason: use source file name */
/* JADX INFO: compiled from: ZipperExtensions.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000&\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\b\u0006\u001aK\u0010\u000b\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042 \u0010\n\u001a\u001c\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0006¢\u0006\u0004\b\u000b\u0010\f\u001a\u0017\u0010\r\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m34209d2 = {"R", "Lr4/m;", "LC3/n;", "log", "Landroid/net/Uri;", "uri", "Lkotlin/Function2;", "", "Lkotlin/Function0;", "", "block", "a", "(Lr4/m;LC3/n;Landroid/net/Uri;Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;", "b", "(Landroid/net/Uri;)Ljava/lang/String;", "base_mobileRelease"}, m34210k = 2, m34211mv = {1, 9, 0})
public final class ZipperExtensions {

    /* JADX INFO: renamed from: l0.b$a */
    /* JADX INFO: compiled from: ZipperExtensions.kt */
    @Metadata(m34208d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0007\u001a\u00020\u0006\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u00012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\n¢\u0006\u0004\b\u0007\u0010\b"}, m34209d2 = {"R", "Lr4/i;", "entryInfo", "Lkotlin/Function0;", "", "readBytes", "", "a", "(Lr4/i;Lt7/a;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class a extends Lambda implements Function2<ZipEntryInfo, InterfaceC10177a<? extends byte[]>, Boolean> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Ref4<R> f36755e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Function2<String, InterfaceC10177a<byte[]>, R> f36756i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(Ref4<R> ref4, Function2<? super String, ? super InterfaceC10177a<byte[]>, ? extends R> function2) {
            super(2);
            this.f36755e = ref4;
            this.f36756i = function2;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r4v3, types: [T, java.lang.Object] */
        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean mo40893invoke(ZipEntryInfo entryInfo, InterfaceC10177a<byte[]> readBytes) {
            Intrinsics3.m34267g(entryInfo, "entryInfo");
            Intrinsics3.m34267g(readBytes, "readBytes");
            boolean z9 = true;
            if (!entryInfo.getIsDirectory()) {
                this.f36755e.f36707e = this.f36756i.mo40893invoke(entryInfo.getPath(), readBytes);
                if (this.f36755e.f36707e != 0) {
                    z9 = false;
                }
            }
            return Boolean.valueOf(z9);
        }
    }

    /* JADX INFO: renamed from: a */
    public static final <R> R m34305a(Zipper zipper, Logger2 log, Uri uri, Function2<? super String, ? super InterfaceC10177a<byte[]>, ? extends R> block) {
        Intrinsics3.m34267g(zipper, "<this>");
        Intrinsics3.m34267g(log, "log");
        Intrinsics3.m34267g(uri, "uri");
        Intrinsics3.m34267g(block, "block");
        try {
            Ref4 ref4 = new Ref4();
            zipper.mo37749d(m34306b(uri), new a(ref4, block));
            return (R) ref4.f36707e;
        } catch (Throwable th) {
            log.error("Error while reading zip until not null", th);
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public static final String m34306b(Uri uri) {
        String scheme = uri.getScheme();
        if (scheme == null || scheme.hashCode() != 3143036 || !scheme.equals(Action.FILE_ATTRIBUTE)) {
            String string = uri.toString();
            Intrinsics3.m34266f(string, "toString(...)");
            return string;
        }
        String path = uri.getPath();
        if (path == null) {
            path = uri.toString();
        }
        Intrinsics3.m34264d(path);
        return path;
    }
}
