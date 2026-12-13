.class public final Lm8/b;
.super Ljava/lang/Object;
.source "StdlibClassFinder.kt"

# interfaces
.implements Lm8/r;


# static fields
.field public static final a:Lm8/b;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lm8/b;

    .line 2
    .line 3
    invoke-direct {v0}, Lm8/b;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lm8/b;->a:Lm8/b;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public a(LJ7/H;)LJ7/e;
    .locals 1

    .line 1
    const-string v0, "moduleDescriptor"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Li8/i;->a:Li8/i;

    .line 7
    .line 8
    invoke-virtual {v0}, Li8/i;->i()Li8/b;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-static {p1, v0}, LJ7/x;->a(LJ7/H;Li8/b;)LJ7/e;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    return-object p1
.end method
