package kotlinx.datetime.internal.format;

import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: kotlinx.datetime.internal.format.AppendableFormatStructure, reason: use source file name */
/* JADX INFO: compiled from: Builder.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u00000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\u000b\u001a\u00020\n2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\b¢\u0006\u0004\b\u000b\u0010\fR \u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000e0\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m34209d2 = {"Lkotlinx/datetime/internal/format/AppendableFormatStructure;", "T", "", "<init>", "()V", "Lkotlinx/datetime/internal/format/ConcatenatedFormatStructure;", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "()Lkotlinx/datetime/internal/format/ConcatenatedFormatStructure;", "Lkotlinx/datetime/internal/format/FormatStructure;", "format", "Le7/E;", "add", "(Lkotlinx/datetime/internal/format/FormatStructure;)V", "", "Lkotlinx/datetime/internal/format/NonConcatenatedFormatStructure;", "list", "Ljava/util/List;", "kotlinx-datetime"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class Builder2<T> {
    private final List<NonConcatenatedFormatStructure<T>> list = new ArrayList();

    public final void add(FormatStructure<? super T> format) {
        Intrinsics3.m34267g(format, "format");
        if (format instanceof NonConcatenatedFormatStructure) {
            this.list.add(format);
        } else if (format instanceof ConcatenatedFormatStructure) {
            Iterator<T> it = ((ConcatenatedFormatStructure) format).getFormats().iterator();
            while (it.hasNext()) {
                this.list.add((NonConcatenatedFormatStructure) it.next());
            }
        }
    }

    public final ConcatenatedFormatStructure<T> build() {
        return new ConcatenatedFormatStructure<>(this.list);
    }
}
