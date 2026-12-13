package p555I4;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p005A4.DialogInflater;
import p025C4.SettingsBundle2;
import p323e7.Unit;
import p488t7.InterfaceC10177a;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: I4.e, reason: use source file name */
/* JADX INFO: compiled from: DialogViewModel.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\b&\u0018\u0000 \u0014*\b\b\u0000\u0010\u0002*\u00020\u0001*\u000e\b\u0001\u0010\u0004*\b\u0012\u0004\u0012\u00028\u00000\u00032\u00020\u0005:\u0001\u000eB)\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00018\u0001\u0012\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t¢\u0006\u0004\b\f\u0010\rR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u000e\u0010\u0010R$\u0010\b\u001a\u0004\u0018\u00018\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013\"\u0004\b\u0014\u0010\u0015R*\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018\"\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, m34209d2 = {"LI4/e;", "LC4/j;", "S", "LA4/u;", "T", "", "", "confirmationCode", "inflater", "Lkotlin/Function0;", "Le7/E;", "processDismiss", "<init>", "(JLA4/u;Lt7/a;)V", "a", "J", "()J", "b", "LA4/u;", "()LA4/u;", DateTokenConverter.CONVERTER_KEY, "(LA4/u;)V", "c", "Lt7/a;", "()Lt7/a;", "e", "(Lt7/a;)V", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public abstract class DialogViewModel4<S extends SettingsBundle2, T extends DialogInflater<S>> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final long confirmationCode;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public T inflater;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public InterfaceC10177a<Unit> processDismiss;

    public DialogViewModel4(long j10, T t10, InterfaceC10177a<Unit> interfaceC10177a) {
        this.confirmationCode = j10;
        this.inflater = t10;
        this.processDismiss = interfaceC10177a;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final long getConfirmationCode() {
        return this.confirmationCode;
    }

    /* JADX INFO: renamed from: b */
    public final T m6286b() {
        return this.inflater;
    }

    /* JADX INFO: renamed from: c */
    public final InterfaceC10177a<Unit> m6287c() {
        return this.processDismiss;
    }

    /* JADX INFO: renamed from: d */
    public final void m6288d(T t10) {
        this.inflater = t10;
    }

    /* JADX INFO: renamed from: e */
    public final void m6289e(InterfaceC10177a<Unit> interfaceC10177a) {
        this.processDismiss = interfaceC10177a;
    }
}
