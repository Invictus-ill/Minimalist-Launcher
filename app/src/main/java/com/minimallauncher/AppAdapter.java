package com.minimallauncher;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.PopupMenu;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class AppAdapter extends RecyclerView.Adapter<AppAdapter.AppViewHolder> {
    private List<AppItem> apps;
    private Context context;
    private FolderManager folderManager;
    private OnFolderClickListener folderClickListener;
    private boolean showIcons = true;

    public interface OnFolderClickListener {
        void onFolderClick(String folderId, String folderName);
        void onCreateFolderForApp(String packageName);
    }

    public AppAdapter(Context context, List<AppItem> apps, FolderManager folderManager) {
        this.context = context;
        this.apps = apps;
        this.folderManager = folderManager;
    }

    public void setOnFolderClickListener(OnFolderClickListener listener) {
        this.folderClickListener = listener;
    }

    @NonNull
    @Override
    public AppViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_app, parent, false);
        return new AppViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull AppViewHolder holder, int position) {
        AppItem app = apps.get(position);
        holder.appName.setText(app.getName());

        if (app.isFolder()) {
            if (showIcons) {
                holder.appIcon.setImageResource(android.R.drawable.ic_menu_sort_by_size);
                holder.appIcon.setVisibility(View.VISIBLE);
            } else {
                holder.appIcon.setVisibility(View.GONE);
            }
            holder.folderIndicator.setVisibility(View.VISIBLE);
            
            holder.itemView.setOnClickListener(v -> {
                if (folderClickListener != null) {
                    folderClickListener.onFolderClick(app.getFolderId(), app.getName());
                }
            });
        } else {
            if (showIcons) {
                holder.appIcon.setImageDrawable(app.getIcon());
                holder.appIcon.setVisibility(View.VISIBLE);
            } else {
                holder.appIcon.setVisibility(View.GONE);
            }
            holder.folderIndicator.setVisibility(View.GONE);
            
            holder.itemView.setOnClickListener(v -> launchApp(app.getPackageName()));
        }

        holder.itemView.setOnLongClickListener(v -> {
            if (!app.isFolder()) {
                showContextMenu(v, app);
            }
            return true;
        });
    }

    private void showContextMenu(View view, AppItem app) {
        PopupMenu popup = new PopupMenu(context, view);
        popup.getMenu().add(0, 1, 0, context.getString(R.string.open));
        popup.getMenu().add(0, 2, 0, context.getString(R.string.app_info));
        popup.getMenu().add(0, 3, 0, context.getString(R.string.uninstall));
        popup.getMenu().add(0, 4, 0, context.getString(R.string.add_to_folder));
        
        String currentFolder = folderManager.getAppFolder(app.getPackageName());
        if (currentFolder != null) {
            popup.getMenu().add(0, 5, 0, context.getString(R.string.remove_from_folder));
        }

        popup.setOnMenuItemClickListener(item -> {
            switch (item.getItemId()) {
                case 1:
                    launchApp(app.getPackageName());
                    return true;
                case 2:
                    showAppInfo(app.getPackageName());
                    return true;
                case 3:
                    uninstallApp(app.getPackageName());
                    return true;
                case 4:
                    if (folderClickListener != null) {
                        folderClickListener.onCreateFolderForApp(app.getPackageName());
                    }
                    return true;
                case 5:
                    folderManager.removeAppFromFolder(app.getPackageName());
                    notifyDataSetChanged();
                    return true;
            }
            return false;
        });
        popup.show();
    }

    private void launchApp(String packageName) {
        PackageManager pm = context.getPackageManager();
        Intent intent = pm.getLaunchIntentForPackage(packageName);
        if (intent != null) {
            context.startActivity(intent);
        }
    }

    private void showAppInfo(String packageName) {
        Intent intent = new Intent(android.provider.Settings.ACTION_APPLICATION_DETAILS_SETTINGS);
        intent.setData(Uri.parse("package:" + packageName));
        context.startActivity(intent);
    }

    private void uninstallApp(String packageName) {
        Intent intent = new Intent(Intent.ACTION_UNINSTALL_PACKAGE);
        intent.setData(Uri.parse("package:" + packageName));
        context.startActivity(intent);
    }

    @Override
    public int getItemCount() {
        return apps.size();
    }

    public void updateApps(List<AppItem> newApps) {
        this.apps = newApps;
        notifyDataSetChanged();
    }

    public void setShowIcons(boolean showIcons) {
        this.showIcons = showIcons;
        notifyDataSetChanged();
    }

    public boolean isShowingIcons() {
        return showIcons;
    }

    static class AppViewHolder extends RecyclerView.ViewHolder {
        ImageView appIcon;
        TextView appName;
        ImageView folderIndicator;

        AppViewHolder(@NonNull View itemView) {
            super(itemView);
            appIcon = itemView.findViewById(R.id.appIcon);
            appName = itemView.findViewById(R.id.appName);
            folderIndicator = itemView.findViewById(R.id.folderIndicator);
        }
    }
}