.class public final LS0/d$a;
.super Lkotlin/jvm/internal/r;
.source "ProtectionSettingsManagerImpl.kt"

# interfaces
.implements LB6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LS0/d;-><init>(Lt1/P;LU0/a;LS0/b;Lp2/e;Lp2/M;)V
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
.field public final synthetic e:LS0/d;

.field public final synthetic i:Lp2/e;


# direct methods
.method public constructor <init>(LS0/d;Lp2/e;)V
    .locals 0

    .line 1
    iput-object p1, p0, LS0/d$a;->e:LS0/d;

    .line 2
    .line 3
    iput-object p2, p0, LS0/d$a;->i:Lp2/e;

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
    invoke-virtual {p0}, LS0/d$a;->invoke()V

    sget-object v0, Lm6/E;->a:Lm6/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 7

    .line 2
    iget-object v0, p0, LS0/d$a;->e:LS0/d;

    invoke-static {v0}, LS0/d;->S1(LS0/d;)V

    .line 3
    iget-object v1, p0, LS0/d$a;->i:Lp2/e;

    new-instance v6, LS0/d$a$a;

    iget-object v0, p0, LS0/d$a;->e:LS0/d;

    invoke-direct {v6, v0}, LS0/d$a$a;-><init>(Ljava/lang/Object;)V

    .line 4
    const-class v0, Lh3/b;

    invoke-static {v0}, Lkotlin/jvm/internal/G;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    move-result-object v2

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x1

    invoke-interface/range {v1 .. v6}, Lp2/e;->c(Ljava/lang/Object;ZZZLkotlin/jvm/functions/Function1;)Ls2/a;

    .line 5
    invoke-static {}, LS0/d;->O0()LF2/n;

    move-result-object v0

    const-string v1, "Protection settings manager is initialized"

    invoke-interface {v0, v1}, LF2/n;->info(Ljava/lang/String;)V

    return-void
.end method
