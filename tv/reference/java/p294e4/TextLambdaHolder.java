package p294e4;

import android.content.Context;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import p494y4.OptionalHolder;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: e4.c, reason: use source file name */
/* JADX INFO: compiled from: TextLambdaHolder.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0002\b\u0006\u0018\u00002\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00020\u0001J\u0012\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0086\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\t\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\b¨\u0006\n"}, m19802d2 = {"Le4/c;", "Ly4/b;", "Lkotlin/Function1;", "Landroid/content/Context;", "", "f", "()Ljava/lang/CharSequence;", IntegerTokenConverter.CONVERTER_KEY, "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class TextLambdaHolder extends OptionalHolder<Function1<? super Context, ? extends CharSequence>> {

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final Context context;

    /* JADX INFO: renamed from: f */
    public final CharSequence m14503f() {
        Function1<? super Context, ? extends CharSequence> function1M26197b = m26197b();
        if (function1M26197b == null) {
            return null;
        }
        Context applicationContext = this.context.getApplicationContext();
        Intrinsics.m19858e(applicationContext, "getApplicationContext(...)");
        return function1M26197b.invoke(applicationContext);
    }
}
