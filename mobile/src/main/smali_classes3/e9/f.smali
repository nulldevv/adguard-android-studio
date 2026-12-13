.class public Le9/f;
.super Le9/r;
.source "Emphasis.java"


# instance fields
.field public f:Ljava/lang/String;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Le9/r;-><init>()V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Le9/r;-><init>()V

    .line 3
    iput-object p1, p0, Le9/f;->f:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public a(Le9/y;)V
    .locals 0

    .line 1
    invoke-interface {p1, p0}, Le9/y;->C(Le9/f;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method
