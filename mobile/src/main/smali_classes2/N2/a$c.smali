.class public final LN2/a$c;
.super Lkotlin/jvm/internal/r;
.source "ExportViewModel.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LN2/a;->u()V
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
.field public final synthetic e:LN2/a;

.field public final synthetic i:LO2/b;


# direct methods
.method public constructor <init>(LN2/a;LO2/b;)V
    .locals 0

    .line 1
    iput-object p1, p0, LN2/a$c;->e:LN2/a;

    .line 2
    .line 3
    iput-object p2, p0, LN2/a$c;->i:LO2/b;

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
    invoke-virtual {p0}, LN2/a$c;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 3

    .line 2
    iget-object v0, p0, LN2/a$c;->e:LN2/a;

    invoke-static {v0}, LN2/a;->n(LN2/a;)LL/q;

    move-result-object v0

    iget-object v1, p0, LN2/a$c;->i:LO2/b;

    invoke-virtual {v1}, LO2/b;->b()Landroid/net/Uri;

    move-result-object v1

    iget-object v2, p0, LN2/a$c;->i:LO2/b;

    invoke-virtual {v2}, LO2/b;->a()Lj0/d;

    move-result-object v2

    invoke-interface {v0, v1, v2}, LL/q;->g(Landroid/net/Uri;Lj0/d;)Lj0/c;

    move-result-object v0

    .line 3
    sget-object v1, Lj0/c$c;->b:Lj0/c$c;

    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_0

    .line 4
    iget-object v1, p0, LN2/a$c;->e:LN2/a;

    invoke-static {v1}, LN2/a;->n(LN2/a;)LL/q;

    move-result-object v1

    iget-object v2, p0, LN2/a$c;->i:LO2/b;

    invoke-virtual {v2}, LO2/b;->b()Landroid/net/Uri;

    move-result-object v2

    invoke-interface {v1, v2}, LL/q;->e(Landroid/net/Uri;)V

    .line 5
    :cond_0
    iget-object v1, p0, LN2/a$c;->e:LN2/a;

    invoke-static {v1}, LN2/a;->m(LN2/a;)Lf5/a;

    move-result-object v1

    new-instance v2, LN2/a$c$a;

    invoke-direct {v2, v0}, LN2/a$c$a;-><init>(Lj0/c;)V

    invoke-virtual {v1, v2}, Lf5/a;->d(Lkotlin/jvm/functions/Function1;)V

    return-void
.end method
