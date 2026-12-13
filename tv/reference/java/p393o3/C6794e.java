package p393o3;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: o3.e */
/* JADX INFO: compiled from: UrlImpl.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m19802d2 = {"Lo3/e;", "Lo3/d;", "", "absolutePath", "<init>", "(Ljava/lang/String;)V", "path", "Lo3/c;", DateTokenConverter.CONVERTER_KEY, "(Ljava/lang/String;)Lo3/c;", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class C6794e extends UrlImpl {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6794e(String absolutePath) {
        super(absolutePath);
        Intrinsics.m19859f(absolutePath, "absolutePath");
    }

    @Override // p393o3.UrlImpl
    /* JADX INFO: renamed from: d */
    public InterfaceC6792c mo22548d(String path) {
        Intrinsics.m19859f(path, "path");
        return new C6794e(path);
    }
}
