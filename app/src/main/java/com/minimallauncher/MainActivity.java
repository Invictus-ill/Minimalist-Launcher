package com.minimallauncher;

import android.app.AlertDialog;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.Toast;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.*;

public class MainActivity extends AppCompatActivity implements AppAdapter.OnFolderClickListener {
    private RecyclerView recyclerView;
    private AppAdapter adapter;
    private List<AppItem> allApps;
    private List<AppItem> displayedApps;
    private List<AppItem> filteredApps;
    private FolderManager folderManager;
    private FloatingActionButton fabMain;
    private FloatingActionButton fabSearch;
    private FloatingActionButton fabCreateFolder;
    private FloatingActionButton fabHideIcons;
    private FloatingActionButton fabCamera;
    private View fabMenuOverlay;
    private LinearLayout searchBarContainer;
    private EditText searchEditText;
    private ImageButton btnCloseSearch;
    private String currentFolderId = null;
    private String currentSearchQuery = "";
    private boolean isSearchVisible = false;
    private boolean isFabMenuOpen = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        recyclerView = findViewById(R.id.recyclerView);
        fabMain = findViewById(R.id.fabMain);
        fabSearch = findViewById(R.id.fabSearch);
        fabCreateFolder = findViewById(R.id.fabCreateFolder);
        fabHideIcons = findViewById(R.id.fabHideIcons);
        fabCamera = findViewById(R.id.fabCamera);
        fabMenuOverlay = findViewById(R.id.fabMenuOverlay);
        searchBarContainer = findViewById(R.id.searchBarContainer);
        searchEditText = findViewById(R.id.searchEditText);
        btnCloseSearch = findViewById(R.id.btnCloseSearch);
        
        folderManager = new FolderManager(this);
        
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        
        loadApps();
        setupAdapter();
        setupSearchListeners();
        setupFabMenu();
        
