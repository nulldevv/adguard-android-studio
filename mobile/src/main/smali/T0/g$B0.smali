.class public final LT0/g$B0;
.super Lkotlin/jvm/internal/r;
.source "ProtectionManager.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LT0/g;->X0(LT0/a;Ll1/a$a;)Z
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
.field public final synthetic e:LT0/g;

.field public final synthetic i:LT0/a;

.field public final synthetic j:LW0/c;

.field public final synthetic k:Ll1/a$a;


# direct methods
.method public constructor <init>(LT0/g;LT0/a;LW0/c;Ll1/a$a;)V
    .locals 0

    .line 1
    iput-object p1, p0, LT0/g$B0;->e:LT0/g;

    .line 2
    .line 3
    iput-object p2, p0, LT0/g$B0;->i:LT0/a;

    .line 4
    .line 5
    iput-object p3, p0, LT0/g$B0;->j:LW0/c;

    .line 6
    .line 7
    iput-object p4, p0, LT0/g$B0;->k:Ll1/a$a;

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
    invoke-virtual {p0}, LT0/g$B0;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 26

    move-object/from16 v0, p0

    .line 2
    iget-object v1, v0, LT0/g$B0;->e:LT0/g;

    invoke-static {v1}, LT0/g;->n(LT0/g;)Lm3/e;

    move-result-object v1

    new-instance v15, Ly1/g;

    .line 3
    iget-object v2, v0, LT0/g$B0;->i:LT0/a;

    invoke-virtual {v2}, LT0/a;->a()Z

    move-result v3

    .line 4
    iget-object v2, v0, LT0/g$B0;->i:LT0/a;

    invoke-virtual {v2}, LT0/a;->j()Ljava/util/List;

    move-result-object v4

    .line 5
    iget-object v2, v0, LT0/g$B0;->i:LT0/a;

    invoke-virtual {v2}, LT0/a;->d()LT3/a;

    move-result-object v5

    .line 6
    iget-object v2, v0, LT0/g$B0;->i:LT0/a;

    invoke-virtual {v2}, LT0/a;->b()LT3/a;

    move-result-object v6

    .line 7
    iget-object v2, v0, LT0/g$B0;->i:LT0/a;

    invoke-virtual {v2}, LT0/a;->l()Ly/c$e;

    move-result-object v2

    const/4 v7, 0x0

    const/4 v8, 0x1

    if-nez v2, :cond_1

    iget-object v2, v0, LT0/g$B0;->i:LT0/a;

    invoke-virtual {v2}, LT0/a;->p()LI0/d$b;

    move-result-object v2

    invoke-virtual {v2}, LI0/d$b;->a()LI0/d$b$a;

    move-result-object v2

    if-eqz v2, :cond_0

    invoke-virtual {v2}, LI0/d$b$a;->a()LI0/c;

    move-result-object v2

    if-eqz v2, :cond_0

    invoke-virtual {v2}, LI0/c;->h()LI0/c$a;

    move-result-object v2

    if-eqz v2, :cond_0

    invoke-virtual {v2}, LI0/c$a;->e()Z

    move-result v2

    if-ne v2, v8, :cond_0

    goto :goto_0

    :cond_0
    move v9, v7

    goto :goto_1

    :cond_1
    :goto_0
    move v9, v8

    .line 8
    :goto_1
    iget-object v2, v0, LT0/g$B0;->i:LT0/a;

    invoke-virtual {v2}, LT0/a;->t()LT0/f;

    move-result-object v10

    .line 9
    iget-object v2, v0, LT0/g$B0;->i:LT0/a;

    invoke-virtual {v2}, LT0/a;->n()Lcom/adguard/android/management/filtering/a$c;

    move-result-object v2

    invoke-virtual {v2}, Lcom/adguard/android/management/filtering/a$c;->e()Lcom/adguard/android/management/filtering/a$c$f;

    move-result-object v2

    if-eqz v2, :cond_2

    invoke-virtual {v2}, Lcom/adguard/android/management/filtering/a$c$f;->c()Z

    move-result v2

    if-ne v2, v8, :cond_2

    move v11, v8

    goto :goto_2

    :cond_2
    move v11, v7

    .line 10
    :goto_2
    iget-object v2, v0, LT0/g$B0;->i:LT0/a;

    invoke-virtual {v2}, LT0/a;->c()Lt/c;

    move-result-object v12

    .line 11
    new-instance v13, LT0/g$B0$a;

    new-instance v2, Ly1/b$a;

    new-instance v7, LT0/g$B0$b;

    iget-object v8, v0, LT0/g$B0;->j:LW0/c;

    invoke-direct {v7, v8}, LT0/g$B0$b;-><init>(Ljava/lang/Object;)V

    invoke-direct {v2, v7}, Ly1/b$a;-><init>(Lt7/a;)V

    invoke-direct {v13, v2}, LT0/g$B0$a;-><init>(Ljava/lang/Object;)V

    .line 12
    iget-object v2, v0, LT0/g$B0;->k:Ll1/a$a;

    invoke-virtual {v2}, Ll1/a$a;->f()I

    move-result v14

    .line 13
    iget-object v2, v0, LT0/g$B0;->k:Ll1/a$a;

    invoke-virtual {v2}, Ll1/a$a;->g()Z

    move-result v16

    .line 14
    iget-object v2, v0, LT0/g$B0;->k:Ll1/a$a;

    invoke-virtual {v2}, Ll1/a$a;->d()Ljava/lang/String;

    move-result-object v17

    .line 15
    iget-object v2, v0, LT0/g$B0;->k:Ll1/a$a;

    invoke-virtual {v2}, Ll1/a$a;->c()Z

    move-result v18

    .line 16
    iget-object v2, v0, LT0/g$B0;->k:Ll1/a$a;

    invoke-virtual {v2}, Ll1/a$a;->b()Z

    move-result v19

    .line 17
    iget-object v2, v0, LT0/g$B0;->k:Ll1/a$a;

    invoke-virtual {v2}, Ll1/a$a;->a()Z

    move-result v20

    .line 18
    iget-object v2, v0, LT0/g$B0;->i:LT0/a;

    invoke-virtual {v2}, LT0/a;->q()LY0/c$b;

    move-result-object v2

    invoke-virtual {v2}, LY0/c$b;->a()Ljava/util/List;

    move-result-object v21

    .line 19
    iget-object v2, v0, LT0/g$B0;->k:Ll1/a$a;

    invoke-virtual {v2}, Ll1/a$a;->e()Ljava/lang/String;

    move-result-object v22

    .line 20
    iget-object v2, v0, LT0/g$B0;->i:LT0/a;

    invoke-virtual {v2}, LT0/a;->q()LY0/c$b;

    move-result-object v2

    invoke-virtual {v2}, LY0/c$b;->c()Z

    move-result v23

    .line 21
    iget-object v2, v0, LT0/g$B0;->i:LT0/a;

    invoke-virtual {v2}, LT0/a;->q()LY0/c$b;

    move-result-object v2

    invoke-virtual {v2}, LY0/c$b;->b()Ljava/util/List;

    move-result-object v24

    .line 22
    iget-object v2, v0, LT0/g$B0;->i:LT0/a;

    invoke-virtual {v2}, LT0/a;->k()LI0/c;

    move-result-object v2

    if-eqz v2, :cond_3

    invoke-static {v2}, LI0/a;->a(LI0/c;)Lcom/adguard/corelibs/network/OutboundProxyConfig;

    move-result-object v2

    :goto_3
    move-object/from16 v25, v2

    goto :goto_4

    :cond_3
    const/4 v2, 0x0

    goto :goto_3

    :goto_4
    move-object v2, v15

    move v7, v9

    move-object v8, v10

    move v9, v11

    move-object v10, v12

    move-object v11, v13

    move v12, v14

    move/from16 v13, v16

    move-object/from16 v14, v17

    move-object v0, v15

    move/from16 v15, v18

    move/from16 v16, v19

    move/from16 v17, v20

    move-object/from16 v18, v21

    move-object/from16 v19, v22

    move/from16 v20, v23

    move-object/from16 v21, v24

    move-object/from16 v22, v25

    .line 23
    invoke-direct/range {v2 .. v22}, Ly1/g;-><init>(ZLjava/util/List;LT3/a;LT3/a;ZLT0/f;ZLt/c;Lt7/a;IZLjava/lang/String;ZZZLjava/util/List;Ljava/lang/String;ZLjava/util/List;Lcom/adguard/corelibs/network/OutboundProxyConfig;)V

    .line 24
    const-class v2, Ly1/g;

    invoke-static {v2}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    move-result-object v2

    invoke-interface {v1, v2, v0}, Lm3/e;->a(Ljava/lang/Object;Ljava/lang/Object;)V

    return-void
.end method
