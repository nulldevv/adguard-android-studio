.class public final LO2/d$a;
.super Ljava/lang/Object;
.source "WorkManagerConfigurationProvider.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LO2/d;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008\u0086\u0003\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003R\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0005\u0010\u0006\u00a8\u0006\u0008"
    }
    d2 = {
        "LO2/d$a;",
        "",
        "<init>",
        "()V",
        "LF2/a;",
        "b",
        "LF2/a;",
        "LOG",
        "common_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# static fields
.field public static final synthetic a:LO2/d$a;

.field public static final b:LF2/a;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, LO2/d$a;

    .line 2
    .line 3
    invoke-direct {v0}, LO2/d$a;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LO2/d$a;->a:LO2/d$a;

    .line 7
    .line 8
    new-instance v0, LF2/a;

    .line 9
    .line 10
    sget-object v1, LF2/q;->a:LF2/q;

    .line 11
    .line 12
    const-class v2, LO2/d;

    .line 13
    .line 14
    invoke-static {v2}, Lkotlin/jvm/internal/G;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 15
    .line 16
    .line 17
    move-result-object v2

    .line 18
    invoke-virtual {v1, v2}, LF2/q;->b(Lkotlin/reflect/KClass;)LF2/n;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    invoke-direct {v0, v1}, LF2/a;-><init>(LF2/n;)V

    .line 23
    .line 24
    .line 25
    sput-object v0, LO2/d$a;->b:LF2/a;

    .line 26
    .line 27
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

.method public static final synthetic a()LF2/a;
    .locals 1

    .line 1
    sget-object v0, LO2/d$a;->b:LF2/a;

    .line 2
    .line 3
    return-object v0
.end method
