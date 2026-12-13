package androidx.p515activity.result;

import android.content.Context;
import android.content.Intent;
import androidx.p515activity.result.contract.ActivityResultContract;
import p016B6.InterfaceC0107a;
import p376m6.Unit;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: androidx.activity.result.ActivityResultCallerLauncher$resultContract$2, reason: use source file name */
/* JADX INFO: compiled from: ActivityResultCaller.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000\t\n\u0000\n\u0002\b\u0005*\u0001\u0001\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"<anonymous>", "androidx/activity/result/ActivityResultCallerLauncher$resultContract$2$1", "I", "O", "invoke", "()Landroidx/activity/result/ActivityResultCallerLauncher$resultContract$2$1;"}, m19803k = 3, m19804mv = {1, 8, 0}, m19806xi = 48)
public final class ActivityResultCaller4 extends Lambda implements InterfaceC0107a {
    final /* synthetic */ ActivityResultCaller3<I, O> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ActivityResultCaller4(ActivityResultCaller3<I, O> activityResultCaller3) {
        super(0);
        this.this$0 = activityResultCaller3;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [androidx.activity.result.ActivityResultCallerLauncher$resultContract$2$1] */
    @Override // p016B6.InterfaceC0107a
    public final C21581 invoke() {
        final ActivityResultCaller3<I, O> activityResultCaller3 = this.this$0;
        return new ActivityResultContract<Unit, O>() { // from class: androidx.activity.result.ActivityResultCallerLauncher$resultContract$2.1
            @Override // androidx.p515activity.result.contract.ActivityResultContract
            public O parseResult(int resultCode, Intent intent) {
                return (O) activityResultCaller3.getCallerContract().parseResult(resultCode, intent);
            }

            @Override // androidx.p515activity.result.contract.ActivityResultContract
            public Intent createIntent(Context context, Unit input) {
                return activityResultCaller3.getCallerContract().createIntent(context, activityResultCaller3.getCallerInput());
            }
        };
    }
}
