.class public final Ly/d$r;
.super Lkotlin/jvm/internal/r;
.source "DnsFilteringManagerImpl.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ly/d;->Q7(Lo1/b;Z)V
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
.field public final synthetic e:Ly/d;

.field public final synthetic i:Lo1/b;


# direct methods
.method public constructor <init>(Ly/d;Lo1/b;)V
    .locals 0

    .line 1
    iput-object p1, p0, Ly/d$r;->e:Ly/d;

    .line 2
    .line 3
    iput-object p2, p0, Ly/d$r;->i:Lo1/b;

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
    invoke-virtual {p0}, Ly/d$r;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 10

    .line 2
    invoke-static {}, Ly/d;->c2()Ly/d$b;

    move-result-object v0

    invoke-virtual {v0}, Ly/d$b;->a()LC3/n;

    move-result-object v0

    iget-object v1, p0, Ly/d$r;->e:Ly/d;

    iget-object v2, p0, Ly/d$r;->i:Lo1/b;

    .line 3
    :try_start_0
    invoke-static {v1}, Ly/d;->A5(Ly/d;)LE/f;

    move-result-object v3

    invoke-virtual {v2}, Lo1/b;->b()I

    move-result v2

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-static {v2}, Lf7/q;->e(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v4

    const/16 v8, 0xc

    const/4 v9, 0x0

    const/4 v5, 0x1

    const/4 v6, 0x0

    const/4 v7, 0x0

    invoke-static/range {v3 .. v9}, LE/f;->f(LE/f;Ljava/util/List;ZIZILjava/lang/Object;)Lcom/adguard/flm/protobuf/UpdateResult;

    .line 4
    invoke-static {v1}, Ly/d;->N6(Ly/d;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v1

    .line 5
    const-string v2, "Error occurred while method running safe"

    .line 6
    invoke-interface {v0, v2, v1}, LC3/n;->error(Ljava/lang/String;Ljava/lang/Throwable;)V

    :goto_0
    return-void
.end method
