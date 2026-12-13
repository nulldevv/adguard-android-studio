.class public final LN2/b$d;
.super Lkotlin/jvm/internal/r;
.source "ImportViewModel.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LN2/b;->F(LO2/c;Ljava/util/List;)V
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
.field public final synthetic e:LN2/b;

.field public final synthetic i:Lj0/e;

.field public final synthetic j:LO2/c;

.field public final synthetic k:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "LL/a;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LN2/b;Lj0/e;LO2/c;Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LN2/b;",
            "Lj0/e;",
            "LO2/c;",
            "Ljava/util/List<",
            "+",
            "LL/a;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LN2/b$d;->e:LN2/b;

    .line 2
    .line 3
    iput-object p2, p0, LN2/b$d;->i:Lj0/e;

    .line 4
    .line 5
    iput-object p3, p0, LN2/b$d;->j:LO2/c;

    .line 6
    .line 7
    iput-object p4, p0, LN2/b$d;->k:Ljava/util/List;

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
.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, LN2/b$d;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 5

    .line 2
    :try_start_0
    iget-object v0, p0, LN2/b$d;->e:LN2/b;

    invoke-static {v0}, LN2/b;->p(LN2/b;)LL/q;

    move-result-object v0

    iget-object v1, p0, LN2/b$d;->i:Lj0/e;

    invoke-interface {v0, v1}, LL/q;->b(Lj0/e;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 3
    iget-object v0, p0, LN2/b$d;->e:LN2/b;

    invoke-static {v0}, LN2/b;->o(LN2/b;)Lf5/a;

    move-result-object v0

    new-instance v1, LN2/b$d$b;

    iget-object v2, p0, LN2/b$d;->j:LO2/c;

    iget-object v3, p0, LN2/b$d;->k:Ljava/util/List;

    iget-object v4, p0, LN2/b$d;->e:LN2/b;

    invoke-direct {v1, v2, v3, v4}, LN2/b$d$b;-><init>(LO2/c;Ljava/util/List;LN2/b;)V

    invoke-virtual {v0, v1}, Lf5/a;->d(Lkotlin/jvm/functions/Function1;)V

    return-void

    :catchall_0
    move-exception v0

    .line 4
    invoke-static {}, Ll3/f;->a()Lkotlin/jvm/functions/Function2;

    move-result-object v1

    const-string v2, "import-execute"

    invoke-interface {v1, v0, v2}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 5
    invoke-static {}, LN2/b;->m()LC3/n;

    move-result-object v1

    const-string v2, "Import failed"

    invoke-interface {v1, v2, v0}, LC3/n;->error(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 6
    iget-object v0, p0, LN2/b$d;->e:LN2/b;

    invoke-static {v0}, LN2/b;->o(LN2/b;)Lf5/a;

    move-result-object v0

    sget-object v1, LN2/b$d$a;->e:LN2/b$d$a;

    invoke-virtual {v0, v1}, Lf5/a;->d(Lkotlin/jvm/functions/Function1;)V

    return-void
.end method
