package p025C4;

import android.content.Context;
import androidx.annotation.StringRes;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import p026C5.OptionalHolder;
import p323e7.Unit;
import p539y4.DialogInterface;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: C4.f, reason: use source file name */
/* JADX INFO: compiled from: MessageViewPackager.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000*\u000e\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u00028\u00000\u00012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00040\u0003B\u000f\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\f\u001a\u00020\u000b2\b\b\u0001\u0010\n\u001a\u00020\tH\u0086\u0004¢\u0006\u0004\b\f\u0010\rJ\u0018\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0087\u0004¢\u0006\u0004\b\u0010\u0010\u0011J$\u0010\u0014\u001a\u00020\u000b2\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000e0\u0012H\u0086\u0004¢\u0006\u0004\b\u0014\u0010\u0015J*\u0010\u0017\u001a\u00020\u000b2\u0018\u0010\u0016\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u0004\u0012\u00020\u000b0\u0012H\u0086\u0002¢\u0006\u0004\b\u0017\u0010\u0015R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0018¨\u0006\u0019"}, m34209d2 = {"LC4/f;", "Ly4/d;", "D", "LC5/b;", "LC4/e;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "<init>", "(Landroid/content/Context;)V", "", "id", "Le7/E;", "g", "(I)V", "", "textValue", "h", "(Ljava/lang/CharSequence;)V", "Lkotlin/Function1;", "textProvider", IntegerTokenConverter.CONVERTER_KEY, "(Lkotlin/jvm/functions/Function1;)V", "block", "j", "Landroid/content/Context;", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class MessageViewPackager2<D extends DialogInterface<D>> extends OptionalHolder<MessageViewPackager<D>> {

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final Context context;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MessageViewPackager2(Context context) {
        super(null, 1, null);
        Intrinsics3.m34267g(context, "context");
        this.context = context;
    }

    /* JADX INFO: renamed from: g */
    public final void m1315g(@StringRes int id) {
        MessageViewPackager messageViewPackager = new MessageViewPackager(this.context);
        messageViewPackager.getText().m29804h(id);
        m1368f(messageViewPackager);
    }

    /* JADX INFO: renamed from: h */
    public final void m1316h(CharSequence textValue) {
        Intrinsics3.m34267g(textValue, "textValue");
        MessageViewPackager messageViewPackager = new MessageViewPackager(this.context);
        messageViewPackager.getText().m29805i(textValue);
        m1368f(messageViewPackager);
    }

    /* JADX INFO: renamed from: i */
    public final void m1317i(Function1<? super Context, ? extends CharSequence> textProvider) {
        Intrinsics3.m34267g(textProvider, "textProvider");
        MessageViewPackager messageViewPackager = new MessageViewPackager(this.context);
        messageViewPackager.getText().m29806j(textProvider);
        m1368f(messageViewPackager);
    }

    /* JADX INFO: renamed from: j */
    public final void m1318j(Function1<? super MessageViewPackager<D>, Unit> block) {
        Intrinsics3.m34267g(block, "block");
        MessageViewPackager messageViewPackager = new MessageViewPackager(this.context);
        block.invoke(messageViewPackager);
        m1368f(messageViewPackager);
    }
}
