.class public final LJ7/j;
.super Ljava/lang/Object;
.source "ConstUtil.kt"


# static fields
.field public static final a:LJ7/j;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LJ7/j;

    .line 2
    .line 3
    invoke-direct {v0}, LJ7/j;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LJ7/j;->a:LJ7/j;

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

.method public static final a(LA8/G;)Z
    .locals 1
    .annotation runtime Ls7/b;
    .end annotation

    .line 1
    const-string v0, "type"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p0}, LJ7/k;->a(LA8/G;)Z

    .line 7
    .line 8
    .line 9
    move-result p0

    .line 10
    return p0
.end method
