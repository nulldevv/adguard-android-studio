.class public Lj6/c$a;
.super Lj6/c;
.source "KeySerializer.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lj6/c;->a(Lj6/c$b;Ljava/lang/Class;Ljava/lang/Class;)Lj6/c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lj6/c<",
        "TKeyT;TSerializationT;>;"
    }
.end annotation


# instance fields
.field public final synthetic c:Lj6/c$b;


# direct methods
.method public constructor <init>(Ljava/lang/Class;Ljava/lang/Class;Lj6/c$b;)V
    .locals 0

    .line 1
    iput-object p3, p0, Lj6/c$a;->c:Lj6/c$b;

    .line 2
    .line 3
    const/4 p3, 0x0

    .line 4
    invoke-direct {p0, p1, p2, p3}, Lj6/c;-><init>(Ljava/lang/Class;Ljava/lang/Class;Lj6/c$a;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method
