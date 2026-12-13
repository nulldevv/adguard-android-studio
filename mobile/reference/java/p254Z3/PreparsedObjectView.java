package p254Z3;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: Z3.b, reason: use source file name */
/* JADX INFO: compiled from: PreparsedObjectView.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\f\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\r\b\u0000\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\n\u0010\fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u000b\u001a\u0004\b\r\u0010\fR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0007\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u000f\u001a\u0004\b\u000e\u0010\u0011¨\u0006\u0012"}, m34209d2 = {"LZ3/b;", "", "", "typeFirst", "typeSecond", "", "valueStart", "valueEnd", "<init>", "(CCII)V", "a", "C", "()C", "b", "c", "I", DateTokenConverter.CONVERTER_KEY, "()I", "jsoner_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class PreparsedObjectView {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final char typeFirst;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final char typeSecond;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final int valueStart;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final int valueEnd;

    public PreparsedObjectView(char c10, char c11, int i10, int i11) {
        this.typeFirst = c10;
        this.typeSecond = c11;
        this.valueStart = i10;
        this.valueEnd = i11;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final char getTypeFirst() {
        return this.typeFirst;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final char getTypeSecond() {
        return this.typeSecond;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final int getValueEnd() {
        return this.valueEnd;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final int getValueStart() {
        return this.valueStart;
    }
}