        fabMain.setOnClickListener(v -> toggleFabMenu());
        fabSearch.setOnClickListener(v -> showSearchBar());
        fabCreateFolder.setOnClickListener(v -> {
            closeFabMenu();
            showCreateFolderDialog(null);
        });
        fabHideIcons.setOnClickListener(v -> {
            closeFabMenu();
            toggleIcons();
        });
        fabCamera.setOnClickListener(v -> handleCameraAction());
        fabMenuOverlay.setOnClickListener(v -> closeFabMenu());
        btnCloseSearch.setOnClickListener(v -> hideSearchBar());
    }

    private void loadApps() {
        allApps = new ArrayList<>();
        displayedApps = new ArrayList<>();
        filteredApps = new ArrayList<>();
        
        PackageManager pm = getPackageManager();
        Intent mainIntent = new Intent(Intent.ACTION_MAIN, null);
        mainIntent.addCategory(Intent.CATEGORY_LAUNCHER);
        
        List<ResolveInfo> apps = pm.queryIntentActivities(mainIntent, 0);
        
        for (ResolveInfo app : apps) {
            String packageName = app.activityInfo.packageName;
            
            if (!packageName.equals(getPackageName())) {
                try {
                    ApplicationInfo appInfo = pm.getApplicationInfo(packageName, 0);
                    String appName = pm.getApplicationLabel(appInfo).toString();
                    
                    AppItem appItem = new AppItem(
                        appName,
                        packageName,
                        pm.getApplicationIcon(appInfo)
                    );
                    
                    allApps.add(appItem);
                } catch (PackageManager.NameNotFoundException e) {
                    e.printStackTrace();
                }
            }
        }
        
        Collections.sort(allApps, (a, b) -> a.getName().compareToIgnoreCase(b.getName()));
        
        updateDisplayedApps();
    }

    private void updateDisplayedApps() {
        displayedApps.clear();
        
        if (currentFolderId == null) {
            Map<String, String> folders = folderManager.getAllFolders();
            for (Map.Entry<String, String> folder : folders.entrySet()) {
                displayedApps.add(new AppItem(folder.getValue(), folder.getKey()));
            }
            
            for (AppItem app : allApps) {
                if (folderManager.getAppFolder(app.getPackageName()) == null) {
                    displayedApps.add(app);
                }
            }
        } else {
            List<String> appsInFolder = folderManager.getAppsInFolder(currentFolderId);
            for (AppItem app : allApps) {
                if (appsInFolder.contains(app.getPackageName())) {
                    displayedApps.add(app);
                }
            }
        }
        
        applySearchFilter();
    }

    private void applySearchFilter() {
        filteredApps.clear();
        
        if (currentSearchQuery.isEmpty()) {
            filteredApps.addAll(displayedApps);
        } else {
            String query = currentSearchQuery.toLowerCase().trim();
            for (AppItem app : displayedApps) {
                if (app.getName().toLowerCase().contains(query)) {
                    filteredApps.add(app);
                }
            }
        }
        
        if (adapter != null) {
            adapter.updateApps(filteredApps);
        }
    }

    private void setupAdapter() {
        adapter = new AppAdapter(this, filteredApps, folderManager);
        adapter.setOnFolderClickListener(this);
        recyclerView.setAdapter(adapter);
    }

    private void setupSearchListeners() {
        searchEditText.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                currentSearchQuery = s.toString();
                applySearchFilter();
            }

            @Override
            public void afterTextChanged(Editable s) {}
        });
    }

    private void showSearchBar() {
        if (!isSearchVisible) {
            isSearchVisible = true;
            searchBarContainer.setVisibility(View.VISIBLE);
            searchBarContainer.startAnimation(AnimationUtils.loadAnimation(this, R.anim.slide_up_fade_in));
            
            // Hide main FAB and search FAB with animation
            fabMain.animate()
                .scaleX(0f)
                .scaleY(0f)
                .alpha(0f)
                .setDuration(200)
                .withEndAction(() -> fabMain.setVisibility(View.GONE))
                .start();
            
            fabSearch.animate()
                .scaleX(0f)
                .scaleY(0f)
                .alpha(0f)
                .setDuration(200)
                .withEndAction(() -> fabSearch.setVisibility(View.GONE))
                .start();
            
            // Focus on search and show keyboard
            searchEditText.requestFocus();
            searchEditText.postDelayed(() -> {
                android.view.inputmethod.InputMethodManager imm = 
                    (android.view.inputmethod.InputMethodManager) getSystemService(android.content.Context.INPUT_METHOD_SERVICE);
                imm.showSoftInput(searchEditText, android.view.inputmethod.InputMethodManager.SHOW_IMPLICIT);
            }, 300);
        }
    }

    private void hideSearchBar() {
        if (isSearchVisible) {
            isSearchVisible = false;
            
            // Hide keyboard
            android.view.inputmethod.InputMethodManager imm = 
                (android.view.inputmethod.InputMethodManager) getSystemService(android.content.Context.INPUT_METHOD_SERVICE);
            imm.hideSoftInputFromWindow(searchEditText.getWindowToken(), 0);
            
            // Clear search
            clearSearch();
            
            // Animate search bar out
            searchBarContainer.startAnimation(AnimationUtils.loadAnimation(this, R.anim.slide_down_fade_out));
            searchBarContainer.postDelayed(() -> searchBarContainer.setVisibility(View.GONE), 300);
            
            // Show main FAB and search FAB with animation
            fabMain.setVisibility(View.VISIBLE);
            fabMain.setScaleX(0f);
            fabMain.setScaleY(0f);
            fabMain.setAlpha(0f);
            fabMain.animate()
                .scaleX(1f)
                .scaleY(1f)
                .alpha(1f)
                .setDuration(300)
                .setStartDelay(200)
                .start();
            
            fabSearch.setVisibility(View.VISIBLE);
            fabSearch.setScaleX(0f);
            fabSearch.setScaleY(0f);
            fabSearch.setAlpha(0f);
            fabSearch.animate()
                .scaleX(1f)
                .scaleY(1f)
                .alpha(1f)
                .setDuration(300)
                .setStartDelay(200)
                .start();
        }
    }

    private void setupFabMenu() {
        // Initially hide secondary FABs in the menu (search is always visible)
        fabCreateFolder.setVisibility(View.GONE);
        fabHideIcons.setVisibility(View.GONE);
        fabMenuOverlay.setVisibility(View.GONE);
    }

    private void toggleFabMenu() {
        if (isFabMenuOpen) {
            closeFabMenu();
        } else {
            openFabMenu();
        }
    }

    private void openFabMenu() {
        isFabMenuOpen = true;
        
        // Show overlay
        fabMenuOverlay.setVisibility(View.VISIBLE);
        fabMenuOverlay.setAlpha(0f);
        fabMenuOverlay.animate().alpha(1f).setDuration(300).start();
        
        // Rotate main FAB
        fabMain.startAnimation(AnimationUtils.loadAnimation(this, R.anim.fab_rotate_open));
        
        // Show and animate secondary FABs with staggered delays
        showSecondaryFab(fabCreateFolder, 0);
        showSecondaryFab(fabHideIcons, 50);
    }

    private void closeFabMenu() {
        if (!isFabMenuOpen) return;
        
        isFabMenuOpen = false;
        
        // Hide overlay
        fabMenuOverlay.animate().alpha(0f).setDuration(300)
            .withEndAction(() -> fabMenuOverlay.setVisibility(View.GONE)).start();
        
        // Rotate main FAB back
        fabMain.startAnimation(AnimationUtils.loadAnimation(this, R.anim.fab_rotate_close));
        
        // Hide secondary FABs with staggered delays
        hideSecondaryFab(fabHideIcons, 0);
        hideSecondaryFab(fabCreateFolder, 50);
    }

    private void showSecondaryFab(FloatingActionButton fab, int delay) {
        fab.setVisibility(View.VISIBLE);
        fab.setScaleX(0f);
        fab.setScaleY(0f);
        fab.setAlpha(0f);
        
        fab.animate()
            .scaleX(1f)
            .scaleY(1f)
            .alpha(1f)
            .setDuration(300)
            .setStartDelay(delay)
            .setInterpolator(AnimationUtils.loadInterpolator(this, android.R.anim.overshoot_interpolator))
            .start();
    }

    private void hideSecondaryFab(FloatingActionButton fab, int delay) {
        fab.animate()
            .scaleX(0f)
            .scaleY(0f)
            .alpha(0f)
            .setDuration(150)
            .setStartDelay(delay)
            .withEndAction(() -> fab.setVisibility(View.GONE))
            .start();
    }

    private void toggleIcons() {
        boolean currentlyShowing = adapter.isShowingIcons();
        adapter.setShowIcons(!currentlyShowing);
        
        // Update FAB icon to reflect current state
        if (currentlyShowing) {
            fabHideIcons.setImageResource(android.R.drawable.ic_menu_view);
        } else {
            fabHideIcons.setImageResource(android.R.drawable.ic_menu_gallery);
        }
    }

    private void handleCameraAction() {
        // TODO: Make this customizable like Apple's Action Button
        // Future options could include:
        // - Camera (default)
        // - Flashlight
        // - Voice Recorder
        // - Notes
        // - Silent Mode toggle
        // - Custom app shortcuts
        // - System actions (WiFi, Bluetooth, etc.)
        
        // For now, launch the default camera app
        try {
            Intent cameraIntent = new Intent(android.provider.MediaStore.ACTION_IMAGE_CAPTURE);
            if (cameraIntent.resolveActivity(getPackageManager()) != null) {
                startActivity(cameraIntent);
            } else {
                // Fallback: try to open camera app directly
                Intent launchIntent = getPackageManager().getLaunchIntentForPackage("com.android.camera");
                if (launchIntent != null) {
                    startActivity(launchIntent);
                } else {
                    Toast.makeText(this, "Camera not available", Toast.LENGTH_SHORT).show();
                }
            }
        } catch (Exception e) {
            Toast.makeText(this, "Unable to open camera", Toast.LENGTH_SHORT).show();
        }
    }

    private void showCreateFolderDialog(String packageNameToAdd) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        View view = LayoutInflater.from(this).inflate(R.layout.dialog_create_folder, null);
        EditText editFolderName = view.findViewById(R.id.editFolderName);
        
        builder.setView(view);
        builder.setPositiveButton(getString(R.string.ok), (dialog, which) -> {
            String folderName = editFolderName.getText().toString().trim();
            if (!folderName.isEmpty()) {
                String folderId = UUID.randomUUID().toString();
                folderManager.createFolder(folderId, folderName);
                
                if (packageNameToAdd != null) {
                    folderManager.addAppToFolder(packageNameToAdd, folderId);
                }
                
                updateDisplayedApps();
                Toast.makeText(this, "Folder created: " + folderName, Toast.LENGTH_SHORT).show();
            }
        });
        builder.setNegativeButton(getString(R.string.cancel), null);
        builder.show();
    }

    @Override
    public void onFolderClick(String folderId, String folderName) {
        currentFolderId = folderId;
        setTitle(folderName);
        closeFabMenu();
        hideSearchBar();
        updateDisplayedApps();
    }

    @Override
    public void onCreateFolderForApp(String packageName) {
        showCreateFolderDialog(packageName);
    }

    @Override
    public void onBackPressed() {
        if (isSearchVisible) {
            hideSearchBar();
        } else if (isFabMenuOpen) {
            closeFabMenu();
        } else if (currentFolderId != null) {
            currentFolderId = null;
            setTitle(getString(R.string.app_name));
            updateDisplayedApps();
        } else {
            super.onBackPressed();
        }
    }

    private void clearSearch() {
        currentSearchQuery = "";
        searchEditText.setText("");
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadApps();
    }
}