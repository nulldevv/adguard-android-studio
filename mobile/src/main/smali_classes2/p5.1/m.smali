.class public interface abstract Lp5/m;
.super Ljava/lang/Object;
.source "Switch.kt"

# interfaces
.implements Landroid/widget/Checkable;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0002\u0008\u0003\n\u0002\u0010\u0008\n\u0002\u0008\u0006\u0008f\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&\u00a2\u0006\u0004\u0008\u0005\u0010\u0006J%\u0010\t\u001a\u00020\u00042\u0014\u0010\u0008\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0007H&\u00a2\u0006\u0004\u0008\t\u0010\nJ\u0019\u0010\r\u001a\u00020\u00042\u0008\u0010\u000c\u001a\u0004\u0018\u00010\u000bH&\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\u0019\u0010\r\u001a\u00020\u00042\u0008\u0008\u0001\u0010\u0010\u001a\u00020\u000fH&\u00a2\u0006\u0004\u0008\r\u0010\u0011J\u0019\u0010\u0013\u001a\u00020\u00042\u0008\u0008\u0001\u0010\u0012\u001a\u00020\u000fH&\u00a2\u0006\u0004\u0008\u0013\u0010\u0011J\u0019\u0010\u0014\u001a\u00020\u00042\u0008\u0008\u0001\u0010\u0012\u001a\u00020\u000fH&\u00a2\u0006\u0004\u0008\u0014\u0010\u0011\u00a8\u0006\u0015"
    }
    d2 = {
        "Lp5/m;",
        "Landroid/widget/Checkable;",
        "",
        "checked",
        "Le7/E;",
        "setCheckedQuietly",
        "(Z)V",
        "Lkotlin/Function1;",
        "listener",
        "setOnSwitchCheckedChangeListener",
        "(Lkotlin/jvm/functions/Function1;)V",
        "",
        "text",
        "setSwitchTalkback",
        "(Ljava/lang/String;)V",
        "",
        "resId",
        "(I)V",
        "attrId",
        "setTrackTintListColorByAttribute",
        "setThumbTintListColorByAttribute",
        "common_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# virtual methods
.method public abstract setCheckedQuietly(Z)V
.end method

.method public abstract setOnSwitchCheckedChangeListener(Lkotlin/jvm/functions/Function1;)V
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/lang/Boolean;",
            "Le7/E;",
            ">;)V"
        }
    .end annotation
.end method

.method public abstract setSwitchTalkback(I)V
    .param p1    # I
        .annotation build Landroidx/annotation/StringRes;
        .end annotation
    .end param
.end method

.method public abstract setSwitchTalkback(Ljava/lang/String;)V
.end method

.method public abstract setThumbTintListColorByAttribute(I)V
    .param p1    # I
        .annotation build Landroidx/annotation/AttrRes;
        .end annotation
    .end param
.end method

.method public abstract setTrackTintListColorByAttribute(I)V
    .param p1    # I
        .annotation build Landroidx/annotation/AttrRes;
        .end annotation
    .end param
.end method
