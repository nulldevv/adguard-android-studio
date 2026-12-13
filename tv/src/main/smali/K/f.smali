.class public final LK/f;
.super Ljava/lang/Object;
.source "ImportAssistantImpl.kt"

# interfaces
.implements LK/e;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LK/f$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0011\u0018\u0000 \u001c2\u00020\u0001:\u0001\u0010B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0008\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\u000c\u00a2\u0006\u0004\u0008\u000e\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0010\u0010\u0011R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0012\u0010\u0013R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0014\u0010\u0015R\u0014\u0010\t\u001a\u00020\u00088\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0016\u0010\u0017R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0018\u0010\u0019R\u0014\u0010\r\u001a\u00020\u000c8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u001a\u0010\u001b\u00a8\u0006\u001d"
    }
    d2 = {
        "LK/f;",
        "LK/e;",
        "Lr3/d;",
        "preferencesInfoFactory",
        "LM/b;",
        "converter",
        "Lt1/U;",
        "storageFactory",
        "LB/a;",
        "filteringDataResolver",
        "Ld1/a;",
        "uiSettingsDataResolver",
        "La3/c;",
        "jsonSerializer",
        "<init>",
        "(Lr3/d;LM/b;Lt1/U;LB/a;Ld1/a;La3/c;)V",
        "a",
        "Lr3/d;",
        "b",
        "LM/b;",
        "c",
        "Lt1/U;",
        "d",
        "LB/a;",
        "e",
        "Ld1/a;",
        "f",
        "La3/c;",
        "g",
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
.field public static final g:LK/f$a;

.field public static final h:LF2/n;


# instance fields
.field public final a:Lr3/d;

.field public final b:LM/b;

.field public final c:Lt1/U;

.field public final d:LB/a;

.field public final e:Ld1/a;

.field public final f:La3/c;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LK/f$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, LK/f$a;-><init>(Lkotlin/jvm/internal/h;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, LK/f;->g:LK/f$a;

    .line 8
    .line 9
    sget-object v0, LF2/q;->a:LF2/q;

    .line 10
    .line 11
    const-class v1, LK/e;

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
    sput-object v0, LK/f;->h:LF2/n;

    .line 22
    .line 23
    return-void
.end method

.method public constructor <init>(Lr3/d;LM/b;Lt1/U;LB/a;Ld1/a;La3/c;)V
    .locals 1

    .line 1
    const-string v0, "preferencesInfoFactory"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "converter"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string/jumbo v0, "storageFactory"

    .line 12
    .line 13
    .line 14
    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    const-string v0, "filteringDataResolver"

    .line 18
    .line 19
    invoke-static {p4, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    const-string/jumbo v0, "uiSettingsDataResolver"

    .line 23
    .line 24
    .line 25
    invoke-static {p5, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    const-string v0, "jsonSerializer"

    .line 29
    .line 30
    invoke-static {p6, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 34
    .line 35
    .line 36
    iput-object p1, p0, LK/f;->a:Lr3/d;

    .line 37
    .line 38
    iput-object p2, p0, LK/f;->b:LM/b;

    .line 39
    .line 40
    iput-object p3, p0, LK/f;->c:Lt1/U;

    .line 41
    .line 42
    iput-object p4, p0, LK/f;->d:LB/a;

    .line 43
    .line 44
    iput-object p5, p0, LK/f;->e:Ld1/a;

    .line 45
    .line 46
    iput-object p6, p0, LK/f;->f:La3/c;

    .line 47
    .line 48
    return-void
.end method
