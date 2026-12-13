package p055F4;

import android.content.Context;
import androidx.annotation.LayoutRes;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import p025C4.MessageViewPackager2;
import p045E4.ActButtons;
import p045E4.ActViewConfiguration;
import p045E4.ActViewConfiguration2;
import p323e7.Unit;
import p365i5.TextLambdaHolder;
import p539y4.ActType;
import p539y4.SceneDialog;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: F4.c, reason: use source file name */
/* JADX INFO: compiled from: DefaultActPackager.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\t\b\u0016\u0018\u00002\u00020\u0001B!\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ!\u0010\u000e\u001a\u00020\f2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n¢\u0006\u0004\b\u000e\u0010\u000fJ/\u0010\u0012\u001a\u00020\f2\b\b\u0001\u0010\u0010\u001a\u00020\u00022\u0016\b\u0002\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\f\u0018\u00010\n¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\f2\b\b\u0001\u0010\u0010\u001a\u00020\u0002¢\u0006\u0004\b\u0014\u0010\u0015J/\u0010\u0016\u001a\u00020\f2\b\b\u0001\u0010\u0010\u001a\u00020\u00022\u0016\b\u0002\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\f\u0018\u00010\n¢\u0006\u0004\b\u0016\u0010\u0013R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u001a\u0010\u001c\u001a\u00020\u00198\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u001a\u001a\u0004\b\u0017\u0010\u001bR\"\u0010#\u001a\u00020\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R(\u0010,\u001a\b\u0012\u0004\u0012\u00020%0$8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\"\u00102\u001a\u00020\u000b8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b&\u0010/\"\u0004\b0\u00101R$\u00109\u001a\u0004\u0018\u0001038\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b(\u00104\u001a\u0004\b5\u00106\"\u0004\b7\u00108R$\u0010;\u001a\u0004\u0018\u0001038\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b5\u00104\u001a\u0004\b-\u00106\"\u0004\b:\u00108¨\u0006<"}, m34209d2 = {"LF4/c;", "LF4/a;", "", "id", "", Action.NAME_ATTRIBUTE, "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "<init>", "(ILjava/lang/String;Landroid/content/Context;)V", "Lkotlin/Function1;", "LE4/b;", "Le7/E;", "block", DateTokenConverter.CONVERTER_KEY, "(Lkotlin/jvm/functions/Function1;)V", "layoutId", "LE4/e;", "l", "(ILkotlin/jvm/functions/Function1;)V", "k", "(I)V", "e", "c", "Landroid/content/Context;", "Ly4/a;", "Ly4/a;", "()Ly4/a;", "type", "Li5/d;", "Li5/d;", "j", "()Li5/d;", "setTitle", "(Li5/d;)V", "title", "LC4/f;", "Ly4/p;", "f", "LC4/f;", "h", "()LC4/f;", "setMessage", "(LC4/f;)V", "message", "g", "LE4/b;", "()LE4/b;", "setButtons$common_release", "(LE4/b;)V", "buttons", "LE4/d;", "LE4/d;", IntegerTokenConverter.CONVERTER_KEY, "()LE4/d;", "setPreview$common_release", "(LE4/d;)V", "preview", "setCustomView$common_release", "customView", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public class DefaultActPackager extends ActPackager {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final Context context;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final ActType type;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public TextLambdaHolder title;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public MessageViewPackager2<SceneDialog> message;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public ActButtons buttons;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public ActViewConfiguration preview;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public ActViewConfiguration customView;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DefaultActPackager(int i10, String name, Context context) {
        super(i10, name);
        Intrinsics3.m34267g(name, "name");
        Intrinsics3.m34267g(context, "context");
        this.context = context;
        this.type = ActType.Default;
        this.title = new TextLambdaHolder(context);
        this.message = new MessageViewPackager2<>(context);
        this.buttons = new ActButtons(context);
    }

    @Override // p055F4.ActPackager
    /* JADX INFO: renamed from: c, reason: from getter */
    public ActType getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: d */
    public final void m3165d(Function1<? super ActButtons, Unit> block) {
        Intrinsics3.m34267g(block, "block");
        ActButtons actButtons = new ActButtons(this.context);
        block.invoke(actButtons);
        this.buttons = actButtons;
    }

    /* JADX INFO: renamed from: e */
    public final void m3166e(@LayoutRes int layoutId, Function1<? super ActViewConfiguration2, Unit> block) {
        ActViewConfiguration2 actViewConfiguration2 = new ActViewConfiguration2(layoutId);
        if (block != null) {
            block.invoke(actViewConfiguration2);
        }
        this.customView = actViewConfiguration2.m2895b();
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final ActButtons getButtons() {
        return this.buttons;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final ActViewConfiguration getCustomView() {
        return this.customView;
    }

    /* JADX INFO: renamed from: h */
    public final MessageViewPackager2<SceneDialog> m3169h() {
        return this.message;
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final ActViewConfiguration getPreview() {
        return this.preview;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final TextLambdaHolder getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: k */
    public final void m3172k(@LayoutRes int layoutId) {
        this.preview = new ActViewConfiguration2(layoutId).m2895b();
    }

    /* JADX INFO: renamed from: l */
    public final void m3173l(@LayoutRes int layoutId, Function1<? super ActViewConfiguration2, Unit> block) {
        ActViewConfiguration2 actViewConfiguration2 = new ActViewConfiguration2(layoutId);
        if (block != null) {
            block.invoke(actViewConfiguration2);
        }
        this.preview = actViewConfiguration2.m2895b();
    }
}
