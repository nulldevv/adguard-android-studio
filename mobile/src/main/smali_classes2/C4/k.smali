.class public final LC4/k;
.super LC4/a;
.source "SingleChoiceDialogPackager.kt"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "LC4/a<",
        "LC4/m<",
        "*>;",
        "LA4/C;",
        "LI4/n;",
        "LI4/m;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000X\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0018\u0000*\u0004\u0008\u0000\u0010\u00012\u001e\u0012\u0008\u0012\u0006\u0012\u0002\u0008\u00030\u0003\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0002B9\u0012\u0006\u0010\u0008\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000c\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0008\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u00a2\u0006\u0004\u0008\u0013\u0010\u0014J\'\u0010\u0019\u001a\u00020\u00172\u0018\u0010\u0018\u001a\u0014\u0012\n\u0012\u0008\u0012\u0004\u0012\u00028\u00000\u0016\u0012\u0004\u0012\u00020\u00170\u0015\u00a2\u0006\u0004\u0008\u0019\u0010\u001aJ\u0015\u0010\u001b\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u0003H\u0014\u00a2\u0006\u0004\u0008\u001b\u0010\u001cR\u001e\u0010 \u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u001e\u0010\u001f\u00a8\u0006!"
    }
    d2 = {
        "LC4/k;",
        "T",
        "LC4/a;",
        "LC4/m;",
        "LA4/C;",
        "LI4/n;",
        "LI4/m;",
        "Landroid/app/Activity;",
        "activity",
        "",
        "name",
        "Ly4/f;",
        "themeStrategy",
        "Lm3/e;",
        "bus",
        "Ly4/e;",
        "dialogLaunchGuard",
        "",
        "sourceViewHash",
        "<init>",
        "(Landroid/app/Activity;Ljava/lang/String;Ly4/f;Lm3/e;Ly4/e;Ljava/lang/Integer;)V",
        "Lkotlin/Function1;",
        "LD4/q;",
        "Le7/E;",
        "block",
        "A",
        "(Lkotlin/jvm/functions/Function1;)V",
        "z",
        "()LC4/m;",
        "LD4/p;",
        "v",
        "LD4/p;",
        "recyclerConfig",
        "common_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public v:LD4/p;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LD4/p<",
            "TT;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroid/app/Activity;Ljava/lang/String;Ly4/f;Lm3/e;Ly4/e;Ljava/lang/Integer;)V
    .locals 11

    .line 1
    const-string v0, "activity"

    .line 2
    .line 3
    move-object v2, p1

    .line 4
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    const-string v0, "name"

    .line 8
    .line 9
    move-object v5, p2

    .line 10
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    const-string v0, "themeStrategy"

    .line 14
    .line 15
    move-object v9, p3

    .line 16
    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    const-string v0, "bus"

    .line 20
    .line 21
    move-object v3, p4

    .line 22
    invoke-static {p4, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    const-string v0, "dialogLaunchGuard"

    .line 26
    .line 27
    move-object/from16 v4, p5

    .line 28
    .line 29
    invoke-static {v4, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    const-class v0, LI4/n;

    .line 33
    .line 34
    invoke-static {v0}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 35
    .line 36
    .line 37
    move-result-object v6

    .line 38
    new-instance v7, LI4/m;

    .line 39
    .line 40
    invoke-direct {v7}, LI4/m;-><init>()V

    .line 41
    .line 42
    .line 43
    sget-object v8, Ly4/g;->SingleChoice:Ly4/g;

    .line 44
    .line 45
    move-object v1, p0

    .line 46
    move-object/from16 v10, p6

    .line 47
    .line 48
    invoke-direct/range {v1 .. v10}, LC4/a;-><init>(Landroid/app/Activity;Lm3/e;Ly4/e;Ljava/lang/String;Lkotlin/reflect/KClass;LI4/d;Ly4/g;Ly4/f;Ljava/lang/Integer;)V

    .line 49
    .line 50
    .line 51
    return-void
.end method


# virtual methods
.method public final A(Lkotlin/jvm/functions/Function1;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "LD4/q<",
            "TT;>;",
            "Le7/E;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "block"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, LD4/q;

    .line 7
    .line 8
    invoke-direct {v0}, LD4/q;-><init>()V

    .line 9
    .line 10
    .line 11
    invoke-interface {p1, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0}, LD4/q;->b()LD4/p;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    iput-object p1, p0, LC4/k;->v:LD4/p;

    .line 19
    .line 20
    return-void
.end method

.method public bridge synthetic i()LC4/j;
    .locals 1

    .line 1
    invoke-virtual {p0}, LC4/k;->z()LC4/m;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public z()LC4/m;
    .locals 13
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LC4/m<",
            "TT;>;"
        }
    .end annotation

    .line 1
    iget-object v11, p0, LC4/k;->v:LD4/p;

    .line 2
    .line 3
    if-eqz v11, :cond_0

    .line 4
    .line 5
    new-instance v12, LC4/m;

    .line 6
    .line 7
    invoke-virtual {p0}, LC4/a;->t()Ly4/d$f;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-virtual {p0}, LC4/a;->r()Ly4/d$d;

    .line 12
    .line 13
    .line 14
    invoke-virtual {p0}, LC4/a;->q()Ly4/d$c;

    .line 15
    .line 16
    .line 17
    move-result-object v3

    .line 18
    invoke-virtual {p0}, LC4/a;->p()Ly4/d$a;

    .line 19
    .line 20
    .line 21
    move-result-object v4

    .line 22
    invoke-virtual {p0}, LC4/a;->s()Ly4/d$e;

    .line 23
    .line 24
    .line 25
    move-result-object v5

    .line 26
    invoke-virtual {p0}, LC4/a;->v()Li5/d;

    .line 27
    .line 28
    .line 29
    move-result-object v6

    .line 30
    invoke-virtual {p0}, LC4/a;->o()LC4/f;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    invoke-virtual {v0}, LC5/b;->a()Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    move-object v7, v0

    .line 39
    check-cast v7, LC4/e;

    .line 40
    .line 41
    invoke-virtual {p0}, LC4/a;->u()Z

    .line 42
    .line 43
    .line 44
    move-result v8

    .line 45
    invoke-virtual {p0}, LC4/a;->n()Z

    .line 46
    .line 47
    .line 48
    move-result v9

    .line 49
    invoke-virtual {p0}, LC4/a;->l()Z

    .line 50
    .line 51
    .line 52
    move-result v10

    .line 53
    const/4 v2, 0x0

    .line 54
    move-object v0, v12

    .line 55
    invoke-direct/range {v0 .. v11}, LC4/m;-><init>(Ly4/d$f;Ly4/d$d;Ly4/d$c;Ly4/d$a;Ly4/d$e;Li5/d;LC4/e;ZZZLD4/p;)V

    .line 56
    .line 57
    .line 58
    return-object v12

    .line 59
    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 60
    .line 61
    const-string v1, "Adapter is not configured"

    .line 62
    .line 63
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    throw v0
.end method
