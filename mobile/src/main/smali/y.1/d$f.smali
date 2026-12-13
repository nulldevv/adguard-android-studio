.class public final Ly/d$f;
.super Lkotlin/jvm/internal/r;
.source "DnsFilteringManagerImpl.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ly/d;->o3(Ljava/lang/String;)V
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

.field public final synthetic i:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ly/d;Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Ly/d$f;->e:Ly/d;

    .line 2
    .line 3
    iput-object p2, p0, Ly/d$f;->i:Ljava/lang/String;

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
    invoke-virtual {p0}, Ly/d$f;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 4

    .line 2
    invoke-static {}, Ly/d;->c2()Ly/d$b;

    move-result-object v0

    invoke-virtual {v0}, Ly/d$b;->a()LC3/n;

    move-result-object v0

    const-string v1, "Request \'provide DNS filter info\' received"

    invoke-interface {v0, v1}, LC3/n;->info(Ljava/lang/String;)V

    .line 3
    iget-object v0, p0, Ly/d$f;->e:Ly/d;

    invoke-static {v0}, Ly/d;->K1(Ly/d;)Lm3/e;

    move-result-object v0

    new-instance v1, Ly/c$b;

    iget-object v2, p0, Ly/d$f;->e:Ly/d;

    iget-object v3, p0, Ly/d$f;->i:Ljava/lang/String;

    invoke-virtual {v2, v3}, Ly/d;->ib(Ljava/lang/String;)Ly/b;

    move-result-object v2

    invoke-direct {v1, v2}, Ly/c$b;-><init>(Ly/b;)V

    .line 4
    const-class v2, Ly/c$b;

    invoke-static {v2}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    move-result-object v2

    invoke-interface {v0, v2, v1}, Lm3/e;->a(Ljava/lang/Object;Ljava/lang/Object;)V

    return-void
.end method
