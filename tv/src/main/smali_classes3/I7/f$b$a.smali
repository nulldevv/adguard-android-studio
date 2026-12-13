.class public final LI7/f$b$a;
.super Lkotlin/jvm/internal/r;
.source "AbstractTypeChecker.kt"

# interfaces
.implements LB6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LI7/f$b;->a(LI7/g0$a;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "LB6/a<",
        "Ljava/lang/Boolean;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic e:LI7/g0;

.field public final synthetic i:LM7/o;

.field public final synthetic j:LM7/j;

.field public final synthetic k:LM7/j;


# direct methods
.method public constructor <init>(LI7/g0;LM7/o;LM7/j;LM7/j;)V
    .locals 0

    .line 1
    iput-object p1, p0, LI7/f$b$a;->e:LI7/g0;

    .line 2
    .line 3
    iput-object p2, p0, LI7/f$b$a;->i:LM7/o;

    .line 4
    .line 5
    iput-object p3, p0, LI7/f$b$a;->j:LM7/j;

    .line 6
    .line 7
    iput-object p4, p0, LI7/f$b$a;->k:LM7/j;

    .line 8
    .line 9
    const/4 p1, 0x0

    .line 10
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 11
    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Boolean;
    .locals 4

    .line 1
    sget-object v0, LI7/f;->a:LI7/f;

    iget-object v1, p0, LI7/f$b$a;->e:LI7/g0;

    iget-object v2, p0, LI7/f$b$a;->i:LM7/o;

    iget-object v3, p0, LI7/f$b$a;->j:LM7/j;

    invoke-interface {v2, v3}, LM7/o;->J(LM7/j;)LM7/k;

    move-result-object v2

    iget-object v3, p0, LI7/f$b$a;->k:LM7/j;

    invoke-virtual {v0, v1, v2, v3}, LI7/f;->q(LI7/g0;LM7/k;LM7/j;)Z

    move-result v0

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 2
    invoke-virtual {p0}, LI7/f$b$a;->invoke()Ljava/lang/Boolean;

    move-result-object v0

    return-object v0
.end method
