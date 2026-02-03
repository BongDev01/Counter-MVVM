# Counter App - MVVM Architecture Implementation

This project demonstrates a proper implementation of the MVVM (Model-View-ViewModel) architecture pattern in Android with data fetching from a demo API and display in a ListView.

## MVVM Architecture Implementation

### 1. **Model Layer** (`model/`)
- `Post.kt`: Data model representing a post from the API
  - Contains: userId, id, title, body

### 2. **View Layer**
- `MainActivity.kt`: Activity that observes ViewModel and updates UI
  - Implements proper lifecycle-aware observers
  - Manages UI state based on ViewModel data
  - Displays loading, error, and success states

- **Layouts**:
  - `activity_main.xml`: Main layout with ListView, ProgressBar, and error TextView
  - `item_post.xml`: Layout for each post item in the ListView

### 3. **ViewModel Layer** (`viewmodel/`)
- `PostViewModel.kt`: ViewModel that manages UI-related data
  - Uses LiveData for observable data
  - Handles business logic separate from UI
  - Survives configuration changes
  - Exposes three LiveData streams:
    - `posts`: List of posts from API
    - `isLoading`: Loading state
    - `error`: Error message if any

### 4. **Repository Layer** (`repository/`)
- `PostRepository.kt`: Repository pattern for data management
  - Single source of truth for data
  - Abstracts data sources from ViewModel
  - Handles API calls and error handling

### 5. **Network Layer** (`network/`)
- `ApiService.kt`: Retrofit interface for API calls
- `RetrofitInstance.kt`: Singleton Retrofit instance

### 6. **Adapter**
- `PostAdapter.kt`: Custom ArrayAdapter for ListView
  - Properly inflates and binds data to views
  - Uses ViewHolder pattern for performance

## API Integration

- **API Used**: JSONPlaceholder (https://jsonplaceholder.typicode.com/)
- **Endpoint**: `/posts`
- **Method**: GET
- **Response**: List of Post objects

## Proper MVVM Flow

```
API → Repository → ViewModel → View (MainActivity)
     (Data Layer)  (Business Logic)  (UI Layer)
```

1. **ViewModel** initiates data fetch from Repository
2. **Repository** makes API call using Retrofit
3. **Repository** returns Result to ViewModel
4. **ViewModel** updates LiveData
5. **MainActivity** observes LiveData and updates UI

## Key Features

✅ **Separation of Concerns**: Each layer has a single responsibility
✅ **Lifecycle Awareness**: ViewModels survive configuration changes
✅ **Reactive Programming**: LiveData automatically updates UI
✅ **Error Handling**: Proper error states and loading states
✅ **Coroutines**: Asynchronous operations without blocking UI
✅ **Clean Architecture**: Easy to test and maintain

## Dependencies

- **Lifecycle Components**: ViewModel and LiveData
- **Retrofit**: Type-safe HTTP client
- **Gson**: JSON parsing
- **Coroutines**: Asynchronous programming

## How It Works

1. When app launches, `PostViewModel` automatically fetches data (in `init` block)
2. Loading state is shown via ProgressBar
3. Data is fetched from JSONPlaceholder API
4. On success: ListView displays posts
5. On error: Error message is displayed
6. ViewModel survives screen rotations - data persists without refetching

## Benefits of This Architecture

1. **Testability**: Each component can be tested independently
2. **Maintainability**: Clear separation makes code easier to understand
3. **Scalability**: Easy to add new features or data sources
4. **Robustness**: Handles configuration changes gracefully
5. **Reusability**: Repository and ViewModels can be reused

## Improvements Over Previous Implementation

The previous implementation had issues:
- UI logic mixed with business logic
- No proper data layer
- Manual state management
- No API integration
- Counter example didn't follow MVVM properly

This implementation fixes all these issues with:
- Proper layer separation
- Repository pattern for data management
- Real API integration
- Observable data streams
- Professional MVVM architecture
