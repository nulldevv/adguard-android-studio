.class public final LN0/g$q0;
.super Lkotlin/jvm/internal/r;
.source "ProtectionManager.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LN0/g;->S0(Z)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "Lr2/i;",
        "Lm6/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0003\u0010\u0004"
    }
    d2 = {
        "Lr2/i;",
        "it",
        "Lm6/E;",
        "a",
        "(Lr2/i;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:LN0/g;

.field public final synthetic i:LN0/i$a;

.field public final synthetic j:Lkotlin/jvm/internal/F;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/internal/F<",
            "Li0/e;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LN0/g;LN0/i$a;Lkotlin/jvm/internal/F;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LN0/g;",
            "LN0/i$a;",
            "Lkotlin/jvm/internal/F<",
            "Li0/e;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LN0/g$q0;->e:LN0/g;

    .line 2
    .line 3
    iput-object p2, p0, LN0/g$q0;->i:LN0/i$a;

    .line 4
    .line 5
    iput-object p3, p0, LN0/g$q0;->j:Lkotlin/jvm/internal/F;

    .line 6
    .line 7
    const/4 p1, 0x1

    .line 8
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final a(Lr2/i;)V
    .locals 2

    .line 1
    const-string v0, "it"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, LN0/g$q0;->e:LN0/g;

    .line 7
    .line 8
    new-instance v0, LN0/i;

    .line 9
    .line 10
    sget-object v1, LN0/i$d;->Restarting:LN0/i$d;

    .line 11
    .line 12
    invoke-direct {v0, v1}, LN0/i;-><init>(LN0/i$d;)V

    .line 13
    .line 14
    .line 15
    iget-object v1, p0, LN0/g$q0;->i:LN0/i$a;

    .line 16
    .line 17
    invoke-virtual {v0, v1}, LN0/i;->g(LN0/i$a;)LN0/i;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-static {p1, v0}, LN0/g;->X(LN0/g;LN0/i;)V

    .line 22
    .line 23
    .line 24
    iget-object p1, p0, LN0/g$q0;->j:Lkotlin/jvm/internal/F;

    .line 25
    .line 26
    iget-object v0, p0, LN0/g$q0;->e:LN0/g;

    .line 27
    .line 28
    invoke-static {v0}, LN0/g;->u(LN0/g;)Li0/c;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    invoke-interface {v0}, Li0/c;->t1()Li0/e;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    iput-object v0, p1, Lkotlin/jvm/internal/F;->e:Ljava/lang/Object;

    .line 37
    .line 38
    iget-object p1, p0, LN0/g$q0;->e:LN0/g;

    .line 39
    .line 40
    invoke-static {p1}, LN0/g;->C(LN0/g;)LN0/i;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    invoke-virtual {v0}, LN0/i;->a()LN0/i;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    iget-object v1, p0, LN0/g$q0;->j:Lkotlin/jvm/internal/F;

    .line 49
    .line 50
    iget-object v1, v1, Lkotlin/jvm/internal/F;->e:Ljava/lang/Object;

    .line 51
    .line 52
    check-cast v1, Li0/e;

    .line 53
    .line 54
    invoke-virtual {v0, v1}, LN0/i;->j(Li0/e;)LN0/i;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    invoke-static {p1, v0}, LN0/g;->X(LN0/g;LN0/i;)V

    .line 59
    .line 60
    .line 61
    iget-object p1, p0, LN0/g$q0;->e:LN0/g;

    .line 62
    .line 63
    invoke-static {p1}, LN0/g;->a0(LN0/g;)V

    .line 64
    .line 65
    .line 66
    iget-object p1, p0, LN0/g$q0;->e:LN0/g;

    .line 67
    .line 68
    invoke-static {p1}, LN0/g;->D(LN0/g;)LW0/d;

    .line 69
    .line 70
    .line 71
    move-result-object p1

    .line 72
    invoke-virtual {p1}, LW0/d;->H()V

    .line 73
    .line 74
    .line 75
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lr2/i;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LN0/g$q0;->a(Lr2/i;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Lm6/E;->a:Lm6/E;

    .line 7
    .line 8
    return-object p1
.end method
