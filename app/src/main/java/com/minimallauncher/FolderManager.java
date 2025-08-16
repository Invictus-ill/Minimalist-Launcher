package com.minimallauncher;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.*;

public class FolderManager {
    private static final String PREFS_NAME = "launcher_folders";
    private static final String KEY_FOLDERS = "folders";
    private static final String KEY_APP_FOLDERS = "app_folders";
    
    private SharedPreferences prefs;
    private Map<String, String> folders;
    private Map<String, String> appFolders;

    public FolderManager(Context context) {
        prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        loadFolders();
        loadAppFolders();
    }

    private void loadFolders() {
        folders = new HashMap<>();
        String foldersData = prefs.getString(KEY_FOLDERS, "");
        if (!foldersData.isEmpty()) {
            String[] folderPairs = foldersData.split(";");
            for (String pair : folderPairs) {
                String[] parts = pair.split(":");
                if (parts.length == 2) {
                    folders.put(parts[0], parts[1]);
                }
            }
        }
    }

    private void loadAppFolders() {
        appFolders = new HashMap<>();
        String appFoldersData = prefs.getString(KEY_APP_FOLDERS, "");
        if (!appFoldersData.isEmpty()) {
            String[] appFolderPairs = appFoldersData.split(";");
            for (String pair : appFolderPairs) {
                String[] parts = pair.split(":");
                if (parts.length == 2) {
                    appFolders.put(parts[0], parts[1]);
                }
            }
        }
    }

    public void createFolder(String folderId, String folderName) {
        folders.put(folderId, folderName);
        saveFolders();
    }

    public void addAppToFolder(String packageName, String folderId) {
        appFolders.put(packageName, folderId);
        saveAppFolders();
    }

    public void removeAppFromFolder(String packageName) {
        appFolders.remove(packageName);
        saveAppFolders();
    }

    public String getAppFolder(String packageName) {
        return appFolders.get(packageName);
    }

    public Map<String, String> getAllFolders() {
        return new HashMap<>(folders);
    }

    public List<String> getAppsInFolder(String folderId) {
        List<String> apps = new ArrayList<>();
        for (Map.Entry<String, String> entry : appFolders.entrySet()) {
            if (entry.getValue().equals(folderId)) {
                apps.add(entry.getKey());
            }
        }
        return apps;
    }

    private void saveFolders() {
        StringBuilder sb = new StringBuilder();
        for (Map.Entry<String, String> entry : folders.entrySet()) {
            if (sb.length() > 0) sb.append(";");
            sb.append(entry.getKey()).append(":").append(entry.getValue());
        }
        prefs.edit().putString(KEY_FOLDERS, sb.toString()).apply();
    }

    private void saveAppFolders() {
        StringBuilder sb = new StringBuilder();
        for (Map.Entry<String, String> entry : appFolders.entrySet()) {
            if (sb.length() > 0) sb.append(";");
            sb.append(entry.getKey()).append(":").append(entry.getValue());
        }
        prefs.edit().putString(KEY_APP_FOLDERS, sb.toString()).apply();
    }
}