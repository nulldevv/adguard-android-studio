.class public final La8/a$a;
.super Ljava/lang/Object;
.source "AbstractSignatureParts.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = La8/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# instance fields
.field public final a:LE8/i;

.field public final b:LS7/y;

.field public final c:LE8/n;


# direct methods
.method public constructor <init>(LE8/i;LS7/y;LE8/n;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, La8/a$a;->a:LE8/i;

    .line 5
    .line 6
    iput-object p2, p0, La8/a$a;->b:LS7/y;

    .line 7
    .line 8
    iput-object p3, p0, La8/a$a;->c:LE8/n;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final a()LS7/y;
    .locals 1

    .line 1
    iget-object v0, p0, La8/a$a;->b:LS7/y;

    .line 2
    .line 3
    return-object v0
.end method

.method public final b()LE8/i;
    .locals 1

    .line 1
    iget-object v0, p0, La8/a$a;->a:LE8/i;

    .line 2
    .line 3
    return-object v0
.end method

.method public final c()LE8/n;
    .locals 1

    .line 1
    iget-object v0, p0, La8/a$a;->c:LE8/n;

    .line 2
    .line 3
    return-object v0
.end method
