

package Anitab.com.recycler

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {
    lateinit var rvNames: RecyclerView


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.rvPosts)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }


        rvNames = findViewById(R.id.rvNames)
        val names = listOf("magie", "carol", "joy", "bright", "abge", "emma", "beri", "mercy")
        val namesAdapter = NamesRvAdapter(names)


        rvNames.layoutManager = LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false)
        rvNames.adapter = namesAdapter
    }

    override fun onResume() {
        super.onResume()
    }
}
