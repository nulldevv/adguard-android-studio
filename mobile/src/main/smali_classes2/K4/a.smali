.class public final LK4/a;
.super LK4/b;
.source "ActionButtonPackager.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\r\u0008\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u0008\u0010\tR\u0017\u0010\u000f\u001a\u00020\n8\u0006\u00a2\u0006\u000c\n\u0004\u0008\u000b\u0010\u000c\u001a\u0004\u0008\r\u0010\u000eR\"\u0010\u0016\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0010\u0010\u0011\u001a\u0004\u0008\u0012\u0010\u0013\"\u0004\u0008\u0014\u0010\u0015\u00a8\u0006\u0017"
    }
    d2 = {
        "LK4/a;",
        "LK4/b;",
        "Landroid/content/Context;",
        "context",
        "LK4/c;",
        "pendingIntentReceiver",
        "",
        "requestCode",
        "<init>",
        "(Landroid/content/Context;LK4/c;I)V",
        "Li5/c;",
        "g",
        "Li5/c;",
        "j",
        "()Li5/c;",
        "text",
        "h",
        "I",
        "i",
        "()I",
        "k",
        "(I)V",
        "icon",
        "common_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final g:Li5/c;

.field public h:I
    .annotation build Landroidx/annotation/DrawableRes;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroid/content/Context;LK4/c;I)V
    .locals 1

    .line 1
    const-string v0, "context"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "pendingIntentReceiver"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0, p2, p3}, LK4/b;-><init>(LK4/c;I)V

    .line 12
    .line 13
    .line 14
    new-instance p2, Li5/c;

    .line 15
    .line 16
    invoke-direct {p2, p1}, Li5/c;-><init>(Landroid/content/Context;)V

    .line 17
    .line 18
    .line 19
    iput-object p2, p0, LK4/a;->g:Li5/c;

    .line 20
    .line 21
    return-void
.end method


# virtual methods
.method public final i()I
    .locals 1

    .line 1
    iget v0, p0, LK4/a;->h:I

    .line 2
    .line 3
    return v0
.end method

.method public final j()Li5/c;
    .locals 1

    .line 1
    iget-object v0, p0, LK4/a;->g:Li5/c;

    .line 2
    .line 3
    return-object v0
.end method

.method public final k(I)V
    .locals 0

    .line 1
    iput p1, p0, LK4/a;->h:I

    .line 2
    .line 3
    return-void
.end method
