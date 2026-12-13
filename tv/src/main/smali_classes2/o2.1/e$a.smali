.class public final Lo2/e$a;
.super Lkotlin/jvm/internal/r;
.source "KitLogging.kt"

# interfaces
.implements LB6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lo2/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "LB6/a<",
        "LI6/f<",
        "+",
        "Lm6/E;",
        ">;>;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0003\u001a\u0016\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u00020\u0001\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0000H\n\u00a2\u0006\u0004\u0008\u0003\u0010\u0004"
    }
    d2 = {
        "Lkotlin/reflect/KFunction1;",
        "Lkotlin/Function0;",
        "Lm6/E;",
        "a",
        "()LI6/f;"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# static fields
.field public static final e:Lo2/e$a;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lo2/e$a;

    .line 2
    .line 3
    invoke-direct {v0}, Lo2/e$a;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lo2/e$a;->e:Lo2/e$a;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, v0}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 3
    .line 4
    .line 5
    return-void
.end method


# virtual methods
.method public final a()LI6/f;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LI6/f<",
            "Lm6/E;",
            ">;"
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    :try_start_0
    sget-object v1, Ly2/d;->a:Ly2/d;

    .line 3
    .line 4
    const-class v2, Lp2/M;

    .line 5
    .line 6
    invoke-static {v2}, Lkotlin/jvm/internal/G;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 7
    .line 8
    .line 9
    move-result-object v2

    .line 10
    invoke-virtual {v1, v2, v0}, Ly2/d;->f(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    check-cast v1, Lp2/M;
    :try_end_0
    .catch Ly2/f; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ly2/k; {:try_start_0 .. :try_end_0} :catch_0

    .line 15
    .line 16
    new-instance v0, Lo2/e$a$a;

    .line 17
    .line 18
    const-string v2, "async-logger"

    .line 19
    .line 20
    invoke-interface {v1, v2}, Lp2/M;->b(Ljava/lang/String;)Lp2/K;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    invoke-direct {v0, v1}, Lo2/e$a$a;-><init>(Ljava/lang/Object;)V

    .line 25
    .line 26
    .line 27
    :catch_0
    return-object v0
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lo2/e$a;->a()LI6/f;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
