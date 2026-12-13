package p510I3;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p013B3.DialogInflater;
import p016B6.InterfaceC0107a;
import p376m6.Unit;
import p522kotlin.Metadata;

/* JADX INFO: renamed from: I3.e, reason: use source file name */
/* JADX INFO: compiled from: DialogViewModel.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0015\b&\u0018\u0000 \u001d*\b\b\u0000\u0010\u0002*\u00020\u0001*\u000e\b\u0001\u0010\u0004*\b\u0012\u0004\u0012\u00028\u00000\u00032\u00020\u0001:\u0001\rB)\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00018\u0001\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R$\u0010\u0007\u001a\u0004\u0018\u00018\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R*\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, m19802d2 = {"LI3/e;", "", "S", "LB3/n;", "T", "", "confirmationCode", "inflater", "Lkotlin/Function0;", "Lm6/E;", "processDismiss", "<init>", "(JLB3/n;LB6/a;)V", "a", "J", "getConfirmationCode", "()J", "b", "LB3/n;", "getInflater", "()LB3/n;", "setInflater", "(LB3/n;)V", "c", "LB6/a;", "getProcessDismiss", "()LB6/a;", "setProcessDismiss", "(LB6/a;)V", DateTokenConverter.CONVERTER_KEY, "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public abstract class DialogViewModel4<S, T extends DialogInflater<S>> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final long confirmationCode;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public T inflater;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public InterfaceC0107a<Unit> processDismiss;

    public DialogViewModel4(long j9, T t9, InterfaceC0107a<Unit> interfaceC0107a) {
        this.confirmationCode = j9;
        this.inflater = t9;
        this.processDismiss = interfaceC0107a;
    }
}
