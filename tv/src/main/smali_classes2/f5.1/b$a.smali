.class public Lf5/b$a;
.super Lf5/b;
.source "KeyParser.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lf5/b;->a(Lf5/b$b;Ln5/a;Ljava/lang/Class;)Lf5/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lf5/b<",
        "TSerializationT;>;"
    }
.end annotation


# instance fields
.field public final synthetic c:Lf5/b$b;


# direct methods
.method public constructor <init>(Ln5/a;Ljava/lang/Class;Lf5/b$b;)V
    .locals 0

    .line 1
    iput-object p3, p0, Lf5/b$a;->c:Lf5/b$b;

    .line 2
    .line 3
    const/4 p3, 0x0

    .line 4
    invoke-direct {p0, p1, p2, p3}, Lf5/b;-><init>(Ln5/a;Ljava/lang/Class;Lf5/b$a;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public d(Lf5/q;LX4/y;)LX4/g;
    .locals 1
    .param p2    # LX4/y;
        .annotation runtime Ljavax/annotation/Nullable;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TSerializationT;",
            "LX4/y;",
            ")",
            "LX4/g;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lf5/b$a;->c:Lf5/b$b;

    .line 2
    .line 3
    invoke-interface {v0, p1, p2}, Lf5/b$b;->a(Lf5/q;LX4/y;)LX4/g;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method
