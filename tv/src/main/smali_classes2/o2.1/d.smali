.class public final Lo2/d;
.super Ljava/lang/Object;
.source "KitHttpClient.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0000\u00a2\u0006\u0004\u0008\u0003\u0010\u0004\u00a8\u0006\u0005"
    }
    d2 = {
        "LT2/i;",
        "executor",
        "LT2/a;",
        "a",
        "(LT2/i;)LT2/a;",
        "common_release"
    }
    k = 0x2
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# direct methods
.method public static final a(LT2/i;)LT2/a;
    .locals 3

    .line 1
    const-string v0, "executor"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, LF2/q;->a:LF2/q;

    .line 7
    .line 8
    const-class v1, LU2/a;

    .line 9
    .line 10
    invoke-static {v1}, Lkotlin/jvm/internal/G;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    invoke-virtual {v0, v1}, LF2/q;->b(Lkotlin/reflect/KClass;)LF2/n;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    new-instance v1, LU2/a;

    .line 19
    .line 20
    new-instance v2, Lo2/d$a;

    .line 21
    .line 22
    invoke-direct {v2, v0}, Lo2/d$a;-><init>(LF2/n;)V

    .line 23
    .line 24
    .line 25
    invoke-direct {v1, p0, v2}, LU2/a;-><init>(LT2/i;Lkotlin/jvm/functions/Function1;)V

    .line 26
    .line 27
    .line 28
    return-object v1
.end method
