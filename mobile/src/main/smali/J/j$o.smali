.class public final LJ/j$o;
.super Lkotlin/jvm/internal/r;
.source "HttpsFilteringManagerImpl.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LJ/j;->E8(Landroid/net/Uri;LJ/q;)V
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
.field public final synthetic e:LJ/j;

.field public final synthetic i:LJ/q;

.field public final synthetic j:Landroid/net/Uri;


# direct methods
.method public constructor <init>(LJ/j;LJ/q;Landroid/net/Uri;)V
    .locals 0

    .line 1
    iput-object p1, p0, LJ/j$o;->e:LJ/j;

    .line 2
    .line 3
    iput-object p2, p0, LJ/j$o;->i:LJ/q;

    .line 4
    .line 5
    iput-object p3, p0, LJ/j$o;->j:Landroid/net/Uri;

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
    invoke-virtual {p0}, LJ/j$o;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 4

    .line 2
    iget-object v0, p0, LJ/j$o;->e:LJ/j;

    iget-object v1, p0, LJ/j$o;->i:LJ/q;

    invoke-static {v0, v1}, LJ/j;->R0(LJ/j;LJ/q;)LJ/a;

    move-result-object v0

    .line 3
    :try_start_0
    iget-object v1, p0, LJ/j$o;->j:Landroid/net/Uri;

    if-eqz v1, :cond_3

    .line 4
    iget-object v1, p0, LJ/j$o;->e:LJ/j;

    invoke-static {v1}, LJ/j;->U0(LJ/j;)Lq4/a;

    move-result-object v1

    iget-object v2, p0, LJ/j$o;->j:Landroid/net/Uri;

    invoke-interface {v1, v2}, Ll4/c;->e(Landroid/net/Uri;)Ljava/lang/String;

    move-result-object v1

    .line 5
    sget-object v2, Lg5/c;->a:Lg5/c;

    const-string v3, "crt"

    invoke-virtual {v2, v1, v3}, Lg5/c;->a(Ljava/lang/String;Ljava/lang/String;)V

    if-eqz v0, :cond_2

    .line 6
    invoke-virtual {v0}, LJ/a;->a()[B

    move-result-object v0

    if-eqz v0, :cond_2

    .line 7
    iget-object v2, p0, LJ/j$o;->e:LJ/j;

    invoke-static {v2}, LJ/j;->U0(LJ/j;)Lq4/a;

    move-result-object v2

    .line 8
    iget-object v3, p0, LJ/j$o;->j:Landroid/net/Uri;

    invoke-interface {v2, v3}, Ll4/c;->u(Landroid/net/Uri;)Ljava/io/OutputStream;

    move-result-object v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    const/4 v3, 0x0

    if-eqz v2, :cond_0

    .line 9
    :try_start_1
    invoke-virtual {v2, v0}, Ljava/io/OutputStream;->write([B)V

    sget-object v0, Le7/E;->a:Le7/E;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    :try_start_2
    invoke-static {v2, v3}, Lq7/c;->a(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    sget-object v3, Le7/E;->a:Le7/E;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v0

    goto :goto_1

    :catchall_1
    move-exception v0

    :try_start_3
    throw v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    :catchall_2
    move-exception v1

    :try_start_4
    invoke-static {v2, v0}, Lq7/c;->a(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    throw v1

    :cond_0
    :goto_0
    if-eqz v3, :cond_1

    .line 10
    iget-object v0, p0, LJ/j$o;->e:LJ/j;

    invoke-static {v0}, LJ/j;->D(LJ/j;)Lm3/e;

    move-result-object v0

    new-instance v2, LJ/i$c$b;

    invoke-direct {v2, v1}, LJ/i$c$b;-><init>(Ljava/lang/String;)V

    .line 11
    const-class v1, LJ/i$c$b;

    invoke-static {v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    move-result-object v1

    invoke-interface {v0, v1, v2}, Lm3/e;->a(Ljava/lang/Object;Ljava/lang/Object;)V

    goto :goto_2

    .line 12
    :cond_1
    new-instance v0, Ljava/io/IOException;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "Unable to open a file "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, " to export a certificate CA"

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw v0

    .line 13
    :cond_2
    new-instance v0, Ljava/lang/Exception;

    const-string v1, "No certificate CA to export"

    invoke-direct {v0, v1}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    throw v0

    .line 14
    :cond_3
    new-instance v0, Ljava/io/IOException;

    const-string v1, "The passed URI is null, can\'t export CA certificate"

    invoke-direct {v0, v1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw v0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 15
    :goto_1
    invoke-static {}, LJ/j;->K1()LC3/a;

    move-result-object v1

    const-string v2, "The error occurred while exporting a certificate CA"

    invoke-virtual {v1, v2, v0}, LC3/a;->error(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 16
    iget-object v0, p0, LJ/j$o;->e:LJ/j;

    invoke-static {v0}, LJ/j;->D(LJ/j;)Lm3/e;

    move-result-object v0

    sget-object v1, LJ/i$c$a;->a:LJ/i$c$a;

    .line 17
    const-class v2, LJ/i$c$a;

    invoke-static {v2}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    move-result-object v2

    invoke-interface {v0, v2, v1}, Lm3/e;->a(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 18
    iget-object v0, p0, LJ/j$o;->j:Landroid/net/Uri;

    if-nez v0, :cond_4

    return-void

    .line 19
    :cond_4
    iget-object v0, p0, LJ/j$o;->e:LJ/j;

    invoke-static {v0}, LJ/j;->U0(LJ/j;)Lq4/a;

    move-result-object v0

    iget-object v1, p0, LJ/j$o;->j:Landroid/net/Uri;

    invoke-interface {v0, v1}, Ll4/c;->l(Landroid/net/Uri;)Z

    :goto_2
    return-void
.end method
