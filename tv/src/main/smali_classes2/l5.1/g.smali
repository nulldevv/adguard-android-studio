.class public Ll5/g;
.super Ljava/lang/Object;
.source "StreamingAeadWrapper.java"

# interfaces
.implements LX4/w;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "LX4/w<",
        "LX4/z;",
        "LX4/z;",
        ">;"
    }
.end annotation


# static fields
.field public static final a:Ll5/g;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Ll5/g;

    .line 2
    .line 3
    invoke-direct {v0}, Ll5/g;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Ll5/g;->a:Ll5/g;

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
    sget-object v0, Ll5/g;->a:Ll5/g;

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
            "LX4/z;",
            ">;"
        }
    .end annotation

    .line 1
    const-class v0, LX4/z;

    .line 2
    .line 3
    return-object v0
.end method

.method public bridge synthetic b(LX4/v;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Ll5/g;->e(LX4/v;)LX4/z;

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
            "LX4/z;",
            ">;"
        }
    .end annotation

    .line 1
    const-class v0, LX4/z;

    .line 2
    .line 3
    return-object v0
.end method

.method public e(LX4/v;)LX4/z;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LX4/v<",
            "LX4/z;",
            ">;)",
            "LX4/z;"
        }
    .end annotation

    .line 1
    new-instance v0, Ll5/e;

    .line 2
    .line 3
    invoke-direct {v0, p1}, Ll5/e;-><init>(LX4/v;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method
