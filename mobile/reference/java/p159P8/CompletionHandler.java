package p159P8;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p323e7.Unit;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: P8.k, reason: use source file name */
/* JADX INFO: compiled from: CompletionHandler.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b \u0018\u00002\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0004\u0012\u00020\u00030\u0001j\u0002`\u0004B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u001a\u0010\b\u001a\u00020\u00032\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002H¦\u0002¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m34209d2 = {"LP8/k;", "Lkotlin/Function1;", "", "Le7/E;", "Lkotlinx/coroutines/CompletionHandler;", "<init>", "()V", "cause", DateTokenConverter.CONVERTER_KEY, "(Ljava/lang/Throwable;)V", "kotlinx-coroutines-core"}, m34210k = 1, m34211mv = {1, 8, 0})
public abstract class CompletionHandler implements Function1<Throwable, Unit> {
    /* JADX INFO: renamed from: d */
    public abstract void mo9889d(Throwable cause);
}
