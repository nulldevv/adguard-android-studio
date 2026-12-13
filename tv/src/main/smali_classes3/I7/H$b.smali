.class public final LI7/H$b;
.super Ljava/lang/Object;
.source "KotlinTypeFactory.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LI7/H;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation


# instance fields
.field public final a:LI7/O;

.field public final b:LI7/h0;


# direct methods
.method public constructor <init>(LI7/O;LI7/h0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LI7/H$b;->a:LI7/O;

    .line 5
    .line 6
    iput-object p2, p0, LI7/H$b;->b:LI7/h0;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a()LI7/O;
    .locals 1

    .line 1
    iget-object v0, p0, LI7/H$b;->a:LI7/O;

    .line 2
    .line 3
    return-object v0
.end method

.method public final b()LI7/h0;
    .locals 1

    .line 1
    iget-object v0, p0, LI7/H$b;->b:LI7/h0;

    .line 2
    .line 3
    return-object v0
.end method
