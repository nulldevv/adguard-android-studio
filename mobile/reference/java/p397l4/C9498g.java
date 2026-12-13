package p397l4;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: l4.g */
/* JADX INFO: compiled from: UrlImpl.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m34209d2 = {"Ll4/g;", "Ll4/f;", "", "absolutePath", "<init>", "(Ljava/lang/String;)V", "path", "Ll4/e;", DateTokenConverter.CONVERTER_KEY, "(Ljava/lang/String;)Ll4/e;", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class C9498g extends UrlImpl {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9498g(String absolutePath) {
        super(absolutePath);
        Intrinsics3.m34267g(absolutePath, "absolutePath");
    }

    @Override // p397l4.UrlImpl
    /* JADX INFO: renamed from: d */
    public InterfaceC9496e mo34369d(String path) {
        Intrinsics3.m34267g(path, "path");
        return new C9498g(path);
    }
}
