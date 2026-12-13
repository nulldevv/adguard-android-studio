package p365i5;

import android.content.Context;
import androidx.annotation.StringRes;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import p026C5.OptionalHolder;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: i5.d, reason: use source file name */
/* JADX INFO: compiled from: TextLambdaHolder.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00020\u0001B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\u000b\u001a\u00020\n2\b\b\u0001\u0010\t\u001a\u00020\bH\u0086\u0004¢\u0006\u0004\b\u000b\u0010\fJ\u0018\u0010\u000e\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u0004H\u0087\u0004¢\u0006\u0004\b\u000e\u0010\u000fJ$\u0010\u0011\u001a\u00020\n2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002H\u0086\u0004¢\u0006\u0004\b\u0011\u0010\u0012J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0004H\u0086\u0002¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0005\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0015¨\u0006\u0016"}, m34209d2 = {"Li5/d;", "LC5/b;", "Lkotlin/Function1;", "Landroid/content/Context;", "", CoreConstants.CONTEXT_SCOPE_VALUE, "<init>", "(Landroid/content/Context;)V", "", "id", "Le7/E;", "h", "(I)V", "text", IntegerTokenConverter.CONVERTER_KEY, "(Ljava/lang/CharSequence;)V", "textProvider", "j", "(Lkotlin/jvm/functions/Function1;)V", "k", "()Ljava/lang/CharSequence;", "Landroid/content/Context;", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class TextLambdaHolder extends OptionalHolder<Function1<? super Context, ? extends CharSequence>> {

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final Context context;

    /* JADX INFO: renamed from: i5.d$a */
    /* JADX INFO: compiled from: TextLambdaHolder.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"Landroid/content/Context;", "", "a", "(Landroid/content/Context;)Ljava/lang/String;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class a extends Lambda implements Function1<Context, String> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ int f33720i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(int i10) {
            super(1);
            this.f33720i = i10;
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(Context context) {
            Intrinsics3.m34267g(context, "$this$null");
            String string = TextLambdaHolder.this.context.getApplicationContext().getString(this.f33720i);
            Intrinsics3.m34266f(string, "getString(...)");
            return string;
        }
    }

    /* JADX INFO: renamed from: i5.d$b */
    /* JADX INFO: compiled from: TextLambdaHolder.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"Landroid/content/Context;", "", "a", "(Landroid/content/Context;)Ljava/lang/CharSequence;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class b extends Lambda implements Function1<Context, CharSequence> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ CharSequence f33721e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(CharSequence charSequence) {
            super(1);
            this.f33721e = charSequence;
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final CharSequence invoke(Context context) {
            Intrinsics3.m34267g(context, "$this$null");
            return this.f33721e;
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public TextLambdaHolder(Context context) {
        Intrinsics3.m34267g(context, "context");
        DefaultConstructorMarker defaultConstructorMarker = null;
        super(defaultConstructorMarker, 1, defaultConstructorMarker);
        this.context = context;
    }

    /* JADX INFO: renamed from: h */
    public final void m29804h(@StringRes int id) {
        m1368f(new a(id));
    }

    /* JADX INFO: renamed from: i */
    public final void m29805i(CharSequence text) {
        Intrinsics3.m34267g(text, "text");
        m1368f(new b(text));
    }

    /* JADX INFO: renamed from: j */
    public final void m29806j(Function1<? super Context, ? extends CharSequence> textProvider) {
        Intrinsics3.m34267g(textProvider, "textProvider");
        m1368f(textProvider);
    }

    /* JADX INFO: renamed from: k */
    public final CharSequence m29807k() {
        Function1<? super Context, ? extends CharSequence> function1M1364b = m1364b();
        if (function1M1364b == null) {
            return null;
        }
        Context applicationContext = this.context.getApplicationContext();
        Intrinsics3.m34266f(applicationContext, "getApplicationContext(...)");
        return function1M1364b.invoke(applicationContext);
    }
}
