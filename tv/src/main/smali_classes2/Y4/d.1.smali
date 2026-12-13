.class public LY4/d;
.super Ljava/lang/Object;
.source "AeadWrapper.java"

# interfaces
.implements LX4/w;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LY4/d$b;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "LX4/w<",
        "LX4/a;",
        "LX4/a;",
        ">;"
    }
.end annotation


# static fields
.field public static final a:Ljava/util/logging/Logger;

.field public static final b:LY4/d;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, LY4/d;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-static {v0}, Ljava/util/logging/Logger;->getLogger(Ljava/lang/String;)Ljava/util/logging/Logger;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    sput-object v0, LY4/d;->a:Ljava/util/logging/Logger;

    .line 12
    .line 13
    new-instance v0, LY4/d;

    .line 14
    .line 15
    invoke-direct {v0}, LY4/d;-><init>()V

    .line 16
    .line 17
    .line 18
    sput-object v0, LY4/d;->b:LY4/d;

    .line 19
    .line 20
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

.method public static synthetic d()Ljava/util/logging/Logger;
    .locals 1

    .line 1
    sget-object v0, LY4/d;->a:Ljava/util/logging/Logger;

    .line 2
    .line 3
    return-object v0
.end method

.method public static e()V
    .locals 1

    .line 1
    sget-object v0, LY4/d;->b:LY4/d;

    .line 2
    .line 3
    invoke-static {v0}, LX4/x;->n(LX4/w;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public a()Ljava/lang/Class;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/lang/Class<",
            "LX4/a;",
            ">;"
        }
    .end annotation

    .line 1
    const-class v0, LX4/a;

    .line 2
    .line 3
    return-object v0
.end method

.method public bridge synthetic b(LX4/v;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LY4/d;->f(LX4/v;)LX4/a;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public c()Ljava/lang/Class;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/lang/Class<",
            "LX4/a;",
            ">;"
        }
    .end annotation

    .line 1
    const-class v0, LX4/a;

    .line 2
    .line 3
    return-object v0
.end method

.method public f(LX4/v;)LX4/a;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LX4/v<",
            "LX4/a;",
            ">;)",
            "LX4/a;"
        }
    .end annotation

    .line 1
    new-instance v0, LY4/d$b;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p1, v1}, LY4/d$b;-><init>(LX4/v;LY4/d$a;)V

    .line 5
    .line 6
    .line 7
    return-object v0
.end method
