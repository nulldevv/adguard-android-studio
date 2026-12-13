.class public final Lx1/b$e;
.super Lkotlin/jvm/internal/r;
.source "AdguardTileCoordinator.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lx1/b;->p(LT0/i;)V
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
.field public final synthetic e:LT0/i;

.field public final synthetic i:Lx1/b;


# direct methods
.method public constructor <init>(LT0/i;Lx1/b;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lx1/b$e;->e:LT0/i;

    .line 2
    .line 3
    iput-object p2, p0, Lx1/b$e;->i:Lx1/b;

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
    invoke-virtual {p0}, Lx1/b$e;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 4

    .line 2
    iget-object v0, p0, Lx1/b$e;->e:LT0/i;

    invoke-virtual {v0}, LT0/i;->f()LT0/i$d;

    move-result-object v0

    iget-object v1, p0, Lx1/b$e;->i:Lx1/b;

    invoke-static {v1}, Lx1/b;->b(Lx1/b;)LT0/i$d;

    move-result-object v1

    if-ne v0, v1, :cond_0

    return-void

    .line 3
    :cond_0
    iget-object v0, p0, Lx1/b$e;->i:Lx1/b;

    iget-object v1, p0, Lx1/b$e;->e:LT0/i;

    invoke-virtual {v1}, LT0/i;->f()LT0/i$d;

    move-result-object v1

    invoke-static {v0, v1}, Lx1/b;->j(Lx1/b;LT0/i$d;)V

    .line 4
    invoke-static {}, Lx1/b;->a()LC3/n;

    move-result-object v0

    iget-object v1, p0, Lx1/b$e;->e:LT0/i;

    invoke-virtual {v1}, LT0/i;->f()LT0/i$d;

    move-result-object v1

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "Protection state changed: "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-interface {v0, v1}, LC3/n;->info(Ljava/lang/String;)V

    .line 5
    iget-object v0, p0, Lx1/b$e;->i:Lx1/b;

    invoke-static {v0}, Lx1/b;->c(Lx1/b;)Z

    move-result v0

    if-eqz v0, :cond_1

    .line 6
    iget-object v0, p0, Lx1/b$e;->i:Lx1/b;

    invoke-static {v0}, Lx1/b;->h(Lx1/b;)V

    goto :goto_0

    .line 7
    :cond_1
    iget-object v0, p0, Lx1/b$e;->i:Lx1/b;

    invoke-static {v0}, Lx1/b;->i(Lx1/b;)V

    :goto_0
    return-void
.end method
