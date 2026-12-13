.class public final LI7/j;
.super Ljava/lang/Object;
.source "JvmBuiltInsCustomizer.kt"


# static fields
.field public static final a:Li8/f;

.field public static final b:Li8/f;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    const-string v0, "getFirst"

    .line 2
    .line 3
    invoke-static {v0}, Li8/f;->j(Ljava/lang/String;)Li8/f;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-string v1, "identifier(...)"

    .line 8
    .line 9
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    sput-object v0, LI7/j;->a:Li8/f;

    .line 13
    .line 14
    const-string v0, "getLast"

    .line 15
    .line 16
    invoke-static {v0}, Li8/f;->j(Ljava/lang/String;)Li8/f;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    sput-object v0, LI7/j;->b:Li8/f;

    .line 24
    .line 25
    return-void
.end method

.method public static final synthetic a()Li8/f;
    .locals 1

    .line 1
    sget-object v0, LI7/j;->a:Li8/f;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic b()Li8/f;
    .locals 1

    .line 1
    sget-object v0, LI7/j;->b:Li8/f;

    .line 2
    .line 3
    return-object v0
.end method
