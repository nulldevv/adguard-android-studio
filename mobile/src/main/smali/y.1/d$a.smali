.class public final Ly/d$a;
.super Lkotlin/jvm/internal/r;
.source "DnsFilteringManagerImpl.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ly/d;-><init>(Landroid/content/Context;LE1/l;LE1/i;LH3/f;Lm/b;LF5/f;Lm3/e;LH3/d;LE/d;LE/f;Lw3/b;LH3/g;Lm3/N;)V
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


# direct methods
.method public constructor <init>(Ly/d;)V
    .locals 0

    .line 1
    iput-object p1, p0, Ly/d$a;->e:Ly/d;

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
    invoke-virtual {p0}, Ly/d$a;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 2

    .line 2
    invoke-static {}, Ly/d;->c2()Ly/d$b;

    move-result-object v0

    invoke-virtual {v0}, Ly/d$b;->a()LC3/n;

    move-result-object v0

    const-string v1, "DNS filtering manager is initializing"

    invoke-interface {v0, v1}, LC3/n;->debug(Ljava/lang/String;)V

    .line 3
    iget-object v0, p0, Ly/d$a;->e:Ly/d;

    invoke-static {v0}, Ly/d;->O2(Ly/d;)Ly/d$d;

    move-result-object v0

    invoke-virtual {v0}, Ly/d$d;->c()V

    .line 4
    invoke-static {}, Ly/d;->c2()Ly/d$b;

    move-result-object v0

    invoke-virtual {v0}, Ly/d$b;->a()LC3/n;

    move-result-object v0

    const-string v1, "DNS filtering manager is initialized"

    invoke-interface {v0, v1}, LC3/n;->debug(Ljava/lang/String;)V

    return-void
.end method
