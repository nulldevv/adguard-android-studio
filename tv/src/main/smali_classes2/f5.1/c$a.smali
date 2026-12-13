.class public Lf5/c$a;
.super Lf5/c;
.source "KeySerializer.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lf5/c;->a(Lf5/c$b;Ljava/lang/Class;Ljava/lang/Class;)Lf5/c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lf5/c<",
        "TKeyT;TSerializationT;>;"
    }
.end annotation


# instance fields
.field public final synthetic c:Lf5/c$b;


# direct methods
.method public constructor <init>(Ljava/lang/Class;Ljava/lang/Class;Lf5/c$b;)V
    .locals 0

    .line 1
    iput-object p3, p0, Lf5/c$a;->c:Lf5/c$b;

    .line 2
    .line 3
    const/4 p3, 0x0

    .line 4
    invoke-direct {p0, p1, p2, p3}, Lf5/c;-><init>(Ljava/lang/Class;Ljava/lang/Class;Lf5/c$a;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method
