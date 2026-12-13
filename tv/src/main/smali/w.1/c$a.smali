.class public final Lw/c$a;
.super Lkotlin/jvm/internal/r;
.source "DnsFilteringManagerImpl.kt"

# interfaces
.implements LB6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lw/c;-><init>(Landroid/content/Context;Lt1/l;Lt1/i;LK2/f;Lk/b;LB4/f;Lp2/e;LK2/d;LC/d;LC/f;Lz2/b;LK2/g;Lp2/M;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "LB6/a<",
        "Lm6/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0010\u0003\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0001\u0010\u0002"
    }
    d2 = {
        "Lm6/E;",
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
.field public final synthetic e:Lw/c;


# direct methods
.method public constructor <init>(Lw/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lw/c$a;->e:Lw/c;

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
    invoke-virtual {p0}, Lw/c$a;->invoke()V

    sget-object v0, Lm6/E;->a:Lm6/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 2

    .line 2
    invoke-static {}, Lw/c;->T1()Lw/c$b;

    move-result-object v0

    invoke-virtual {v0}, Lw/c$b;->a()LF2/n;

    move-result-object v0

    const-string v1, "DNS filtering manager is initializing"

    invoke-interface {v0, v1}, LF2/n;->debug(Ljava/lang/String;)V

    .line 3
    iget-object v0, p0, Lw/c$a;->e:Lw/c;

    invoke-static {v0}, Lw/c;->V1(Lw/c;)Lw/c$d;

    move-result-object v0

    invoke-virtual {v0}, Lw/c$d;->c()V

    .line 4
    invoke-static {}, Lw/c;->T1()Lw/c$b;

    move-result-object v0

    invoke-virtual {v0}, Lw/c$b;->a()LF2/n;

    move-result-object v0

    const-string v1, "DNS filtering manager is initialized"

    invoke-interface {v0, v1}, LF2/n;->debug(Ljava/lang/String;)V

    return-void
.end method
