.class public final Ll3/d;
.super Ljava/lang/Object;
.source "KitHttpClient.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0000\u00a2\u0006\u0004\u0008\u0003\u0010\u0004\u00a8\u0006\u0005"
    }
    d2 = {
        "LQ3/i;",
        "executor",
        "LQ3/a;",
        "a",
        "(LQ3/i;)LQ3/a;",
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
.method public static final a(LQ3/i;)LQ3/a;
    .locals 3

    .line 1
    const-string v0, "executor"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, LC3/q;->a:LC3/q;

    .line 7
    .line 8
    const-class v1, LR3/a;

    .line 9
    .line 10
    invoke-static {v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    invoke-virtual {v0, v1}, LC3/q;->b(Lkotlin/reflect/KClass;)LC3/n;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    new-instance v1, LR3/a;

    .line 19
    .line 20
    new-instance v2, Ll3/d$a;

    .line 21
    .line 22
    invoke-direct {v2, v0}, Ll3/d$a;-><init>(LC3/n;)V

    .line 23
    .line 24
    .line 25
    invoke-direct {v1, p0, v2}, LR3/a;-><init>(LQ3/i;Lkotlin/jvm/functions/Function1;)V

    .line 26
    .line 27
    .line 28
    return-object v1
.end method
