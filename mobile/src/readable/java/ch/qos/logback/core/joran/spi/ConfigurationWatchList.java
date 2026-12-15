package ch.qos.logback.core.joran.spi;

import ch.qos.logback.core.spi.ContextAwareBase;
import java.io.File;
import java.net.URL;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.List;

public class ConfigurationWatchList extends ContextAwareBase {
    List fileWatchList = new ArrayList();
    List lastModifiedList = new ArrayList();
    URL mainURL;

    private void addAsFileToWatch(URL uRL) {
        File file = this.convertToFile(uRL);
        if (file != null) {
            this.fileWatchList.add(file);
            this.lastModifiedList.add(file.lastModified());
        }
    }

    public void addToWatchList(URL uRL) {
        this.addAsFileToWatch(uRL);
    }

    public ConfigurationWatchList buildClone() {
        ConfigurationWatchList configurationWatchList = new ConfigurationWatchList();
        configurationWatchList.mainURL = this.mainURL;
        configurationWatchList.fileWatchList = new ArrayList(this.fileWatchList);
        configurationWatchList.lastModifiedList = new ArrayList(this.lastModifiedList);
        return configurationWatchList;
    }

    public boolean changeDetected() {
        int number = this.fileWatchList.size();

        for (int index = 0; index < number; index++) {
            if ((Long)this.lastModifiedList.get(index) != ((File)this.fileWatchList.get(index)).lastModified()) {
                return true;
            }
        }

        return false;
    }

    public void clear() {
        this.mainURL = null;
        this.lastModifiedList.clear();
        this.fileWatchList.clear();
    }

    public File convertToFile(URL uRL) {
        if ("file".equals(uRL.getProtocol())) {
            return new File(URLDecoder.decode(uRL.getFile()));
        } else {
            StringBuilder builder = new StringBuilder();
            builder.append("URL [");
            builder.append(uRL);
            builder.append("] is not of type file");
            this.addInfo(builder.toString());
            return null;
        }
    }

    public List getCopyOfFileWatchList() {
        return new ArrayList(this.fileWatchList);
    }

    public URL getMainURL() {
        return this.mainURL;
    }

    public void setMainURL(URL mainURL) {
        this.mainURL = mainURL;
        if (mainURL != null) {
            this.addAsFileToWatch(mainURL);
        }
    }
}
