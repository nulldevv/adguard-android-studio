.class public final LI2/v$m;
.super Lkotlin/jvm/internal/r;
.source "ExtensionEditorViewModel.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LI2/v;->D(Ljava/lang/String;LI2/v$e;)V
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
.field public final synthetic e:Ljava/lang/String;

.field public final synthetic i:LI2/v$e;

.field public final synthetic j:LI2/v;


# direct methods
.method public constructor <init>(Ljava/lang/String;LI2/v$e;LI2/v;)V
    .locals 0

    .line 1
    iput-object p1, p0, LI2/v$m;->e:Ljava/lang/String;

    .line 2
    .line 3
    iput-object p2, p0, LI2/v$m;->i:LI2/v$e;

    .line 4
    .line 5
    iput-object p3, p0, LI2/v$m;->j:LI2/v;

    .line 6
    .line 7
    const/4 p1, 0x0

    .line 8
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, LI2/v$m;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 5

    .line 2
    invoke-static {}, LI2/v;->r()LC3/n;

    move-result-object v0

    iget-object v1, p0, LI2/v$m;->e:Ljava/lang/String;

    iget-object v2, p0, LI2/v$m;->i:LI2/v$e;

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const-string v4, "Providing configuration for "

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ", "

    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-interface {v0, v1}, LC3/n;->info(Ljava/lang/String;)V

    .line 3
    iget-object v0, p0, LI2/v$m;->e:Ljava/lang/String;

    if-eqz v0, :cond_0

    new-instance v1, LI2/v$d$b;

    invoke-direct {v1, v0}, LI2/v$d$b;-><init>(Ljava/lang/String;)V

    goto :goto_0

    :cond_0
    sget-object v1, LI2/v$d$a;->a:LI2/v$d$a;

    .line 4
    :goto_0
    iget-object v0, p0, LI2/v$m;->j:LI2/v;

    invoke-static {v0}, LI2/v;->n(LI2/v;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, LN8/o;->y(Ljava/lang/CharSequence;)Z

    move-result v0

    if-nez v0, :cond_1

    iget-object v0, p0, LI2/v$m;->j:LI2/v;

    invoke-static {v0}, LI2/v;->q(LI2/v;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, LN8/o;->y(Ljava/lang/CharSequence;)Z

    move-result v0

    if-eqz v0, :cond_2

    .line 5
    :cond_1
    iget-object v0, p0, LI2/v$m;->j:LI2/v;

    iget-object v2, p0, LI2/v$m;->i:LI2/v$e;

    invoke-static {v0, v1, v2}, LI2/v;->p(LI2/v;LI2/v$d;LI2/v$e;)Ljava/lang/String;

    move-result-object v2

    invoke-static {v0, v2}, LI2/v;->w(LI2/v;Ljava/lang/String;)V

    .line 6
    iget-object v0, p0, LI2/v$m;->j:LI2/v;

    invoke-static {v0}, LI2/v;->q(LI2/v;)Ljava/lang/String;

    move-result-object v2

    invoke-static {v0, v2}, LI2/v;->v(LI2/v;Ljava/lang/String;)V

    .line 7
    :cond_2
    iget-object v0, p0, LI2/v$m;->j:LI2/v;

    invoke-static {v0}, LI2/v;->s(LI2/v;)Lf5/a;

    move-result-object v0

    new-instance v2, LI2/v$m$a;

    iget-object v3, p0, LI2/v$m;->i:LI2/v$e;

    iget-object v4, p0, LI2/v$m;->j:LI2/v;

    invoke-direct {v2, v1, v3, v4}, LI2/v$m$a;-><init>(LI2/v$d;LI2/v$e;LI2/v;)V

    invoke-virtual {v0, v2}, Lf5/a;->a(Lkotlin/jvm/functions/Function1;)V

    return-void
.end method
