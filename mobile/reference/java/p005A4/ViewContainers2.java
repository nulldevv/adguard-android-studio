package p005A4;

import androidx.annotation.IdRes;
import java.util.Arrays;
import java.util.List;
import p334f7.Collections4;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: A4.E, reason: use source file name */
/* JADX INFO: compiled from: ViewContainers.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u0005\b&\u0018\u00002\u00020\u0001B)\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u0016\u0010\u0006\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00050\u0004\"\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\t\u0010\u000bR\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\r\u0010\u000f¨\u0006\u0011"}, m34209d2 = {"LA4/E;", "", "", "containerId", "", "LA4/F;", "args", "<init>", "(I[LA4/F;)V", "a", "I", "()I", "", "b", "Ljava/util/List;", "()Ljava/util/List;", "views", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public abstract class ViewContainers2 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final int containerId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final List<AbstractC0029F> views;

    public ViewContainers2(@IdRes int i10, AbstractC0029F... args) {
        Intrinsics3.m34267g(args, "args");
        this.containerId = i10;
        this.views = Collections4.m28629r(Arrays.copyOf(args, args.length));
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final int getContainerId() {
        return this.containerId;
    }

    /* JADX INFO: renamed from: b */
    public final List<AbstractC0029F> m149b() {
        return this.views;
    }
}
