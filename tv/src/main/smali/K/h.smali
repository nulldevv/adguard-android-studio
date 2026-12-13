.class public final LK/h;
.super Ljava/lang/Object;
.source "TimelinePointIdentificationAssistantImpl.kt"

# interfaces
.implements LK/g;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LK/h$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\t\u0018\u0000 \u000c2\u00020\u0001:\u0001\u0008B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0008\u0010\tR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\n\u0010\u000b\u00a8\u0006\r"
    }
    d2 = {
        "LK/h;",
        "LK/g;",
        "Lu3/b;",
        "zipperFactory",
        "La3/c;",
        "jsonSerializer",
        "<init>",
        "(Lu3/b;La3/c;)V",
        "a",
        "Lu3/b;",
        "b",
        "La3/c;",
        "c",
        "base_tvRelease"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# static fields
.field public static final c:LK/h$a;

.field public static final d:LF2/n;


# instance fields
.field public final a:Lu3/b;

.field public final b:La3/c;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LK/h$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, LK/h$a;-><init>(Lkotlin/jvm/internal/h;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, LK/h;->c:LK/h$a;

    .line 8
    .line 9
    sget-object v0, LF2/q;->a:LF2/q;

    .line 10
    .line 11
    const-class v1, LK/h;

    .line 12
    .line 13
    invoke-static {v1}, Lkotlin/jvm/internal/G;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {v0, v1}, LF2/q;->b(Lkotlin/reflect/KClass;)LF2/n;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    sput-object v0, LK/h;->d:LF2/n;

    .line 22
    .line 23
    return-void
.end method

.method public constructor <init>(Lu3/b;La3/c;)V
    .locals 1

    .line 1
    const-string/jumbo v0, "zipperFactory"

    .line 2
    .line 3
    .line 4
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    const-string v0, "jsonSerializer"

    .line 8
    .line 9
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 13
    .line 14
    .line 15
    iput-object p1, p0, LK/h;->a:Lu3/b;

    .line 16
    .line 17
    iput-object p2, p0, LK/h;->b:La3/c;

    .line 18
    .line 19
    return-void
.end method
