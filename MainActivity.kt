import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.room.Room

class MainActivity : ComponentActivity() {

    private lateinit var db: AppDatabase

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        // ساخت instance دیتابیس
        db = Room.databaseBuilder(
            applicationContext,
            AppDatabase::class.java, "gallery-database"
        ).build()
        
        // اینجا در آینده رابط کاربری (UI) رو اضافه می‌کنیم
    }
}
