.class public final Lq0/a$q;
.super Lkotlin/jvm/internal/r;
.source "LogDataManager.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lq0/a;->k(Landroid/content/Context;Landroid/net/Uri;)V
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
.field public final synthetic e:Lq0/a;

.field public final synthetic i:Landroid/content/Context;

.field public final synthetic j:Landroid/net/Uri;


# direct methods
.method public constructor <init>(Lq0/a;Landroid/content/Context;Landroid/net/Uri;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lq0/a$q;->e:Lq0/a;

    .line 2
    .line 3
    iput-object p2, p0, Lq0/a$q;->i:Landroid/content/Context;

    .line 4
    .line 5
    iput-object p3, p0, Lq0/a$q;->j:Landroid/net/Uri;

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
    invoke-virtual {p0}, Lq0/a$q;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 8

    .line 2
    const-class v0, Lq0/a$e;

    new-instance v7, Lq0/a$g;

    new-instance v4, Lq0/a$q$a;

    iget-object v1, p0, Lq0/a$q;->e:Lq0/a;

    invoke-static {v1}, Lq0/a;->c(Lq0/a;)Lm3/e;

    move-result-object v1

    invoke-direct {v4, v1}, Lq0/a$q$a;-><init>(Ljava/lang/Object;)V

    const/4 v5, 0x1

    const/4 v6, 0x0

    const-wide/16 v2, 0x0

    move-object v1, v7

    invoke-direct/range {v1 .. v6}, Lq0/a$g;-><init>(JLkotlin/jvm/functions/Function1;ILkotlin/jvm/internal/h;)V

    .line 3
    :try_start_0
    iget-object v1, p0, Lq0/a$q;->i:Landroid/content/Context;

    if-eqz v1, :cond_0

    iget-object v1, p0, Lq0/a$q;->j:Landroid/net/Uri;

    if-eqz v1, :cond_0

    .line 4
    iget-object v1, p0, Lq0/a$q;->e:Lq0/a;

    invoke-static {v1}, Lq0/a;->d(Lq0/a;)Lq4/a;

    move-result-object v1

    iget-object v2, p0, Lq0/a$q;->j:Landroid/net/Uri;

    invoke-interface {v1, v2}, Ll4/c;->e(Landroid/net/Uri;)Ljava/lang/String;

    move-result-object v1

    .line 5
    sget-object v2, Lg5/c;->a:Lg5/c;

    sget-object v3, LB5/a;->Zip:LB5/a;

    invoke-virtual {v3}, LB5/a;->getExtension()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v1, v3}, Lg5/c;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 6
    iget-object v2, p0, Lq0/a$q;->e:Lq0/a;

    iget-object v3, p0, Lq0/a$q;->i:Landroid/content/Context;

    iget-object v4, p0, Lq0/a$q;->j:Landroid/net/Uri;

    invoke-static {v2, v3, v4, v7}, Lq0/a;->a(Lq0/a;Landroid/content/Context;Landroid/net/Uri;Lq0/a$g;)V

    .line 7
    iget-object v2, p0, Lq0/a$q;->e:Lq0/a;

    invoke-static {v2}, Lq0/a;->c(Lq0/a;)Lm3/e;

    move-result-object v2

    sget-object v3, Lq0/a$e;->Success:Lq0/a$e;

    iget-object v4, p0, Lq0/a$q;->j:Landroid/net/Uri;

    invoke-virtual {v3, v1, v4}, Lq0/a$e;->with(Ljava/lang/String;Landroid/net/Uri;)Lq0/a$e;

    move-result-object v1

    .line 8
    invoke-static {v0}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    move-result-object v3

    invoke-interface {v2, v3, v1}, Lm3/e;->a(Ljava/lang/Object;Ljava/lang/Object;)V

    return-void

    :catchall_0
    move-exception v1

    goto :goto_0

    .line 9
    :cond_0
    new-instance v1, Ljava/io/IOException;

    const-string v2, "Unable to export db"

    invoke-direct {v1, v2}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 10
    :goto_0
    invoke-static {}, Lq0/a;->e()LC3/n;

    move-result-object v2

    const-string v3, "Failed to export DB"

    invoke-interface {v2, v3, v1}, LC3/n;->error(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 11
    iget-object v1, p0, Lq0/a$q;->j:Landroid/net/Uri;

    if-eqz v1, :cond_1

    iget-object v2, p0, Lq0/a$q;->e:Lq0/a;

    invoke-static {v2}, Lq0/a;->d(Lq0/a;)Lq4/a;

    move-result-object v2

    invoke-interface {v2, v1}, Ll4/c;->l(Landroid/net/Uri;)Z

    .line 12
    :cond_1
    invoke-virtual {v7}, Lq0/a$g;->b()V

    .line 13
    iget-object v1, p0, Lq0/a$q;->e:Lq0/a;

    invoke-static {v1}, Lq0/a;->c(Lq0/a;)Lm3/e;

    move-result-object v1

    sget-object v2, Lq0/a$e;->Fail:Lq0/a$e;

    .line 14
    invoke-static {v0}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    move-result-object v0

    invoke-interface {v1, v0, v2}, Lm3/e;->a(Ljava/lang/Object;Ljava/lang/Object;)V

    return-void
.end method
