package com.moviestream.app.data

object MovieRepository {
    
    fun getMovies(): List<Movie> {
        return listOf(
            Movie(
                id = 1,
                title = "Big Buck Bunny",
                description = "A large and lovable rabbit deals with three tiny bullies, led by a flying squirrel, who are determined to squelch his happiness.",
                thumbnailUrl = "https://peach.blender.org/wp-content/uploads/title_anouncement.jpg",
                videoUrl = "https://commondatastorage.googleapis.com/gtv-videos-bucket/sample/BigBuckBunny.mp4",
                duration = "9:56",
                rating = 4.5f,
                genre = "Animation",
                releaseYear = 2008
            ),
            Movie(
                id = 2,
                title = "Elephant Dream",
                description = "The first open movie from Blender Foundation, a surreal journey through a mechanical world.",
                thumbnailUrl = "https://orange.blender.org/wp-content/themes/orange/images/media/splash.jpg",
                videoUrl = "https://commondatastorage.googleapis.com/gtv-videos-bucket/sample/ElephantsDream.mp4",
                duration = "10:53",
                rating = 4.2f,
                genre = "Sci-Fi",
                releaseYear = 2006
            ),
            Movie(
                id = 3,
                title = "Sintel",
                description = "A lonely young woman, Sintel, helps and befriends a dragon, whom she calls Scales.",
                thumbnailUrl = "https://durian.blender.org/wp-content/uploads/2010/06/sintel_trailer_1080p.png",
                videoUrl = "https://commondatastorage.googleapis.com/gtv-videos-bucket/sample/Sintel.mp4",
                duration = "14:48",
                rating = 4.7f,
                genre = "Fantasy",
                releaseYear = 2010
            ),
            Movie(
                id = 4,
                title = "Tears of Steel",
                description = "A group of warriors and scientists battle to protect their city from robots.",
                thumbnailUrl = "https://mango.blender.org/wp-content/uploads/2012/09/01_thom_celia_bridge.jpg",
                videoUrl = "https://commondatastorage.googleapis.com/gtv-videos-bucket/sample/TearsOfSteel.mp4",
                duration = "12:14",
                rating = 4.3f,
                genre = "Sci-Fi",
                releaseYear = 2012
            )
        )
    }
    
    fun getMovieById(id: Int): Movie? {
        return getMovies().find { it.id == id }
    }
}
