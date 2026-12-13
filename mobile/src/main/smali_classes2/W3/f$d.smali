.class public final LW3/f$d;
.super Lkotlin/jvm/internal/r;
.source "Respawner.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LW3/f;->g(LW3/e;)Lm3/s;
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
.field public final synthetic e:LW3/e;


# direct methods
.method public constructor <init>(LW3/e;)V
    .locals 0

    .line 1
    iput-object p1, p0, LW3/f$d;->e:LW3/e;

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, LW3/f$d;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 2

    .line 2
    invoke-static {}, LW3/f;->a()LC3/a;

    move-result-object v0

    const-string v1, "Configuring Boot modules..."

    invoke-virtual {v0, v1}, LC3/a;->info(Ljava/lang/String;)V

    .line 3
    iget-object v0, p0, LW3/f$d;->e:LW3/e;

    invoke-interface {v0}, LW3/e;->c()V

    .line 4
    invoke-static {}, LW3/f;->a()LC3/a;

    move-result-object v0

    const-string v1, "Boot modules configured"

    invoke-virtual {v0, v1}, LC3/a;->info(Ljava/lang/String;)V

    return-void
.end method
