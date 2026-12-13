.class public final LQ1/h$a;
.super LN4/v;
.source "AssistantAppTabFragment.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LQ1/h;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LN4/v<",
        "LQ1/h$a;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u0008\u0082\u0004\u0018\u00002\u000c\u0012\u0008\u0012\u00060\u0000R\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0005\u0010\u0006R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0007\u0010\u0008\u00a8\u0006\t"
    }
    d2 = {
        "LQ1/h$a;",
        "LN4/v;",
        "LQ1/h;",
        "LI2/m$a;",
        "app",
        "<init>",
        "(LQ1/h;LI2/m$a;)V",
        "g",
        "LI2/m$a;",
        "base_mobileRelease"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final g:LI2/m$a;

.field public final synthetic h:LQ1/h;


# direct methods
.method public constructor <init>(LQ1/h;LI2/m$a;)V
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LI2/m$a;",
            ")V"
        }
    .end annotation

    .line 1
    const-string v0, "app"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, LQ1/h$a;->h:LQ1/h;

    .line 7
    .line 8
    new-instance v2, LQ1/h$a$a;

    .line 9
    .line 10
    invoke-direct {v2, p1, p2}, LQ1/h$a$a;-><init>(LQ1/h;LI2/m$a;)V

    .line 11
    .line 12
    .line 13
    const/16 v7, 0x1e

    .line 14
    .line 15
    const/4 v8, 0x0

    .line 16
    const/4 v3, 0x0

    .line 17
    const/4 v4, 0x0

    .line 18
    const/4 v5, 0x0

    .line 19
    const/4 v6, 0x0

    .line 20
    move-object v1, p0

    .line 21
    invoke-direct/range {v1 .. v8}, LN4/v;-><init>(Lt7/o;Lt7/a;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ZILkotlin/jvm/internal/h;)V

    .line 22
    .line 23
    .line 24
    iput-object p2, p0, LQ1/h$a;->g:LI2/m$a;

    .line 25
    .line 26
    return-void
.end method
