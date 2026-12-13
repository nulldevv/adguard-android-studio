package p005A4;

import androidx.annotation.IdRes;
import java.util.Arrays;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: A4.h, reason: use source file name */
/* JADX INFO: compiled from: ViewContainers.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u00002\u00020\u0001B)\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u0016\u0010\u0006\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00050\u0004\"\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m34209d2 = {"LA4/h;", "LA4/E;", "", "containerId", "", "LA4/i;", "args", "<init>", "(I[LA4/i;)V", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public abstract class ViewContainers3 extends ViewContainers2 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ViewContainers3(@IdRes int i10, AbstractC0038i... args) {
        super(i10, (AbstractC0029F[]) Arrays.copyOf(args, args.length));
        Intrinsics3.m34267g(args, "args");
    }
}
