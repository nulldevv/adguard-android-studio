.class public Lh6/c;
.super Ljava/lang/Object;
.source "DeterministicAeadWrapper.java"

# interfaces
.implements Lb6/w;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lh6/c$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lb6/w<",
        "Lb6/e;",
        "Lb6/e;",
        ">;"
    }
.end annotation


# static fields
.field public static final a:Ljava/util/logging/Logger;

.field public static final b:Lh6/c;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, Lh6/c;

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
    sput-object v0, Lh6/c;->a:Ljava/util/logging/Logger;

    .line 12
    .line 13
    new-instance v0, Lh6/c;

    .line 14
    .line 15
    invoke-direct {v0}, Lh6/c;-><init>()V

    .line 16
    .line 17
    .line 18
    sput-object v0, Lh6/c;->b:Lh6/c;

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
    sget-object v0, Lh6/c;->a:Ljava/util/logging/Logger;

    .line 2
    .line 3
    return-object v0
.end method

.method public static e()V
    .locals 1

    .line 1
    sget-object v0, Lh6/c;->b:Lh6/c;

    .line 2
    .line 3
    invoke-static {v0}, Lb6/x;->n(Lb6/w;)V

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
            "Lb6/e;",
            ">;"
        }
    .end annotation

    .line 1
    const-class v0, Lb6/e;

    .line 2
    .line 3
    return-object v0
.end method

.method public bridge synthetic b(Lb6/v;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lh6/c;->f(Lb6/v;)Lb6/e;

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
            "Lb6/e;",
            ">;"
        }
    .end annotation

    .line 1
    const-class v0, Lb6/e;

    .line 2
    .line 3
    return-object v0
.end method

.method public f(Lb6/v;)Lb6/e;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lb6/v<",
            "Lb6/e;",
            ">;)",
            "Lb6/e;"
        }
    .end annotation

    .line 1
    new-instance v0, Lh6/c$a;

    .line 2
    .line 3
    invoke-direct {v0, p1}, Lh6/c$a;-><init>(Lb6/v;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method
