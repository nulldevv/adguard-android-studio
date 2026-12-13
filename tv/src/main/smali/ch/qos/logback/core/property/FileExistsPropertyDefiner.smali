.class public Lch/qos/logback/core/property/FileExistsPropertyDefiner;
.super Lch/qos/logback/core/PropertyDefinerBase;


# instance fields
.field path:Ljava/lang/String;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lch/qos/logback/core/PropertyDefinerBase;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public getPath()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lch/qos/logback/core/property/FileExistsPropertyDefiner;->path:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getPropertyValue()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lch/qos/logback/core/property/FileExistsPropertyDefiner;->path:Ljava/lang/String;

    .line 2
    .line 3
    invoke-static {v0}, Lch/qos/logback/core/util/OptionHelper;->isEmpty(Ljava/lang/String;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    const-string v0, "The \"path\" property must be set."

    .line 10
    .line 11
    invoke-virtual {p0, v0}, Lch/qos/logback/core/spi/ContextAwareBase;->addError(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    const/4 v0, 0x0

    .line 15
    return-object v0

    .line 16
    :cond_0
    new-instance v0, Ljava/io/File;

    .line 17
    .line 18
    iget-object v1, p0, Lch/qos/logback/core/property/FileExistsPropertyDefiner;->path:Ljava/lang/String;

    .line 19
    .line 20
    invoke-direct {v0, v1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {v0}, Ljava/io/File;->exists()Z

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    invoke-static {v0}, Lch/qos/logback/core/PropertyDefinerBase;->booleanAsStr(Z)Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    return-object v0
.end method

.method public setPath(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lch/qos/logback/core/property/FileExistsPropertyDefiner;->path:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method
