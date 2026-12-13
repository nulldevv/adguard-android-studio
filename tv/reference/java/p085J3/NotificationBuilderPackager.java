package p085J3;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import androidx.annotation.DrawableRes;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.core.app.NotificationCompat;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import p094K3.ActionButtonPackager;
import p094K3.PendingIntentPackager;
import p094K3.PendingIntentReceiver;
import p294e4.ColorHolder;
import p294e4.TextHolder;
import p376m6.Tuples;
import p376m6.Unit;
import p512P3.ChannelInfo2;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.functions.Function2;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: J3.a, reason: use source file name */
/* JADX INFO: compiled from: NotificationBuilderPackager.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 22\u00020\u0001:\u0001\u001fB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J-\u0010\u000f\u001a\u00020\u000e2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J/\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u00112\u0018\u0010\u0015\u001a\u0014\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000e0\u0013¢\u0006\u0004\b\u0016\u0010\u0017J/\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u00112\u0018\u0010\u0015\u001a\u0014\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000e0\u0013¢\u0006\u0004\b\u0019\u0010\u0017J1\u0010\u001d\u001a\u0012\u0012\u0004\u0012\u00020\u0002\u0012\b\u0012\u00060\u001bj\u0002`\u001c0\u001a2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b¢\u0006\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\"\u0010)\u001a\u00020\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\"\u00101\u001a\u00020*8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\"\u00104\u001a\u00020*8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010,\u001a\u0004\b2\u0010.\"\u0004\b3\u00100R\"\u00108\u001a\u00020*8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b5\u0010,\u001a\u0004\b6\u0010.\"\u0004\b7\u00100R\"\u0010@\u001a\u0002098\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R\"\u0010G\u001a\u00020A8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b<\u0010B\u001a\u0004\bC\u0010D\"\u0004\bE\u0010FR$\u0010O\u001a\u0004\u0018\u00010H8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bI\u0010J\u001a\u0004\bK\u0010L\"\u0004\bM\u0010NR$\u0010T\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b-\u0010P\u001a\u0004\b:\u0010Q\"\u0004\bR\u0010SR$\u0010Z\u001a\u0004\u0018\u00010U8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bC\u0010V\u001a\u0004\bI\u0010W\"\u0004\bX\u0010YR\"\u0010]\u001a\u00020A8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b[\u0010B\u001a\u0004\b[\u0010D\"\u0004\b\\\u0010FR\"\u0010_\u001a\u00020A8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010B\u001a\u0004\b5\u0010D\"\u0004\b^\u0010FR\u0018\u0010a\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010`R$\u0010e\u001a\u0012\u0012\u0004\u0012\u00020\u00180bj\b\u0012\u0004\u0012\u00020\u0018`c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u0010d¨\u0006f"}, m19802d2 = {"LJ3/a;", "", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "LP3/c;", "channelInfo", "<init>", "(Landroid/content/Context;LP3/c;)V", "Lm6/n;", "", "", "cancelOnTapExtra", "Landroid/content/Intent;", "intent", "Lm6/E;", "s", "(Lm6/n;Landroid/content/Intent;)V", "LK3/c;", "pendingIntentReceiver", "Lkotlin/Function2;", "LK3/b;", "block", "q", "(LK3/c;Lkotlin/jvm/functions/Function2;)V", "LK3/a;", "e", "Lkotlin/Function1;", "Landroidx/core/app/NotificationCompat$Builder;", "Lcom/adguard/mobile/multikit/common/ui/dsl/notification/NotificationBuilder;", "r", "(Lm6/n;)Lkotlin/jvm/functions/Function1;", "a", "Landroid/content/Context;", "b", "LP3/c;", "c", "I", "m", "()I", "w", "(I)V", "smallIcon", "Le4/b;", DateTokenConverter.CONVERTER_KEY, "Le4/b;", "j", "()Le4/b;", "setMessage", "(Le4/b;)V", "message", "p", "setTitle", "title", "f", "o", "setSubText", "subText", "Le4/a;", "g", "Le4/a;", "h", "()Le4/a;", "setColor", "(Le4/a;)V", TypedValues.Custom.S_COLOR, "", "Z", "k", "()Z", "v", "(Z)V", "ongoing", "Landroidx/core/app/NotificationCompat$Style;", IntegerTokenConverter.CONVERTER_KEY, "Landroidx/core/app/NotificationCompat$Style;", "n", "()Landroidx/core/app/NotificationCompat$Style;", "x", "(Landroidx/core/app/NotificationCompat$Style;)V", "style", "Ljava/lang/String;", "()Ljava/lang/String;", "setCategory", "(Ljava/lang/String;)V", "category", "Landroid/graphics/Bitmap;", "Landroid/graphics/Bitmap;", "()Landroid/graphics/Bitmap;", "u", "(Landroid/graphics/Bitmap;)V", "largeIcon", "l", "setOnlyAlertOnce", "onlyAlertOnce", "t", "cancelOnTap", "LK3/b;", "onClickPackager", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "Ljava/util/ArrayList;", "buttons", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class NotificationBuilderPackager {

    /* JADX INFO: renamed from: q */
    public static final AtomicInteger f2437q = new AtomicInteger(0);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Context context;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final ChannelInfo2 channelInfo;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @DrawableRes
    public int smallIcon;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public TextHolder message;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public TextHolder title;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public TextHolder subText;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public ColorHolder color;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public boolean ongoing;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public NotificationCompat.Style style;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public String category;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public Bitmap largeIcon;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public boolean onlyAlertOnce;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public boolean cancelOnTap;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public PendingIntentPackager onClickPackager;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public final ArrayList<ActionButtonPackager> buttons;

    /* JADX INFO: renamed from: J3.a$b */
    /* JADX INFO: compiled from: NotificationBuilderPackager.kt */
    @Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00060\u0002j\u0002`\u00032\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Landroidx/core/app/NotificationCompat$Builder;", "Lcom/adguard/mobile/multikit/common/ui/dsl/notification/NotificationBuilder;", "a", "(Landroid/content/Context;)Landroidx/core/app/NotificationCompat$Builder;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class b extends Lambda implements Function1<Context, NotificationCompat.Builder> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Tuples<String, Integer> f2454i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Tuples<String, Integer> tuples) {
            super(1);
            this.f2454i = tuples;
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final NotificationCompat.Builder invoke(Context context) {
            Intrinsics.m19859f(context, "context");
            NotificationCompat.Builder builder = new NotificationCompat.Builder(context, NotificationBuilderPackager.this.channelInfo.getId());
            NotificationBuilderPackager notificationBuilderPackager = NotificationBuilderPackager.this;
            Tuples<String, Integer> tuples = this.f2454i;
            builder.setOngoing(notificationBuilderPackager.getOngoing());
            builder.setCategory(notificationBuilderPackager.getCategory());
            builder.setSmallIcon(notificationBuilderPackager.getSmallIcon());
            builder.setLargeIcon(notificationBuilderPackager.getLargeIcon());
            builder.setAutoCancel(notificationBuilderPackager.getCancelOnTap());
            builder.setOnlyAlertOnce(notificationBuilderPackager.getOnlyAlertOnce());
            builder.setSilent(true);
            CharSequence charSequenceM26196a = notificationBuilderPackager.getTitle().m26196a();
            if (charSequenceM26196a != null) {
                builder.setContentTitle(charSequenceM26196a);
            }
            CharSequence charSequenceM26196a2 = notificationBuilderPackager.getMessage().m26196a();
            if (charSequenceM26196a2 != null) {
                builder.setContentText(charSequenceM26196a2);
            }
            CharSequence charSequenceM26196a3 = notificationBuilderPackager.getSubText().m26196a();
            if (charSequenceM26196a3 != null) {
                builder.setSubText(charSequenceM26196a3);
            }
            if (notificationBuilderPackager.getStyle() != null) {
                builder.setStyle(notificationBuilderPackager.getStyle());
            } else {
                builder.setStyle(new NotificationCompat.BigTextStyle());
            }
            Integer numM26196a = notificationBuilderPackager.getColor().m26196a();
            if (numM26196a != null) {
                builder.setColor(numM26196a.intValue());
            }
            PendingIntentPackager pendingIntentPackager = notificationBuilderPackager.onClickPackager;
            if (pendingIntentPackager != null) {
                notificationBuilderPackager.m2937s(tuples, pendingIntentPackager.getIntent());
                Function1<Context, PendingIntent> function1M3317f = pendingIntentPackager.m3317f();
                if (function1M3317f != null) {
                    builder.setContentIntent(function1M3317f.invoke(context));
                }
            }
            for (ActionButtonPackager actionButtonPackager : notificationBuilderPackager.buttons) {
                CharSequence charSequenceM26196a4 = actionButtonPackager.getText().m26196a();
                notificationBuilderPackager.m2937s(tuples, actionButtonPackager.getIntent());
                Function1<Context, PendingIntent> function1M3317f2 = actionButtonPackager.m3317f();
                if (function1M3317f2 != null) {
                    if (charSequenceM26196a4 == null) {
                        function1M3317f2 = null;
                    }
                    if (function1M3317f2 != null) {
                        builder.addAction(new NotificationCompat.Action(actionButtonPackager.getIcon(), charSequenceM26196a4, function1M3317f2.invoke(context)));
                    }
                }
            }
            return builder;
        }
    }

    public NotificationBuilderPackager(Context context, ChannelInfo2 channelInfo) {
        Intrinsics.m19859f(context, "context");
        Intrinsics.m19859f(channelInfo, "channelInfo");
        this.context = context;
        this.channelInfo = channelInfo;
        this.message = new TextHolder(context);
        this.title = new TextHolder(context);
        this.subText = new TextHolder(context);
        Context applicationContext = context.getApplicationContext();
        Intrinsics.m19858e(applicationContext, "getApplicationContext(...)");
        this.color = new ColorHolder(applicationContext);
        this.buttons = new ArrayList<>();
    }

    /* JADX INFO: renamed from: e */
    public final void m2923e(PendingIntentReceiver pendingIntentReceiver, Function2<? super ActionButtonPackager, ? super Context, Unit> block) {
        Intrinsics.m19859f(pendingIntentReceiver, "pendingIntentReceiver");
        Intrinsics.m19859f(block, "block");
        ArrayList<ActionButtonPackager> arrayList = this.buttons;
        ActionButtonPackager actionButtonPackager = new ActionButtonPackager(this.context, pendingIntentReceiver, f2437q.getAndIncrement());
        block.mo26418invoke(actionButtonPackager, this.context);
        arrayList.add(actionButtonPackager);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final boolean getCancelOnTap() {
        return this.cancelOnTap;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getCategory() {
        return this.category;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final ColorHolder getColor() {
        return this.color;
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final Bitmap getLargeIcon() {
        return this.largeIcon;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final TextHolder getMessage() {
        return this.message;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final boolean getOngoing() {
        return this.ongoing;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final boolean getOnlyAlertOnce() {
        return this.onlyAlertOnce;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final int getSmallIcon() {
        return this.smallIcon;
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public final NotificationCompat.Style getStyle() {
        return this.style;
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final TextHolder getSubText() {
        return this.subText;
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public final TextHolder getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: q */
    public final void m2935q(PendingIntentReceiver pendingIntentReceiver, Function2<? super PendingIntentPackager, ? super Context, Unit> block) {
        Intrinsics.m19859f(pendingIntentReceiver, "pendingIntentReceiver");
        Intrinsics.m19859f(block, "block");
        PendingIntentPackager pendingIntentPackager = new PendingIntentPackager(pendingIntentReceiver, f2437q.getAndIncrement());
        block.mo26418invoke(pendingIntentPackager, this.context);
        this.onClickPackager = pendingIntentPackager;
    }

    /* JADX INFO: renamed from: r */
    public final Function1<Context, NotificationCompat.Builder> m2936r(Tuples<String, Integer> cancelOnTapExtra) {
        Intrinsics.m19859f(cancelOnTapExtra, "cancelOnTapExtra");
        return new b(cancelOnTapExtra);
    }

    /* JADX INFO: renamed from: s */
    public final void m2937s(Tuples<String, Integer> cancelOnTapExtra, Intent intent) {
        if (this.cancelOnTap && intent != null) {
            intent.putExtra(cancelOnTapExtra.m21610c(), cancelOnTapExtra.m21611d().intValue());
        }
    }

    /* JADX INFO: renamed from: t */
    public final void m2938t(boolean z9) {
        this.cancelOnTap = z9;
    }

    /* JADX INFO: renamed from: u */
    public final void m2939u(Bitmap bitmap) {
        this.largeIcon = bitmap;
    }

    /* JADX INFO: renamed from: v */
    public final void m2940v(boolean z9) {
        this.ongoing = z9;
    }

    /* JADX INFO: renamed from: w */
    public final void m2941w(int i9) {
        this.smallIcon = i9;
    }

    /* JADX INFO: renamed from: x */
    public final void m2942x(NotificationCompat.Style style) {
        this.style = style;
    }
}
