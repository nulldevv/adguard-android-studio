.class public final LJ3/u$d;
.super Lkotlin/jvm/internal/r;
.source "EventsManagerImpl.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LJ3/u;->r(LJ3/b;LJ3/h;)V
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
.field public final synthetic e:LJ3/u;

.field public final synthetic i:LJ3/c;


# direct methods
.method public constructor <init>(LJ3/u;LJ3/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, LJ3/u$d;->e:LJ3/u;

    .line 2
    .line 3
    iput-object p2, p0, LJ3/u$d;->i:LJ3/c;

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
    invoke-virtual {p0}, LJ3/u$d;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 2

    .line 2
    iget-object v0, p0, LJ3/u$d;->e:LJ3/u;

    invoke-static {v0}, LJ3/u;->k(LJ3/u;)LJ3/x;

    move-result-object v0

    iget-object v1, p0, LJ3/u$d;->i:LJ3/c;

    invoke-interface {v0, v1}, LJ3/x;->a(LJ3/c;)V

    return-void
.end method
