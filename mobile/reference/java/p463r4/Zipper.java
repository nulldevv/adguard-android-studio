package p463r4;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.util.List;
import p488t7.InterfaceC10177a;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: r4.m, reason: use source file name */
/* JADX INFO: compiled from: Zipper.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u001f\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0006\u0010\u0007J!\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H&¢\u0006\u0004\b\n\u0010\u000bJ7\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u00022\u001e\u0010\u000f\u001a\u001a\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\r\u0012\u0004\u0012\u00020\u000e0\fH&¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m34209d2 = {"Lr4/m;", "", "", "zipPath", "", "Lr4/i;", "c", "(Ljava/lang/String;)Ljava/util/List;", "entryPath", "", "a", "(Ljava/lang/String;Ljava/lang/String;)[B", "Lkotlin/Function2;", "Lkotlin/Function0;", "", "onEntry", DateTokenConverter.CONVERTER_KEY, "(Ljava/lang/String;Lkotlin/jvm/functions/Function2;)Z", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public interface Zipper {
    /* JADX INFO: renamed from: a */
    byte[] mo37747a(String zipPath, String entryPath);

    /* JADX INFO: renamed from: c */
    List<ZipEntryInfo> mo37748c(String zipPath);

    /* JADX INFO: renamed from: d */
    boolean mo37749d(String zipPath, Function2<? super ZipEntryInfo, ? super InterfaceC10177a<byte[]>, Boolean> onEntry);
}
