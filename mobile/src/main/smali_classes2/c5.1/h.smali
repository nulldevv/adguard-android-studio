.class public interface abstract Lc5/h;
.super Ljava/lang/Object;
.source "StoriesPlayer.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0010\u0007\n\u0002\u0008\u0003\n\u0002\u0010\t\n\u0002\u0008\u0004\u0008f\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\u0008\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&\u00a2\u0006\u0004\u0008\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H&\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u0017\u0010\u000b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tH&\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ\u0017\u0010\r\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tH&\u00a2\u0006\u0004\u0008\r\u0010\u000cJ\u000f\u0010\u000e\u001a\u00020\u0004H&\u00a2\u0006\u0004\u0008\u000e\u0010\u0008J\u000f\u0010\u000f\u001a\u00020\u0004H&\u00a2\u0006\u0004\u0008\u000f\u0010\u0008J\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H&\u00a2\u0006\u0004\u0008\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0004H&\u00a2\u0006\u0004\u0008\u0015\u0010\u0008J\u0017\u0010\u0017\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0016H&\u00a2\u0006\u0004\u0008\u0017\u0010\u0018R\u001a\u0010\u001d\u001a\u0008\u0012\u0004\u0012\u00020\u001a0\u00198&X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u001b\u0010\u001cR\u001a\u0010 \u001a\u0008\u0012\u0004\u0012\u00020\u001e0\u00198&X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u001f\u0010\u001cR\u001a\u0010$\u001a\u0008\u0012\u0004\u0012\u00020\u00160!8&X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\"\u0010#R\u001a\u0010&\u001a\u0008\u0012\u0004\u0012\u00020\u00100!8&X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\u0008%\u0010#R\u0014\u0010*\u001a\u00020\'8&X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\u0008(\u0010)R\u0014\u0010.\u001a\u00020+8&X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\u0008,\u0010-\u00a8\u0006/"
    }
    d2 = {
        "Lc5/h;",
        "",
        "Landroid/os/Bundle;",
        "arguments",
        "Le7/E;",
        "h",
        "(Landroid/os/Bundle;)V",
        "start",
        "()V",
        "Lc5/l;",
        "reason",
        "l",
        "(Lc5/l;)V",
        "j",
        "next",
        "previous",
        "Ld5/a;",
        "direction",
        "",
        "k",
        "(Ld5/a;)Z",
        "e",
        "Ld5/b;",
        "i",
        "(Ld5/b;)V",
        "Landroidx/lifecycle/LiveData;",
        "Le5/c;",
        "a",
        "()Landroidx/lifecycle/LiveData;",
        "playback",
        "Le5/e;",
        "g",
        "content",
        "Lg5/l;",
        "d",
        "()Lg5/l;",
        "closeEvents",
        "b",
        "groupChangeRequests",
        "",
        "f",
        "()F",
        "pageProgress",
        "",
        "c",
        "()J",
        "pageDurationMs",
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
.method public abstract a()Landroidx/lifecycle/LiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/LiveData<",
            "Le5/c;",
            ">;"
        }
    .end annotation
.end method

.method public abstract b()Lg5/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lg5/l<",
            "Ld5/a;",
            ">;"
        }
    .end annotation
.end method

.method public abstract c()J
.end method

.method public abstract d()Lg5/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lg5/l<",
            "Ld5/b;",
            ">;"
        }
    .end annotation
.end method

.method public abstract e()V
.end method

.method public abstract f()F
.end method

.method public abstract g()Landroidx/lifecycle/LiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/LiveData<",
            "Le5/e;",
            ">;"
        }
    .end annotation
.end method

.method public abstract h(Landroid/os/Bundle;)V
.end method

.method public abstract i(Ld5/b;)V
.end method

.method public abstract j(Lc5/l;)V
.end method

.method public abstract k(Ld5/a;)Z
.end method

.method public abstract l(Lc5/l;)V
.end method

.method public abstract next()V
.end method

.method public abstract previous()V
.end method

.method public abstract start()V
.end method
