.class public final Lc8/J$c;
.super Lkotlin/jvm/internal/r;
.source "ThreadContext.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lc8/J;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function2<",
        "Lc8/P;",
        "Lr6/g$b;",
        "Lc8/P;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n\u00a2\u0006\u0004\u0008\u0004\u0010\u0005"
    }
    d2 = {
        "Lc8/P;",
        "state",
        "Lr6/g$b;",
        "element",
        "a",
        "(Lc8/P;Lr6/g$b;)Lc8/P;"
    }
    k = 0x3
    mv = {
        0x1,
        0x8,
        0x0
    }
.end annotation


# static fields
.field public static final e:Lc8/J$c;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lc8/J$c;

    .line 2
    .line 3
    invoke-direct {v0}, Lc8/J$c;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lc8/J$c;->e:Lc8/J$c;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    const/4 v0, 0x2

    .line 2
    invoke-direct {p0, v0}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 3
    .line 4
    .line 5
    return-void
.end method


# virtual methods
.method public final a(Lc8/P;Lr6/g$b;)Lc8/P;
    .locals 1

    .line 1
    instance-of v0, p2, LX7/G0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p2, LX7/G0;

    .line 6
    .line 7
    iget-object v0, p1, Lc8/P;->a:Lr6/g;

    .line 8
    .line 9
    invoke-interface {p2, v0}, LX7/G0;->S(Lr6/g;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {p1, p2, v0}, Lc8/P;->a(LX7/G0;Ljava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    :cond_0
    return-object p1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lc8/P;

    .line 2
    .line 3
    check-cast p2, Lr6/g$b;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, Lc8/J$c;->a(Lc8/P;Lr6/g$b;)Lc8/P;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method
