package com.oplus.file.extender;

public class OplusFileExtender {
    public OplusFileExtender(int fd) {}
    public OplusFileExtender(String path) {}

    public void close() {}
    public byte[] getExtensionDataByteArray(String key) { return null; }
    public String getExtensionDataString(String key) { return null; }
    public String getTag() { return null; }
    public void setExtensionData(String key, String value) {}
    public void setExtensionData(String key, byte[] value) {}
    public void setTag(String tag) {}
}
