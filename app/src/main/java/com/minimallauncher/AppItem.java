package com.minimallauncher;

import android.graphics.drawable.Drawable;

public class AppItem {
    private String name;
    private String packageName;
    private Drawable icon;
    private boolean isFolder;
    private String folderId;

    public AppItem(String name, String packageName, Drawable icon) {
        this.name = name;
        this.packageName = packageName;
        this.icon = icon;
        this.isFolder = false;
        this.folderId = null;
    }

    public AppItem(String folderName, String folderId) {
        this.name = folderName;
        this.packageName = null;
        this.icon = null;
        this.isFolder = true;
        this.folderId = folderId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPackageName() {
        return packageName;
    }

    public void setPackageName(String packageName) {
        this.packageName = packageName;
    }

    public Drawable getIcon() {
        return icon;
    }

    public void setIcon(Drawable icon) {
        this.icon = icon;
    }

    public boolean isFolder() {
        return isFolder;
    }

    public void setFolder(boolean folder) {
        isFolder = folder;
    }

    public String getFolderId() {
        return folderId;
    }

    public void setFolderId(String folderId) {
        this.folderId = folderId;
    }
}