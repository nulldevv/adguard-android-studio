.class public final LX3/b$a;
.super Lkotlin/jvm/internal/r;
.source "AbstractSnackBuilder.kt"

# interfaces
.implements LB6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LX3/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "LB6/a<",
        "LF2/a;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\t\u001a\u00020\u0008\"\u001c\u0008\u0000\u0010\u0001 \u0001*\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u0000\"\u0010\u0008\u0001\u0010\u0005*\u00020\u0002*\u00020\u0003*\u00020\u0004\"\u0008\u0008\u0002\u0010\u0007*\u00020\u0006H\n\u00a2\u0006\u0004\u0008\t\u0010\n"
    }
    d2 = {
        "LX3/b;",
        "B",
        "Landroid/view/View;",
        "Lj4/c;",
        "Lj4/d;",
        "V",
        "LY3/b;",
        "S",
        "LF2/a;",
        "a",
        "()LF2/a;"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# static fields
.field public static final e:LX3/b$a;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LX3/b$a;

    .line 2
    .line 3
    invoke-direct {v0}, LX3/b$a;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LX3/b$a;->e:LX3/b$a;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, v0}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 3
    .line 4
    .line 5
    return-void
.end method


# virtual methods
.method public final a()LF2/a;
    .locals 3

    .line 1
    new-instance v0, LF2/a;

    .line 2
    .line 3
    sget-object v1, LF2/q;->a:LF2/q;

    .line 4
    .line 5
    const-class v2, LX3/b;

    .line 6
    .line 7
    invoke-static {v2}, Lkotlin/jvm/internal/G;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    invoke-virtual {v1, v2}, LF2/q;->b(Lkotlin/reflect/KClass;)LF2/n;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-direct {v0, v1}, LF2/a;-><init>(LF2/n;)V

    .line 16
    .line 17
    .line 18
    return-object v0
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, LX3/b$a;->a()LF2/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
