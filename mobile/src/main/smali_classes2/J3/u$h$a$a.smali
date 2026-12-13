.class public final LJ3/u$h$a$a;
.super Lkotlin/jvm/internal/r;
.source "EventsManagerImpl.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LJ3/u$h$a;->invoke()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lt7/a<",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0010\u0003\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0001\u0010\u0002"
    }
    d2 = {
        "Le7/E;",
        "invoke",
        "()V",
        "<anonymous>"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:LJ3/u$c;

.field public final synthetic i:LK3/i;


# direct methods
.method public constructor <init>(LJ3/u$c;LK3/i;)V
    .locals 0

    .line 1
    iput-object p1, p0, LJ3/u$h$a$a;->e:LJ3/u$c;

    .line 2
    .line 3
    iput-object p2, p0, LJ3/u$h$a$a;->i:LK3/i;

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, LJ3/u$h$a$a;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 2

    .line 2
    iget-object v0, p0, LJ3/u$h$a$a;->e:LJ3/u$c;

    invoke-virtual {v0}, LJ3/u$c;->b()LK3/d;

    move-result-object v0

    iget-object v1, p0, LJ3/u$h$a$a;->i:LK3/i;

    invoke-interface {v0, v1}, LK3/d;->c(LK3/i;)V

    return-void
.end method
