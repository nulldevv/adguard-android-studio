package kotlinx.datetime.internal.format;

import p568kotlin.Metadata;

/* JADX INFO: renamed from: kotlinx.datetime.internal.format.FieldSign, reason: use source file name */
/* JADX INFO: compiled from: FieldSpec.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\b`\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00002\u00020\u0002J\u0015\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00028\u0000H&¢\u0006\u0002\u0010\tR\u001e\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00050\u0004X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0006¨\u0006\n"}, m34209d2 = {"Lkotlinx/datetime/internal/format/FieldSign;", "Target", "", "isNegative", "Lkotlinx/datetime/internal/format/Accessor;", "", "()Lkotlinx/datetime/internal/format/Accessor;", "isZero", "obj", "(Ljava/lang/Object;)Z", "kotlinx-datetime"}, m34210k = 1, m34211mv = {1, 9, 0}, m34213xi = 48)
public interface FieldSpec4<Target> {
    FieldSpec3<Target, Boolean> isNegative();

    boolean isZero(Target obj);
}
