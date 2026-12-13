.class public final Lg1/a$b;
.super Lkotlin/jvm/internal/r;
.source "CurrentProtectionSessionStrategy.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lg1/a;->j()V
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
.field public final synthetic e:Lg1/a;


# direct methods
.method public constructor <init>(Lg1/a;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lg1/a$b;->e:Lg1/a;

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lg1/a$b;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 11

    .line 2
    iget-object v0, p0, Lg1/a$b;->e:Lg1/a;

    invoke-static {v0}, Lg1/a;->e(Lg1/a;)Lm3/e;

    move-result-object v0

    new-instance v10, Lg1/a$a;

    iget-object v1, p0, Lg1/a$b;->e:Lg1/a;

    invoke-virtual {v1}, Lg1/a;->f()J

    move-result-wide v2

    iget-object v1, p0, Lg1/a$b;->e:Lg1/a;

    invoke-virtual {v1}, Lg1/a;->h()J

    move-result-wide v4

    iget-object v1, p0, Lg1/a$b;->e:Lg1/a;

    invoke-virtual {v1}, Lg1/a;->g()J

    move-result-wide v6

    iget-object v1, p0, Lg1/a$b;->e:Lg1/a;

    invoke-virtual {v1}, Lg1/a;->i()J

    move-result-wide v8

    move-object v1, v10

    invoke-direct/range {v1 .. v9}, Lg1/a$a;-><init>(JJJJ)V

    .line 3
    const-class v1, Lg1/a$a;

    invoke-static {v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    move-result-object v1

    invoke-interface {v0, v1, v10}, Lm3/e;->a(Ljava/lang/Object;Ljava/lang/Object;)V

    return-void
.end method
