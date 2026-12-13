package p025C4;

import android.content.Context;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import p035D4.ViewConfiguration;
import p365i5.TextLambdaHolder;
import p539y4.DialogInterface;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: C4.e, reason: use source file name */
/* JADX INFO: compiled from: MessageViewPackager.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\b\b\u0007\u0018\u0000*\u000e\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u00028\u00000\u00012\u00020\u0003B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\u000b\u001a\u00020\n2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\b¢\u0006\u0004\b\u000b\u0010\fR*\u0010\u0012\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\b8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\fR\u0017\u0010\u0017\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\"\u0010\u001e\u001a\u00020\u00188\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\"\u0010!\u001a\u00020\u00188\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u001a\u001a\u0004\b\u001f\u0010\u001b\"\u0004\b \u0010\u001dR(\u0010)\u001a\u00020\"8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0004\b\u001f\u0010#\u0012\u0004\b'\u0010(\u001a\u0004\b\r\u0010$\"\u0004\b%\u0010&¨\u0006*"}, m34209d2 = {"LC4/e;", "Ly4/d;", "D", "", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "<init>", "(Landroid/content/Context;)V", "LD4/i;", "listener", "Le7/E;", "f", "(LD4/i;)V", "a", "LD4/i;", "b", "()LD4/i;", "setConfigViewListener$common_release", "configViewListener", "Li5/d;", "Li5/d;", DateTokenConverter.CONVERTER_KEY, "()Li5/d;", "text", "", "c", "Z", "()Z", "h", "(Z)V", "enableLinks", "e", IntegerTokenConverter.CONVERTER_KEY, "wide", "", "I", "()I", "g", "(I)V", "getAlign$annotations", "()V", "align", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class MessageViewPackager<D extends DialogInterface<D>> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public ViewConfiguration<D> configViewListener;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final TextLambdaHolder text;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public boolean enableLinks;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public boolean wide;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public int align;

    public MessageViewPackager(Context context) {
        Intrinsics3.m34267g(context, "context");
        this.text = new TextLambdaHolder(context);
        this.enableLinks = true;
        this.align = 4;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final int getAlign() {
        return this.align;
    }

    /* JADX INFO: renamed from: b */
    public final ViewConfiguration<D> m1307b() {
        return this.configViewListener;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final boolean getEnableLinks() {
        return this.enableLinks;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final TextLambdaHolder getText() {
        return this.text;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final boolean getWide() {
        return this.wide;
    }

    /* JADX INFO: renamed from: f */
    public final void m1311f(ViewConfiguration<D> listener) {
        Intrinsics3.m34267g(listener, "listener");
        this.configViewListener = listener;
    }

    /* JADX INFO: renamed from: g */
    public final void m1312g(int i10) {
        this.align = i10;
    }

    /* JADX INFO: renamed from: h */
    public final void m1313h(boolean z9) {
        this.enableLinks = z9;
    }

    /* JADX INFO: renamed from: i */
    public final void m1314i(boolean z9) {
        this.wide = z9;
    }
}
