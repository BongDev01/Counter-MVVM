# Quick Start Guide - Counter MVVM App

## Project Structure

```
app/src/main/java/com/bongdev/counterapp/
├── MainActivity.kt                    # Main Activity (View)
├── CounterViewModel.kt                # Old counter example (kept for reference)
├── adapter/
│   └── PostAdapter.kt                 # ListView adapter
├── model/
│   └── Post.kt                        # Data model
├── network/
│   ├── ApiService.kt                  # Retrofit API interface
│   └── RetrofitInstance.kt            # Retrofit singleton
├── repository/
│   └── PostRepository.kt              # Data repository
└── viewmodel/
    └── PostViewModel.kt               # ViewModel for posts

app/src/main/res/layout/
├── activity_main.xml                  # Main layout
└── item_post.xml                      # Post item layout
```

## How to Build and Run

1. **Prerequisites:**
   - Android Studio
   - Minimum SDK 28 (Android 9.0)
   - Internet connection (for API calls)

2. **Build:**
   ```bash
   ./gradlew assembleDebug
   ```

3. **Run:**
   - Open project in Android Studio
   - Click Run button or press Shift+F10
   - Select emulator or physical device

## Testing the Implementation

### Manual Testing

1. **Launch App:**
   - App should show "Posts from API" header
   - ProgressBar should appear briefly

2. **Wait for Data:**
   - Posts should load from JSONPlaceholder API
   - ListView should populate with 100 posts

3. **Verify UI:**
   - Each item shows: ID, Title, and Body
   - Scroll through list - should be smooth
   - Rotate device - data persists (no reload)

4. **Test Error Handling:**
   - Turn off internet
   - Force close and restart app
   - Should show error message

### What to Look For

✓ **Loading State:**
  - ProgressBar visible during fetch
  - ListView hidden during load

✓ **Success State:**
  - ProgressBar disappears
  - ListView shows data
  - 100 posts displayed

✓ **Error State:**
  - Error message visible
  - ListView hidden
  - Descriptive error text

✓ **Configuration Changes:**
  - Rotate device
  - Data persists
  - No duplicate API call

## Code Walkthrough

### 1. MainActivity.kt
```kotlin
// Key Points:
- Uses viewModels() delegate for ViewModel
- Observes three LiveData streams
- Updates UI based on state changes
- No business logic in Activity
```

### 2. PostViewModel.kt
```kotlin
// Key Points:
- Extends ViewModel
- Uses viewModelScope for coroutines
- Private MutableLiveData, public LiveData
- Handles loading and error states
- Fetches data in init block
```

### 3. PostRepository.kt
```kotlin
// Key Points:
- Single responsibility: data management
- Returns Result<T> for error handling
- Wraps API calls with try-catch
- Suspend function for coroutines
```

### 4. RetrofitInstance.kt
```kotlin
// Key Points:
- Singleton pattern with 'object'
- Lazy initialization
- Gson converter for JSON
- Base URL configuration
```

### 5. PostAdapter.kt
```kotlin
// Key Points:
- Extends ArrayAdapter
- View inflation and recycling
- Binds Post data to views
- ViewHolder pattern for performance
```

## API Details

**Endpoint:** https://jsonplaceholder.typicode.com/posts

**Response Format:**
```json
[
  {
    "userId": 1,
    "id": 1,
    "title": "sunt aut facere...",
    "body": "quia et suscipit..."
  },
  ...
]
```

**Total Posts:** 100

## Common Issues and Solutions

### Issue: Posts not loading
**Solution:** 
- Check internet permission in AndroidManifest.xml
- Verify device has internet connection
- Check Logcat for errors

### Issue: App crashes on launch
**Solution:**
- Ensure all dependencies are downloaded
- Run `./gradlew clean build`
- Check for compilation errors

### Issue: ListView empty
**Solution:**
- Check ViewModel is properly initialized
- Verify LiveData observers are set
- Check adapter is set on ListView

## Extending the App

### Add Pull-to-Refresh:
```kotlin
// In MainActivity
swipeRefreshLayout.setOnRefreshListener {
    postViewModel.fetchPosts()
}

// In ViewModel observer
postViewModel.isLoading.observe(this) { isLoading ->
    swipeRefreshLayout.isRefreshing = isLoading
}
```

### Add Item Click:
```kotlin
postsListView.setOnItemClickListener { _, _, position, _ ->
    val post = postViewModel.posts.value?.get(position)
    // Show details or navigate
}
```

### Add Local Caching:
```kotlin
// In Repository
class PostRepository(
    private val api: ApiService,
    private val database: PostDatabase  // Room database
) {
    suspend fun getPosts(): Result<List<Post>> {
        // Try local first, then API
    }
}
```

## Learning Resources

- [Android MVVM Documentation](https://developer.android.com/topic/architecture)
- [LiveData Guide](https://developer.android.com/topic/libraries/architecture/livedata)
- [ViewModel Guide](https://developer.android.com/topic/libraries/architecture/viewmodel)
- [Retrofit Documentation](https://square.github.io/retrofit/)
- [Kotlin Coroutines](https://kotlinlang.org/docs/coroutines-overview.html)

## Next Steps

1. Add RecyclerView instead of ListView (more modern)
2. Implement Room database for offline support
3. Add Dependency Injection (Hilt/Koin)
4. Write unit tests for ViewModel and Repository
5. Add UI tests with Espresso
6. Implement paging for large datasets
7. Add search functionality
8. Implement detail screen for posts

## Performance Tips

- ListView with ViewHolder ✓ (Already implemented)
- Coroutines for async ops ✓ (Already implemented)
- LiveData for UI updates ✓ (Already implemented)
- Consider: Pagination for large lists
- Consider: Image loading with Glide/Coil
- Consider: RecyclerView for better performance
