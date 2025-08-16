# Minimal Launcher - Branching Strategy

## Overview
This repository uses a feature-branch strategy to experiment with different UI approaches for solving the floating button screen coverage issue.

## Branch Structure

### `main`
- **Purpose**: Stable baseline with current FAB implementation
- **Status**: ✅ Current implementation with floating action buttons
- **Features**: 
  - Expandable FAB menu (create folder, hide icons)
  - Dedicated search FAB with animated search bar
  - Camera/action button
  - Icon toggle functionality

### Feature Branches

#### `feature/quick-fix-padding`
- **Purpose**: Quick fix to ensure content visibility
- **Approach**: Add bottom padding to RecyclerView
- **Pros**: 5-minute fix, maintains current functionality
- **Cons**: Reduces visible app count when scrolled up

#### `feature/gesture-based-ui`
- **Purpose**: Replace FABs with gesture-based interactions
- **Approach**: 
  - Search: Pull down on app list (iOS-style)
  - Camera: Swipe from right edge  
  - Menu: Long press on background
  - Hide Icons: Double-tap title bar
- **Pros**: Maximum screen space, very minimal
- **Cons**: Learning curve, discoverability

#### `feature/auto-hide-bar`
- **Purpose**: Minimal bottom bar that auto-hides
- **Approach**: 
  - Thin bottom bar (24dp) with essential controls
  - Auto-hides after 2 seconds of inactivity
  - Reappears on interaction
- **Pros**: Familiar UI, space-efficient when hidden
- **Cons**: Animation complexity, still takes some space

#### `feature/hybrid-approach`
- **Purpose**: Best of both worlds
- **Approach**: 
  - Combines gestures for primary actions
  - Minimal persistent UI for secondary actions
  - Smart context-aware behaviors
- **Pros**: Balanced approach, progressive disclosure
- **Cons**: More complex implementation

## Development Workflow

1. **Experimentation**: Each feature branch explores one UI approach
2. **Testing**: Build and test each approach independently
3. **Comparison**: Compare user experience across branches
4. **Selection**: Choose best approach or combine elements
5. **Integration**: Merge winning approach back to main

## Commands

```bash
# Switch to experiment with different approaches
git checkout feature/quick-fix-padding
git checkout feature/gesture-based-ui
git checkout feature/auto-hide-bar
git checkout feature/hybrid-approach

# Return to baseline
git checkout main

# Create new experimental branch
git checkout -b feature/new-idea main
```

## Next Steps

1. Create GitHub repository
2. Push all branches
3. Implement each approach
4. Document findings in each branch's README
5. Make final decision based on user testing