package p154P3;

import androidx.annotation.IntRange;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: P3.e, reason: use source file name */
/* JADX INFO: compiled from: Methods.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0006\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\r\u001a\u00020\u00062\b\b\u0001\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH&¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0010\u001a\u00020\u00062\b\b\u0001\u0010\u000f\u001a\u00020\tH&¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\u0006¢\u0006\u0004\b\u0012\u0010\u0003R$\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00138\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0012\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, m34209d2 = {"LP3/e;", "", "<init>", "()V", "LP3/f;", "state", "Le7/E;", "e", "(LP3/f;)V", "", "received", "", "array", "c", "(I[B)V", "size", DateTokenConverter.CONVERTER_KEY, "(I)V", "a", "", "<set-?>", "Z", "b", "()Z", "canceled", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public abstract class Methods3 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public boolean canceled;

    /* JADX INFO: renamed from: a */
    public final void m9572a() {
        this.canceled = true;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final boolean getCanceled() {
        return this.canceled;
    }

    /* JADX INFO: renamed from: c */
    public abstract void mo1720c(@IntRange(from = 0) int received, byte[] array);

    /* JADX INFO: renamed from: d */
    public abstract void mo1721d(@IntRange(from = 0) int size);

    /* JADX INFO: renamed from: e */
    public abstract void mo1722e(Methods4 state);
}
