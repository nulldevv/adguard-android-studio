package p165S2;

import androidx.annotation.IntRange;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p522kotlin.Metadata;

/* JADX INFO: renamed from: S2.e, reason: use source file name */
/* JADX INFO: compiled from: Methods.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0006\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\r\u001a\u00020\u00062\b\b\u0001\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH&¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0010\u001a\u00020\u00062\b\b\u0001\u0010\u000f\u001a\u00020\tH&¢\u0006\u0004\b\u0010\u0010\u0011R$\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00128\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016¨\u0006\u0018"}, m19802d2 = {"LS2/e;", "", "<init>", "()V", "LS2/f;", "state", "Lm6/E;", DateTokenConverter.CONVERTER_KEY, "(LS2/f;)V", "", "received", "", "array", "b", "(I[B)V", "size", "c", "(I)V", "", "<set-?>", "a", "Z", "()Z", "canceled", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public abstract class Methods3 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public boolean canceled;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final boolean getCanceled() {
        return this.canceled;
    }

    /* JADX INFO: renamed from: b */
    public abstract void mo1705b(@IntRange(from = 0) int received, byte[] array);

    /* JADX INFO: renamed from: c */
    public abstract void mo1706c(@IntRange(from = 0) int size);

    /* JADX INFO: renamed from: d */
    public abstract void mo1707d(Methods4 state);
}
