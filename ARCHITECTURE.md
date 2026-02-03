# MVVM Architecture Diagram

```
┌─────────────────────────────────────────────────────────────┐
│                         VIEW LAYER                          │
│  ┌────────────────────────────────────────────────────────┐ │
│  │              MainActivity.kt                           │ │
│  │  - Observes ViewModel LiveData                         │ │
│  │  - Updates UI (ListView, ProgressBar, ErrorText)       │ │
│  │  - No business logic                                    │ │
│  └─────────────────┬──────────────────────────────────────┘ │
│                    │ observes                               │
│  ┌────────────────▼──────────────────┐                     │
│  │    activity_main.xml               │                     │
│  │  - ListView (postsListView)        │                     │
│  │  - ProgressBar                     │                     │
│  │  - TextView (error)                │                     │
│  └────────────────────────────────────┘                     │
│  ┌────────────────────────────────────┐                     │
│  │    item_post.xml                   │                     │
│  │  - Post ID, Title, Body            │                     │
│  └────────────────────────────────────┘                     │
└─────────────────────────────────────────────────────────────┘
                             │
                             │ observes LiveData
                             ▼
┌─────────────────────────────────────────────────────────────┐
│                      VIEWMODEL LAYER                        │
│  ┌────────────────────────────────────────────────────────┐ │
│  │              PostViewModel.kt                          │ │
│  │  - Manages UI state                                     │ │
│  │  - Exposes LiveData:                                    │ │
│  │    • posts: LiveData<List<Post>>                        │ │
│  │    • isLoading: LiveData<Boolean>                       │ │
│  │    • error: LiveData<String?>                           │ │
│  │  - Calls Repository for data                            │ │
│  │  - Uses Coroutines for async ops                        │ │
│  │  - Survives config changes                              │ │
│  └─────────────────┬──────────────────────────────────────┘ │
└────────────────────┼────────────────────────────────────────┘
                     │ calls
                     ▼
┌─────────────────────────────────────────────────────────────┐
│                     REPOSITORY LAYER                        │
│  ┌────────────────────────────────────────────────────────┐ │
│  │              PostRepository.kt                         │ │
│  │  - Single source of truth                               │ │
│  │  - Abstracts data sources                               │ │
│  │  - Handles error states                                 │ │
│  │  - Returns Result<List<Post>>                           │ │
│  └─────────────────┬──────────────────────────────────────┘ │
└────────────────────┼────────────────────────────────────────┘
                     │ uses
                     ▼
┌─────────────────────────────────────────────────────────────┐
│                       NETWORK LAYER                         │
│  ┌────────────────────────────────────────────────────────┐ │
│  │              RetrofitInstance.kt                       │ │
│  │  - Singleton Retrofit builder                           │ │
│  │  - Base URL configuration                               │ │
│  │  - Gson converter                                       │ │
│  └─────────────────┬──────────────────────────────────────┘ │
│                    │ creates                                │
│  ┌────────────────▼──────────────────┐                     │
│  │    ApiService.kt                   │                     │
│  │  - API endpoints definition        │                     │
│  │  - GET /posts                      │                     │
│  └────────────────┬───────────────────┘                     │
└────────────────────┼────────────────────────────────────────┘
                     │ HTTP call
                     ▼
          ┌──────────────────────┐
          │  JSONPlaceholder API  │
          │  (Remote Data Source) │
          └──────────────────────┘

┌─────────────────────────────────────────────────────────────┐
│                         MODEL LAYER                         │
│  ┌────────────────────────────────────────────────────────┐ │
│  │              Post.kt                                   │ │
│  │  data class Post(                                       │ │
│  │    val userId: Int,                                     │ │
│  │    val id: Int,                                         │ │
│  │    val title: String,                                   │ │
│  │    val body: String                                     │ │
│  │  )                                                      │ │
│  └────────────────────────────────────────────────────────┘ │
└─────────────────────────────────────────────────────────────┘

┌─────────────────────────────────────────────────────────────┐
│                        ADAPTER LAYER                        │
│  ┌────────────────────────────────────────────────────────┐ │
│  │              PostAdapter.kt                            │ │
│  │  - Binds Post data to ListView items                    │ │
│  │  - Inflates item_post.xml                               │ │
│  │  - ViewHolder pattern                                   │ │
│  └────────────────────────────────────────────────────────┘ │
└─────────────────────────────────────────────────────────────┘

DATA FLOW:
==========
1. App launches → MainActivity creates PostViewModel
2. PostViewModel.init() → calls fetchPosts()
3. PostViewModel → Repository.getPosts()
4. Repository → RetrofitInstance.api.getPosts()
5. Retrofit → HTTP GET to JSONPlaceholder API
6. API Response → Retrofit parses to List<Post>
7. Repository → wraps in Result and returns
8. ViewModel → updates LiveData (_posts, _isLoading, _error)
9. MainActivity observers → notified
10. MainActivity → updates UI (ListView with PostAdapter)

MVVM PRINCIPLES FOLLOWED:
=========================
✓ Separation of Concerns: Each layer has one responsibility
✓ Single Responsibility: Each class does one thing well
✓ Dependency Inversion: ViewModel depends on Repository abstraction
✓ Observable Pattern: LiveData for reactive UI updates
✓ Lifecycle Awareness: ViewModel survives configuration changes
✓ Testability: Each layer can be tested independently
