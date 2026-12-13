.class public Lp6/g;
.super Ljava/lang/Object;
.source "StreamingAeadWrapper.java"

# interfaces
.implements Lb6/w;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lb6/w<",
        "Lb6/z;",
        "Lb6/z;",
        ">;"
    }
.end annotation


# static fields
.field public static final a:Lp6/g;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lp6/g;

    .line 2
    .line 3
    invoke-direct {v0}, Lp6/g;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lp6/g;->a:Lp6/g;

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

.method public static d()V
    .locals 1

    .line 1
    sget-object v0, Lp6/g;->a:Lp6/g;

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
            "Lb6/z;",
            ">;"
        }
    .end annotation

    .line 1
    const-class v0, Lb6/z;

    .line 2
    .line 3
    return-object v0
.end method

.method public bridge synthetic b(Lb6/v;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lp6/g;->e(Lb6/v;)Lb6/z;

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
            "Lb6/z;",
            ">;"
        }
    .end annotation

    .line 1
    const-class v0, Lb6/z;

    .line 2
    .line 3
    return-object v0
.end method

.method public e(Lb6/v;)Lb6/z;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lb6/v<",
            "Lb6/z;",
            ">;)",
            "Lb6/z;"
        }
    .end annotation

    .line 1
    new-instance v0, Lp6/e;

    .line 2
    .line 3
    invoke-direct {v0, p1}, Lp6/e;-><init>(Lb6/v;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method
