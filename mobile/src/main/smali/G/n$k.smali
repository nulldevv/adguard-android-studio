.class public final LG/n$k;
.super Lkotlin/jvm/internal/r;
.source "FilteringLogManager.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LG/n;->Qb(Landroid/net/Uri;)V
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
.field public final synthetic e:LG/n;

.field public final synthetic i:Landroid/net/Uri;


# direct methods
.method public constructor <init>(LG/n;Landroid/net/Uri;)V
    .locals 0

    .line 1
    iput-object p1, p0, LG/n$k;->e:LG/n;

    .line 2
    .line 3
    iput-object p2, p0, LG/n$k;->i:Landroid/net/Uri;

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
    invoke-virtual {p0}, LG/n$k;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 6

    .line 2
    const-class v0, LG/n$d;

    new-instance v1, LG/n$g;

    iget-object v2, p0, LG/n$k;->e:LG/n;

    invoke-static {v2}, LG/n;->yb(LG/n;)Lm3/e;

    move-result-object v2

    invoke-direct {v1, v2}, LG/n$g;-><init>(Lm3/e;)V

    .line 3
    :try_start_0
    iget-object v2, p0, LG/n$k;->i:Landroid/net/Uri;

    if-eqz v2, :cond_0

    .line 4
    iget-object v2, p0, LG/n$k;->e:LG/n;

    invoke-static {v2}, LG/n;->Ab(LG/n;)Lq4/a;

    move-result-object v2

    iget-object v3, p0, LG/n$k;->i:Landroid/net/Uri;

    invoke-interface {v2, v3}, Ll4/c;->e(Landroid/net/Uri;)Ljava/lang/String;

    move-result-object v2

    .line 5
    iget-object v3, p0, LG/n$k;->e:LG/n;

    iget-object v4, p0, LG/n$k;->i:Landroid/net/Uri;

    invoke-static {v3, v4, v1}, LG/n;->xb(LG/n;Landroid/net/Uri;LG/n$g;)V

    .line 6
    iget-object v3, p0, LG/n$k;->e:LG/n;

    invoke-static {v3}, LG/n;->yb(LG/n;)Lm3/e;

    move-result-object v3

    sget-object v4, LG/n$d;->Success:LG/n$d;

    iget-object v5, p0, LG/n$k;->i:Landroid/net/Uri;

    invoke-virtual {v4, v2, v5}, LG/n$d;->with(Ljava/lang/String;Landroid/net/Uri;)LG/n$d;

    move-result-object v2

    .line 7
    invoke-static {v0}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    move-result-object v4

    invoke-interface {v3, v4, v2}, Lm3/e;->a(Ljava/lang/Object;Ljava/lang/Object;)V

    return-void

    :catchall_0
    move-exception v2

    goto :goto_0

    .line 8
    :cond_0
    new-instance v2, Ljava/io/IOException;

    const-string v3, "Unable to export recent activity: uri is null"

    invoke-direct {v2, v3}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 9
    :goto_0
    invoke-static {}, LG/n;->Db()LC3/n;

    move-result-object v3

    const-string v4, "Failed to export recent activity"

    invoke-interface {v3, v4, v2}, LC3/n;->error(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 10
    invoke-virtual {v1}, LG/n$g;->b()V

    .line 11
    iget-object v1, p0, LG/n$k;->i:Landroid/net/Uri;

    if-eqz v1, :cond_1

    iget-object v2, p0, LG/n$k;->e:LG/n;

    invoke-static {v2}, LG/n;->Ab(LG/n;)Lq4/a;

    move-result-object v2

    invoke-interface {v2, v1}, Ll4/c;->l(Landroid/net/Uri;)Z

    .line 12
    :cond_1
    iget-object v1, p0, LG/n$k;->e:LG/n;

    invoke-static {v1}, LG/n;->yb(LG/n;)Lm3/e;

    move-result-object v1

    sget-object v2, LG/n$d;->Fail:LG/n$d;

    .line 13
    invoke-static {v0}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    move-result-object v0

    invoke-interface {v1, v0, v2}, Lm3/e;->a(Ljava/lang/Object;Ljava/lang/Object;)V

    return-void
.end method
