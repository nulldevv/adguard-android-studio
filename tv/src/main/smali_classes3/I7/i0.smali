.class public abstract LI7/i0;
.super LI7/o0;
.source "TypeSubstitution.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LI7/i0$a;
    }
.end annotation


# static fields
.field public static final c:LI7/i0$a;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LI7/i0$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, LI7/i0$a;-><init>(Lkotlin/jvm/internal/h;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, LI7/i0;->c:LI7/i0$a;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, LI7/o0;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final i(LI7/h0;Ljava/util/List;)LI7/o0;
    .locals 1
    .annotation runtime LA6/b;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LI7/h0;",
            "Ljava/util/List<",
            "+",
            "LI7/l0;",
            ">;)",
            "LI7/o0;"
        }
    .end annotation

    .line 1
    sget-object v0, LI7/i0;->c:LI7/i0$a;

    .line 2
    .line 3
    invoke-virtual {v0, p0, p1}, LI7/i0$a;->b(LI7/h0;Ljava/util/List;)LI7/o0;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public static final j(Ljava/util/Map;)LI7/i0;
    .locals 1
    .annotation runtime LA6/b;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "LI7/h0;",
            "+",
            "LI7/l0;",
            ">;)",
            "LI7/i0;"
        }
    .end annotation

    .line 1
    sget-object v0, LI7/i0;->c:LI7/i0$a;

    .line 2
    .line 3
    invoke-virtual {v0, p0}, LI7/i0$a;->c(Ljava/util/Map;)LI7/i0;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method


# virtual methods
.method public e(LI7/G;)LI7/l0;
    .locals 1

    .line 1
    const-string v0, "key"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, LI7/G;->J0()LI7/h0;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    invoke-virtual {p0, p1}, LI7/i0;->k(LI7/h0;)LI7/l0;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    return-object p1
.end method

.method public abstract k(LI7/h0;)LI7/l0;
.end method
