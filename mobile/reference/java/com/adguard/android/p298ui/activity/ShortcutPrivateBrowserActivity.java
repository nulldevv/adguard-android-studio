package com.adguard.android.p298ui.activity;

import android.content.Intent;
import p568kotlin.Metadata;

/* JADX INFO: compiled from: ShortcutPrivateBrowserActivity.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m34209d2 = {"Lcom/adguard/android/ui/activity/ShortcutPrivateBrowserActivity;", "Lcom/adguard/android/ui/activity/PrivateBrowserActivity;", "<init>", "()V", "Landroid/content/Intent;", "intent", "Le7/E;", "o0", "(Landroid/content/Intent;)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class ShortcutPrivateBrowserActivity extends PrivateBrowserActivity {
    @Override // com.adguard.android.p298ui.activity.PrivateBrowserActivity
    /* JADX INFO: renamed from: o0 */
    public void mo17346o0(Intent intent) {
        String stringExtra;
        String stringExtra2;
        if (intent == null || (stringExtra = intent.getStringExtra("SESSION_ID")) == null || (stringExtra2 = intent.getStringExtra("INITIAL_INPUT")) == null) {
            return;
        }
        m17337d0().m23545Q0(stringExtra, stringExtra2);
    }
}
