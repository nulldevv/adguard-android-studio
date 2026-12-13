.class public final Lk0/c$d;
.super Lkotlin/jvm/internal/r;
.source "TimelineTerminal_N85.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lk0/c;-><init>(Landroid/content/Context;Ll4/c;Lr4/b;LX3/c;Lm3/N;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lt7/a<",
        "LX3/a<",
        "Ljava/util/Map<",
        "Ljava/lang/String;",
        "+",
        "LG1/n;",
        ">;>;>;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0004\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00010\u0000H\n\u00a2\u0006\u0004\u0008\u0004\u0010\u0005"
    }
    d2 = {
        "LX3/a;",
        "",
        "",
        "LG1/n;",
        "a",
        "()LX3/a;"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# static fields
.field public static final e:Lk0/c$d;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lk0/c$d;

    .line 2
    .line 3
    invoke-direct {v0}, Lk0/c$d;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lk0/c$d;->e:Lk0/c$d;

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
.method public final a()LX3/a;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LX3/a<",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "LG1/n;",
            ">;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Lb4/b;

    .line 2
    .line 3
    sget-object v1, Lk0/c$d$a;->e:Lk0/c$d$a;

    .line 4
    .line 5
    invoke-direct {v0, v1}, Lb4/b;-><init>(Lt7/a;)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lk0/c$d;->a()LX3/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
