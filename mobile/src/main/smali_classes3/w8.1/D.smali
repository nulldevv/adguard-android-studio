.class public final Lw8/D;
.super Ljava/lang/Object;
.source "suspendFunctionTypeUtil.kt"


# static fields
.field public static final a:Li8/c;

.field public static final b:Li8/a;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, Li8/c;

    .line 2
    .line 3
    const-string v1, "kotlin.suspend"

    .line 4
    .line 5
    invoke-direct {v0, v1}, Li8/c;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    sput-object v0, Lw8/D;->a:Li8/c;

    .line 9
    .line 10
    new-instance v0, Li8/a;

    .line 11
    .line 12
    sget-object v1, LG7/k;->y:Li8/c;

    .line 13
    .line 14
    const-string v2, "suspend"

    .line 15
    .line 16
    invoke-static {v2}, Li8/f;->j(Ljava/lang/String;)Li8/f;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    const-string v3, "identifier(...)"

    .line 21
    .line 22
    invoke-static {v2, v3}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    invoke-direct {v0, v1, v2}, Li8/a;-><init>(Li8/c;Li8/f;)V

    .line 26
    .line 27
    .line 28
    sput-object v0, Lw8/D;->b:Li8/a;

    .line 29
    .line 30
    return-void
.end method
